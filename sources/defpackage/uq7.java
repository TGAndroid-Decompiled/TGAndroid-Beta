package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class uq7 extends vy0 {
    public final ts1 h1;
    public final ArrayList i1;
    public boolean j1;
    public FrameLayout k1;
    public Integer l1;

    public uq7(Context context, iwb iwbVar, View... viewArr) {
        super(1, iwbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        sq7 sq7Var = new sq7(this, context);
        this.b = sq7Var;
        ts1 ts1Var = new ts1((byte) 3, context, this);
        this.h1 = ts1Var;
        int i = this.s0;
        ts1Var.setPadding(i, 0, i, bm.n);
        sq7Var.addView(ts1Var, k1f.e(-1, -1, 119));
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
            this.b.addView(this.k1, k1f.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.k1.addView(linearLayout, k1f.e(-1, -2, 80));
        ts1 ts1Var = this.h1;
        int i = this.s0;
        ts1Var.setPadding(i, 0, i, 0);
        ((sq7) this.b).requestLayout();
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
        ts1 ts1Var = this.h1;
        if (ts1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : ts1Var.getViewPages()) {
            if (view != null) {
                bm.w1(view);
            }
        }
        ts1Var.E(ts1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.j1) {
            this.j1 = true;
            this.h1.setAdapter(new mo2(this, (byte) 3));
        }
        super.show();
        Integer num = this.l1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(tq7 tq7Var) {
        this.i1.add(tq7Var);
        if (this.j1) {
            ts1 ts1Var = this.h1;
            ts1Var.D(false);
            ts1Var.l(false);
        }
    }

    public final void z0(int i) {
        this.l1 = Integer.valueOf(i);
        o0(i);
        H(i);
        ((sq7) this.b).invalidate();
    }
}
