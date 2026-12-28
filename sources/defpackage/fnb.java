package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class fnb extends e implements uv7 {
    public final long a;
    public t4f b;

    public fnb(long j) {
        super(null);
        this.a = j;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131752408, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 21));
        zua zuaVar = new zua(context, null);
        cke.h(aje.U6, this.resourceProvider, zuaVar);
        t4f t4fVar = new t4f(this, new o7b(this, (byte) 4), new saa(this, (byte) 29), null);
        this.b = t4fVar;
        zuaVar.addView(t4fVar, nqh.e(-1, -1, 119));
        this.b.z1();
        this.fragmentView = zuaVar;
        return zuaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t4f t4fVar;
        if (i == yv7.R3 && ((Long) objArr[0]).longValue() == this.a && (t4fVar = this.b) != null && (t4fVar.getAdapter() instanceof o4f)) {
            ((o4f) this.b.getAdapter()).O(true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, o4f o4fVar) {
        zu0 e = bv0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = wh1.b;
            d3f M = d3f.M(wh1.class);
            M.H = obj;
            M.s = false;
            arrayList.add(M);
        }
        if (e.h) {
            arrayList.add(d3f.p(29));
            arrayList.add(d3f.p(29));
            arrayList.add(d3f.p(29));
        }
    }

    public final void i0(d3f d3fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof kqc) {
            ai1.R0(getParentActivity(), this.currentAccount, (kqc) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.R3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        yv7.f(this.currentAccount).n(this, yv7.R3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
