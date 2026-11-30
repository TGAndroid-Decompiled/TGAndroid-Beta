package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class rhb extends e implements ap7 {
    public final long a;
    public gd0 b;
    public hcc c;

    public rhb(long j) {
        super(null);
        this.a = j;
    }

    public final void X(ArrayList arrayList, ccc cccVar) {
        it0 e = kt0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = lg1.b;
            tac K = tac.K(lg1.class);
            K.H = obj;
            K.s = false;
            arrayList.add(K);
        }
        if (e.h) {
            arrayList.add(tac.p(29));
            arrayList.add(tac.p(29));
            arrayList.add(tac.p(29));
        }
    }

    public final void Y(tac tacVar) {
        Object obj = tacVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            pg1.I0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        gd0 gd0Var = new gd0(false);
        this.b = gd0Var;
        aVar.setBackButtonDrawable(gd0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 19));
        nrb.h(pqb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = pqb.G6;
        nrb.l(aVar2, 1, i, null);
        nrb.b(this.actionBar, i, null, true);
        nrb.l(this.actionBar, 3, pqb.z8, null);
        nrb.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(sc6.M0(2131752438, null));
        jpa jpaVar = new jpa(context, null);
        hcc hccVar = new hcc(this, new bbb(this, (byte) 2), new qia(this, (byte) 24), null);
        this.c = hccVar;
        jpaVar.addView(hccVar, que.e(-1, -1, 119));
        this.fragmentView = jpaVar;
        return jpaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hcc hccVar;
        if (i == ep7.N3 && ((Long) objArr[0]).longValue() == this.a && (hccVar = this.c) != null && (hccVar.getAdapter() instanceof ccc)) {
            ((ccc) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = pqb.w0(null, pqb.d6, false);
            if (this.actionBar.z()) {
                w0 = pqb.w0(null, pqb.w8, false);
            }
            if (en2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.N3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ep7.f(this.currentAccount).n(this, ep7.N3);
        super.onFragmentDestroy();
    }
}
