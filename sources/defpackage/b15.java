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
    public final tm4 a;
    public final qm0 b;
    public final int c;
    public final iwb d;
    public int e;
    public int f;
    public final TextView h;
    public final z05 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public ok4 x;

    public b15(Context context, iwb iwbVar, tm4 tm4Var, sm0 sm0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = tm4Var;
        this.c = i;
        qm0 c = sm0Var.c(this, v2e.l(iwbVar), false);
        c.s(bm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(bm.M(7.0f) + i, bm.M(2.0f) + i, bm.M(7.0f) + i, bm.M(7.0f) + i);
        setClickable(true);
        this.d = iwbVar;
        this.e = nwb.w0(nwb.G6, iwbVar);
        this.f = nwb.w0(nwb.y6, iwbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        lu2.s(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(kh6.M0(2131746036, null));
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, k1f.o(-1, 30));
        z05 z05Var = new z05(context, (byte) 0);
        this.n = z05Var;
        addView(z05Var, k1f.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        linearLayout.setBackground(b());
        w7f.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{nwb.b0(bm.M(14.0f), nwb.r1(0.06f, this.e)), nwb.Y(nwb.r1(0.1f, this.e), bm.M(14.0f), bm.M(14.0f))});
    }

    public final y05 c(String str) {
        y05 y05Var = new y05(getContext());
        y05Var.setTextSize(1, 14.0f);
        y05Var.setTypeface(bm.o());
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
        if (motionEvent.getActionMasked() == 0 && !xwe.a(this, motionEvent, this.c)) {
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
        qm0 qm0Var = this.b;
        qm0Var.setBounds(0, 0, width, round);
        qm0Var.draw(canvas);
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
                ofFloat.addUpdateListener(new gc4(this, (byte) 15));
                this.w.setDuration(240L);
                this.w.setInterpolator(t63.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        ok4 ok4Var = this.x;
        if (ok4Var != null) {
            ok4Var.run();
        }
    }
}
