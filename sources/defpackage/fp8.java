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
public final class fp8 extends FrameLayout {
    public final h8c H;
    public final cp8 I;
    public final cp8 J;
    public ep8 a;
    public final d93 b;
    public final v83 c;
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

    public fp8(ContextThemeWrapper contextThemeWrapper, h8c h8cVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new cp8(this, (byte) 0);
        this.J = new cp8(this, (byte) 1);
        this.H = h8cVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        d93 d93Var = new d93(contextThemeWrapper);
        this.b = d93Var;
        d93Var.setListener(new oo4(this, (byte) 25));
        d93Var.setBottomPadding(cn.M(64.0f));
        addView(d93Var);
        this.e = new ImageReceiver(this);
        v83 v83Var = new v83(contextThemeWrapper);
        this.c = v83Var;
        v83Var.setListener(new l83(this, (byte) 2));
        addView(v83Var, mgf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        d93 d93Var = this.b;
        d93Var.b.setVisibility(4);
        CropAreaView cropAreaView = d93Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, w83 w83Var, j0d j0dVar, s17 s17Var) {
        boolean z3;
        s17 s17Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.f0(null);
        d93 d93Var = this.b;
        ImageView imageView = d93Var.b;
        d93Var.y = z;
        d93Var.d = j0dVar;
        d93Var.e = w83Var;
        d93Var.O = i;
        d93Var.x = bitmap;
        CropAreaView cropAreaView = d93Var.a;
        boolean z4 = true;
        if (j0dVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && j0dVar == null) {
            d93Var.P = null;
            imageView.setImageDrawable(null);
            s17Var2 = s17Var;
        } else {
            int currentWidth = d93Var.getCurrentWidth();
            int currentHeight = d93Var.getCurrentHeight();
            b93 b93Var = d93Var.P;
            if (b93Var != null && z2) {
                float f = currentWidth;
                b93Var.e *= b93Var.a / f;
                b93Var.a = f;
                b93Var.b = currentHeight;
                b93Var.h();
                Matrix matrix = b93Var.k;
                d93 d93Var2 = b93Var.l;
                matrix.getValues(d93Var2.L);
                matrix.reset();
                float f2 = b93Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = d93Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                d93Var2.r(false);
                s17Var2 = s17Var;
            } else {
                d93Var.P = new b93(d93Var, currentWidth, currentHeight);
                s17Var2 = s17Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new z83(d93Var, s17Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (j0dVar == null) {
                bitmap2 = d93Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        v83 v83Var = this.c;
        v83Var.setFreeform(z);
        v83Var.b(0.0f);
        v83Var.setMirrored(false);
        v83Var.setRotated(false);
        if (s17Var2 != null) {
            v83Var.b(s17Var2.d);
            if (s17Var2.k == 0) {
                z4 = false;
            }
            v83Var.setRotated(z4);
            v83Var.setMirrored(s17Var2.l);
        } else {
            v83Var.setRotated(false);
            v83Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        v83Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d93 d93Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (d93Var = this.b)) {
            RectF actualRect = d93Var.getActualRect();
            int M = cn.M(32.0f);
            rr8 rr8Var = (rr8) this.a;
            rr8Var.getClass();
            PhotoViewer photoViewer = rr8Var.a;
            float measuredWidth = (photoViewer.c8.getMeasuredWidth() - cn.M(32.0f)) * photoViewer.G8;
            int i = M / 2;
            int M2 = cn.M(2.0f) + (((int) (measuredWidth + cn.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - cn.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = rl4.z(measuredHeight, f4, f2, f4);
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
            paint.setColor(l8c.u0(l8c.ig, this.H));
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
                    ((rr8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b93 b93Var;
        super.onLayout(z, i, i2, i3, i4);
        d93 d93Var = this.b;
        CropAreaView cropAreaView = d93Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (b93Var = d93Var.P) != null) {
            cropAreaView.a(d93Var.h, b93Var.a / b93Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(d93Var.f);
            d93Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            d93Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((rr8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ep8 ep8Var) {
        this.a = ep8Var;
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
        this.w.addListener(new dp8(this, (byte) 1));
        this.w.start();
    }
}
