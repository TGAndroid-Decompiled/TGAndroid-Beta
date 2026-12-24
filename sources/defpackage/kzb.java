package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class kzb extends e implements f38 {
    public final long a;
    public yuc b;

    public kzb(long j) {
        super(null);
        this.a = j;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 19));
        i6b i6bVar = new i6b(context, null);
        n9c.h(l8c.U6, this.resourceProvider, i6bVar);
        yuc yucVar = new yuc(this, new zib(this, (byte) 4), new jzb(this, (byte) 0), null);
        this.b = yucVar;
        i6bVar.addView(yucVar, mgf.e(-1, -1, 119));
        this.b.z1();
        this.fragmentView = i6bVar;
        return i6bVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yuc yucVar;
        if (i == j38.R3 && ((Long) objArr[0]).longValue() == this.a && (yucVar = this.b) != null && (yucVar.getAdapter() instanceof suc)) {
            ((suc) this.b.getAdapter()).O(true);
        }
    }

    public final void g0(ArrayList arrayList, suc sucVar) {
        ew0 e = gw0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = nj1.b;
            htc M = htc.M(nj1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(htc.p(29));
            arrayList.add(htc.p(29));
            arrayList.add(htc.p(29));
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(htc htcVar) {
        Object obj = htcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            rj1.R0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        j38.f(this.currentAccount).n(this, j38.R3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
