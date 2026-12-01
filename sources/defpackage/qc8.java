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
public final class qc8 extends FrameLayout {
    public final vsb E;
    public final nc8 F;
    public final nc8 G;
    public pc8 a;
    public final h53 b;
    public final z43 c;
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

    public qc8(ContextThemeWrapper contextThemeWrapper, vsb vsbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new nc8(this, (byte) 0);
        this.G = new nc8(this, (byte) 1);
        this.E = vsbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        h53 h53Var = new h53(contextThemeWrapper);
        this.b = h53Var;
        h53Var.setListener(new sq3(this));
        h53Var.setBottomPadding(gl.M(64.0f));
        addView(h53Var);
        this.e = new ImageReceiver(this);
        z43 z43Var = new z43(contextThemeWrapper);
        this.c = z43Var;
        z43Var.setListener(new p43(this, (byte) 2));
        addView(z43Var, rxe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        h53 h53Var = this.b;
        h53Var.b.setVisibility(4);
        CropAreaView cropAreaView = h53Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, a53 a53Var, ljc ljcVar, jr6 jr6Var) {
        boolean z3;
        jr6 jr6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        h53 h53Var = this.b;
        ImageView imageView = h53Var.b;
        h53Var.y = z;
        h53Var.d = ljcVar;
        h53Var.e = a53Var;
        h53Var.L = i;
        h53Var.x = bitmap;
        CropAreaView cropAreaView = h53Var.a;
        boolean z4 = true;
        if (ljcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && ljcVar == null) {
            h53Var.M = null;
            imageView.setImageDrawable(null);
            jr6Var2 = jr6Var;
        } else {
            int currentWidth = h53Var.getCurrentWidth();
            int currentHeight = h53Var.getCurrentHeight();
            f53 f53Var = h53Var.M;
            if (f53Var != null && z2) {
                float f = currentWidth;
                f53Var.e *= f53Var.a / f;
                f53Var.a = f;
                f53Var.b = currentHeight;
                f53Var.h();
                Matrix matrix = f53Var.k;
                h53 h53Var2 = f53Var.l;
                matrix.getValues(h53Var2.I);
                matrix.reset();
                float f2 = f53Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = h53Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                h53Var2.r(false);
                jr6Var2 = jr6Var;
            } else {
                h53Var.M = new f53(h53Var, currentWidth, currentHeight);
                jr6Var2 = jr6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new d53(h53Var, jr6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (ljcVar == null) {
                bitmap2 = h53Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        z43 z43Var = this.c;
        z43Var.setFreeform(z);
        z43Var.b(0.0f);
        z43Var.setMirrored(false);
        z43Var.setRotated(false);
        if (jr6Var2 != null) {
            z43Var.b(jr6Var2.d);
            if (jr6Var2.k == 0) {
                z4 = false;
            }
            z43Var.setRotated(z4);
            z43Var.setMirrored(jr6Var2.l);
        } else {
            z43Var.setRotated(false);
            z43Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        z43Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h53 h53Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (h53Var = this.b)) {
            RectF actualRect = h53Var.getActualRect();
            int M = gl.M(32.0f);
            cf8 cf8Var = (cf8) this.a;
            cf8Var.getClass();
            PhotoViewer photoViewer = cf8Var.a;
            float measuredWidth = (photoViewer.Y7.getMeasuredWidth() - gl.M(32.0f)) * photoViewer.C8;
            int i = M / 2;
            int M2 = gl.M(2.0f) + (((int) (measuredWidth + gl.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - gl.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = nf4.A(measuredHeight, f4, f2, f4);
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
            paint.setColor(zsb.v0(zsb.qg, this.E));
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
                    ((cf8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f53 f53Var;
        super.onLayout(z, i, i2, i3, i4);
        h53 h53Var = this.b;
        CropAreaView cropAreaView = h53Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (f53Var = h53Var.M) != null) {
            cropAreaView.a(h53Var.h, f53Var.a / f53Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(h53Var.f);
            h53Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            h53Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((cf8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(pc8 pc8Var) {
        this.a = pc8Var;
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
        this.w.addListener(new oc8(this, (byte) 1));
        this.w.start();
    }
}
