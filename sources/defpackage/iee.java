package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class iee extends e11 {
    public static final int W1 = 0;
    public final long R1;
    public final ju9 S1;
    public final hee T1;
    public final hee U1;
    public zb V1;

    public iee(Activity activity, int i, long j, ju9 ju9Var, krd krdVar) {
        super(2, krdVar, (Context) activity, false);
        hee heeVar = new hee(this, true);
        this.T1 = heeVar;
        this.U1 = new hee(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = ju9Var;
        D();
        this.B1 = an.M(6.0f);
        this.C1 = an.M(-18.0f);
        float f = this.v0 / an.p;
        this.n1.y().a(1, 2131232111).setContentDescription(qo6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new q49(this, (byte) 26));
        rh5 rh5Var = new rh5(3);
        rh5Var.O = new rt0(this, (byte) 20);
        this.m1.setLayoutManager(rh5Var);
        this.m1.setPadding(an.M(8.0f) + this.v0, 0, an.M(8.0f) + this.v0, an.M(80.0f));
        this.m1.setItemSelectorColorProvider(new zwd((byte) 14));
        this.m1.setOnItemClickListener(new ryb(this, (byte) 17));
        this.m1.l(new ncb(this, (byte) 10));
        FrameLayout frameLayout = new FrameLayout(activity);
        qsd.h(ord.b5, krdVar, frameLayout);
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        z71Var.i(qo6.M0(2131747396, null), false, true);
        z71Var.setOnClickListener(new i7e(this, (byte) 2));
        float f2 = f + 14.0f;
        frameLayout.addView(z71Var, tzg.d(-1, 48.0f, 119, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, tzg.e(-1, -2, 87));
        this.V1.O(false);
        heeVar.a();
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        zb zbVar = new zb(this, oo9Var, getContext(), this.a, new sib(this, (byte) 12), this.K0, (byte) 6);
        this.V1 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131749253, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i < oo9Var.getChildCount()) {
                if (oo9Var.getChildAt(i) instanceof it4) {
                    hee heeVar = this.T1;
                    if (heeVar.e) {
                        heeVar = this.U1;
                    }
                    heeVar.a();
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
        hee heeVar = this.T1;
        if (heeVar.f >= 0) {
            ConnectionsManager.getInstance(heeVar.g.a).cancelRequest(heeVar.f, true);
            heeVar.f = -1;
        }
        hee heeVar2 = this.U1;
        if (heeVar2.f >= 0) {
            ConnectionsManager.getInstance(heeVar2.g.a).cancelRequest(heeVar2.f, true);
            heeVar2.f = -1;
        }
        super.dismiss();
    }
}
