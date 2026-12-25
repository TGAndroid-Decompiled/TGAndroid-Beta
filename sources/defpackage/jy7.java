package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class jy7 extends h01 {
    public final eu1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    public jy7(Context context, z6c z6cVar, View... viewArr) {
        super(1, z6cVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        hy7 hy7Var = new hy7(this, context);
        this.b = hy7Var;
        eu1 eu1Var = new eu1((byte) 3, context, this);
        this.k1 = eu1Var;
        int i = this.v0;
        eu1Var.setPadding(i, 0, i, cn.n);
        hy7Var.addView(eu1Var, eff.e(-1, -1, 119));
    }

    @Override
    public final boolean A() {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        o0(i);
        F(i);
        ((hy7) this.b).invalidate();
    }

    public final void B0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, eff.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, eff.e(-1, -2, 80));
        eu1 eu1Var = this.k1;
        int i = this.v0;
        eu1Var.setPadding(i, 0, i, 0);
        ((hy7) this.b).requestLayout();
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        eu1 eu1Var = this.k1;
        if (eu1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : eu1Var.getViewPages()) {
            if (view != null) {
                cn.x1(view);
            }
        }
        eu1Var.E(eu1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new dr2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void z0(iy7 iy7Var) {
        this.l1.add(iy7Var);
        if (this.m1) {
            eu1 eu1Var = this.k1;
            eu1Var.D(false);
            eu1Var.n(false);
        }
    }
}
