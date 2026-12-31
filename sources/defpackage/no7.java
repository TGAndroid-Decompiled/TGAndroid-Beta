package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class no7 extends sy0 {
    public final tr1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    public no7(Context context, wue wueVar, View... viewArr) {
        super(1, wueVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        lo7 lo7Var = new lo7(this, context);
        this.b = lo7Var;
        tr1 tr1Var = new tr1((byte) 4, context, this);
        this.k1 = tr1Var;
        int i = this.v0;
        tr1Var.setPadding(i, 0, i, pm.n);
        lo7Var.addView(tr1Var, g2i.e(-1, -1, 119));
    }

    public final void A0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, g2i.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, g2i.e(-1, -2, 80));
        tr1 tr1Var = this.k1;
        int i = this.v0;
        tr1Var.setPadding(i, 0, i, 0);
        ((lo7) this.b).requestLayout();
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        tr1 tr1Var = this.k1;
        if (tr1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : tr1Var.getViewPages()) {
            if (view != null) {
                pm.x1(view);
            }
        }
        tr1Var.C(tr1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new vm2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(mo7 mo7Var) {
        this.l1.add(mo7Var);
        if (this.m1) {
            tr1 tr1Var = this.k1;
            tr1Var.B(false);
            tr1Var.l(false);
        }
    }

    @Override
    public final boolean z() {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void z0(int i) {
        this.o1 = Integer.valueOf(i);
        o0(i);
        E(i);
        ((lo7) this.b).invalidate();
    }
}
