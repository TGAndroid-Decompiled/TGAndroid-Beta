package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.ui.ActionBar.e;
public final class eu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final pmc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ys0 n;
    public final fu0 r;

    public eu0(fu0 fu0Var, Context context, int i) {
        super(context);
        int i2;
        k0c k0cVar;
        x45 x45Var;
        this.r = fu0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ys0(this, (byte) 2);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) fu0Var).currentAccount;
        int classGuid = fu0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        mh0 mh0Var = new mh0(this, (byte) 13);
        k0cVar = ((e) fu0Var).resourceProvider;
        pmc pmcVar = new pmc(context, i2, classGuid, true, cVar, mh0Var, null, k0cVar);
        this.c = pmcVar;
        pmcVar.A1(bm.M(12.0f), bm.M(16.0f), false);
        pmcVar.g3.r = false;
        pmcVar.setCaptureSectionsDecoratorAllowed(true);
        pmcVar.setClipToPadding(false);
        pmcVar.setOverScrollMode(0);
        addView(pmcVar, n6f.c(-1.0f, -1));
        x45Var = ((e) fu0Var).glassEngine;
        x45Var.b(pmcVar);
        pmcVar.l(new y(this, (byte) 8));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        fu0 fu0Var = this.r;
        if (!fu0Var.P && !this.e && !this.f && !this.h) {
            boolean z2 = true;
            this.e = true;
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            tLMethod_payments_getStarsTransactions.ton = true;
            int i4 = this.a;
            if (i4 == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_payments_getStarsTransactions.inbound = z;
            if (i4 != 2) {
                z2 = false;
            }
            tLMethod_payments_getStarsTransactions.outbound = z2;
            i = ((e) fu0Var).currentAccount;
            tLMethod_payments_getStarsTransactions.peer = pk7.u1(i).l1(fu0Var.b);
            String str = this.d;
            tLMethod_payments_getStarsTransactions.offset = str;
            tLMethod_payments_getStarsTransactions.limit = 20;
            this.c.g3.O(false);
            i2 = ((e) fu0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsTransactions, new km(this, str, (byte) 6));
            i3 = ((e) fu0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, fu0Var.getClassGuid());
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(this.n);
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.n);
        super.onDetachedFromWindow();
    }
}
