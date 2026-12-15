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
public final class tx3 extends FrameLayout {
    public gf0 a;
    public gf0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final ux3 r;

    public tx3(ux3 ux3Var, Context context) {
        super(context);
        this.r = ux3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, bm.M(24.0f), 0, bm.M(24.0f));
        LinearLayout i2 = ss9.i(context, 1);
        addView(i2, l3f.e(-2, -2, 17));
        lm1 lm1Var = new lm1(context);
        lm1Var.setCustomText(ki6.M0(2131742326, null));
        i2.addView(lm1Var, l3f.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232895);
        i2.addView(linearLayout, l3f.t(-2, -2, 17, 10, 0, 10, 0));
        ux3Var.d = new ImageView(context);
        int i3 = ux3Var.x;
        if (i3 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) ux3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], l3f.o(-1, -2));
                i++;
            }
            linearLayout.addView(ux3Var.d, l3f.r(218, 160, 17));
            ux3Var.d.setImageResource(2131231008);
        } else if (i3 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) ux3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], l3f.o(160, -2));
                i++;
            }
            linearLayout.addView(ux3Var.d, l3f.r(160, 160, 17));
            ux3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = gyb.W0(context, 2131231236, gyb.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx3.a():void");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx3.onDraw(android.graphics.Canvas):void");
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
