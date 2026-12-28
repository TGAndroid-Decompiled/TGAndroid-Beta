package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeProvider;
import org.telegram.ui.Components.voip.FabBackgroundDrawable;
public final class o4 extends View {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public float L;
    public final float M;
    public float N;
    public float O;
    public float P;
    public final Rect Q;
    public final Rect R;
    public ValueAnimator S;
    public ValueAnimator T;
    public n4 U;
    public boolean V;
    public wu9 W;
    public final FabBackgroundDrawable a;
    public final Paint a0;
    public final FabBackgroundDrawable b;
    public final pa9 b0;
    public final Drawable c;
    public final Drawable c0;
    public final Drawable d;
    public final pu5 d0;
    public final StaticLayout e;
    public final Paint e0;
    public final StaticLayout f;
    public ValueAnimator f0;
    public final StaticLayout h;
    public final l61 n;
    public final l61 r;
    public l4 s;
    public final int w;
    public float x;
    public float y;

    public o4(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.n = new l61(this);
        this.r = new l61(this);
        this.H = true;
        this.I = true;
        this.Q = new Rect();
        this.R = new Rect();
        this.a0 = new Paint(1);
        Paint paint2 = new Paint(1);
        this.e0 = paint2;
        pu5 pu5Var = new pu5(nm.M(45.0f), nm.M(50.0f), nm.M(8.0f), 4);
        this.d0 = pu5Var;
        pu5Var.h = true;
        pu5Var.i = 0.0f;
        pu5Var.d = 0.0f;
        pu5Var.b(0.0d);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.M = ViewConfiguration.get(activity).getScaledTouchSlop();
        int M = nm.M(60.0f);
        this.w = M;
        FabBackgroundDrawable fabBackgroundDrawable = new FabBackgroundDrawable();
        this.a = fabBackgroundDrawable;
        fabBackgroundDrawable.setColor(-12531895);
        FabBackgroundDrawable fabBackgroundDrawable2 = new FabBackgroundDrawable();
        this.b = fabBackgroundDrawable2;
        fabBackgroundDrawable2.setColor(-1041108);
        fabBackgroundDrawable2.setBounds(0, 0, M, M);
        fabBackgroundDrawable.setBounds(0, 0, M, M);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(nm.M(11.0f));
        textPaint.setColor(-1);
        String M0 = ki6.M0(2131754711, null);
        String M02 = ki6.M0(2131751526, null);
        String M03 = ki6.M0(2131745612, null);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e = new StaticLayout(M0, textPaint, (int) textPaint.measureText(M0), alignment, 1.0f, 0.0f, false);
        this.f = new StaticLayout(M02, textPaint, (int) textPaint.measureText(M02), alignment, 1.0f, 0.0f, false);
        this.h = new StaticLayout(M03, textPaint, (int) textPaint.measureText(M03), alignment, 1.0f, 0.0f, false);
        this.c = activity.getDrawable(2131230922).mutate();
        Drawable mutate = activity.getDrawable(2131231278).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        pa9 pa9Var = new pa9(2131623956, nm.M(48.0f), nm.M(48.0f), true, null);
        this.b0 = pa9Var;
        pa9Var.G(1);
        pa9Var.L(90);
        pa9Var.N(this);
        this.c0 = activity.getDrawable(2131230930).mutate();
        paint.setColor(-1);
        paint.setAlpha(20);
        wu9 g0 = aje.g0(nm.M(52.0f), 0, ro2.p(-1, 76));
        this.W = g0;
        g0.setCallback(this);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.W.setState(getDrawableState());
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        l4 l4Var = this.s;
        if (l4Var == null) {
            l4 l4Var2 = new l4(this, this);
            this.s = l4Var2;
            return l4Var2;
        }
        return l4Var;
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        wu9 wu9Var = this.W;
        if (wu9Var != null) {
            wu9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f0 = null;
            this.b0.stop();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Rect rect;
        float f;
        Rect rect2;
        if (!this.V) {
            boolean z = this.H;
            float f2 = this.x;
            if (z) {
                float M = (nm.M(2.0f) * 0.04f) + f2;
                this.x = M;
                if (M > nm.M(4.0f)) {
                    this.x = nm.M(4.0f);
                    this.H = false;
                }
            } else {
                float M2 = f2 - (nm.M(2.0f) * 0.04f);
                this.x = M2;
                if (M2 < 0.0f) {
                    this.x = 0.0f;
                    this.H = true;
                }
            }
            boolean z2 = this.I;
            float f3 = this.y;
            if (z2) {
                float M3 = (nm.M(4.0f) * 0.03f) + f3;
                this.y = M3;
                if (M3 > nm.M(10.0f)) {
                    this.y = nm.M(10.0f);
                    this.I = false;
                }
            } else {
                float M4 = f3 - (nm.M(5.0f) * 0.03f);
                this.y = M4;
                if (M4 < nm.M(5.0f)) {
                    this.y = nm.M(5.0f);
                    this.I = true;
                }
            }
            invalidate();
        }
        this.y = (nm.M(8.0f) * 0.005f) + this.y;
        int measuredWidth = getMeasuredWidth();
        int i = this.w;
        this.R.set(ss6.A(46.0f, measuredWidth, i), nm.M(40.0f), getMeasuredWidth() - nm.M(46.0f), nm.M(40.0f) + i);
        canvas.save();
        canvas.translate(0.0f, nm.M(40.0f));
        canvas.save();
        float a = this.r.a(0.1f);
        float f4 = i;
        float f5 = f4 / 2.0f;
        canvas.scale(a, a, rect.centerX(), rect.top + f5);
        canvas.translate(((this.O + getMeasuredWidth()) - nm.M(46.0f)) - f4, 0.0f);
        boolean z3 = this.V;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z3) {
            f = 2.0f;
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.a0, 31);
            fabBackgroundDrawable.draw(canvas);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getBitmap() != null) {
                    canvas.drawBitmap(bitmapDrawable.getBitmap(), (Rect) null, bitmapDrawable.getBounds(), this.e0);
                }
            }
            canvas.restore();
        } else {
            f = 2.0f;
            fabBackgroundDrawable.draw(canvas);
            this.c.draw(canvas);
        }
        canvas.save();
        StaticLayout staticLayout = this.f;
        canvas.translate(f5 - (staticLayout.getWidth() / f), nm.M(4.0f) + i);
        staticLayout.draw(canvas);
        canvas.restore();
        if (this.K) {
            this.W.setBounds(nm.M(4.0f), nm.M(4.0f), i - nm.M(4.0f), i - nm.M(4.0f));
            this.W.draw(canvas);
        }
        canvas.restore();
        this.Q.set(nm.M(46.0f), nm.M(40.0f), nm.M(46.0f) + i, nm.M(40.0f) + i);
        canvas.save();
        float a2 = this.n.a(0.1f);
        canvas.scale(a2, a2, rect2.centerX(), rect2.top + f5);
        canvas.translate(this.N + nm.M(46.0f), 0.0f);
        if (!this.V) {
            pu5 pu5Var = this.d0;
            pu5Var.c();
            float f6 = (int) f5;
            pu5Var.a(canvas, f6, f6, this);
        }
        this.a.draw(canvas);
        if (this.V) {
            canvas.save();
            StaticLayout staticLayout2 = this.h;
            canvas.translate(f5 - (staticLayout2.getWidth() / f), nm.M(4.0f) + i);
            staticLayout2.draw(canvas);
            canvas.restore();
        } else {
            canvas.save();
            StaticLayout staticLayout3 = this.e;
            canvas.translate(f5 - (staticLayout3.getWidth() / f), nm.M(4.0f) + i);
            staticLayout3.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(nm.M(6.0f), nm.M(6.0f));
        this.b0.draw(canvas);
        canvas.restore();
        if (!this.K) {
            this.W.setBounds(nm.M(4.0f), nm.M(4.0f), i - nm.M(4.0f), i - nm.M(4.0f));
            this.W.draw(canvas);
        }
        canvas.restore();
        canvas.restore();
        if (this.J) {
            invalidate();
        }
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        l4 l4Var = this.s;
        if (l4Var != null) {
            Rect rect = l4Var.c;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() != 9 && motionEvent.getAction() != 7) {
                if (motionEvent.getAction() == 10 && l4Var.e != -1) {
                    l4Var.e = -1;
                    return true;
                }
            } else {
                for (int i = 0; i < l4Var.b; i++) {
                    o4 o4Var = l4Var.g;
                    if (i == 0) {
                        rect.set(o4Var.Q);
                    } else if (i == 1) {
                        rect.set(o4Var.R);
                    } else {
                        rect.setEmpty();
                    }
                    if (rect.contains(x, y)) {
                        if (i != l4Var.e) {
                            l4Var.e = i;
                            l4Var.a(i);
                        }
                        return true;
                    }
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.w;
        this.P = (getMeasuredWidth() / 2.0f) - ((i3 / 2.0f) + nm.M(46.0f));
        int E = vs8.E(28.0f, i3, 2);
        this.c.setBounds(E, E, nm.M(28.0f) + E, nm.M(28.0f) + E);
        this.d.setBounds(E, E, nm.M(28.0f) + E, nm.M(28.0f) + E);
        Paint paint = this.a0;
        paint.setStrokeWidth(nm.M(3.0f));
        paint.setColor(-1);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setListener(n4 n4Var) {
        this.U = n4Var;
    }

    public void setRetryMod(boolean z) {
        this.V = z;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z) {
            fabBackgroundDrawable.setColor(-1);
            return;
        }
        this.b0.start();
        pu5 pu5Var = this.d0;
        if (!pu5Var.e) {
            invalidate();
        }
        pu5Var.e = true;
        fabBackgroundDrawable.setColor(-1041108);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 60, 0, 0, 60, 0, 0, 0, 0);
        this.f0 = ofInt;
        ofInt.addUpdateListener(new k4(this, (byte) 2));
        this.f0.setDuration(1500L);
        this.f0.setRepeatMode(1);
        this.f0.setRepeatCount(-1);
        this.f0.start();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.W != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
