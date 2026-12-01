package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class akb extends e implements gr7 {
    public final long a;
    public qd0 b;
    public qec c;

    public akb(long j) {
        super(null);
        this.a = j;
    }

    public final void Y(ArrayList arrayList, lec lecVar) {
        ut0 e = wt0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = xg1.b;
            cdc K = cdc.K(xg1.class);
            K.H = obj;
            K.s = false;
            arrayList.add(K);
        }
        if (e.h) {
            arrayList.add(cdc.p(29));
            arrayList.add(cdc.p(29));
            arrayList.add(cdc.p(29));
        }
    }

    public final void Z(cdc cdcVar) {
        Object obj = cdcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            bh1.I0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        qd0 qd0Var = new qd0(false);
        this.b = qd0Var;
        aVar.setBackButtonDrawable(qd0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 18));
        xtb.h(zsb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = zsb.G6;
        xtb.l(aVar2, 1, i, null);
        xtb.b(this.actionBar, i, null, true);
        xtb.l(this.actionBar, 3, zsb.z8, null);
        xtb.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(ue6.M0(2131752438, null));
        sra sraVar = new sra(context, null);
        qec qecVar = new qec(this, new d9b(this, (byte) 3), new zka(this, (byte) 24), null);
        this.c = qecVar;
        sraVar.addView(qecVar, rxe.e(-1, -1, 119));
        this.fragmentView = sraVar;
        return sraVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if (i == kr7.M3 && ((Long) objArr[0]).longValue() == this.a && (qecVar = this.c) != null && (qecVar.getAdapter() instanceof lec)) {
            ((lec) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = zsb.w0(null, zsb.d6, false);
            if (this.actionBar.C()) {
                w0 = zsb.w0(null, zsb.w8, false);
            }
            if (yn2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        kr7.f(this.currentAccount).b(this, kr7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        kr7.f(this.currentAccount).n(this, kr7.M3);
        super.onFragmentDestroy();
    }
}
