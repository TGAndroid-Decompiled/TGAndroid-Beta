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
public final class i14 extends FrameLayout {
    public og0 a;
    public og0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final j14 r;

    public i14(j14 j14Var, Context context) {
        super(context);
        this.r = j14Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, an.M(24.0f), 0, an.M(24.0f));
        LinearLayout j = de9.j(context, 1);
        addView(j, tzg.e(-2, -2, 17));
        zn1 zn1Var = new zn1(context);
        zn1Var.setCustomText(qo6.M0(2131742215, null));
        j.addView(zn1Var, tzg.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232901);
        j.addView(linearLayout, tzg.t(-2, -2, 17, 10, 0, 10, 0));
        j14Var.d = new ImageView(context);
        int i2 = j14Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) j14Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], tzg.o(-1, -2));
                i++;
            }
            linearLayout.addView(j14Var.d, tzg.r(218, 160, 17));
            j14Var.d.setImageResource(2131231009);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) j14Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], tzg.o(160, -2));
                i++;
            }
            linearLayout.addView(j14Var.d, tzg.r(160, 160, 17));
            j14Var.d.setImageResource(2131231037);
        }
        a();
        this.e = ord.Y0(context, 2131231239, ord.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i14.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        og0 og0Var = this.a;
        if (og0Var != null) {
            og0Var.dispose();
            this.a = null;
        }
        og0 og0Var2 = this.b;
        if (og0Var2 != null) {
            og0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i14.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
