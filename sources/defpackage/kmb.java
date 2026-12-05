package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kmb extends e implements nt7 {
    public final long a;
    public ee0 b;
    public fhc c;

    public kmb(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, ahc ahcVar) {
        hu0 e = ju0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = kh1.b;
            rfc L = rfc.L(kh1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.p(29));
        }
    }

    public final void a0(rfc rfcVar) {
        Object obj = rfcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            oh1.J0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        ee0 ee0Var = new ee0(false);
        this.b = ee0Var;
        aVar.setBackButtonDrawable(ee0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 18));
        jwb.h(lvb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = lvb.G6;
        jwb.l(aVar2, 1, i, null);
        jwb.b(this.actionBar, i, null, true);
        jwb.l(this.actionBar, 3, lvb.z8, null);
        jwb.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(ag6.M0(2131752438, null));
        bua buaVar = new bua(context, null);
        fhc fhcVar = new fhc(this, new o6b(this, (byte) 4), new eqa(this, (byte) 23), null);
        this.c = fhcVar;
        buaVar.addView(fhcVar, j0f.e(-1, -1, 119));
        this.fragmentView = buaVar;
        return buaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fhc fhcVar;
        if (i == rt7.O3 && ((Long) objArr[0]).longValue() == this.a && (fhcVar = this.c) != null && (fhcVar.getAdapter() instanceof ahc)) {
            ((ahc) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = lvb.w0(null, lvb.d6, false);
            if (this.actionBar.C()) {
                w0 = lvb.w0(null, lvb.w8, false);
            }
            if (mo2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        rt7.f(this.currentAccount).n(this, rt7.O3);
        super.onFragmentDestroy();
    }
}
