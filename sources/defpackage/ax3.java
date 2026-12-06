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
public final class ax3 extends FrameLayout {
    public af0 a;
    public af0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final bx3 r;

    public ax3(bx3 bx3Var, Context context) {
        super(context);
        this.r = bx3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, ul.M(24.0f), 0, ul.M(24.0f));
        LinearLayout j = to9.j(context, 1);
        addView(j, n0f.e(-2, -2, 17));
        km1 km1Var = new km1(context);
        km1Var.setCustomText(fg6.M0(2131742369, null));
        j.addView(km1Var, n0f.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232892);
        j.addView(linearLayout, n0f.t(-2, -2, 17, 10, 0, 10, 0));
        bx3Var.d = new ImageView(context);
        int i2 = bx3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) bx3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], n0f.o(-1, -2));
                i++;
            }
            linearLayout.addView(bx3Var.d, n0f.r(218, 160, 17));
            bx3Var.d.setImageResource(2131231008);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) bx3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], n0f.o(160, -2));
                i++;
            }
            linearLayout.addView(bx3Var.d, n0f.r(160, 160, 17));
            bx3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = svb.X0(context, 2131231236, svb.b7);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        af0 af0Var = this.a;
        if (af0Var != null) {
            af0Var.dispose();
            this.a = null;
        }
        af0 af0Var2 = this.b;
        if (af0Var2 != null) {
            af0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
