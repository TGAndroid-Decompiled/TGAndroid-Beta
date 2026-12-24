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
public final class c25 extends LinearLayout {
    public final en4 a;
    public final qm0 b;
    public final int c;
    public final k0c d;
    public int e;
    public int f;
    public final TextView h;
    public final b25 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public mn4 x;

    public c25(Context context, k0c k0cVar, en4 en4Var, sm0 sm0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = en4Var;
        this.c = i;
        qm0 c = sm0Var.c(this, v7e.m(k0cVar), false);
        c.s(bm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(bm.M(7.0f) + i, bm.M(2.0f) + i, bm.M(7.0f) + i, bm.M(7.0f) + i);
        setClickable(true);
        this.d = k0cVar;
        this.e = p0c.u0(p0c.A6, k0cVar);
        this.f = p0c.u0(p0c.s6, k0cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        xu2.r(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(wi6.M0(2131745962, null));
        frameLayout.addView(textView, n6f.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, n6f.o(-1, 30));
        b25 b25Var = new b25(context, (byte) 0);
        this.n = b25Var;
        addView(b25Var, n6f.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        linearLayout.setBackground(b());
        bdf.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{p0c.Z(bm.M(14.0f), p0c.p1(0.06f, this.e)), p0c.W(p0c.p1(0.1f, this.e), bm.M(14.0f), bm.M(14.0f))});
    }

    public final a25 c(String str) {
        a25 a25Var = new a25(getContext());
        a25Var.setTextSize(1, 14.0f);
        a25Var.setTypeface(bm.o());
        a25Var.setTextColor(this.e);
        a25Var.setText(str);
        return a25Var;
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
        if (motionEvent.getActionMasked() == 0 && !d2f.a(this, motionEvent, this.c)) {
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
                ofFloat.addUpdateListener(new kd4(this, (byte) 13));
                this.w.setDuration(240L);
                this.w.setInterpolator(a73.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        mn4 mn4Var = this.x;
        if (mn4Var != null) {
            mn4Var.run();
        }
    }
}
