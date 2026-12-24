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
public final class n14 extends FrameLayout {
    public rg0 a;
    public rg0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final o14 r;

    public n14(o14 o14Var, Context context) {
        super(context);
        this.r = o14Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, cn.M(24.0f), 0, cn.M(24.0f));
        LinearLayout j = dg9.j(context, 1);
        addView(j, mgf.e(-2, -2, 17));
        fo1 fo1Var = new fo1(context);
        fo1Var.setCustomText(xo6.M0(2131742212, null));
        j.addView(fo1Var, mgf.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232901);
        j.addView(linearLayout, mgf.t(-2, -2, 17, 10, 0, 10, 0));
        o14Var.d = new ImageView(context);
        int i2 = o14Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) o14Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], mgf.o(-1, -2));
                i++;
            }
            linearLayout.addView(o14Var.d, mgf.r(218, 160, 17));
            o14Var.d.setImageResource(2131231009);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) o14Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], mgf.o(160, -2));
                i++;
            }
            linearLayout.addView(o14Var.d, mgf.r(160, 160, 17));
            o14Var.d.setImageResource(2131231037);
        }
        a();
        this.e = l8c.Y0(context, 2131231239, l8c.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n14.a():void");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n14.onDraw(android.graphics.Canvas):void");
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
