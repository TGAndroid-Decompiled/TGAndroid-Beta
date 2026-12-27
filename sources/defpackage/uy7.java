package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class uy7 extends d01 {
    public final zt1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    public uy7(Context context, krd krdVar, View... viewArr) {
        super(1, krdVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        sy7 sy7Var = new sy7(this, context);
        this.b = sy7Var;
        zt1 zt1Var = new zt1((byte) 3, context, this);
        this.k1 = zt1Var;
        int i = this.v0;
        zt1Var.setPadding(i, 0, i, an.n);
        sy7Var.addView(zt1Var, tzg.e(-1, -1, 119));
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        p0(i);
        E(i);
        ((sy7) this.b).invalidate();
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
            this.b.addView(this.n1, tzg.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, tzg.e(-1, -2, 80));
        zt1 zt1Var = this.k1;
        int i = this.v0;
        zt1Var.setPadding(i, 0, i, 0);
        ((sy7) this.b).requestLayout();
    }

    @Override
    public final void onBackPressed() {
        View[] viewPages;
        zt1 zt1Var = this.k1;
        if (zt1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : zt1Var.getViewPages()) {
            if (view != null) {
                an.x1(view);
            }
        }
        zt1Var.E(zt1Var.getCurrentPosition() - 1);
    }

    @Override
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new xq2(this, (byte) 3));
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

    public final void z0(ty7 ty7Var) {
        this.l1.add(ty7Var);
        if (this.m1) {
            zt1 zt1Var = this.k1;
            zt1Var.D(false);
            zt1Var.m(false);
        }
    }
}
