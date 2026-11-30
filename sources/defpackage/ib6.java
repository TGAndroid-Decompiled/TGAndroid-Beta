package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class ib6 extends TextureView implements zt9, TextureView.SurfaceTextureListener {
    public final hk4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public ib6(Context context, hk4 hk4Var) {
        super(context);
        this.a = hk4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        gl.d3(new at(this, i, i2, (byte) 9));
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
        us9.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        us9.I(this, new fb6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        bb6 bb6Var = (bb6) this.a.b;
        if (!bb6Var.y) {
            bb6Var.onFirstFrameRendered();
        }
        ib6 ib6Var = bb6Var.e;
        if (ib6Var != null && ib6Var.isAvailable() && l96.e(512)) {
            int videoWidth = bb6Var.e.getVideoWidth();
            int videoHeight = bb6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (bb6Var.e.getMeasuredWidth() < bb6Var.getMeasuredWidth() || bb6Var.e.getMeasuredHeight() < bb6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - bb6Var.n >= 100) {
                        bb6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = Math.max(1, Math.round((videoHeight * 48) / videoWidth));
                        } else {
                            i2 = Math.max(1, Math.round((videoWidth * 48) / videoHeight));
                            i = 48;
                        }
                        Bitmap bitmap = bb6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || bb6Var.h.getHeight() != i) {
                            bb6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            bb6Var.e.getBitmap(bb6Var.h);
                            Utilities.stackBlurBitmap(bb6Var.h, 3);
                            b81 b81Var = bb6Var.f;
                            b81Var.c = bb6Var.h;
                            b81Var.invalidate();
                        } catch (Exception e) {
                            yc4.g(e, true);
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
