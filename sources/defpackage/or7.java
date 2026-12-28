package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class or7 extends dz0 {
    public final ms1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    public or7(Context context, wie wieVar, View... viewArr) {
        super(1, wieVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        mr7 mr7Var = new mr7(this, context);
        this.b = mr7Var;
        ms1 ms1Var = new ms1((byte) 4, context, this);
        this.k1 = ms1Var;
        int i = this.v0;
        ms1Var.setPadding(i, 0, i, nm.n);
        mr7Var.addView(ms1Var, nqh.e(-1, -1, 119));
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        p0(i);
        E(i);
        ((mr7) this.b).invalidate();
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
            this.b.addView(this.n1, nqh.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, nqh.e(-1, -2, 80));
        ms1 ms1Var = this.k1;
        int i = this.v0;
        ms1Var.setPadding(i, 0, i, 0);
        ((mr7) this.b).requestLayout();
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        ms1 ms1Var = this.k1;
        if (ms1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : ms1Var.getViewPages()) {
            if (view != null) {
                nm.x1(view);
            }
        }
        ms1Var.E(ms1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new io2(this, (byte) 3));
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

    public final void z0(nr7 nr7Var) {
        this.l1.add(nr7Var);
        if (this.m1) {
            ms1 ms1Var = this.k1;
            ms1Var.D(false);
            ms1Var.n(false);
        }
    }
}
