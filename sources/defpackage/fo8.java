package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class fo8 extends FrameLayout {
    public final z6c H;
    public final co8 I;
    public final co8 J;
    public eo8 a;
    public final b93 b;
    public final t83 c;
    public final boolean d;
    public final ImageReceiver e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public AnimatorSet s;
    public AnimatorSet w;
    public float x;
    public final Paint y;

    public fo8(ContextThemeWrapper contextThemeWrapper, z6c z6cVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new co8(this, (byte) 0);
        this.J = new co8(this, (byte) 1);
        this.H = z6cVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        b93 b93Var = new b93(contextThemeWrapper);
        this.b = b93Var;
        b93Var.setListener(new mo4(this, (byte) 25));
        b93Var.setBottomPadding(cn.M(64.0f));
        addView(b93Var);
        this.e = new ImageReceiver(this);
        t83 t83Var = new t83(contextThemeWrapper);
        this.c = t83Var;
        t83Var.setListener(new j83(this, (byte) 2));
        addView(t83Var, eff.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        b93 b93Var = this.b;
        b93Var.b.setVisibility(4);
        CropAreaView cropAreaView = b93Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, u83 u83Var, xyc xycVar, d17 d17Var) {
        boolean z3;
        d17 d17Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.f0(null);
        b93 b93Var = this.b;
        ImageView imageView = b93Var.b;
        b93Var.y = z;
        b93Var.d = xycVar;
        b93Var.e = u83Var;
        b93Var.O = i;
        b93Var.x = bitmap;
        CropAreaView cropAreaView = b93Var.a;
        boolean z4 = true;
        if (xycVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && xycVar == null) {
            b93Var.P = null;
            imageView.setImageDrawable(null);
            d17Var2 = d17Var;
        } else {
            int currentWidth = b93Var.getCurrentWidth();
            int currentHeight = b93Var.getCurrentHeight();
            z83 z83Var = b93Var.P;
            if (z83Var != null && z2) {
                float f = currentWidth;
                z83Var.e *= z83Var.a / f;
                z83Var.a = f;
                z83Var.b = currentHeight;
                z83Var.h();
                Matrix matrix = z83Var.k;
                b93 b93Var2 = z83Var.l;
                matrix.getValues(b93Var2.L);
                matrix.reset();
                float f2 = z83Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = b93Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                b93Var2.r(false);
                d17Var2 = d17Var;
            } else {
                b93Var.P = new z83(b93Var, currentWidth, currentHeight);
                d17Var2 = d17Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new x83(b93Var, d17Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (xycVar == null) {
                bitmap2 = b93Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        t83 t83Var = this.c;
        t83Var.setFreeform(z);
        t83Var.b(0.0f);
        t83Var.setMirrored(false);
        t83Var.setRotated(false);
        if (d17Var2 != null) {
            t83Var.b(d17Var2.d);
            if (d17Var2.k == 0) {
                z4 = false;
            }
            t83Var.setRotated(z4);
            t83Var.setMirrored(d17Var2.l);
        } else {
            t83Var.setRotated(false);
            t83Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        t83Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b93 b93Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (b93Var = this.b)) {
            RectF actualRect = b93Var.getActualRect();
            int M = cn.M(32.0f);
            rq8 rq8Var = (rq8) this.a;
            rq8Var.getClass();
            PhotoViewer photoViewer = rq8Var.a;
            float measuredWidth = (photoViewer.c8.getMeasuredWidth() - cn.M(32.0f)) * photoViewer.G8;
            int i = M / 2;
            int M2 = cn.M(2.0f) + (((int) (measuredWidth + cn.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - cn.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = pl4.z(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.p0((int) (width / 2.0f));
            imageReceiver.h0(f3, z, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.g(canvas);
            int i2 = (this.x > 0.0f ? 1 : (this.x == 0.0f ? 0 : -1));
            Paint paint = this.y;
            if (i2 > 0) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(d7c.u0(d7c.ig, this.H));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, cn.M(8.0f) + measuredHeight + M, cn.M(3.0f), paint);
        }
        return drawChild;
    }

    public float getRectSizeX() {
        return this.b.getCropWidth();
    }

    public float getRectSizeY() {
        return this.b.getCropHeight();
    }

    public float getRectX() {
        return this.b.getCropLeft() - cn.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - cn.M(14.0f);
        if (!this.d) {
            i = cn.m;
        } else {
            i = 0;
        }
        return cropTop - i;
    }

    public Bitmap getVideoThumb() {
        if (this.f && this.h) {
            return this.e.m();
        }
        return null;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((rq8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z83 z83Var;
        super.onLayout(z, i, i2, i3, i4);
        b93 b93Var = this.b;
        CropAreaView cropAreaView = b93Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (z83Var = b93Var.P) != null) {
            cropAreaView.a(b93Var.h, z83Var.a / z83Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(b93Var.f);
            b93Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            b93Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((rq8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(eo8 eo8Var) {
        this.a = eo8Var;
    }

    public void setFreeform(boolean z) {
        this.b.setFreeform(z);
    }

    public void setSubtitle(String str) {
        this.b.setSubtitle(str);
    }

    public void setVideoThumbFlashAlpha(float f) {
        this.x = f;
        invalidate();
    }

    public void setVideoThumbVisible(boolean z) {
        float f;
        if (this.h == z) {
            return;
        }
        this.h = z;
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w = animatorSet2;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.J, f));
        this.w.setDuration(180L);
        this.w.addListener(new do8(this, (byte) 1));
        this.w.start();
    }
}
