package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class l14 extends FrameLayout {
    public rg0 a;
    public rg0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final m14 r;

    public l14(m14 m14Var, Context context) {
        super(context);
        this.r = m14Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, cn.M(24.0f), 0, cn.M(24.0f));
        LinearLayout j = hd9.j(context, 1);
        addView(j, eff.e(-2, -2, 17));
        do1 do1Var = new do1(context);
        do1Var.setCustomText(uo6.M0(2131742215, null));
        j.addView(do1Var, eff.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232901);
        j.addView(linearLayout, eff.t(-2, -2, 17, 10, 0, 10, 0));
        m14Var.d = new ImageView(context);
        int i2 = m14Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) m14Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], eff.o(-1, -2));
                i++;
            }
            linearLayout.addView(m14Var.d, eff.r(218, 160, 17));
            m14Var.d.setImageResource(2131231009);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) m14Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], eff.o(160, -2));
                i++;
            }
            linearLayout.addView(m14Var.d, eff.r(160, 160, 17));
            m14Var.d.setImageResource(2131231037);
        }
        a();
        this.e = d7c.Y0(context, 2131231239, d7c.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l14.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rg0 rg0Var = this.a;
        if (rg0Var != null) {
            rg0Var.dispose();
            this.a = null;
        }
        rg0 rg0Var2 = this.b;
        if (rg0Var2 != null) {
            rg0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l14.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
