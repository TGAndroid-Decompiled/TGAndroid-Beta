package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class mx7 extends jz0 {
    public final jt1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    public mx7(Context context, f6c f6cVar, View... viewArr) {
        super(1, f6cVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        kx7 kx7Var = new kx7(this, context);
        this.b = kx7Var;
        jt1 jt1Var = new jt1((byte) 3, context, this);
        this.k1 = jt1Var;
        int i = this.v0;
        jt1Var.setPadding(i, 0, i, cm.n);
        kx7Var.addView(jt1Var, zdf.e(-1, -1, 119));
    }

    public final void A0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, zdf.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, zdf.e(-1, -2, 80));
        jt1 jt1Var = this.k1;
        int i = this.v0;
        jt1Var.setPadding(i, 0, i, 0);
        ((kx7) this.b).requestLayout();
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
        jt1 jt1Var = this.k1;
        if (jt1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : jt1Var.getViewPages()) {
            if (view != null) {
                cm.w1(view);
            }
        }
        jt1Var.E(jt1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new cq2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            s0(num.intValue());
        }
    }

    public final void x0(lx7 lx7Var) {
        this.l1.add(lx7Var);
        if (this.m1) {
            jt1 jt1Var = this.k1;
            jt1Var.D(false);
            jt1Var.o(false);
        }
    }

    public final void y0(int i) {
        this.o1 = Integer.valueOf(i);
        n0(i);
        E(i);
        ((kx7) this.b).invalidate();
    }

    @Override
    public final boolean z() {
        if (this.k1.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }
}
