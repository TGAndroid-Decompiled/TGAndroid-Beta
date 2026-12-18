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
public final class g04 extends FrameLayout {
    public rf0 a;
    public rf0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final h04 r;

    public g04(h04 h04Var, Context context) {
        super(context);
        this.r = h04Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, cm.M(24.0f), 0, cm.M(24.0f));
        LinearLayout k = le9.k(context, 1);
        addView(k, zdf.e(-2, -2, 17));
        hn1 hn1Var = new hn1(context);
        hn1Var.setCustomText(on6.M0(2131742288, null));
        k.addView(hn1Var, zdf.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232899);
        k.addView(linearLayout, zdf.t(-2, -2, 17, 10, 0, 10, 0));
        h04Var.d = new ImageView(context);
        int i2 = h04Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) h04Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], zdf.o(-1, -2));
                i++;
            }
            linearLayout.addView(h04Var.d, zdf.r(218, 160, 17));
            h04Var.d.setImageResource(2131231008);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) h04Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], zdf.o(160, -2));
                i++;
            }
            linearLayout.addView(h04Var.d, zdf.r(160, 160, 17));
            h04Var.d.setImageResource(2131231036);
        }
        a();
        this.e = j6c.W0(context, 2131231238, j6c.V6);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g04.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rf0 rf0Var = this.a;
        if (rf0Var != null) {
            rf0Var.dispose();
            this.a = null;
        }
        rf0 rf0Var2 = this.b;
        if (rf0Var2 != null) {
            rf0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g04.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
