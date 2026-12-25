package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.ui.ActionBar.e;
public final class uv0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final ptc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final pu0 n;
    public final vv0 r;

    public uv0(vv0 vv0Var, Context context, int i) {
        super(context);
        int i2;
        z6c z6cVar;
        ia5 ia5Var;
        this.r = vv0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new pu0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) vv0Var).currentAccount;
        int classGuid = vv0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        wg0 wg0Var = new wg0(this, (byte) 15);
        z6cVar = ((e) vv0Var).resourceProvider;
        ptc ptcVar = new ptc(context, i2, classGuid, true, cVar, wg0Var, null, z6cVar);
        this.c = ptcVar;
        ptcVar.A1(cn.M(12.0f), cn.M(16.0f), false);
        ptcVar.j3.r = false;
        ptcVar.setCaptureSectionsDecoratorAllowed(true);
        ptcVar.setClipToPadding(false);
        ptcVar.setOverScrollMode(0);
        addView(ptcVar, eff.c(-1.0f, -1));
        ia5Var = ((e) vv0Var).glassEngine;
        ia5Var.b(ptcVar);
        ptcVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        vv0 vv0Var = this.r;
        if (!vv0Var.S && !this.e && !this.f && !this.h) {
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
            i = ((e) vv0Var).currentAccount;
            tLMethod_payments_getStarsTransactions.peer = cq7.w1(i).n1(vv0Var.b);
            String str = this.d;
            tLMethod_payments_getStarsTransactions.offset = str;
            tLMethod_payments_getStarsTransactions.limit = 20;
            this.c.j3.O(false);
            i2 = ((e) vv0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_getStarsTransactions, new ln(this, str, (byte) 6));
            i3 = ((e) vv0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, vv0Var.getClassGuid());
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
