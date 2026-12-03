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
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public float I;
    public final float J;
    public float K;
    public float L;
    public float M;
    public final Rect N;
    public final Rect O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public n4 R;
    public boolean S;
    public eg0 T;
    public final Paint U;
    public final k79 V;
    public final Drawable W;
    public final FabBackgroundDrawable a;
    public final tr5 a0;
    public final FabBackgroundDrawable b;
    public final Paint b0;
    public final Drawable c;
    public ValueAnimator c0;
    public final Drawable d;
    public final StaticLayout e;
    public final StaticLayout f;
    public final StaticLayout h;
    public final t51 n;
    public final t51 r;
    public l4 s;
    public final int w;
    public float x;
    public float y;

    public o4(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.n = new t51(this);
        this.r = new t51(this);
        this.E = true;
        this.F = true;
        this.N = new Rect();
        this.O = new Rect();
        this.U = new Paint(1);
        Paint paint2 = new Paint(1);
        this.b0 = paint2;
        tr5 tr5Var = new tr5(ol.M(45.0f), ol.M(50.0f), ol.M(8.0f), 4);
        this.a0 = tr5Var;
        tr5Var.h = true;
        tr5Var.i = 0.0f;
        tr5Var.d = 0.0f;
        tr5Var.b(0.0d);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.J = ViewConfiguration.get(activity).getScaledTouchSlop();
        int M = ol.M(60.0f);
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
        textPaint.setTextSize(ol.M(11.0f));
        textPaint.setColor(-1);
        String M0 = of6.M0(2131754711, null);
        String M02 = of6.M0(2131751560, null);
        String M03 = of6.M0(2131745765, null);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e = new StaticLayout(M0, textPaint, (int) textPaint.measureText(M0), alignment, 1.0f, 0.0f, false);
        this.f = new StaticLayout(M02, textPaint, (int) textPaint.measureText(M02), alignment, 1.0f, 0.0f, false);
        this.h = new StaticLayout(M03, textPaint, (int) textPaint.measureText(M03), alignment, 1.0f, 0.0f, false);
        this.c = activity.getDrawable(2131230921).mutate();
        Drawable mutate = activity.getDrawable(2131231275).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        k79 k79Var = new k79(2131623956, ol.M(48.0f), ol.M(48.0f), true, null);
        this.V = k79Var;
        k79Var.G(1);
        k79Var.L(90);
        k79Var.N(this);
        this.W = activity.getDrawable(2131230929).mutate();
        paint.setColor(-1);
        paint.setAlpha(20);
        eg0 h0 = wtb.h0(ol.M(52.0f), 0, lo2.o(-1, 76));
        this.T = h0;
        h0.setCallback(this);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.T.setState(getDrawableState());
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
        eg0 eg0Var = this.T;
        if (eg0Var != null) {
            eg0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.c0 = null;
            this.V.stop();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Rect rect;
        float f;
        Rect rect2;
        if (!this.S) {
            boolean z = this.E;
            float f2 = this.x;
            if (z) {
                float M = (ol.M(2.0f) * 0.04f) + f2;
                this.x = M;
                if (M > ol.M(4.0f)) {
                    this.x = ol.M(4.0f);
                    this.E = false;
                }
            } else {
                float M2 = f2 - (ol.M(2.0f) * 0.04f);
                this.x = M2;
                if (M2 < 0.0f) {
                    this.x = 0.0f;
                    this.E = true;
                }
            }
            boolean z2 = this.F;
            float f3 = this.y;
            if (z2) {
                float M3 = (ol.M(4.0f) * 0.03f) + f3;
                this.y = M3;
                if (M3 > ol.M(10.0f)) {
                    this.y = ol.M(10.0f);
                    this.F = false;
                }
            } else {
                float M4 = f3 - (ol.M(5.0f) * 0.03f);
                this.y = M4;
                if (M4 < ol.M(5.0f)) {
                    this.y = ol.M(5.0f);
                    this.F = true;
                }
            }
            invalidate();
        }
        this.y = (ol.M(8.0f) * 0.005f) + this.y;
        int measuredWidth = getMeasuredWidth();
        int i = this.w;
        this.O.set(my6.x(46.0f, measuredWidth, i), ol.M(40.0f), getMeasuredWidth() - ol.M(46.0f), ol.M(40.0f) + i);
        canvas.save();
        canvas.translate(0.0f, ol.M(40.0f));
        canvas.save();
        float a = this.r.a(0.1f);
        float f4 = i;
        float f5 = f4 / 2.0f;
        canvas.scale(a, a, rect.centerX(), rect.top + f5);
        canvas.translate(((this.L + getMeasuredWidth()) - ol.M(46.0f)) - f4, 0.0f);
        boolean z3 = this.S;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z3) {
            f = 2.0f;
            canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.U, 31);
            fabBackgroundDrawable.draw(canvas);
            Drawable drawable = this.d;
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getBitmap() != null) {
                    canvas.drawBitmap(bitmapDrawable.getBitmap(), (Rect) null, bitmapDrawable.getBounds(), this.b0);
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
        canvas.translate(f5 - (staticLayout.getWidth() / f), ol.M(4.0f) + i);
        staticLayout.draw(canvas);
        canvas.restore();
        if (this.H) {
            this.T.setBounds(ol.M(4.0f), ol.M(4.0f), i - ol.M(4.0f), i - ol.M(4.0f));
            this.T.draw(canvas);
        }
        canvas.restore();
        this.N.set(ol.M(46.0f), ol.M(40.0f), ol.M(46.0f) + i, ol.M(40.0f) + i);
        canvas.save();
        float a2 = this.n.a(0.1f);
        canvas.scale(a2, a2, rect2.centerX(), rect2.top + f5);
        canvas.translate(this.K + ol.M(46.0f), 0.0f);
        if (!this.S) {
            tr5 tr5Var = this.a0;
            tr5Var.c();
            float f6 = (int) f5;
            tr5Var.a(canvas, f6, f6, this);
        }
        this.a.draw(canvas);
        if (this.S) {
            canvas.save();
            StaticLayout staticLayout2 = this.h;
            canvas.translate(f5 - (staticLayout2.getWidth() / f), ol.M(4.0f) + i);
            staticLayout2.draw(canvas);
            canvas.restore();
        } else {
            canvas.save();
            StaticLayout staticLayout3 = this.e;
            canvas.translate(f5 - (staticLayout3.getWidth() / f), ol.M(4.0f) + i);
            staticLayout3.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(ol.M(6.0f), ol.M(6.0f));
        this.V.draw(canvas);
        canvas.restore();
        if (!this.H) {
            this.T.setBounds(ol.M(4.0f), ol.M(4.0f), i - ol.M(4.0f), i - ol.M(4.0f));
            this.T.draw(canvas);
        }
        canvas.restore();
        canvas.restore();
        if (this.G) {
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
                        rect.set(o4Var.N);
                    } else if (i == 1) {
                        rect.set(o4Var.O);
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
        this.M = (getMeasuredWidth() / 2.0f) - ((i3 / 2.0f) + ol.M(46.0f));
        int D = np8.D(28.0f, i3, 2);
        this.c.setBounds(D, D, ol.M(28.0f) + D, ol.M(28.0f) + D);
        this.d.setBounds(D, D, ol.M(28.0f) + D, ol.M(28.0f) + D);
        Paint paint = this.U;
        paint.setStrokeWidth(ol.M(3.0f));
        paint.setColor(-1);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setListener(n4 n4Var) {
        this.R = n4Var;
    }

    public void setRetryMod(boolean z) {
        this.S = z;
        FabBackgroundDrawable fabBackgroundDrawable = this.b;
        if (z) {
            fabBackgroundDrawable.setColor(-1);
            return;
        }
        this.V.start();
        tr5 tr5Var = this.a0;
        if (!tr5Var.e) {
            invalidate();
        }
        tr5Var.e = true;
        fabBackgroundDrawable.setColor(-1041108);
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 60, 0, 0, 60, 0, 0, 0, 0);
        this.c0 = ofInt;
        ofInt.addUpdateListener(new k4(this, (byte) 2));
        this.c0.setDuration(1500L);
        this.c0.setRepeatMode(1);
        this.c0.setRepeatCount(-1);
        this.c0.start();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.T != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
