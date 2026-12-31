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
public final class qw3 extends FrameLayout {
    public pf0 a;
    public pf0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final rw3 r;

    public qw3(rw3 rw3Var, Context context) {
        super(context);
        this.r = rw3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, pm.M(24.0f), 0, pm.M(24.0f));
        LinearLayout j = dd8.j(context, 1);
        addView(j, g2i.e(-2, -2, 17));
        wl1 wl1Var = new wl1(context);
        wl1Var.setCustomText(rf6.M0(2131742178, null));
        j.addView(wl1Var, g2i.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232901);
        j.addView(linearLayout, g2i.t(-2, -2, 17, 10, 0, 10, 0));
        rw3Var.d = new ImageView(context);
        int i2 = rw3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) rw3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], g2i.o(-1, -2));
                i++;
            }
            linearLayout.addView(rw3Var.d, g2i.r(218, 160, 17));
            rw3Var.d.setImageResource(2131231009);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) rw3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], g2i.o(160, -2));
                i++;
            }
            linearLayout.addView(rw3Var.d, g2i.r(160, 160, 17));
            rw3Var.d.setImageResource(2131231037);
        }
        a();
        this.e = ave.Y0(context, 2131231239, ave.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pf0 pf0Var = this.a;
        if (pf0Var != null) {
            pf0Var.dispose();
            this.a = null;
        }
        pf0 pf0Var2 = this.b;
        if (pf0Var2 != null) {
            pf0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
