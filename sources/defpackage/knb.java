package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
public final class knb extends e implements nu7 {
    public final long a;
    public whc b;

    public knb(long j) {
        super(null);
        this.a = j;
    }

    public final void a0(ArrayList arrayList, rhc rhcVar) {
        ru0 e = tu0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = sh1.b;
            ggc L = ggc.L(sh1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.p(29));
        }
    }

    public final void b0(ggc ggcVar) {
        Object obj = ggcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            wh1.K0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131752440, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 18));
        bva bvaVar = new bva(context, null);
        hxb.h(jwb.a7, this.resourceProvider, bvaVar);
        whc whcVar = new whc(this, new p7b(this, (byte) 4), new una(this, (byte) 25), null);
        this.b = whcVar;
        bvaVar.addView(whcVar, b1f.e(-1, -1, 119));
        this.b.y1();
        this.fragmentView = bvaVar;
        return bvaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        whc whcVar;
        if (i == ru7.O3 && ((Long) objArr[0]).longValue() == this.a && (whcVar = this.b) != null && (whcVar.getAdapter() instanceof rhc)) {
            ((rhc) this.b.getAdapter()).O(true);
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ru7.f(this.currentAccount).n(this, ru7.O3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
