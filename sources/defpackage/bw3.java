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
public final class bw3 extends FrameLayout {
    public he0 a;
    public he0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final cw3 r;

    public bw3(cw3 cw3Var, Context context) {
        super(context);
        this.r = cw3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, gl.M(24.0f), 0, gl.M(24.0f));
        LinearLayout i2 = mm9.i(context, 1);
        addView(i2, uxe.e(-2, -2, 17));
        rl1 rl1Var = new rl1(context);
        rl1Var.setCustomText(ve6.M0(2131742419, null));
        i2.addView(rl1Var, uxe.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232887);
        i2.addView(linearLayout, uxe.t(-2, -2, 17, 10, 0, 10, 0));
        cw3Var.d = new ImageView(context);
        int i3 = cw3Var.x;
        if (i3 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) cw3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], uxe.o(-1, -2));
                i++;
            }
            linearLayout.addView(cw3Var.d, uxe.r(218, 160, 17));
            cw3Var.d.setImageResource(2131231008);
        } else if (i3 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) cw3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], uxe.o(160, -2));
                i++;
            }
            linearLayout.addView(cw3Var.d, uxe.r(160, 160, 17));
            cw3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = ctb.W0(context, 2131231236, ctb.b7);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        he0 he0Var = this.a;
        if (he0Var != null) {
            he0Var.dispose();
            this.a = null;
        }
        he0 he0Var2 = this.b;
        if (he0Var2 != null) {
            he0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
