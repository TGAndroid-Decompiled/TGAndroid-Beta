package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class fn6 extends TextureView implements k9a, TextureView.SurfaceTextureListener {
    public final zo4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public fn6(Context context, zo4 zo4Var) {
        super(context);
        this.a = zo4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        an.h3(new av(this, i, i2, (byte) 8));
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
        e8a.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        e8a.I(this, new dn6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        zm6 zm6Var = (zm6) this.a.b;
        if (!zm6Var.y) {
            zm6Var.onFirstFrameRendered();
        }
        fn6 fn6Var = zm6Var.e;
        if (fn6Var != null && fn6Var.isAvailable() && il6.e(512)) {
            int videoWidth = zm6Var.e.getVideoWidth();
            int videoHeight = zm6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (zm6Var.e.getMeasuredWidth() < zm6Var.getMeasuredWidth() || zm6Var.e.getMeasuredHeight() < zm6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - zm6Var.n >= 100) {
                        zm6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = de9.e(videoHeight * 48, videoWidth, 1);
                        } else {
                            i2 = de9.e(videoWidth * 48, videoHeight, 1);
                            i = 48;
                        }
                        Bitmap bitmap = zm6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || zm6Var.h.getHeight() != i) {
                            zm6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            zm6Var.e.getBitmap(zm6Var.h);
                            Utilities.stackBlurBitmap(zm6Var.h, 3);
                            ya1 ya1Var = zm6Var.f;
                            ya1Var.c = zm6Var.h;
                            ya1Var.invalidate();
                        } catch (Exception e) {
                            mk4.g(e, true);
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
