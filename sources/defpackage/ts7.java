package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class ts7 extends dz0 {
    public final os1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    public ts7(Context context, ule uleVar, View... viewArr) {
        super(1, uleVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        rs7 rs7Var = new rs7(this, context);
        this.b = rs7Var;
        os1 os1Var = new os1((byte) 4, context, this);
        this.k1 = os1Var;
        int i = this.v0;
        os1Var.setPadding(i, 0, i, nm.n);
        rs7Var.addView(os1Var, euh.e(-1, -1, 119));
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        p0(i);
        E(i);
        ((rs7) this.b).invalidate();
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void B0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, euh.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, euh.e(-1, -2, 80));
        os1 os1Var = this.k1;
        int i = this.v0;
        os1Var.setPadding(i, 0, i, 0);
        ((rs7) this.b).requestLayout();
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        os1 os1Var = this.k1;
        if (os1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : os1Var.getViewPages()) {
            if (view != null) {
                nm.x1(view);
            }
        }
        os1Var.E(os1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new jo2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            u0(num.intValue());
        }
    }

    @Override
    public final boolean z() {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    public final void z0(ss7 ss7Var) {
        this.l1.add(ss7Var);
        if (this.m1) {
            os1 os1Var = this.k1;
            os1Var.D(false);
            os1Var.n(false);
        }
    }
}
