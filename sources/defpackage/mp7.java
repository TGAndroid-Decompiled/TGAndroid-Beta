package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class mp7 extends qy0 {
    public final os1 h1;
    public final ArrayList i1;
    public boolean j1;
    public FrameLayout k1;
    public Integer l1;

    public mp7(Context context, nvb nvbVar, View... viewArr) {
        super(1, nvbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        kp7 kp7Var = new kp7(this, context);
        this.b = kp7Var;
        os1 os1Var = new os1((byte) 3, context, this);
        this.h1 = os1Var;
        int i = this.s0;
        os1Var.setPadding(i, 0, i, ul.n);
        kp7Var.addView(os1Var, n0f.e(-1, -1, 119));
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
            this.b.addView(this.k1, n0f.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.k1.addView(linearLayout, n0f.e(-1, -2, 80));
        os1 os1Var = this.h1;
        int i = this.s0;
        os1Var.setPadding(i, 0, i, 0);
        ((kp7) this.b).requestLayout();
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
        os1 os1Var = this.h1;
        if (os1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : os1Var.getViewPages()) {
            if (view != null) {
                ul.v1(view);
            }
        }
        os1Var.E(os1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.j1) {
            this.j1 = true;
            this.h1.setAdapter(new ho2(this, (byte) 3));
        }
        super.show();
        Integer num = this.l1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(lp7 lp7Var) {
        this.i1.add(lp7Var);
        if (this.j1) {
            os1 os1Var = this.h1;
            os1Var.D(false);
            os1Var.l(false);
        }
    }

    public final void z0(int i) {
        this.l1 = Integer.valueOf(i);
        o0(i);
        G(i);
        ((kp7) this.b).invalidate();
    }
}
