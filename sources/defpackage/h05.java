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
public final class h05 extends LinearLayout {
    public final ej4 a;
    public final cn0 b;
    public final int c;
    public final wue d;
    public int e;
    public int f;
    public final TextView h;
    public final g05 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public lj4 x;

    public h05(Context context, wue wueVar, ej4 ej4Var, en0 en0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = ej4Var;
        this.c = i;
        cn0 c = en0Var.c(this, u3h.m(wueVar), false);
        c.s(pm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(pm.M(7.0f) + i, pm.M(2.0f) + i, pm.M(7.0f) + i, pm.M(7.0f) + i);
        setClickable(true);
        this.d = wueVar;
        this.e = ave.u0(ave.A6, wueVar);
        this.f = ave.u0(ave.s6, wueVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        os2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(rf6.M0(2131745901, null));
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, g2i.o(-1, 30));
        g05 g05Var = new g05(context, (byte) 0);
        this.n = g05Var;
        addView(g05Var, g2i.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        linearLayout.setBackground(b());
        u8i.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{ave.Z(pm.M(14.0f), ave.q1(0.06f, this.e)), ave.W(ave.q1(0.1f, this.e), pm.M(14.0f), pm.M(14.0f))});
    }

    public final f05 c(String str) {
        f05 f05Var = new f05(getContext());
        f05Var.setTextSize(1, 14.0f);
        f05Var.setTypeface(pm.o());
        f05Var.setTextColor(this.e);
        f05Var.setText(str);
        return f05Var;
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
        if (motionEvent.getActionMasked() == 0 && !pyh.a(this, motionEvent, this.c)) {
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
        cn0 cn0Var = this.b;
        cn0Var.setBounds(0, 0, width, round);
        cn0Var.draw(canvas);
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
                ofFloat.addUpdateListener(new nb4(this, (byte) 16));
                this.w.setDuration(240L);
                this.w.setInterpolator(t43.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        lj4 lj4Var = this.x;
        if (lj4Var != null) {
            lj4Var.run();
        }
    }
}
