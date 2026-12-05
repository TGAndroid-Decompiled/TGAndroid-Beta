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
public final class se8 extends FrameLayout {
    public final hvb E;
    public final pe8 F;
    public final pe8 G;
    public re8 a;
    public final a63 b;
    public final s53 c;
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

    public se8(ContextThemeWrapper contextThemeWrapper, hvb hvbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new pe8(this, (byte) 0);
        this.G = new pe8(this, (byte) 1);
        this.E = hvbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        a63 a63Var = new a63(contextThemeWrapper);
        this.b = a63Var;
        a63Var.setListener(new yi4(this, (byte) 26));
        a63Var.setBottomPadding(pl.M(64.0f));
        addView(a63Var);
        this.e = new ImageReceiver(this);
        s53 s53Var = new s53(contextThemeWrapper);
        this.c = s53Var;
        s53Var.setListener(new i53(this, (byte) 2));
        addView(s53Var, j0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        a63 a63Var = this.b;
        a63Var.b.setVisibility(4);
        CropAreaView cropAreaView = a63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, t53 t53Var, amc amcVar, os6 os6Var) {
        boolean z3;
        os6 os6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        a63 a63Var = this.b;
        ImageView imageView = a63Var.b;
        a63Var.y = z;
        a63Var.d = amcVar;
        a63Var.e = t53Var;
        a63Var.L = i;
        a63Var.x = bitmap;
        CropAreaView cropAreaView = a63Var.a;
        boolean z4 = true;
        if (amcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && amcVar == null) {
            a63Var.M = null;
            imageView.setImageDrawable(null);
            os6Var2 = os6Var;
        } else {
            int currentWidth = a63Var.getCurrentWidth();
            int currentHeight = a63Var.getCurrentHeight();
            y53 y53Var = a63Var.M;
            if (y53Var != null && z2) {
                float f = currentWidth;
                y53Var.e *= y53Var.a / f;
                y53Var.a = f;
                y53Var.b = currentHeight;
                y53Var.h();
                Matrix matrix = y53Var.k;
                a63 a63Var2 = y53Var.l;
                matrix.getValues(a63Var2.I);
                matrix.reset();
                float f2 = y53Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = a63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                a63Var2.r(false);
                os6Var2 = os6Var;
            } else {
                a63Var.M = new y53(a63Var, currentWidth, currentHeight);
                os6Var2 = os6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new w53(a63Var, os6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (amcVar == null) {
                bitmap2 = a63Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        s53 s53Var = this.c;
        s53Var.setFreeform(z);
        s53Var.b(0.0f);
        s53Var.setMirrored(false);
        s53Var.setRotated(false);
        if (os6Var2 != null) {
            s53Var.b(os6Var2.d);
            if (os6Var2.k == 0) {
                z4 = false;
            }
            s53Var.setRotated(z4);
            s53Var.setMirrored(os6Var2.l);
        } else {
            s53Var.setRotated(false);
            s53Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        s53Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a63 a63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (a63Var = this.b)) {
            RectF actualRect = a63Var.getActualRect();
            int M = pl.M(32.0f);
            dh8 dh8Var = (dh8) this.a;
            dh8Var.getClass();
            PhotoViewer photoViewer = dh8Var.a;
            float measuredWidth = (photoViewer.Y7.getMeasuredWidth() - pl.M(32.0f)) * photoViewer.C8;
            int i = M / 2;
            int M2 = pl.M(2.0f) + (((int) (measuredWidth + pl.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - pl.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = tg4.A(measuredHeight, f4, f2, f4);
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
            paint.setColor(lvb.v0(lvb.qg, this.E));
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
                    ((dh8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y53 y53Var;
        super.onLayout(z, i, i2, i3, i4);
        a63 a63Var = this.b;
        CropAreaView cropAreaView = a63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (y53Var = a63Var.M) != null) {
            cropAreaView.a(a63Var.h, y53Var.a / y53Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(a63Var.f);
            a63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            a63Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((dh8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(re8 re8Var) {
        this.a = re8Var;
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
        this.w.addListener(new qe8(this, (byte) 1));
        this.w.start();
    }
}
