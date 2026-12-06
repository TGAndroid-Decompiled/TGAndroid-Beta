package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class smb extends e implements ut7 {
    public final long a;
    public je0 b;
    public mhc c;

    public smb(long j) {
        super(null);
        this.a = j;
    }

    public final void Z(ArrayList arrayList, hhc hhcVar) {
        mu0 e = ou0.g(this.currentAccount).e(this.a);
        ArrayList arrayList2 = e.e;
        for (int i = 0; i < arrayList2.size(); i++) {
            Object obj = arrayList2.get(i);
            int i2 = qh1.b;
            yfc L = yfc.L(qh1.class);
            L.H = obj;
            L.s = false;
            arrayList.add(L);
        }
        if (e.h) {
            arrayList.add(yfc.p(29));
            arrayList.add(yfc.p(29));
            arrayList.add(yfc.p(29));
        }
    }

    public final void a0(yfc yfcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof TL_payments.starRefProgram) {
            uh1.J0(getParentActivity(), this.currentAccount, (TL_payments.starRefProgram) obj, this.a, this.resourceProvider, false);
        }
    }

    @Override
    public final View createView(Context context) {
        a aVar = this.actionBar;
        je0 je0Var = new je0(false);
        this.b = je0Var;
        aVar.setBackButtonDrawable(je0Var);
        this.b.k = 240.0f;
        this.actionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 18));
        qwb.h(svb.d6, null, this.actionBar);
        a aVar2 = this.actionBar;
        int i = svb.G6;
        qwb.l(aVar2, 1, i, null);
        qwb.b(this.actionBar, i, null, true);
        qwb.l(this.actionBar, 3, svb.z8, null);
        qwb.l(this.actionBar, 5, i, null);
        this.actionBar.setTitle(fg6.M0(2131752439, null));
        kua kuaVar = new kua(context, null);
        mhc mhcVar = new mhc(this, new x6b(this, (byte) 4), new rqa(this, (byte) 23), null);
        this.c = mhcVar;
        kuaVar.addView(mhcVar, n0f.e(-1, -1, 119));
        this.fragmentView = kuaVar;
        return kuaVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mhc mhcVar;
        if (i == yt7.O3 && ((Long) objArr[0]).longValue() == this.a && (mhcVar = this.c) != null && (mhcVar.getAdapter() instanceof hhc)) {
            ((hhc) this.c.getAdapter()).O(true);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int x0 = svb.x0(null, svb.d6, false);
            if (this.actionBar.C()) {
                x0 = svb.x0(null, svb.w8, false);
            }
            if (qo2.h(x0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.O3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        yt7.f(this.currentAccount).n(this, yt7.O3);
        super.onFragmentDestroy();
    }
}
