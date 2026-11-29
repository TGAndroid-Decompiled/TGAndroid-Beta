package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bib extends e implements kp7 {
    public final long a;
    public ge0 b;
    public scc c;

    public bib(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, ncc nccVar) {
        iu0 e = ku0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = jh1.b;
            ebc K = ebc.K(jh1.class);
            K.H = obj;
            K.s = false;
            arrayList.add(K);
        }
        if (e.h) {
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.p(29));
        }
    }

    public final void a0(ebc ebcVar) {
        Object obj = ebcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            nh1.J0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        ge0 ge0Var = new ge0(false);
        this.b = ge0Var;
        aVar.setBackButtonDrawable(ge0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 19));
        asb.h(brb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = brb.G6;
        asb.l(aVar2, 1, i, null);
        asb.b(this.actionBar, i, null, true);
        asb.l(this.actionBar, 3, brb.z8, null);
        asb.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(nd6.M0(2131752414, null));
        rpa rpaVar = new rpa(context, null);
        scc sccVar = new scc(this, new jbb(this, (byte) 2), new eha(this, (byte) 26), null);
        this.c = sccVar;
        rpaVar.addView(sccVar, dve.e(-1, -1, 119));
        this.fragmentView = rpaVar;
        return rpaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        scc sccVar;
        if (i == op7.M3 && ((Long) objArr[0]).longValue() == this.a && (sccVar = this.c) != null && (sccVar.getAdapter() instanceof ncc)) {
            ((ncc) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = brb.w0(null, brb.d6, false);
            if (this.actionBar.z()) {
                w0 = brb.w0(null, brb.w8, false);
            }
            if (co2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        op7.f(this.currentAccount).n(this, op7.M3);
        super.onFragmentDestroy();
    }
}
