package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class lh6 extends TextureView implements j2a, TextureView.SurfaceTextureListener {
    public final pr4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public lh6(Context context, pr4 pr4Var) {
        super(context);
        this.a = pr4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        bm.g3(new au(this, i, i2, (byte) 9));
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
        e1a.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        e1a.I(this, new jh6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        fh6 fh6Var = (fh6) this.a.b;
        if (!fh6Var.y) {
            fh6Var.onFirstFrameRendered();
        }
        lh6 lh6Var = fh6Var.e;
        if (lh6Var != null && lh6Var.isAvailable() && nf6.e(512)) {
            int videoWidth = fh6Var.e.getVideoWidth();
            int videoHeight = fh6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (fh6Var.e.getMeasuredWidth() < fh6Var.getMeasuredWidth() || fh6Var.e.getMeasuredHeight() < fh6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - fh6Var.n >= 100) {
                        fh6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = Math.max(1, Math.round((videoHeight * 48) / videoWidth));
                        } else {
                            i2 = Math.max(1, Math.round((videoWidth * 48) / videoHeight));
                            i = 48;
                        }
                        Bitmap bitmap = fh6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || fh6Var.h.getHeight() != i) {
                            fh6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            fh6Var.e.getBitmap(fh6Var.h);
                            Utilities.stackBlurBitmap(fh6Var.h, 3);
                            k91 k91Var = fh6Var.f;
                            k91Var.c = fh6Var.h;
                            k91Var.invalidate();
                        } catch (Exception e) {
                            zf4.g(e, true);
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
