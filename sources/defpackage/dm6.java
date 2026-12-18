package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class dm6 extends TextureView implements c8a, TextureView.SurfaceTextureListener {
    public final br4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public dm6(Context context, br4 br4Var) {
        super(context);
        this.a = br4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        cm.f3(new cu(this, i, i2, (byte) 9));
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
        x6a.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        x6a.I(this, new bm6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        xl6 xl6Var = (xl6) this.a.b;
        if (!xl6Var.y) {
            xl6Var.onFirstFrameRendered();
        }
        dm6 dm6Var = xl6Var.e;
        if (dm6Var != null && dm6Var.isAvailable() && fk6.e(512)) {
            int videoWidth = xl6Var.e.getVideoWidth();
            int videoHeight = xl6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (xl6Var.e.getMeasuredWidth() < xl6Var.getMeasuredWidth() || xl6Var.e.getMeasuredHeight() < xl6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - xl6Var.n >= 100) {
                        xl6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = le9.f(videoHeight * 48, videoWidth, 1);
                        } else {
                            i2 = le9.f(videoWidth * 48, videoHeight, 1);
                            i = 48;
                        }
                        Bitmap bitmap = xl6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || xl6Var.h.getHeight() != i) {
                            xl6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            xl6Var.e.getBitmap(xl6Var.h);
                            Utilities.stackBlurBitmap(xl6Var.h, 3);
                            ea1 ea1Var = xl6Var.f;
                            ea1Var.c = xl6Var.h;
                            ea1Var.invalidate();
                        } catch (Exception e) {
                            pj4.g(e, true);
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
