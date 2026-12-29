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
public final class hy3 extends FrameLayout {
    public vf0 a;
    public vf0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final iy3 r;

    public hy3(iy3 iy3Var, Context context) {
        super(context);
        this.r = iy3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, nm.M(24.0f), 0, nm.M(24.0f));
        LinearLayout j = y69.j(context, 1);
        addView(j, euh.e(-2, -2, 17));
        pm1 pm1Var = new pm1(context);
        pm1Var.setCustomText(fj6.M0(2131742180, null));
        j.addView(pm1Var, euh.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232901);
        j.addView(linearLayout, euh.t(-2, -2, 17, 10, 0, 10, 0));
        iy3Var.d = new ImageView(context);
        int i2 = iy3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) iy3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], euh.o(-1, -2));
                i++;
            }
            linearLayout.addView(iy3Var.d, euh.r(218, 160, 17));
            iy3Var.d.setImageResource(2131231009);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) iy3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], euh.o(160, -2));
                i++;
            }
            linearLayout.addView(iy3Var.d, euh.r(160, 160, 17));
            iy3Var.d.setImageResource(2131231037);
        }
        a();
        this.e = yle.Y0(context, 2131231239, yle.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vf0 vf0Var = this.a;
        if (vf0Var != null) {
            vf0Var.dispose();
            this.a = null;
        }
        vf0 vf0Var2 = this.b;
        if (vf0Var2 != null) {
            vf0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
