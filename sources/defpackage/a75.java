package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class a75 extends LinearLayout {
    public final sp4 a;
    public final ho0 b;
    public final int c;
    public final z6c d;
    public int e;
    public int f;
    public final TextView h;
    public final z65 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public yo4 x;

    public a75(Context context, z6c z6cVar, sp4 sp4Var, jo0 jo0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = sp4Var;
        this.c = i;
        ho0 c = jo0Var.c(this, che.m(z6cVar), false);
        c.s(cn.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(cn.M(7.0f) + i, cn.M(2.0f) + i, cn.M(7.0f) + i, cn.M(7.0f) + i);
        setClickable(true);
        this.d = z6cVar;
        this.e = d7c.u0(d7c.A6, z6cVar);
        this.f = d7c.u0(d7c.s6, z6cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        yw2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(uo6.M0(2131745934, null));
        frameLayout.addView(textView, eff.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, eff.o(-1, 30));
        z65 z65Var = new z65(context, (byte) 0);
        this.n = z65Var;
        addView(z65Var, eff.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        linearLayout.setBackground(b());
        slf.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{d7c.Z(cn.M(14.0f), d7c.q1(0.06f, this.e)), d7c.W(d7c.q1(0.1f, this.e), cn.M(14.0f), cn.M(14.0f))});
    }

    public final y65 c(String str) {
        y65 y65Var = new y65(getContext());
        y65Var.setTextSize(1, 14.0f);
        y65Var.setTypeface(cn.o());
        y65Var.setTextColor(this.e);
        y65Var.setText(str);
        return y65Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float width = getWidth();
        float f = this.s;
        if (f < 0.0f) {
            f = getHeight();
        }
        canvas.clipRect(0.0f, 0.0f, width, f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !ebf.a(this, motionEvent, this.c)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int round;
        int width = getWidth();
        float f = this.s;
        if (f < 0.0f) {
            round = getHeight();
        } else {
            round = Math.round(f);
        }
        ho0 ho0Var = this.b;
        ho0Var.setBounds(0, 0, width, round);
        ho0Var.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.r && i4 > 0) {
            float f = this.s;
            if (f >= 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, i2);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new lh4(this, (byte) 16));
                this.w.setDuration(240L);
                this.w.setInterpolator(k93.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        yo4 yo4Var = this.x;
        if (yo4Var != null) {
            yo4Var.run();
        }
    }
}
