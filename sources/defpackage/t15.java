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
public final class t15 extends LinearLayout {
    public final pd3 a;
    public final rm0 b;
    public final int c;
    public final ayb d;
    public int e;
    public int f;
    public final TextView h;
    public final s15 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public ll4 x;

    public t15(Context context, ayb aybVar, pd3 pd3Var, tm0 tm0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = pd3Var;
        this.c = i;
        rm0 c = tm0Var.c(this, s4e.l(aybVar), false);
        c.s(bm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(bm.M(7.0f) + i, bm.M(2.0f) + i, bm.M(7.0f) + i, bm.M(7.0f) + i);
        setClickable(true);
        this.d = aybVar;
        this.e = eyb.u0(eyb.A6, aybVar);
        this.f = eyb.u0(eyb.s6, aybVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        zu2.r(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(ii6.M0(2131746012, null));
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, j3f.o(-1, 30));
        s15 s15Var = new s15(context, (byte) 0);
        this.n = s15Var;
        addView(s15Var, j3f.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        linearLayout.setBackground(b());
        t9f.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{eyb.Y(bm.M(14.0f), eyb.p1(0.06f, this.e)), eyb.V(eyb.p1(0.1f, this.e), bm.M(14.0f), bm.M(14.0f))});
    }

    public final r15 c(String str) {
        r15 r15Var = new r15(getContext());
        r15Var.setTextSize(1, 14.0f);
        r15Var.setTypeface(bm.o());
        r15Var.setTextColor(this.e);
        r15Var.setText(str);
        return r15Var;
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
        if (motionEvent.getActionMasked() == 0 && !zye.a(this, motionEvent, this.c)) {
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
                ofFloat.addUpdateListener(new nd4(this, (byte) 13));
                this.w.setDuration(240L);
                this.w.setInterpolator(f73.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        ll4 ll4Var = this.x;
        if (ll4Var != null) {
            ll4Var.run();
        }
    }
}
