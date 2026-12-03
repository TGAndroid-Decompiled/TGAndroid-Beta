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
public final class kd8 extends FrameLayout {
    public final stb E;
    public final hd8 F;
    public final hd8 G;
    public jd8 a;
    public final b63 b;
    public final t53 c;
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

    public kd8(ContextThemeWrapper contextThemeWrapper, stb stbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new hd8(this, (byte) 0);
        this.G = new hd8(this, (byte) 1);
        this.E = stbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        b63 b63Var = new b63(contextThemeWrapper);
        this.b = b63Var;
        b63Var.setListener(new oz3(this, (byte) 26));
        b63Var.setBottomPadding(pl.M(64.0f));
        addView(b63Var);
        this.e = new ImageReceiver(this);
        t53 t53Var = new t53(contextThemeWrapper);
        this.c = t53Var;
        t53Var.setListener(new j53(this, (byte) 2));
        addView(t53Var, sye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        b63 b63Var = this.b;
        b63Var.b.setVisibility(4);
        CropAreaView cropAreaView = b63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, u53 u53Var, lkc lkcVar, es6 es6Var) {
        boolean z3;
        es6 es6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        b63 b63Var = this.b;
        ImageView imageView = b63Var.b;
        b63Var.y = z;
        b63Var.d = lkcVar;
        b63Var.e = u53Var;
        b63Var.L = i;
        b63Var.x = bitmap;
        CropAreaView cropAreaView = b63Var.a;
        boolean z4 = true;
        if (lkcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && lkcVar == null) {
            b63Var.M = null;
            imageView.setImageDrawable(null);
            es6Var2 = es6Var;
        } else {
            int currentWidth = b63Var.getCurrentWidth();
            int currentHeight = b63Var.getCurrentHeight();
            z53 z53Var = b63Var.M;
            if (z53Var != null && z2) {
                float f = currentWidth;
                z53Var.e *= z53Var.a / f;
                z53Var.a = f;
                z53Var.b = currentHeight;
                z53Var.h();
                Matrix matrix = z53Var.k;
                b63 b63Var2 = z53Var.l;
                matrix.getValues(b63Var2.I);
                matrix.reset();
                float f2 = z53Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = b63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                b63Var2.r(false);
                es6Var2 = es6Var;
            } else {
                b63Var.M = new z53(b63Var, currentWidth, currentHeight);
                es6Var2 = es6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new x53(b63Var, es6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (lkcVar == null) {
                bitmap2 = b63Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        t53 t53Var = this.c;
        t53Var.setFreeform(z);
        t53Var.b(0.0f);
        t53Var.setMirrored(false);
        t53Var.setRotated(false);
        if (es6Var2 != null) {
            t53Var.b(es6Var2.d);
            if (es6Var2.k == 0) {
                z4 = false;
            }
            t53Var.setRotated(z4);
            t53Var.setMirrored(es6Var2.l);
        } else {
            t53Var.setRotated(false);
            t53Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        t53Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b63 b63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (b63Var = this.b)) {
            RectF actualRect = b63Var.getActualRect();
            int M = pl.M(32.0f);
            vf8 vf8Var = (vf8) this.a;
            vf8Var.getClass();
            PhotoViewer photoViewer = vf8Var.a;
            float measuredWidth = (photoViewer.Y7.getMeasuredWidth() - pl.M(32.0f)) * photoViewer.C8;
            int i = M / 2;
            int M2 = pl.M(2.0f) + (((int) (measuredWidth + pl.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - pl.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = en4.z(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.q0((int) (width / 2.0f));
            imageReceiver.i0(f3, z, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.h(canvas, null);
            int i2 = (this.x > 0.0f ? 1 : (this.x == 0.0f ? 0 : -1));
            Paint paint = this.y;
            if (i2 > 0) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(wtb.v0(wtb.qg, this.E));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, pl.M(8.0f) + measuredHeight + M, pl.M(3.0f), paint);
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
        return this.b.getCropLeft() - pl.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - pl.M(14.0f);
        if (!this.d) {
            i = pl.m;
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
                    ((vf8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z53 z53Var;
        super.onLayout(z, i, i2, i3, i4);
        b63 b63Var = this.b;
        CropAreaView cropAreaView = b63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (z53Var = b63Var.M) != null) {
            cropAreaView.a(b63Var.h, z53Var.a / z53Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(b63Var.f);
            b63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            b63Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((vf8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(jd8 jd8Var) {
        this.a = jd8Var;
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
        this.w.addListener(new id8(this, (byte) 1));
        this.w.start();
    }
}
