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
public final class tn8 extends FrameLayout {
    public final f6c H;
    public final qn8 I;
    public final qn8 J;
    public sn8 a;
    public final z73 b;
    public final r73 c;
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

    public tn8(ContextThemeWrapper contextThemeWrapper, f6c f6cVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new qn8(this, (byte) 0);
        this.J = new qn8(this, (byte) 1);
        this.H = f6cVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        z73 z73Var = new z73(contextThemeWrapper);
        this.b = z73Var;
        z73Var.setListener(new kn4(this));
        z73Var.setBottomPadding(cm.M(64.0f));
        addView(z73Var);
        this.e = new ImageReceiver(this);
        r73 r73Var = new r73(contextThemeWrapper);
        this.c = r73Var;
        r73Var.setListener(new h73(this, (byte) 2));
        addView(r73Var, zdf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        z73 z73Var = this.b;
        z73Var.b.setVisibility(4);
        CropAreaView cropAreaView = z73Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, s73 s73Var, xxc xxcVar, h07 h07Var) {
        boolean z3;
        h07 h07Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.f0(null);
        z73 z73Var = this.b;
        ImageView imageView = z73Var.b;
        z73Var.y = z;
        z73Var.d = xxcVar;
        z73Var.e = s73Var;
        z73Var.O = i;
        z73Var.x = bitmap;
        CropAreaView cropAreaView = z73Var.a;
        boolean z4 = true;
        if (xxcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && xxcVar == null) {
            z73Var.P = null;
            imageView.setImageDrawable(null);
            h07Var2 = h07Var;
        } else {
            int currentWidth = z73Var.getCurrentWidth();
            int currentHeight = z73Var.getCurrentHeight();
            x73 x73Var = z73Var.P;
            if (x73Var != null && z2) {
                float f = currentWidth;
                x73Var.e *= x73Var.a / f;
                x73Var.a = f;
                x73Var.b = currentHeight;
                x73Var.h();
                Matrix matrix = x73Var.k;
                z73 z73Var2 = x73Var.l;
                matrix.getValues(z73Var2.L);
                matrix.reset();
                float f2 = x73Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = z73Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                z73Var2.r(false);
                h07Var2 = h07Var;
            } else {
                z73Var.P = new x73(z73Var, currentWidth, currentHeight);
                h07Var2 = h07Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new v73(z73Var, h07Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (xxcVar == null) {
                bitmap2 = z73Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        r73 r73Var = this.c;
        r73Var.setFreeform(z);
        r73Var.b(0.0f);
        r73Var.setMirrored(false);
        r73Var.setRotated(false);
        if (h07Var2 != null) {
            r73Var.b(h07Var2.d);
            if (h07Var2.k == 0) {
                z4 = false;
            }
            r73Var.setRotated(z4);
            r73Var.setMirrored(h07Var2.l);
        } else {
            r73Var.setRotated(false);
            r73Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        r73Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z73 z73Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (z73Var = this.b)) {
            RectF actualRect = z73Var.getActualRect();
            int M = cm.M(32.0f);
            dq8 dq8Var = (dq8) this.a;
            dq8Var.getClass();
            PhotoViewer photoViewer = dq8Var.a;
            float measuredWidth = (photoViewer.c8.getMeasuredWidth() - cm.M(32.0f)) * photoViewer.G8;
            int i = M / 2;
            int M2 = cm.M(2.0f) + (((int) (measuredWidth + cm.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - cm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = nk4.z(measuredHeight, f4, f2, f4);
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
            paint.setColor(j6c.u0(j6c.ig, this.H));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, cm.M(8.0f) + measuredHeight + M, cm.M(3.0f), paint);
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
        return this.b.getCropLeft() - cm.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - cm.M(14.0f);
        if (!this.d) {
            i = cm.m;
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
                    ((dq8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x73 x73Var;
        super.onLayout(z, i, i2, i3, i4);
        z73 z73Var = this.b;
        CropAreaView cropAreaView = z73Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (x73Var = z73Var.P) != null) {
            cropAreaView.a(z73Var.h, x73Var.a / x73Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(z73Var.f);
            z73Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            z73Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((dq8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(sn8 sn8Var) {
        this.a = sn8Var;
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
        this.w.addListener(new rn8(this, (byte) 1));
        this.w.start();
    }
}
