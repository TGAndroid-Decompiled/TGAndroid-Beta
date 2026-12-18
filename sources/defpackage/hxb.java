package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class hxb extends e implements r18 {
    public final long a;
    public qsc b;

    public hxb(long j) {
        super(null);
        this.a = j;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131752440, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 19));
        l4b l4bVar = new l4b(context, null);
        m7c.h(j6c.U6, this.resourceProvider, l4bVar);
        qsc qscVar = new qsc(this, new bhb(this, (byte) 4), new uva(this, (byte) 26), null);
        this.b = qscVar;
        l4bVar.addView(qscVar, zdf.e(-1, -1, 119));
        this.b.y1();
        this.fragmentView = l4bVar;
        return l4bVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qsc qscVar;
        if (i == v18.O3 && ((Long) objArr[0]).longValue() == this.a && (qscVar = this.b) != null && (qscVar.getAdapter() instanceof ksc)) {
            ((ksc) this.b.getAdapter()).O(true);
        }
    }

    public final void g0(ArrayList arrayList, ksc kscVar) {
        fv0 e = hv0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = pi1.b;
            zqc M = zqc.M(pi1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(zqc.p(29));
            arrayList.add(zqc.p(29));
            arrayList.add(zqc.p(29));
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(zqc zqcVar) {
        Object obj = zqcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            ti1.R0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        v18.f(this.currentAccount).n(this, v18.O3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
