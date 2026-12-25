package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class dyb extends e implements r28 {
    public final long a;
    public ptc b;

    public dyb(long j) {
        super(null);
        this.a = j;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 18));
        j5b j5bVar = new j5b(context, null);
        f8c.h(d7c.U6, this.resourceProvider, j5bVar);
        ptc ptcVar = new ptc(this, new aib(this, (byte) 4), new cka(this, (byte) 29), null);
        this.b = ptcVar;
        j5bVar.addView(ptcVar, eff.e(-1, -1, 119));
        this.b.z1();
        this.fragmentView = j5bVar;
        return j5bVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ptc ptcVar;
        if (i == v28.R3 && ((Long) objArr[0]).longValue() == this.a && (ptcVar = this.b) != null && (ptcVar.getAdapter() instanceof jtc)) {
            ((jtc) this.b.getAdapter()).O(true);
        }
    }

    public final void g0(ArrayList arrayList, jtc jtcVar) {
        dw0 e = fw0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = lj1.b;
            yrc M = yrc.M(lj1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(yrc.p(29));
            arrayList.add(yrc.p(29));
            arrayList.add(yrc.p(29));
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            pj1.R0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        v28.f(this.currentAccount).n(this, v28.R3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
