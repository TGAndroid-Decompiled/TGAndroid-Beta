package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class ugf extends sz0 {
    public static final int W1 = 0;
    public final long R1;
    public final kh9 S1;
    public final h01 T1;
    public final h01 U1;
    public zb V1;

    public ugf(Activity activity, int i, long j, kh9 kh9Var, wue wueVar) {
        super(2, wueVar, (Context) activity, false);
        h01 h01Var = new h01(this, true);
        this.T1 = h01Var;
        this.U1 = new h01(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = kh9Var;
        D();
        this.B1 = pm.M(6.0f);
        this.C1 = pm.M(-18.0f);
        float f = this.v0 / pm.p;
        this.n1.y().a(1, 2131232111).setContentDescription(rf6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new u4f(this, (byte) 5));
        va5 va5Var = new va5(3);
        va5Var.O = new rv(this, (byte) 24);
        this.m1.setLayoutManager(va5Var);
        this.m1.setPadding(pm.M(8.0f) + this.v0, 0, pm.M(8.0f) + this.v0, pm.M(80.0f));
        this.m1.setItemSelectorColorProvider(new v8f((byte) 14));
        this.m1.setOnItemClickListener(new i9b(this, (byte) 21));
        this.m1.l(new pma(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(activity);
        bwe.h(ave.b5, wueVar, frameLayout);
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        k61Var.i(rf6.M0(2131747363, null), false, true);
        k61Var.setOnClickListener(new p4f(this, (byte) 3));
        float f2 = f + 14.0f;
        frameLayout.addView(k61Var, g2i.d(-1, 48.0f, 119, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, g2i.e(-1, -2, 87));
        this.V1.O(false);
        h01Var.a();
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        zb zbVar = new zb(this, rb9Var, getContext(), this.a, new j2b(this, (byte) 12), this.K0, (byte) 7);
        this.V1 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131749253, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i < rb9Var.getChildCount()) {
                if (rb9Var.getChildAt(i) instanceof zm4) {
                    h01 h01Var = this.T1;
                    if (h01Var.c) {
                        h01Var = this.U1;
                    }
                    h01Var.a();
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void dismiss() {
        h01 h01Var = this.T1;
        if (h01Var.d >= 0) {
            ConnectionsManager.getInstance(((ugf) h01Var.g).a).cancelRequest(h01Var.d, true);
            h01Var.d = -1;
        }
        h01 h01Var2 = this.U1;
        if (h01Var2.d >= 0) {
            ConnectionsManager.getInstance(((ugf) h01Var2.g).a).cancelRequest(h01Var2.d, true);
            h01Var2.d = -1;
        }
        super.dismiss();
    }
}
