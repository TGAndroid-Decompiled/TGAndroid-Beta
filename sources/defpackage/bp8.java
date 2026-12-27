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
public final class bp8 extends FrameLayout {
    public final krd H;
    public final yo8 I;
    public final yo8 J;
    public ap8 a;
    public final u83 b;
    public final m83 c;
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

    public bp8(ContextThemeWrapper contextThemeWrapper, krd krdVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new yo8(this, (byte) 0);
        this.J = new yo8(this, (byte) 1);
        this.H = krdVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        u83 u83Var = new u83(contextThemeWrapper);
        this.b = u83Var;
        u83Var.setListener(new zl8(this, (byte) 1));
        u83Var.setBottomPadding(an.M(64.0f));
        addView(u83Var);
        this.e = new ImageReceiver(this);
        m83 m83Var = new m83(contextThemeWrapper);
        this.c = m83Var;
        m83Var.setListener(new c83(this, (byte) 2));
        addView(m83Var, tzg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        u83 u83Var = this.b;
        u83Var.b.setVisibility(4);
        CropAreaView cropAreaView = u83Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, n83 n83Var, oje ojeVar, l17 l17Var) {
        boolean z3;
        l17 l17Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.f0(null);
        u83 u83Var = this.b;
        ImageView imageView = u83Var.b;
        u83Var.y = z;
        u83Var.d = ojeVar;
        u83Var.e = n83Var;
        u83Var.O = i;
        u83Var.x = bitmap;
        CropAreaView cropAreaView = u83Var.a;
        boolean z4 = true;
        if (ojeVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && ojeVar == null) {
            u83Var.P = null;
            imageView.setImageDrawable(null);
            l17Var2 = l17Var;
        } else {
            int currentWidth = u83Var.getCurrentWidth();
            int currentHeight = u83Var.getCurrentHeight();
            s83 s83Var = u83Var.P;
            if (s83Var != null && z2) {
                float f = currentWidth;
                s83Var.e *= s83Var.a / f;
                s83Var.a = f;
                s83Var.b = currentHeight;
                s83Var.h();
                Matrix matrix = s83Var.k;
                u83 u83Var2 = s83Var.l;
                matrix.getValues(u83Var2.L);
                matrix.reset();
                float f2 = s83Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = u83Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                u83Var2.r(false);
                l17Var2 = l17Var;
            } else {
                u83Var.P = new s83(u83Var, currentWidth, currentHeight);
                l17Var2 = l17Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new q83(u83Var, l17Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (ojeVar == null) {
                bitmap2 = u83Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        m83 m83Var = this.c;
        m83Var.setFreeform(z);
        m83Var.b(0.0f);
        m83Var.setMirrored(false);
        m83Var.setRotated(false);
        if (l17Var2 != null) {
            m83Var.b(l17Var2.d);
            if (l17Var2.k == 0) {
                z4 = false;
            }
            m83Var.setRotated(z4);
            m83Var.setMirrored(l17Var2.l);
        } else {
            m83Var.setRotated(false);
            m83Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        m83Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u83 u83Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (u83Var = this.b)) {
            RectF actualRect = u83Var.getActualRect();
            int M = an.M(32.0f);
            mr8 mr8Var = (mr8) this.a;
            mr8Var.getClass();
            PhotoViewer photoViewer = mr8Var.a;
            float measuredWidth = (photoViewer.c8.getMeasuredWidth() - an.M(32.0f)) * photoViewer.G8;
            int i = M / 2;
            int M2 = an.M(2.0f) + (((int) (measuredWidth + an.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - an.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = kl4.z(measuredHeight, f4, f2, f4);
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
            paint.setColor(ord.u0(ord.ig, this.H));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, an.M(8.0f) + measuredHeight + M, an.M(3.0f), paint);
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
        return this.b.getCropLeft() - an.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - an.M(14.0f);
        if (!this.d) {
            i = an.m;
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
                    ((mr8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s83 s83Var;
        super.onLayout(z, i, i2, i3, i4);
        u83 u83Var = this.b;
        CropAreaView cropAreaView = u83Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (s83Var = u83Var.P) != null) {
            cropAreaView.a(u83Var.h, s83Var.a / s83Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(u83Var.f);
            u83Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            u83Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((mr8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ap8 ap8Var) {
        this.a = ap8Var;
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
        this.w.addListener(new zo8(this, (byte) 1));
        this.w.start();
    }
}
