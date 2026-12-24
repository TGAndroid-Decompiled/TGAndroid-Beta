package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class mn6 extends TextureView implements r9a, TextureView.SurfaceTextureListener {
    public final up4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public mn6(Context context, up4 up4Var) {
        super(context);
        this.a = up4Var;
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
        l8a.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        l8a.I(this, new kn6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        gn6 gn6Var = (gn6) this.a.b;
        if (!gn6Var.y) {
            gn6Var.onFirstFrameRendered();
        }
        mn6 mn6Var = gn6Var.e;
        if (mn6Var != null && mn6Var.isAvailable() && ol6.e(512)) {
            int videoWidth = gn6Var.e.getVideoWidth();
            int videoHeight = gn6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (gn6Var.e.getMeasuredWidth() < gn6Var.getMeasuredWidth() || gn6Var.e.getMeasuredHeight() < gn6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - gn6Var.n >= 100) {
                        gn6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = dg9.e(videoHeight * 48, videoWidth, 1);
                        } else {
                            i2 = dg9.e(videoWidth * 48, videoHeight, 1);
                            i = 48;
                        }
                        Bitmap bitmap = gn6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || gn6Var.h.getHeight() != i) {
                            gn6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            gn6Var.e.getBitmap(gn6Var.h);
                            Utilities.stackBlurBitmap(gn6Var.h, 3);
                            eb1 eb1Var = gn6Var.f;
                            eb1Var.c = gn6Var.h;
                            eb1Var.invalidate();
                        } catch (Exception e) {
                            tk4.g(e, true);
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
