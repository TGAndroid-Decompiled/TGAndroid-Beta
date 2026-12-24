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
    public l4a W;
    public final FabBackgroundDrawable a;
    public final Paint a0;
    public final FabBackgroundDrawable b;
    public final vj9 b0;
    public final Drawable c;
    public final Drawable c0;
    public final Drawable d;
    public final n06 d0;
    public final StaticLayout e;
    public final Paint e0;
    public final StaticLayout f;
    public ValueAnimator f0;
    public final StaticLayout h;
    public final v71 n;
    public final v71 r;
    public l4 s;
    public final int w;
    public float x;
    public float y;

    public o4(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.n = new v71(this);
        this.r = new v71(this);
        this.H = true;
        this.I = true;
        this.Q = new Rect();
        this.R = new Rect();
        this.a0 = new Paint(1);
        Paint paint2 = new Paint(1);
        this.e0 = paint2;
        n06 n06Var = new n06(cn.M(45.0f), cn.M(50.0f), cn.M(8.0f), 4);
        this.d0 = n06Var;
        n06Var.h = true;
        n06Var.i = 0.0f;
        n06Var.d = 0.0f;
        n06Var.b(0.0d);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.M = ViewConfiguration.get(activity).getScaledTouchSlop();
        int M = cn.M(60.0f);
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
        textPaint.setTextSize(cn.M(11.0f));
        textPaint.setColor(-1);
        String M0 = xo6.M0(2131754711, null);
        String M02 = xo6.M0(2131751526, null);
        String M03 = xo6.M0(2131745609, null);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e = new StaticLayout(M0, textPaint, (int) textPaint.measureText(M0), alignment, 1.0f, 0.0f, false);
        this.f = new StaticLayout(M02, textPaint, (int) textPaint.measureText(M02), alignment, 1.0f, 0.0f, false);
        this.h = new StaticLayout(M03, textPaint, (int) textPaint.measureText(M03), alignment, 1.0f, 0.0f, false);
        this.c = activity.getDrawable(2131230922).mutate();
        Drawable mutate = activity.getDrawable(2131231278).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        vj9 vj9Var = new vj9(2131623956, cn.M(48.0f), cn.M(48.0f), true, null);
        this.b0 = vj9Var;
        vj9Var.G(1);
        vj9Var.L(90);
        vj9Var.N(this);
        this.c0 = activity.getDrawable(2131230930).mutate();
        paint.setColor(-1);
        paint.setAlpha(20);
        l4a g0 = l8c.g0(cn.M(52.0f), 0, or2.p(-1, 76));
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
        l4a l4aVar = this.W;
        if (l4aVar != null) {
            l4aVar.jumpToCurrentState();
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
                float M = (cn.M(2.0f) * 0.04f) + f2;
                this.x = M;
                if (M > cn.M(4.0f)) {
                    this.x = cn.M(4.0f);
                    this.H = false;
                }
            } else {
                float M2 = f2 - (cn.M(2.0f) * 0.04f);
                this.x = M2;
                if (M2 < 0.0f) {
                    this.x = 0.0f;
                    this.H = true;
                }
            }
            boolean z2 = this.I;
            float f3 = this.y;
            if (z2) {
                float M3 = (cn.M(4.0f) * 0.03f) + f3;
                this.y = M3;
                if (M3 > cn.M(10.0f)) {
                    this.y = cn.M(10.0f);
                    this.I = false;
                }
            } else {
                float M4 = f3 - (cn.M(5.0f) * 0.03f);
                this.y = M4;
                if (M4 < cn.M(5.0f)) {
                    this.y = cn.M(5.0f);
                    this.I = true;
                }
            }
            invalidate();
        }
        this.y = (cn.M(8.0f) * 0.005f) + this.y;
        int measuredWidth = getMeasuredWidth();
        int i = this.w;
        this.R.set(yz6.y(46.0f, measuredWidth, i), cn.M(40.0f), getMeasuredWidth() - cn.M(46.0f), cn.M(40.0f) + i);
        canvas.save();
        canvas.translate(0.0f, cn.M(40.0f));
        canvas.save();
        float a = this.r.a(0.1f);
        float f4 = i;
        float f5 = f4 / 2.0f;
        canvas.scale(a, a, rect.centerX(), rect.top + f5);
        canvas.translate(((this.O + getMeasuredWidth()) - cn.M(46.0f)) - f4, 0.0f);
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
        canvas.translate(f5 - (staticLayout.getWidth() / f), cn.M(4.0f) + i);
        staticLayout.draw(canvas);
        canvas.restore();
        if (this.K) {
            this.W.setBounds(cn.M(4.0f), cn.M(4.0f), i - cn.M(4.0f), i - cn.M(4.0f));
            this.W.draw(canvas);
        }
        canvas.restore();
        this.Q.set(cn.M(46.0f), cn.M(40.0f), cn.M(46.0f) + i, cn.M(40.0f) + i);
        canvas.save();
        float a2 = this.n.a(0.1f);
        canvas.scale(a2, a2, rect2.centerX(), rect2.top + f5);
        canvas.translate(this.N + cn.M(46.0f), 0.0f);
        if (!this.V) {
            n06 n06Var = this.d0;
            n06Var.c();
            float f6 = (int) f5;
            n06Var.a(canvas, f6, f6, this);
        }
        this.a.draw(canvas);
        if (this.V) {
            canvas.save();
            StaticLayout staticLayout2 = this.h;
            canvas.translate(f5 - (staticLayout2.getWidth() / f), cn.M(4.0f) + i);
            staticLayout2.draw(canvas);
            canvas.restore();
        } else {
            canvas.save();
            StaticLayout staticLayout3 = this.e;
            canvas.translate(f5 - (staticLayout3.getWidth() / f), cn.M(4.0f) + i);
            staticLayout3.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(cn.M(6.0f), cn.M(6.0f));
        this.b0.draw(canvas);
        canvas.restore();
        if (!this.K) {
            this.W.setBounds(cn.M(4.0f), cn.M(4.0f), i - cn.M(4.0f), i - cn.M(4.0f));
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
        this.P = (getMeasuredWidth() / 2.0f) - ((i3 / 2.0f) + cn.M(46.0f));
        int E = j19.E(28.0f, i3, 2);
        this.c.setBounds(E, E, cn.M(28.0f) + E, cn.M(28.0f) + E);
        this.d.setBounds(E, E, cn.M(28.0f) + E, cn.M(28.0f) + E);
        Paint paint = this.a0;
        paint.setStrokeWidth(cn.M(3.0f));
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
        n06 n06Var = this.d0;
        if (!n06Var.e) {
            invalidate();
        }
        n06Var.e = true;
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
