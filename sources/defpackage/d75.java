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
public final class d75 extends LinearLayout {
    public final up4 a;
    public final io0 b;
    public final int c;
    public final h8c d;
    public int e;
    public int f;
    public final TextView h;
    public final c75 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public dp4 x;

    public d75(Context context, h8c h8cVar, up4 up4Var, ko0 ko0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = up4Var;
        this.c = i;
        io0 c = ko0Var.c(this, fie.m(h8cVar), false);
        c.s(cn.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(cn.M(7.0f) + i, cn.M(2.0f) + i, cn.M(7.0f) + i, cn.M(7.0f) + i);
        setClickable(true);
        this.d = h8cVar;
        this.e = l8c.u0(l8c.A6, h8cVar);
        this.f = l8c.u0(l8c.s6, h8cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        ax2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(xo6.M0(2131745931, null));
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, mgf.o(-1, 30));
        c75 c75Var = new c75(context, (byte) 0);
        this.n = c75Var;
        addView(c75Var, mgf.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        linearLayout.setBackground(b());
        anf.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{l8c.Z(cn.M(14.0f), l8c.q1(0.06f, this.e)), l8c.W(l8c.q1(0.1f, this.e), cn.M(14.0f), cn.M(14.0f))});
    }

    public final b75 c(String str) {
        b75 b75Var = new b75(getContext());
        b75Var.setTextSize(1, 14.0f);
        b75Var.setTypeface(cn.o());
        b75Var.setTextColor(this.e);
        b75Var.setText(str);
        return b75Var;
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
        if (motionEvent.getActionMasked() == 0 && !kcf.a(this, motionEvent, this.c)) {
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
        io0 io0Var = this.b;
        io0Var.setBounds(0, 0, width, round);
        io0Var.draw(canvas);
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
                ofFloat.addUpdateListener(new nh4(this, (byte) 15));
                this.w.setDuration(240L);
                this.w.setInterpolator(m93.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        dp4 dp4Var = this.x;
        if (dp4Var != null) {
            dp4Var.run();
        }
    }
}
