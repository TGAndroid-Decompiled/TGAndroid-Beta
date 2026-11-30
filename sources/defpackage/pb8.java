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
public final class pb8 extends FrameLayout {
    public final trb E;
    public final mb8 F;
    public final mb8 G;
    public ob8 a;
    public final m43 b;
    public final e43 c;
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

    public pb8(ContextThemeWrapper contextThemeWrapper, trb trbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new mb8(this, (byte) 0);
        this.G = new mb8(this, (byte) 1);
        this.E = trbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        m43 m43Var = new m43(contextThemeWrapper);
        this.b = m43Var;
        m43Var.setListener(new zh4(this, (byte) 23));
        m43Var.setBottomPadding(hl.M(64.0f));
        addView(m43Var);
        this.e = new ImageReceiver(this);
        e43 e43Var = new e43(contextThemeWrapper);
        this.c = e43Var;
        e43Var.setListener(new u33(this, (byte) 2));
        addView(e43Var, rwe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        m43 m43Var = this.b;
        m43Var.b.setVisibility(4);
        CropAreaView cropAreaView = m43Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, f43 f43Var, jic jicVar, mq6 mq6Var) {
        boolean z3;
        mq6 mq6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        m43 m43Var = this.b;
        ImageView imageView = m43Var.b;
        m43Var.y = z;
        m43Var.d = jicVar;
        m43Var.e = f43Var;
        m43Var.L = i;
        m43Var.x = bitmap;
        CropAreaView cropAreaView = m43Var.a;
        boolean z4 = true;
        if (jicVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && jicVar == null) {
            m43Var.M = null;
            imageView.setImageDrawable(null);
            mq6Var2 = mq6Var;
        } else {
            int currentWidth = m43Var.getCurrentWidth();
            int currentHeight = m43Var.getCurrentHeight();
            k43 k43Var = m43Var.M;
            if (k43Var != null && z2) {
                float f = currentWidth;
                k43Var.e *= k43Var.a / f;
                k43Var.a = f;
                k43Var.b = currentHeight;
                k43Var.h();
                Matrix matrix = k43Var.k;
                m43 m43Var2 = k43Var.l;
                matrix.getValues(m43Var2.I);
                matrix.reset();
                float f2 = k43Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = m43Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                m43Var2.r(false);
                mq6Var2 = mq6Var;
            } else {
                m43Var.M = new k43(m43Var, currentWidth, currentHeight);
                mq6Var2 = mq6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new i43(m43Var, mq6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (jicVar == null) {
                bitmap2 = m43Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        e43 e43Var = this.c;
        e43Var.setFreeform(z);
        e43Var.b(0.0f);
        e43Var.setMirrored(false);
        e43Var.setRotated(false);
        if (mq6Var2 != null) {
            e43Var.b(mq6Var2.d);
            if (mq6Var2.k == 0) {
                z4 = false;
            }
            e43Var.setRotated(z4);
            e43Var.setMirrored(mq6Var2.l);
        } else {
            e43Var.setRotated(false);
            e43Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        e43Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m43 m43Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (m43Var = this.b)) {
            RectF actualRect = m43Var.getActualRect();
            int M = hl.M(32.0f);
            be8 be8Var = (be8) this.a;
            be8Var.getClass();
            PhotoViewer photoViewer = be8Var.a;
            float measuredWidth = (photoViewer.Y7.getMeasuredWidth() - hl.M(32.0f)) * photoViewer.C8;
            int i = M / 2;
            int M2 = hl.M(2.0f) + (((int) (measuredWidth + hl.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - hl.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = se4.A(measuredHeight, f4, f2, f4);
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
            paint.setColor(xrb.v0(xrb.qg, this.E));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, hl.M(8.0f) + measuredHeight + M, hl.M(3.0f), paint);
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
        return this.b.getCropLeft() - hl.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - hl.M(14.0f);
        if (!this.d) {
            i = hl.m;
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
                    ((be8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k43 k43Var;
        super.onLayout(z, i, i2, i3, i4);
        m43 m43Var = this.b;
        CropAreaView cropAreaView = m43Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (k43Var = m43Var.M) != null) {
            cropAreaView.a(m43Var.h, k43Var.a / k43Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(m43Var.f);
            m43Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            m43Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((be8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ob8 ob8Var) {
        this.a = ob8Var;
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
        this.w.addListener(new nb8(this, (byte) 1));
        this.w.start();
    }
}
