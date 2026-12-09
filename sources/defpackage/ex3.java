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
public final class ex3 extends FrameLayout {
    public ff0 a;
    public ff0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final fx3 r;

    public ex3(fx3 fx3Var, Context context) {
        super(context);
        this.r = fx3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, bm.M(24.0f), 0, bm.M(24.0f));
        LinearLayout j = op9.j(context, 1);
        addView(j, k1f.e(-2, -2, 17));
        pm1 pm1Var = new pm1(context);
        pm1Var.setCustomText(kh6.M0(2131742360, null));
        j.addView(pm1Var, k1f.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232895);
        j.addView(linearLayout, k1f.t(-2, -2, 17, 10, 0, 10, 0));
        fx3Var.d = new ImageView(context);
        int i2 = fx3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) fx3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], k1f.o(-1, -2));
                i++;
            }
            linearLayout.addView(fx3Var.d, k1f.r(218, 160, 17));
            fx3Var.d.setImageResource(2131231008);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) fx3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], k1f.o(160, -2));
                i++;
            }
            linearLayout.addView(fx3Var.d, k1f.r(160, 160, 17));
            fx3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = nwb.X0(context, 2131231236, nwb.b7);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ff0 ff0Var = this.a;
        if (ff0Var != null) {
            ff0Var.dispose();
            this.a = null;
        }
        ff0 ff0Var2 = this.b;
        if (ff0Var2 != null) {
            ff0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex3.onDraw(android.graphics.Canvas):void");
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
