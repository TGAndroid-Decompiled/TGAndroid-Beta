package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dkb extends e implements jr7 {
    public final long a;
    public qd0 b;
    public tec c;

    public dkb(long j) {
        super(null);
        this.a = j;
    }

    public final void Y(ArrayList arrayList, oec oecVar) {
        ut0 e = wt0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = xg1.b;
            fdc L = fdc.L(xg1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.p(29));
        }
    }

    public final void Z(fdc fdcVar) {
        Object obj = fdcVar.H;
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
        this.actionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 18));
        aub.h(ctb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = ctb.G6;
        aub.l(aVar2, 1, i, null);
        aub.b(this.actionBar, i, null, true);
        aub.l(this.actionBar, 3, ctb.z8, null);
        aub.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(ve6.M0(2131752438, null));
        vra vraVar = new vra(context, null);
        tec tecVar = new tec(this, new g9b(this, (byte) 3), new cla(this, (byte) 24), null);
        this.c = tecVar;
        vraVar.addView(tecVar, uxe.e(-1, -1, 119));
        this.fragmentView = vraVar;
        return vraVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tec tecVar;
        if (i == nr7.M3 && ((Long) objArr[0]).longValue() == this.a && (tecVar = this.c) != null && (tecVar.getAdapter() instanceof oec)) {
            ((oec) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = ctb.w0(null, ctb.d6, false);
            if (this.actionBar.C()) {
                w0 = ctb.w0(null, ctb.w8, false);
            }
            if (yn2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        nr7.f(this.currentAccount).n(this, nr7.M3);
        super.onFragmentDestroy();
    }
}
