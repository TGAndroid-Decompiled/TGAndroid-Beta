package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class vtc extends j11 {
    public static final int W1 = 0;
    public final long R1;
    public final ot9 S1;
    public final utc T1;
    public final utc U1;
    public zb V1;

    public vtc(Activity activity, int i, long j, ot9 ot9Var, z6c z6cVar) {
        super(2, z6cVar, (Context) activity, false);
        utc utcVar = new utc(this, true);
        this.T1 = utcVar;
        this.U1 = new utc(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = ot9Var;
        E();
        float f = this.v0 / cn.p;
        this.n1.z().a(1, 2131232111).setContentDescription(uo6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new y39(this, (byte) 25));
        wh5 wh5Var = new wh5(3);
        wh5Var.O = new vt0(this, (byte) 20);
        this.m1.setLayoutManager(wh5Var);
        this.m1.setPadding(cn.M(8.0f) + this.v0, 0, cn.M(8.0f) + this.v0, cn.M(80.0f));
        this.m1.setItemSelectorColorProvider(new qac((byte) 16));
        this.m1.setOnItemClickListener(new p0c(this, (byte) 15));
        this.m1.l(new wbb(this, (byte) 10));
        FrameLayout frameLayout = new FrameLayout(activity);
        f8c.h(d7c.b5, z6cVar, frameLayout);
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.i(uo6.M0(2131747396, null), false, true);
        d81Var.setOnClickListener(new wmc(this, (byte) 2));
        float f2 = f + 16.0f;
        frameLayout.addView(d81Var, eff.d(-1, 48.0f, 119, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, eff.e(-1, -2, 87));
        this.V1.O(false);
        utcVar.a();
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        zb zbVar = new zb(this, un9Var, getContext(), this.a, new aib(this, (byte) 12), this.K0, (byte) 6);
        this.V1 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131749253, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            un9 un9Var = this.m1;
            if (i < un9Var.getChildCount()) {
                if (un9Var.getChildAt(i) instanceof nt4) {
                    utc utcVar = this.T1;
                    if (utcVar.e) {
                        utcVar = this.U1;
                    }
                    utcVar.a();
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
        utc utcVar = this.T1;
        if (utcVar.f >= 0) {
            ConnectionsManager.getInstance(utcVar.g.a).cancelRequest(utcVar.f, true);
            utcVar.f = -1;
        }
        utc utcVar2 = this.U1;
        if (utcVar2.f >= 0) {
            ConnectionsManager.getInstance(utcVar2.g.a).cancelRequest(utcVar2.f, true);
            utcVar2.f = -1;
        }
        super.dismiss();
    }
}
