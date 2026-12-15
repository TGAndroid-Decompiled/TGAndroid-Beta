package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class gpb extends e implements ov7 {
    public final long a;
    public yjc b;

    public gpb(long j) {
        super(null);
        this.a = j;
    }

    public final void a0(ArrayList arrayList, tjc tjcVar) {
        ru0 e = tu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = vh1.b;
            iic M = iic.M(vh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(iic.p(29));
            arrayList.add(iic.p(29));
            arrayList.add(iic.p(29));
        }
    }

    public final void b0(iic iicVar) {
        Object obj = iicVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            zh1.K0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ii6.M0(2131752440, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 18));
        nwa nwaVar = new nwa(context, null);
        gzb.h(eyb.U6, this.resourceProvider, nwaVar);
        yjc yjcVar = new yjc(this, new g9b(this, (byte) 4), new npa(this, (byte) 24), null);
        this.b = yjcVar;
        nwaVar.addView(yjcVar, j3f.e(-1, -1, 119));
        this.b.y1();
        this.fragmentView = nwaVar;
        return nwaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yjc yjcVar;
        if (i == sv7.O3 && ((Long) objArr[0]).longValue() == this.a && (yjcVar = this.b) != null && (yjcVar.getAdapter() instanceof tjc)) {
            ((tjc) this.b.getAdapter()).O(true);
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        sv7.f(this.currentAccount).b(this, sv7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        sv7.f(this.currentAccount).n(this, sv7.O3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
