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
public final class b15 extends LinearLayout {
    public final w64 a;
    public final rm0 b;
    public final int c;
    public final ewb d;
    public int e;
    public int f;
    public final TextView h;
    public final z05 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public wk4 x;

    public b15(Context context, ewb ewbVar, w64 w64Var, tm0 tm0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = w64Var;
        this.c = i;
        rm0 c = tm0Var.c(this, o2e.l(ewbVar), false);
        c.s(am.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(am.M(7.0f) + i, am.M(2.0f) + i, am.M(7.0f) + i, am.M(7.0f) + i);
        setClickable(true);
        this.d = ewbVar;
        this.e = jwb.w0(jwb.G6, ewbVar);
        this.f = jwb.w0(jwb.y6, ewbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        ku2.s(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(jh6.M0(2131746028, null));
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, b1f.o(-1, 30));
        z05 z05Var = new z05(context, (byte) 0);
        this.n = z05Var;
        addView(z05Var, b1f.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        linearLayout.setBackground(b());
        n7f.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{jwb.b0(am.M(14.0f), jwb.r1(0.06f, this.e)), jwb.Y(jwb.r1(0.1f, this.e), am.M(14.0f), am.M(14.0f))});
    }

    public final y05 c(String str) {
        y05 y05Var = new y05(getContext());
        y05Var.setTextSize(1, 14.0f);
        y05Var.setTypeface(am.o());
        y05Var.setTextColor(this.e);
        y05Var.setText(str);
        return y05Var;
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
        if (motionEvent.getActionMasked() == 0 && !pwe.a(this, motionEvent, this.c)) {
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
        rm0 rm0Var = this.b;
        rm0Var.setBounds(0, 0, width, round);
        rm0Var.draw(canvas);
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
                ofFloat.addUpdateListener(new wc4(this, (byte) 13));
                this.w.setDuration(240L);
                this.w.setInterpolator(r63.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        wk4 wk4Var = this.x;
        if (wk4Var != null) {
            wk4Var.run();
        }
    }
}
