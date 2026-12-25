package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class jn6 extends TextureView implements r8a, TextureView.SurfaceTextureListener {
    public final sp4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public jn6(Context context, sp4 sp4Var) {
        super(context);
        this.a = sp4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        cn.g3(new cv(this, i, i2, (byte) 9));
    }

    @Override
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        boolean z;
        if (isAttachedToWindow() && getWindowVisibility() == 0 && isShown()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    @Override
    public Surface getSurface() {
        return this.b;
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int defaultSize = View.getDefaultSize(Integer.MAX_VALUE, i);
        int defaultSize2 = View.getDefaultSize(Integer.MAX_VALUE, i2);
        int i4 = this.d;
        if (i4 > 0 && (i3 = this.e) > 0 && defaultSize > 0 && defaultSize2 > 0) {
            float f = i4 / i3;
            setMeasuredDimension(Math.min(defaultSize, Math.round(defaultSize2 * f)), Math.min(defaultSize2, Math.round(defaultSize / f)));
            return;
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.b = new Surface(surfaceTexture);
        l7a.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        l7a.I(this, new hn6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        dn6 dn6Var = (dn6) this.a.b;
        if (!dn6Var.y) {
            dn6Var.onFirstFrameRendered();
        }
        jn6 jn6Var = dn6Var.e;
        if (jn6Var != null && jn6Var.isAvailable() && ml6.e(512)) {
            int videoWidth = dn6Var.e.getVideoWidth();
            int videoHeight = dn6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (dn6Var.e.getMeasuredWidth() < dn6Var.getMeasuredWidth() || dn6Var.e.getMeasuredHeight() < dn6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - dn6Var.n >= 100) {
                        dn6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = hd9.e(videoHeight * 48, videoWidth, 1);
                        } else {
                            i2 = hd9.e(videoWidth * 48, videoHeight, 1);
                            i = 48;
                        }
                        Bitmap bitmap = dn6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || dn6Var.h.getHeight() != i) {
                            dn6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            dn6Var.e.getBitmap(dn6Var.h);
                            Utilities.stackBlurBitmap(dn6Var.h, 3);
                            cb1 cb1Var = dn6Var.f;
                            cb1Var.c = dn6Var.h;
                            cb1Var.invalidate();
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        c();
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (isAttachedToWindow() && i == 0 && isShown()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
