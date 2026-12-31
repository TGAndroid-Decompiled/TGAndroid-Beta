package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class pd6 extends TextureView implements pv9, TextureView.SurfaceTextureListener {
    public final b93 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public pd6(Context context, b93 b93Var) {
        super(context);
        this.a = b93Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        pm.h3(new nu(this, i, i2, (byte) 8));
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
        ou9.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        ou9.I(this, new nd6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        jd6 jd6Var = (jd6) this.a.a;
        if (!jd6Var.y) {
            jd6Var.onFirstFrameRendered();
        }
        pd6 pd6Var = jd6Var.e;
        if (pd6Var != null && pd6Var.isAvailable() && a3i.e(512)) {
            int videoWidth = jd6Var.e.getVideoWidth();
            int videoHeight = jd6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (jd6Var.e.getMeasuredWidth() < jd6Var.getMeasuredWidth() || jd6Var.e.getMeasuredHeight() < jd6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - jd6Var.n >= 100) {
                        jd6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = loa.h(videoHeight * 48, videoWidth, 1);
                        } else {
                            i2 = loa.h(videoWidth * 48, videoHeight, 1);
                            i = 48;
                        }
                        Bitmap bitmap = jd6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || jd6Var.h.getHeight() != i) {
                            jd6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            jd6Var.e.getBitmap(jd6Var.h);
                            Utilities.stackBlurBitmap(jd6Var.h, 3);
                            i91 i91Var = jd6Var.f;
                            i91Var.c = jd6Var.h;
                            i91Var.invalidate();
                        } catch (Exception e) {
                            qe4.g(e, true);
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
