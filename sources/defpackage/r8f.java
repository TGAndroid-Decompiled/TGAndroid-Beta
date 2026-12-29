package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class r8f extends d01 {
    public static final int W1 = 0;
    public final long R1;
    public final xm9 S1;
    public final q8f T1;
    public final q8f U1;
    public xb V1;

    public r8f(Activity activity, int i, long j, xm9 xm9Var, ule uleVar) {
        super(2, uleVar, (Context) activity, false);
        q8f q8fVar = new q8f(this, true);
        this.T1 = q8fVar;
        this.U1 = new q8f(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = xm9Var;
        D();
        this.B1 = nm.M(6.0f);
        this.C1 = nm.M(-18.0f);
        float f = this.v0 / nm.p;
        this.n1.y().a(1, 2131232111).setContentDescription(fj6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new h8f(this, (byte) 1));
        pd5 pd5Var = new pd5(3);
        pd5Var.O = new ts0(this, (byte) 22);
        this.m1.setLayoutManager(pd5Var);
        this.m1.setPadding(nm.M(8.0f) + this.v0, 0, nm.M(8.0f) + this.v0, nm.M(80.0f));
        this.m1.setItemSelectorColorProvider(new cze((byte) 16));
        this.m1.setOnItemClickListener(new tlb(this, (byte) 20));
        this.m1.l(new aua(this, (byte) 16));
        FrameLayout frameLayout = new FrameLayout(activity);
        ane.h(yle.b5, uleVar, frameLayout);
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131747363, null), false, true);
        w61Var.setOnClickListener(new tve(this, (byte) 3));
        float f2 = f + 14.0f;
        frameLayout.addView(w61Var, euh.d(-1, 48.0f, 119, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, euh.e(-1, -2, 87));
        this.V1.O(false);
        q8fVar.a();
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        xb xbVar = new xb(this, ch9Var, getContext(), this.a, new h9b(this, (byte) 12), this.K0, (byte) 7);
        this.V1 = xbVar;
        return xbVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131749253, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i < ch9Var.getChildCount()) {
                if (ch9Var.getChildAt(i) instanceof lp4) {
                    q8f q8fVar = this.T1;
                    if (q8fVar.e) {
                        q8fVar = this.U1;
                    }
                    q8fVar.a();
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
        q8f q8fVar = this.T1;
        if (q8fVar.f >= 0) {
            ConnectionsManager.getInstance(q8fVar.g.a).cancelRequest(q8fVar.f, true);
            q8fVar.f = -1;
        }
        q8f q8fVar2 = this.U1;
        if (q8fVar2.f >= 0) {
            ConnectionsManager.getInstance(q8fVar2.g.a).cancelRequest(q8fVar2.f, true);
            q8fVar2.f = -1;
        }
        super.dismiss();
    }
}
