package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class npb extends e implements ax7 {
    public final long a;
    public l8f b;

    public npb(long j) {
        super(null);
        this.a = j;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 22));
        uwa uwaVar = new uwa(context, null);
        ane.h(yle.U6, this.resourceProvider, uwaVar);
        l8f l8fVar = new l8f(this, new h9b(this, (byte) 4), new tlb(this, (byte) 2), null);
        this.b = l8fVar;
        uwaVar.addView(l8fVar, euh.e(-1, -1, 119));
        this.b.z1();
        this.fragmentView = uwaVar;
        return uwaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l8f l8fVar;
        if (i == ex7.R3 && ((Long) objArr[0]).longValue() == this.a && (l8fVar = this.b) != null && (l8fVar.getAdapter() instanceof f8f)) {
            ((f8f) this.b.getAdapter()).O(true);
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, f8f f8fVar) {
        zu0 e = bv0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = xh1.b;
            v6f M = v6f.M(xh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(v6f.p(29));
            arrayList.add(v6f.p(29));
            arrayList.add(v6f.p(29));
        }
    }

    public final void i0(v6f v6fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof ctc) {
            bi1.R0(getParentActivity(), this.currentAccount, (ctc) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ex7.f(this.currentAccount).n(this, ex7.R3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
