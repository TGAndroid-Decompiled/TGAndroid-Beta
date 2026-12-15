package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class jr7 extends vy0 {
    public final rs1 h1;
    public final ArrayList i1;
    public boolean j1;
    public FrameLayout k1;
    public Integer l1;

    public jr7(Context context, cyb cybVar, View... viewArr) {
        super(1, cybVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        hr7 hr7Var = new hr7(this, context);
        this.b = hr7Var;
        rs1 rs1Var = new rs1((byte) 3, context, this);
        this.h1 = rs1Var;
        int i = this.s0;
        rs1Var.setPadding(i, 0, i, bm.n);
        hr7Var.addView(rs1Var, l3f.e(-1, -1, 119));
    }

    @Override
    public final boolean A() {
        if (this.h1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void A0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.k1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.k1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.k1.setClipToPadding(false);
            this.b.addView(this.k1, l3f.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.k1.addView(linearLayout, l3f.e(-1, -2, 80));
        rs1 rs1Var = this.h1;
        int i = this.s0;
        rs1Var.setPadding(i, 0, i, 0);
        ((hr7) this.b).requestLayout();
    }

    @Override
    public final boolean D(MotionEvent motionEvent) {
        if (this.h1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        rs1 rs1Var = this.h1;
        if (rs1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : rs1Var.getViewPages()) {
            if (view != null) {
                bm.w1(view);
            }
        }
        rs1Var.E(rs1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.j1) {
            this.j1 = true;
            this.h1.setAdapter(new yo2(this, (byte) 3));
        }
        super.show();
        Integer num = this.l1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(ir7 ir7Var) {
        this.i1.add(ir7Var);
        if (this.j1) {
            rs1 rs1Var = this.h1;
            rs1Var.D(false);
            rs1Var.m(false);
        }
    }

    public final void z0(int i) {
        this.l1 = Integer.valueOf(i);
        o0(i);
        H(i);
        ((hr7) this.b).invalidate();
    }
}
