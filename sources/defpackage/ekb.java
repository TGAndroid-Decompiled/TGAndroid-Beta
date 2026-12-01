package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ekb extends e implements kr7 {
    public final long a;
    public qd0 b;
    public vec c;

    public ekb(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, qec qecVar) {
        ut0 e = wt0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = xg1.b;
            hdc L = hdc.L(xg1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(hdc.p(29));
            arrayList.add(hdc.p(29));
            arrayList.add(hdc.p(29));
        }
    }

    public final void a0(hdc hdcVar) {
        Object obj = hdcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            bh1.J0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        qd0 qd0Var = new qd0(false);
        this.b = qd0Var;
        aVar.setBackButtonDrawable(qd0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 18));
        cub.h(etb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = etb.G6;
        cub.l(aVar2, 1, i, null);
        cub.b(this.actionBar, i, null, true);
        cub.l(this.actionBar, 3, etb.z8, null);
        cub.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(ue6.M0(2131752438, null));
        wra wraVar = new wra(context, null);
        vec vecVar = new vec(this, new h9b(this, (byte) 3), new ioa(this, (byte) 23), null);
        this.c = vecVar;
        wraVar.addView(vecVar, vxe.e(-1, -1, 119));
        this.fragmentView = wraVar;
        return wraVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vec vecVar;
        if (i == or7.M3 && ((Long) objArr[0]).longValue() == this.a && (vecVar = this.c) != null && (vecVar.getAdapter() instanceof qec)) {
            ((qec) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = etb.w0(null, etb.d6, false);
            if (this.actionBar.C()) {
                w0 = etb.w0(null, etb.w8, false);
            }
            if (yn2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.M3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        or7.f(this.currentAccount).n(this, or7.M3);
        super.onFragmentDestroy();
    }
}
