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
public final class li8 extends FrameLayout {
    public final ule H;
    public final ii8 I;
    public final ii8 J;
    public ki8 a;
    public final z53 b;
    public final r53 c;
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

    public li8(ContextThemeWrapper contextThemeWrapper, ule uleVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new ii8(this, (byte) 0);
        this.J = new ii8(this, (byte) 1);
        this.H = uleVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        z53 z53Var = new z53(contextThemeWrapper);
        this.b = z53Var;
        z53Var.setListener(new v87(this, (byte) 8));
        z53Var.setBottomPadding(nm.M(64.0f));
        addView(z53Var);
        this.e = new ImageReceiver(this);
        r53 r53Var = new r53(contextThemeWrapper);
        this.c = r53Var;
        r53Var.setListener(new h53(this, (byte) 2));
        addView(r53Var, euh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        z53 z53Var = this.b;
        z53Var.b.setVisibility(4);
        CropAreaView cropAreaView = z53Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, s53 s53Var, udf udfVar, tv6 tv6Var) {
        boolean z3;
        tv6 tv6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.e0(null);
        z53 z53Var = this.b;
        ImageView imageView = z53Var.b;
        z53Var.y = z;
        z53Var.d = udfVar;
        z53Var.e = s53Var;
        z53Var.O = i;
        z53Var.x = bitmap;
        CropAreaView cropAreaView = z53Var.a;
        boolean z4 = true;
        if (udfVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && udfVar == null) {
            z53Var.P = null;
            imageView.setImageDrawable(null);
            tv6Var2 = tv6Var;
        } else {
            int currentWidth = z53Var.getCurrentWidth();
            int currentHeight = z53Var.getCurrentHeight();
            x53 x53Var = z53Var.P;
            if (x53Var != null && z2) {
                float f = currentWidth;
                x53Var.e *= x53Var.a / f;
                x53Var.a = f;
                x53Var.b = currentHeight;
                x53Var.h();
                Matrix matrix = x53Var.k;
                z53 z53Var2 = x53Var.l;
                matrix.getValues(z53Var2.L);
                matrix.reset();
                float f2 = x53Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = z53Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                z53Var2.r(false);
                tv6Var2 = tv6Var;
            } else {
                z53Var.P = new x53(z53Var, currentWidth, currentHeight);
                tv6Var2 = tv6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new v53(z53Var, tv6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (udfVar == null) {
                bitmap2 = z53Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        r53 r53Var = this.c;
        r53Var.setFreeform(z);
        r53Var.b(0.0f);
        r53Var.setMirrored(false);
        r53Var.setRotated(false);
        if (tv6Var2 != null) {
            r53Var.b(tv6Var2.d);
            if (tv6Var2.k == 0) {
                z4 = false;
            }
            r53Var.setRotated(z4);
            r53Var.setMirrored(tv6Var2.l);
        } else {
            r53Var.setRotated(false);
            r53Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        r53Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z53 z53Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (z53Var = this.b)) {
            RectF actualRect = z53Var.getActualRect();
            int M = nm.M(32.0f);
            vk8 vk8Var = (vk8) this.a;
            vk8Var.getClass();
            PhotoViewer photoViewer = vk8Var.a;
            float measuredWidth = (photoViewer.g8.getMeasuredWidth() - nm.M(32.0f)) * photoViewer.K8;
            int i = M / 2;
            int M2 = nm.M(2.0f) + (((int) (measuredWidth + nm.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - nm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = sh4.z(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.o0((int) (width / 2.0f));
            imageReceiver.g0(f3, z, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.g(canvas);
            int i2 = (this.x > 0.0f ? 1 : (this.x == 0.0f ? 0 : -1));
            Paint paint = this.y;
            if (i2 > 0) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(yle.u0(yle.ig, this.H));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, nm.M(8.0f) + measuredHeight + M, nm.M(3.0f), paint);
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
        return this.b.getCropLeft() - nm.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - nm.M(14.0f);
        if (!this.d) {
            i = nm.m;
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
                    ((vk8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x53 x53Var;
        super.onLayout(z, i, i2, i3, i4);
        z53 z53Var = this.b;
        CropAreaView cropAreaView = z53Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (x53Var = z53Var.P) != null) {
            cropAreaView.a(z53Var.h, x53Var.a / x53Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(z53Var.f);
            z53Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            z53Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((vk8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ki8 ki8Var) {
        this.a = ki8Var;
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
        this.w.addListener(new ji8(this, (byte) 1));
        this.w.start();
    }
}
