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
public final class ia8 extends FrameLayout {
    public final kqb E;
    public final fa8 F;
    public final fa8 G;
    public ha8 a;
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

    public ia8(ContextThemeWrapper contextThemeWrapper, kqb kqbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new fa8(this, (byte) 0);
        this.G = new fa8(this, (byte) 1);
        this.E = kqbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        k43 k43Var = new k43(contextThemeWrapper);
        this.b = k43Var;
        k43Var.setListener(new e44(this, (byte) 22));
        k43Var.setBottomPadding(gl.M(64.0f));
        addView(k43Var);
        this.e = new ImageReceiver(this);
        c43 c43Var = new c43(contextThemeWrapper);
        this.c = c43Var;
        c43Var.setListener(new s33(this, (byte) 2));
        addView(c43Var, que.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        k43 k43Var = this.b;
        k43Var.b.setVisibility(4);
        CropAreaView cropAreaView = k43Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, d43 d43Var, bhc bhcVar, jp6 jp6Var) {
        boolean z3;
        jp6 jp6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        k43 k43Var = this.b;
        ImageView imageView = k43Var.b;
        k43Var.y = z;
        k43Var.d = bhcVar;
        k43Var.e = d43Var;
        k43Var.L = i;
        k43Var.x = bitmap;
        CropAreaView cropAreaView = k43Var.a;
        boolean z4 = true;
        if (bhcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && bhcVar == null) {
            k43Var.M = null;
            imageView.setImageDrawable(null);
            jp6Var2 = jp6Var;
        } else {
            int currentWidth = k43Var.getCurrentWidth();
            int currentHeight = k43Var.getCurrentHeight();
            i43 i43Var = k43Var.M;
            if (i43Var != null && z2) {
                float f = currentWidth;
                i43Var.e *= i43Var.a / f;
                i43Var.a = f;
                i43Var.b = currentHeight;
                i43Var.h();
                Matrix matrix = i43Var.k;
                k43 k43Var2 = i43Var.l;
                matrix.getValues(k43Var2.I);
                matrix.reset();
                float f2 = i43Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = k43Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                k43Var2.r(false);
                jp6Var2 = jp6Var;
            } else {
                k43Var.M = new i43(k43Var, currentWidth, currentHeight);
                jp6Var2 = jp6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new g43(k43Var, jp6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (bhcVar == null) {
                bitmap2 = k43Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        c43 c43Var = this.c;
        c43Var.setFreeform(z);
        c43Var.b(0.0f);
        c43Var.setMirrored(false);
        c43Var.setRotated(false);
        if (jp6Var2 != null) {
            c43Var.b(jp6Var2.d);
            if (jp6Var2.k == 0) {
                z4 = false;
            }
            c43Var.setRotated(z4);
            c43Var.setMirrored(jp6Var2.l);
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
            int M = gl.M(32.0f);
            tc8 tc8Var = (tc8) this.a;
            tc8Var.getClass();
            PhotoViewer photoViewer = tc8Var.a;
            float measuredWidth = (photoViewer.X7.getMeasuredWidth() - gl.M(32.0f)) * photoViewer.B8;
            int i = M / 2;
            int M2 = gl.M(2.0f) + (((int) (measuredWidth + gl.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - gl.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = me4.A(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.q0((int) (width / 2.0f));
            imageReceiver.i0(f3, A, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.h(canvas, null);
            int i2 = (this.x > 0.0f ? 1 : (this.x == 0.0f ? 0 : -1));
            Paint paint = this.y;
            if (i2 > 0) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(pqb.v0(pqb.qg, this.E));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, gl.M(8.0f) + measuredHeight + M, gl.M(3.0f), paint);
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
        return this.b.getCropLeft() - gl.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - gl.M(14.0f);
        if (!this.d) {
            i = gl.m;
        } else {
            i = 0;
        }
        return cropTop - i;
    }

    public Bitmap getVideoThumb() {
        if (this.f && this.h) {
            return this.e.n();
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
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((tc8) this.a).c();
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
        if (cropWidth != 0.0f && (i43Var = k43Var.M) != null) {
            cropAreaView.a(k43Var.h, i43Var.a / i43Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(k43Var.f);
            k43Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            k43Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((tc8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ha8 ha8Var) {
        this.a = ha8Var;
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.G, f));
        this.w.setDuration(180L);
        this.w.addListener(new ga8(this, (byte) 1));
        this.w.start();
    }
}
