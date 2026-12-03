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
public final class uw3 extends FrameLayout {
    public ue0 a;
    public ue0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final vw3 r;

    public uw3(vw3 vw3Var, Context context) {
        super(context);
        this.r = vw3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, ol.M(24.0f), 0, ol.M(24.0f));
        LinearLayout j = cn9.j(context, 1);
        addView(j, sye.e(-2, -2, 17));
        em1 em1Var = new em1(context);
        em1Var.setCustomText(of6.M0(2131742413, null));
        j.addView(em1Var, sye.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232888);
        j.addView(linearLayout, sye.t(-2, -2, 17, 10, 0, 10, 0));
        vw3Var.d = new ImageView(context);
        int i2 = vw3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) vw3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], sye.o(-1, -2));
                i++;
            }
            linearLayout.addView(vw3Var.d, sye.r(218, 160, 17));
            vw3Var.d.setImageResource(2131231008);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) vw3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], sye.o(160, -2));
                i++;
            }
            linearLayout.addView(vw3Var.d, sye.r(160, 160, 17));
            vw3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = wtb.W0(context, 2131231236, wtb.b7);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ue0 ue0Var = this.a;
        if (ue0Var != null) {
            ue0Var.dispose();
            this.a = null;
        }
        ue0 ue0Var2 = this.b;
        if (ue0Var2 != null) {
            ue0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
