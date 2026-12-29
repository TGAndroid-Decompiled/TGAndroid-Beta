package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class dh6 extends TextureView implements o1a, TextureView.SurfaceTextureListener {
    public final nk4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public dh6(Context context, nk4 nk4Var) {
        super(context);
        this.a = nk4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        nm.h3(new mu(this, i, i2, (byte) 8));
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
        m0a.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        m0a.I(this, new bh6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        xg6 xg6Var = (xg6) this.a.a;
        if (!xg6Var.y) {
            xg6Var.onFirstFrameRendered();
        }
        dh6 dh6Var = xg6Var.e;
        if (dh6Var != null && dh6Var.isAvailable() && tuh.e(512)) {
            int videoWidth = xg6Var.e.getVideoWidth();
            int videoHeight = xg6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (xg6Var.e.getMeasuredWidth() < xg6Var.getMeasuredWidth() || xg6Var.e.getMeasuredHeight() < xg6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - xg6Var.n >= 100) {
                        xg6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = y69.e(videoHeight * 48, videoWidth, 1);
                        } else {
                            i2 = y69.e(videoWidth * 48, videoHeight, 1);
                            i = 48;
                        }
                        Bitmap bitmap = xg6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || xg6Var.h.getHeight() != i) {
                            xg6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            xg6Var.e.getBitmap(xg6Var.h);
                            Utilities.stackBlurBitmap(xg6Var.h, 3);
                            u91 u91Var = xg6Var.f;
                            u91Var.c = xg6Var.h;
                            u91Var.invalidate();
                        } catch (Exception e) {
                            ug4.g(e, true);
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
