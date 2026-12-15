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
public final class s15 extends LinearLayout {
    public final pd3 a;
    public final rm0 b;
    public final int c;
    public final yxb d;
    public int e;
    public int f;
    public final TextView h;
    public final r15 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public kl4 x;

    public s15(Context context, yxb yxbVar, pd3 pd3Var, tm0 tm0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = pd3Var;
        this.c = i;
        rm0 c = tm0Var.c(this, q4e.l(yxbVar), false);
        c.s(bm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(bm.M(7.0f) + i, bm.M(2.0f) + i, bm.M(7.0f) + i, bm.M(7.0f) + i);
        setClickable(true);
        this.d = yxbVar;
        this.e = cyb.u0(cyb.A6, yxbVar);
        this.f = cyb.u0(cyb.s6, yxbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        zu2.r(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(hi6.M0(2131746012, null));
        frameLayout.addView(textView, h3f.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, h3f.o(-1, 30));
        r15 r15Var = new r15(context, (byte) 0);
        this.n = r15Var;
        addView(r15Var, h3f.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        linearLayout.setBackground(b());
        r9f.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{cyb.Y(bm.M(14.0f), cyb.p1(0.06f, this.e)), cyb.V(cyb.p1(0.1f, this.e), bm.M(14.0f), bm.M(14.0f))});
    }

    public final q15 c(String str) {
        q15 q15Var = new q15(getContext());
        q15Var.setTextSize(1, 14.0f);
        q15Var.setTypeface(bm.o());
        q15Var.setTextColor(this.e);
        q15Var.setText(str);
        return q15Var;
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
        if (motionEvent.getActionMasked() == 0 && !xye.a(this, motionEvent, this.c)) {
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
                ofFloat.addUpdateListener(new md4(this, (byte) 13));
                this.w.setDuration(240L);
                this.w.setInterpolator(f73.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        kl4 kl4Var = this.x;
        if (kl4Var != null) {
            kl4Var.run();
        }
    }
}
