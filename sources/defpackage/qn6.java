package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
public final class qn6 {
    public final Runnable a;
    public SurfaceView d;
    public Bitmap e;
    public Bitmap f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final Paint c = new Paint(2);
    public final it4 m = new it4(this, (byte) 1);
    public final ac6 n = new ac6(this, (byte) 14);

    public qn6(Runnable runnable) {
        this.a = runnable;
    }

    public static View b(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View b = b(viewGroup.getChildAt(i), cls);
                if (b != null) {
                    return b;
                }
            }
            return null;
        }
        return null;
    }

    public final void a(Canvas canvas, RectF rectF, float f) {
        Bitmap bitmap = this.e;
        if (bitmap != null && !bitmap.isRecycled() && f > 0.0f) {
            Paint paint = this.c;
            paint.setAlpha((int) (Math.min(1.0f, f) * 255.0f));
            canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
        }
    }

    public final void c() {
        this.l = SystemClock.uptimeMillis() + 1500;
        if (this.k) {
            this.b.removeCallbacks(this.n);
            this.k = false;
        }
        d();
    }

    public final void d() {
        if (this.g && !this.i && this.d != null && !this.j && !this.k) {
            if (SystemClock.uptimeMillis() < this.l) {
                this.j = true;
                Choreographer.getInstance().postFrameCallback(this.m);
                return;
            }
            this.k = true;
            this.b.postDelayed(this.n, 400L);
        }
    }

    public final void e() {
        Surface surface;
        if (this.g && !this.i) {
            if (!this.h) {
                SurfaceView surfaceView = this.d;
                if (Build.VERSION.SDK_INT >= 24 && surfaceView != null && surfaceView.isAttachedToWindow() && surfaceView.getWidth() > 0 && surfaceView.getHeight() > 0 && (surface = surfaceView.getHolder().getSurface()) != null && surface.isValid()) {
                    int max = Math.max(1, surfaceView.getWidth() / 4);
                    int max2 = Math.max(1, surfaceView.getHeight() / 4);
                    Bitmap bitmap = this.f;
                    if (bitmap == null || bitmap.getWidth() != max || this.f.getHeight() != max2) {
                        this.f = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                    }
                    Bitmap bitmap2 = this.f;
                    this.h = true;
                    try {
                        PixelCopy.request(surfaceView, bitmap2, new ok(this, bitmap2, (byte) 2), this.b);
                    } catch (Exception e) {
                        this.h = false;
                        ae4.g(e, true);
                    }
                }
            }
            d();
        }
    }

    public final void f() {
        if (this.j) {
            Choreographer.getInstance().removeFrameCallback(this.m);
            this.j = false;
        }
        if (this.k) {
            this.b.removeCallbacks(this.n);
            this.k = false;
        }
    }
}
