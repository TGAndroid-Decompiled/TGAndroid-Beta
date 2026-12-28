package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class a5f extends d01 {
    public static final int W1 = 0;
    public final long R1;
    public final dl9 S1;
    public final z4f T1;
    public final z4f U1;
    public xb V1;

    public a5f(Activity activity, int i, long j, dl9 dl9Var, wie wieVar) {
        super(2, wieVar, (Context) activity, false);
        z4f z4fVar = new z4f(this, true);
        this.T1 = z4fVar;
        this.U1 = new z4f(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = dl9Var;
        D();
        this.B1 = nm.M(6.0f);
        this.C1 = nm.M(-18.0f);
        float f = this.v0 / nm.p;
        this.n1.y().a(1, 2131232111).setContentDescription(ki6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new y4f(this, (byte) 0));
        nd5 nd5Var = new nd5(3);
        nd5Var.O = new ts0(this, (byte) 22);
        this.m1.setLayoutManager(nd5Var);
        this.m1.setPadding(nm.M(8.0f) + this.v0, 0, nm.M(8.0f) + this.v0, nm.M(80.0f));
        this.m1.setItemSelectorColorProvider(new wte((byte) 13));
        this.m1.setOnItemClickListener(new uce(this, (byte) 15));
        this.m1.l(new hsa(this, (byte) 16));
        FrameLayout frameLayout = new FrameLayout(activity);
        cke.h(aje.b5, wieVar, frameLayout);
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        v61Var.i(ki6.M0(2131747396, null), false, true);
        v61Var.setOnClickListener(new kye(this, (byte) 2));
        float f2 = f + 14.0f;
        frameLayout.addView(v61Var, nqh.d(-1, 48.0f, 119, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, nqh.e(-1, -2, 87));
        this.V1.O(false);
        z4fVar.a();
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        xb xbVar = new xb(this, kf9Var, getContext(), this.a, new o7b(this, (byte) 12), this.K0, (byte) 7);
        this.V1 = xbVar;
        return xbVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131749253, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i < kf9Var.getChildCount()) {
                if (kf9Var.getChildAt(i) instanceof kp4) {
                    z4f z4fVar = this.T1;
                    if (z4fVar.e) {
                        z4fVar = this.U1;
                    }
                    z4fVar.a();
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
        z4f z4fVar = this.T1;
        if (z4fVar.f >= 0) {
            ConnectionsManager.getInstance(z4fVar.g.a).cancelRequest(z4fVar.f, true);
            z4fVar.f = -1;
        }
        z4f z4fVar2 = this.U1;
        if (z4fVar2.f >= 0) {
            ConnectionsManager.getInstance(z4fVar2.g.a).cancelRequest(z4fVar2.f, true);
            z4fVar2.f = -1;
        }
        super.dismiss();
    }
}
