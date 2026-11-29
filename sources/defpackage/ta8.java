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
public final class ta8 extends FrameLayout {
    public final wqb E;
    public final qa8 F;
    public final qa8 G;
    public sa8 a;
    public final i53 b;
    public final a53 c;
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

    public ta8(ContextThemeWrapper contextThemeWrapper, wqb wqbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new qa8(this, (byte) 0);
        this.G = new qa8(this, (byte) 1);
        this.E = wqbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        i53 i53Var = new i53(contextThemeWrapper);
        this.b = i53Var;
        i53Var.setListener(new ci4(this, (byte) 23));
        i53Var.setBottomPadding(hm.L(64.0f));
        addView(i53Var);
        this.e = new ImageReceiver(this);
        a53 a53Var = new a53(contextThemeWrapper);
        this.c = a53Var;
        a53Var.setListener(new q43(this, (byte) 2));
        addView(a53Var, dve.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        i53 i53Var = this.b;
        i53Var.b.setVisibility(4);
        CropAreaView cropAreaView = i53Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, b53 b53Var, mhc mhcVar, dq6 dq6Var) {
        boolean z3;
        dq6 dq6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        i53 i53Var = this.b;
        ImageView imageView = i53Var.b;
        i53Var.y = z;
        i53Var.d = mhcVar;
        i53Var.e = b53Var;
        i53Var.L = i;
        i53Var.x = bitmap;
        CropAreaView cropAreaView = i53Var.a;
        boolean z4 = true;
        if (mhcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && mhcVar == null) {
            i53Var.M = null;
            imageView.setImageDrawable(null);
            dq6Var2 = dq6Var;
        } else {
            int currentWidth = i53Var.getCurrentWidth();
            int currentHeight = i53Var.getCurrentHeight();
            g53 g53Var = i53Var.M;
            if (g53Var != null && z2) {
                float f = currentWidth;
                g53Var.e *= g53Var.a / f;
                g53Var.a = f;
                g53Var.b = currentHeight;
                g53Var.h();
                Matrix matrix = g53Var.k;
                i53 i53Var2 = g53Var.l;
                matrix.getValues(i53Var2.I);
                matrix.reset();
                float f2 = g53Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = i53Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                i53Var2.r(false);
                dq6Var2 = dq6Var;
            } else {
                i53Var.M = new g53(i53Var, currentWidth, currentHeight);
                dq6Var2 = dq6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new e53(i53Var, dq6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (mhcVar == null) {
                bitmap2 = i53Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        a53 a53Var = this.c;
        a53Var.setFreeform(z);
        a53Var.b(0.0f);
        a53Var.setMirrored(false);
        a53Var.setRotated(false);
        if (dq6Var2 != null) {
            a53Var.b(dq6Var2.d);
            if (dq6Var2.k == 0) {
                z4 = false;
            }
            a53Var.setRotated(z4);
            a53Var.setMirrored(dq6Var2.l);
        } else {
            a53Var.setRotated(false);
            a53Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        a53Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i53 i53Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (i53Var = this.b)) {
            RectF actualRect = i53Var.getActualRect();
            int L = hm.L(32.0f);
            dd8 dd8Var = (dd8) this.a;
            dd8Var.getClass();
            PhotoViewer photoViewer = dd8Var.a;
            float measuredWidth = (photoViewer.Y7.getMeasuredWidth() - hm.L(32.0f)) * photoViewer.C8;
            int i = L / 2;
            int L2 = hm.L(2.0f) + (((int) (measuredWidth + hm.L(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - hm.L(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((L2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = te4.A(measuredHeight, f4, f2, f4);
            float width = ((L - actualRect.width()) * this.r) + actualRect.width();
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
            paint.setColor(brb.v0(brb.qg, this.E));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(L2 + i, hm.L(8.0f) + measuredHeight + L, hm.L(3.0f), paint);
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
        return this.b.getCropLeft() - hm.L(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - hm.L(14.0f);
        if (!this.d) {
            i = hm.m;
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
                    ((dd8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g53 g53Var;
        super.onLayout(z, i, i2, i3, i4);
        i53 i53Var = this.b;
        CropAreaView cropAreaView = i53Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (g53Var = i53Var.M) != null) {
            cropAreaView.a(i53Var.h, g53Var.a / g53Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(i53Var.f);
            i53Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            i53Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((dd8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(sa8 sa8Var) {
        this.a = sa8Var;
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
        this.w.addListener(new ra8(this, (byte) 1));
        this.w.start();
    }
}
