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
public final class eg8 extends FrameLayout {
    public final iwb E;
    public final bg8 F;
    public final bg8 G;
    public dg8 a;
    public final k63 b;
    public final c63 c;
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

    public eg8(ContextThemeWrapper contextThemeWrapper, iwb iwbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new bg8(this, (byte) 0);
        this.G = new bg8(this, (byte) 1);
        this.E = iwbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        k63 k63Var = new k63(contextThemeWrapper);
        this.b = k63Var;
        k63Var.setListener(new wr3(this, (byte) 27));
        k63Var.setBottomPadding(bm.M(64.0f));
        addView(k63Var);
        this.e = new ImageReceiver(this);
        c63 c63Var = new c63(contextThemeWrapper);
        this.c = c63Var;
        c63Var.setListener(new s53(this, (byte) 2));
        addView(c63Var, k1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        k63 k63Var = this.b;
        k63Var.b.setVisibility(4);
        CropAreaView cropAreaView = k63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, d63 d63Var, cnc cncVar, zt6 zt6Var) {
        boolean z3;
        zt6 zt6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        k63 k63Var = this.b;
        ImageView imageView = k63Var.b;
        k63Var.y = z;
        k63Var.d = cncVar;
        k63Var.e = d63Var;
        k63Var.L = i;
        k63Var.x = bitmap;
        CropAreaView cropAreaView = k63Var.a;
        boolean z4 = true;
        if (cncVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && cncVar == null) {
            k63Var.M = null;
            imageView.setImageDrawable(null);
            zt6Var2 = zt6Var;
        } else {
            int currentWidth = k63Var.getCurrentWidth();
            int currentHeight = k63Var.getCurrentHeight();
            i63 i63Var = k63Var.M;
            if (i63Var != null && z2) {
                float f = currentWidth;
                i63Var.e *= i63Var.a / f;
                i63Var.a = f;
                i63Var.b = currentHeight;
                i63Var.h();
                Matrix matrix = i63Var.k;
                k63 k63Var2 = i63Var.l;
                matrix.getValues(k63Var2.I);
                matrix.reset();
                float f2 = i63Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = k63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                k63Var2.r(false);
                zt6Var2 = zt6Var;
            } else {
                k63Var.M = new i63(k63Var, currentWidth, currentHeight);
                zt6Var2 = zt6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new g63(k63Var, zt6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (cncVar == null) {
                bitmap2 = k63Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        c63 c63Var = this.c;
        c63Var.setFreeform(z);
        c63Var.b(0.0f);
        c63Var.setMirrored(false);
        c63Var.setRotated(false);
        if (zt6Var2 != null) {
            c63Var.b(zt6Var2.d);
            if (zt6Var2.k == 0) {
                z4 = false;
            }
            c63Var.setRotated(z4);
            c63Var.setMirrored(zt6Var2.l);
        } else {
            c63Var.setRotated(false);
            c63Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        c63Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        k63 k63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (k63Var = this.b)) {
            RectF actualRect = k63Var.getActualRect();
            int M = bm.M(32.0f);
            pi8 pi8Var = (pi8) this.a;
            pi8Var.getClass();
            PhotoViewer photoViewer = pi8Var.a;
            float measuredWidth = (photoViewer.Z7.getMeasuredWidth() - bm.M(32.0f)) * photoViewer.D8;
            int i = M / 2;
            int M2 = bm.M(2.0f) + (((int) (measuredWidth + bm.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - bm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = bh4.A(measuredHeight, f4, f2, f4);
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
            paint.setColor(nwb.w0(nwb.og, this.E));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, bm.M(8.0f) + measuredHeight + M, bm.M(3.0f), paint);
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
        return this.b.getCropLeft() - bm.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - bm.M(14.0f);
        if (!this.d) {
            i = bm.m;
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
                    ((pi8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i63 i63Var;
        super.onLayout(z, i, i2, i3, i4);
        k63 k63Var = this.b;
        CropAreaView cropAreaView = k63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (i63Var = k63Var.M) != null) {
            cropAreaView.a(k63Var.h, i63Var.a / i63Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(k63Var.f);
            k63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            k63Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((pi8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(dg8 dg8Var) {
        this.a = dg8Var;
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
        this.w.addListener(new cg8(this, (byte) 1));
        this.w.start();
    }
}
