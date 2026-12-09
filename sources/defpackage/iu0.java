package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class iu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final gic c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ct0 n;
    public final ju0 r;

    public iu0(ju0 ju0Var, Context context, int i) {
        super(context);
        int i2;
        iwb iwbVar;
        y35 y35Var;
        this.r = ju0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ct0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) ju0Var).currentAccount;
        int classGuid = ju0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        lh0 lh0Var = new lh0(this, (byte) 13);
        iwbVar = ((e) ju0Var).resourceProvider;
        gic gicVar = new gic(context, i2, classGuid, true, cVar, lh0Var, null, iwbVar);
        this.c = gicVar;
        gicVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        gicVar.h3.r = false;
        gicVar.setCaptureSectionsDecoratorAllowed(true);
        gicVar.setClipToPadding(false);
        gicVar.setOverScrollMode(0);
        addView(gicVar, k1f.c(-1.0f, -1));
        y35Var = ((e) ju0Var).glassEngine;
        y35Var.b(gicVar);
        gicVar.j(new y(this, (byte) 8));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        ju0 ju0Var = this.r;
        if (!ju0Var.P && !this.e && !this.f && !this.h) {
            boolean z2 = true;
            this.e = true;
            TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
            tL_payments_getStarsTransactions.ton = true;
            int i4 = this.a;
            if (i4 == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_payments_getStarsTransactions.inbound = z;
            if (i4 != 2) {
                z2 = false;
            }
            tL_payments_getStarsTransactions.outbound = z2;
            i = ((e) ju0Var).currentAccount;
            tL_payments_getStarsTransactions.peer = xi7.s1(i).j1(ju0Var.b);
            String str = this.d;
            tL_payments_getStarsTransactions.offset = str;
            tL_payments_getStarsTransactions.limit = 20;
            this.c.h3.O(false);
            i2 = ((e) ju0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new km(this, str, (byte) 6));
            i3 = ((e) ju0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, ju0Var.getClassGuid());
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
