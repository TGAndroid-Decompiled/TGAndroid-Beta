package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class onb extends e implements zu7 {
    public final long a;
    public oe0 b;
    public gic c;

    public onb(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, bic bicVar) {
        ru0 e = tu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = uh1.b;
            sgc L = sgc.L(uh1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.p(29));
        }
    }

    public final void a0(sgc sgcVar) {
        Object obj = sgcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            yh1.J0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        oe0 oe0Var = new oe0(false);
        this.b = oe0Var;
        aVar.setBackButtonDrawable(oe0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 18));
        lxb.h(nwb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = nwb.G6;
        lxb.l(aVar2, 1, i, null);
        lxb.b(this.actionBar, i, null, true);
        lxb.l(this.actionBar, 3, nwb.z8, null);
        lxb.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(kh6.M0(2131752439, null));
        hva hvaVar = new hva(context, null);
        gic gicVar = new gic(this, new u7b(this, (byte) 4), new hoa(this, (byte) 24), null);
        this.c = gicVar;
        hvaVar.addView(gicVar, k1f.e(-1, -1, 119));
        this.fragmentView = hvaVar;
        return hvaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gic gicVar;
        if (i == dv7.O3 && ((Long) objArr[0]).longValue() == this.a && (gicVar = this.c) != null && (gicVar.getAdapter() instanceof bic)) {
            ((bic) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int x0 = nwb.x0(null, nwb.d6, false);
            if (this.actionBar.C()) {
                x0 = nwb.x0(null, nwb.w8, false);
            }
            if (vo2.h(x0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        dv7.f(this.currentAccount).n(this, dv7.O3);
        super.onFragmentDestroy();
    }
}
