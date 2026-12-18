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
    public w2a W;
    public final FabBackgroundDrawable a;
    public final Paint a0;
    public final FabBackgroundDrawable b;
    public final bi9 b0;
    public final Drawable c;
    public final Drawable c0;
    public final Drawable d;
    public final gz5 d0;
    public final StaticLayout e;
    public final Paint e0;
    public final StaticLayout f;
    public ValueAnimator f0;
    public final StaticLayout h;
    public final v61 n;
    public final v61 r;
    public l4 s;
    public final int w;
    public float x;
    public float y;

    public o4(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.n = new v61(this);
        this.r = new v61(this);
        this.H = true;
        this.I = true;
        this.Q = new Rect();
        this.R = new Rect();
        this.a0 = new Paint(1);
        Paint paint2 = new Paint(1);
        this.e0 = paint2;
        gz5 gz5Var = new gz5(cm.M(45.0f), cm.M(50.0f), cm.M(8.0f), 4);
        this.d0 = gz5Var;
        gz5Var.h = true;
        gz5Var.i = 0.0f;
        gz5Var.d = 0.0f;
        gz5Var.b(0.0d);
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.M = ViewConfiguration.get(activity).getScaledTouchSlop();
        int M = cm.M(60.0f);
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
        textPaint.setTextSize(cm.M(11.0f));
        textPaint.setColor(-1);
        String M0 = on6.M0(2131754711, null);
        String M02 = on6.M0(2131751562, null);
        String M03 = on6.M0(2131745654, null);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.e = new StaticLayout(M0, textPaint, (int) textPaint.measureText(M0), alignment, 1.0f, 0.0f, false);
        this.f = new StaticLayout(M02, textPaint, (int) textPaint.measureText(M02), alignment, 1.0f, 0.0f, false);
        this.h = new StaticLayout(M03, textPaint, (int) textPaint.measureText(M03), alignment, 1.0f, 0.0f, false);
        this.c = activity.getDrawable(2131230921).mutate();
        Drawable mutate = activity.getDrawable(2131231277).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        bi9 bi9Var = new bi9(2131623956, cm.M(48.0f), cm.M(48.0f), true, null);
        this.b0 = bi9Var;
        bi9Var.G(1);
        bi9Var.L(90);
        bi9Var.N(this);
        this.c0 = activity.getDrawable(2131230929).mutate();
        paint.setColor(-1);
        paint.setAlpha(20);
        w2a f0 = j6c.f0(cm.M(52.0f), 0, lq2.o(-1, 76));
        this.W = f0;
        f0.setCallback(this);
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
        w2a w2aVar = this.W;
        if (w2aVar != null) {
            w2aVar.jumpToCurrentState();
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
                float M = (cm.M(2.0f) * 0.04f) + f2;
                this.x = M;
                if (M > cm.M(4.0f)) {
                    this.x = cm.M(4.0f);
                    this.H = false;
                }
            } else {
                float M2 = f2 - (cm.M(2.0f) * 0.04f);
                this.x = M2;
                if (M2 < 0.0f) {
                    this.x = 0.0f;
                    this.H = true;
                }
            }
            boolean z2 = this.I;
            float f3 = this.y;
            if (z2) {
                float M3 = (cm.M(4.0f) * 0.03f) + f3;
                this.y = M3;
                if (M3 > cm.M(10.0f)) {
                    this.y = cm.M(10.0f);
                    this.I = false;
                }
            } else {
                float M4 = f3 - (cm.M(5.0f) * 0.03f);
                this.y = M4;
                if (M4 < cm.M(5.0f)) {
                    this.y = cm.M(5.0f);
                    this.I = true;
                }
            }
            invalidate();
        }
        this.y = (cm.M(8.0f) * 0.005f) + this.y;
        int measuredWidth = getMeasuredWidth();
        int i = this.w;
        this.R.set(ny6.y(46.0f, measuredWidth, i), cm.M(40.0f), getMeasuredWidth() - cm.M(46.0f), cm.M(40.0f) + i);
        canvas.save();
        canvas.translate(0.0f, cm.M(40.0f));
        canvas.save();
        float a = this.r.a(0.1f);
        float f4 = i;
        float f5 = f4 / 2.0f;
        canvas.scale(a, a, rect.centerX(), rect.top + f5);
        canvas.translate(((this.O + getMeasuredWidth()) - cm.M(46.0f)) - f4, 0.0f);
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
        canvas.translate(f5 - (staticLayout.getWidth() / f), cm.M(4.0f) + i);
        staticLayout.draw(canvas);
        canvas.restore();
        if (this.K) {
            this.W.setBounds(cm.M(4.0f), cm.M(4.0f), i - cm.M(4.0f), i - cm.M(4.0f));
            this.W.draw(canvas);
        }
        canvas.restore();
        this.Q.set(cm.M(46.0f), cm.M(40.0f), cm.M(46.0f) + i, cm.M(40.0f) + i);
        canvas.save();
        float a2 = this.n.a(0.1f);
        canvas.scale(a2, a2, rect2.centerX(), rect2.top + f5);
        canvas.translate(this.N + cm.M(46.0f), 0.0f);
        if (!this.V) {
            gz5 gz5Var = this.d0;
            gz5Var.c();
            float f6 = (int) f5;
            gz5Var.a(canvas, f6, f6, this);
        }
        this.a.draw(canvas);
        if (this.V) {
            canvas.save();
            StaticLayout staticLayout2 = this.h;
            canvas.translate(f5 - (staticLayout2.getWidth() / f), cm.M(4.0f) + i);
            staticLayout2.draw(canvas);
            canvas.restore();
        } else {
            canvas.save();
            StaticLayout staticLayout3 = this.e;
            canvas.translate(f5 - (staticLayout3.getWidth() / f), cm.M(4.0f) + i);
            staticLayout3.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(cm.M(6.0f), cm.M(6.0f));
        this.b0.draw(canvas);
        canvas.restore();
        if (!this.K) {
            this.W.setBounds(cm.M(4.0f), cm.M(4.0f), i - cm.M(4.0f), i - cm.M(4.0f));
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
        this.P = (getMeasuredWidth() / 2.0f) - ((i3 / 2.0f) + cm.M(46.0f));
        int E = wz8.E(28.0f, i3, 2);
        this.c.setBounds(E, E, cm.M(28.0f) + E, cm.M(28.0f) + E);
        this.d.setBounds(E, E, cm.M(28.0f) + E, cm.M(28.0f) + E);
        Paint paint = this.a0;
        paint.setStrokeWidth(cm.M(3.0f));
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
        gz5 gz5Var = this.d0;
        if (!gz5Var.e) {
            invalidate();
        }
        gz5Var.e = true;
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
