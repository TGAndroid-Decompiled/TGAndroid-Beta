package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class fo7 extends yx0 {
    public final vr1 h1;
    public final ArrayList i1;
    public boolean j1;
    public FrameLayout k1;
    public Integer l1;

    public fo7(Context context, ysb ysbVar, View... viewArr) {
        super(1, ysbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        do7 do7Var = new do7(this, context);
        this.b = do7Var;
        vr1 vr1Var = new vr1((byte) 3, context, this);
        this.h1 = vr1Var;
        int i = this.s0;
        vr1Var.setPadding(i, 0, i, gl.n);
        do7Var.addView(vr1Var, uxe.e(-1, -1, 119));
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
            this.b.addView(this.k1, uxe.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.k1.addView(linearLayout, uxe.e(-1, -2, 80));
        vr1 vr1Var = this.h1;
        int i = this.s0;
        vr1Var.setPadding(i, 0, i, 0);
        ((do7) this.b).requestLayout();
    }

    @Override
    public final boolean E(MotionEvent motionEvent) {
        if (this.h1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        vr1 vr1Var = this.h1;
        if (vr1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : vr1Var.getViewPages()) {
            if (view != null) {
                gl.u1(view);
            }
        }
        vr1Var.E(vr1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.j1) {
            this.j1 = true;
            this.h1.setAdapter(new pn2(this, (byte) 3));
        }
        super.show();
        Integer num = this.l1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(eo7 eo7Var) {
        this.i1.add(eo7Var);
        if (this.j1) {
            vr1 vr1Var = this.h1;
            vr1Var.D(false);
            vr1Var.l(false);
        }
    }

    public final void z0(int i) {
        this.l1 = Integer.valueOf(i);
        o0(i);
        H(i);
        ((do7) this.b).invalidate();
    }
}
