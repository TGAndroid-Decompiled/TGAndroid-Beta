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
public final class ux3 extends FrameLayout {
    public gf0 a;
    public gf0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final vx3 r;

    public ux3(vx3 vx3Var, Context context) {
        super(context);
        this.r = vx3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, bm.M(24.0f), 0, bm.M(24.0f));
        LinearLayout i2 = nu9.i(context, 1);
        addView(i2, n6f.e(-2, -2, 17));
        im1 im1Var = new im1(context);
        im1Var.setCustomText(wi6.M0(2131742243, null));
        i2.addView(im1Var, n6f.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232899);
        i2.addView(linearLayout, n6f.t(-2, -2, 17, 10, 0, 10, 0));
        vx3Var.d = new ImageView(context);
        int i3 = vx3Var.x;
        if (i3 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) vx3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], n6f.o(-1, -2));
                i++;
            }
            linearLayout.addView(vx3Var.d, n6f.r(218, 160, 17));
            vx3Var.d.setImageResource(2131231008);
        } else if (i3 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) vx3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], n6f.o(160, -2));
                i++;
            }
            linearLayout.addView(vx3Var.d, n6f.r(160, 160, 17));
            vx3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = p0c.X0(context, 2131231238, p0c.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gf0 gf0Var = this.a;
        if (gf0Var != null) {
            gf0Var.dispose();
            this.a = null;
        }
        gf0 gf0Var2 = this.b;
        if (gf0Var2 != null) {
            gf0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
