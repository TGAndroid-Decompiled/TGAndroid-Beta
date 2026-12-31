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
public final class pd8 extends FrameLayout {
    public final wue H;
    public final md8 I;
    public final md8 J;
    public od8 a;
    public final k43 b;
    public final c43 c;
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

    public pd8(ContextThemeWrapper contextThemeWrapper, wue wueVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new md8(this, (byte) 0);
        this.J = new md8(this, (byte) 1);
        this.H = wueVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        k43 k43Var = new k43(contextThemeWrapper);
        this.b = k43Var;
        k43Var.setListener(new ej4(this, (byte) 23));
        k43Var.setBottomPadding(pm.M(64.0f));
        addView(k43Var);
        this.e = new ImageReceiver(this);
        c43 c43Var = new c43(contextThemeWrapper);
        this.c = c43Var;
        c43Var.setListener(new s33(this, (byte) 2));
        addView(c43Var, g2i.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        k43 k43Var = this.b;
        k43Var.b.setVisibility(4);
        CropAreaView cropAreaView = k43Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, d43 d43Var, xlf xlfVar, wr6 wr6Var) {
        boolean z3;
        wr6 wr6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.e0(null);
        k43 k43Var = this.b;
        ImageView imageView = k43Var.b;
        k43Var.y = z;
        k43Var.d = xlfVar;
        k43Var.e = d43Var;
        k43Var.O = i;
        k43Var.x = bitmap;
        CropAreaView cropAreaView = k43Var.a;
        boolean z4 = true;
        if (xlfVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && xlfVar == null) {
            k43Var.P = null;
            imageView.setImageDrawable(null);
            wr6Var2 = wr6Var;
        } else {
            int currentWidth = k43Var.getCurrentWidth();
            int currentHeight = k43Var.getCurrentHeight();
            i43 i43Var = k43Var.P;
            if (i43Var != null && z2) {
                float f = currentWidth;
                i43Var.e *= i43Var.a / f;
                i43Var.a = f;
                i43Var.b = currentHeight;
                i43Var.h();
                Matrix matrix = i43Var.k;
                k43 k43Var2 = i43Var.l;
                matrix.getValues(k43Var2.L);
                matrix.reset();
                float f2 = i43Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = k43Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                k43Var2.r(false);
                wr6Var2 = wr6Var;
            } else {
                k43Var.P = new i43(k43Var, currentWidth, currentHeight);
                wr6Var2 = wr6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new g43(k43Var, wr6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (xlfVar == null) {
                bitmap2 = k43Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        c43 c43Var = this.c;
        c43Var.setFreeform(z);
        c43Var.b(0.0f);
        c43Var.setMirrored(false);
        c43Var.setRotated(false);
        if (wr6Var2 != null) {
            c43Var.b(wr6Var2.d);
            if (wr6Var2.k == 0) {
                z4 = false;
            }
            c43Var.setRotated(z4);
            c43Var.setMirrored(wr6Var2.l);
        } else {
            c43Var.setRotated(false);
            c43Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        c43Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k43 k43Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (k43Var = this.b)) {
            RectF actualRect = k43Var.getActualRect();
            int M = pm.M(32.0f);
            ng8 ng8Var = (ng8) this.a;
            ng8Var.getClass();
            PhotoViewer photoViewer = ng8Var.a;
            float measuredWidth = (photoViewer.g8.getMeasuredWidth() - pm.M(32.0f)) * photoViewer.K8;
            int i = M / 2;
            int M2 = pm.M(2.0f) + (((int) (measuredWidth + pm.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - pm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = of4.A(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.o0((int) (width / 2.0f));
            imageReceiver.g0(f3, A, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.g(canvas);
            int i2 = (this.x > 0.0f ? 1 : (this.x == 0.0f ? 0 : -1));
            Paint paint = this.y;
            if (i2 > 0) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(ave.u0(ave.ig, this.H));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, pm.M(8.0f) + measuredHeight + M, pm.M(3.0f), paint);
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
        return this.b.getCropLeft() - pm.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - pm.M(14.0f);
        if (!this.d) {
            i = pm.m;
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
                    ((ng8) this.a).b();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i43 i43Var;
        super.onLayout(z, i, i2, i3, i4);
        k43 k43Var = this.b;
        CropAreaView cropAreaView = k43Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (i43Var = k43Var.P) != null) {
            cropAreaView.a(k43Var.h, i43Var.a / i43Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(k43Var.f);
            k43Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            k43Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((ng8) this.a).b();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(od8 od8Var) {
        this.a = od8Var;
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
        this.w.addListener(new nd8(this, (byte) 1));
        this.w.start();
    }
}
