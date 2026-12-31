package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class fu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final pgf c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final ct0 n;
    public final gu0 r;

    public fu0(gu0 gu0Var, Context context, int i) {
        super(context);
        int i2;
        wue wueVar;
        j35 j35Var;
        this.r = gu0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new ct0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) gu0Var).currentAccount;
        int classGuid = gu0Var.getClassGuid();
        d dVar = new d(this, (byte) 18);
        uf0 uf0Var = new uf0(this, (byte) 15);
        wueVar = ((e) gu0Var).resourceProvider;
        pgf pgfVar = new pgf(context, i2, classGuid, true, dVar, uf0Var, null, wueVar);
        this.c = pgfVar;
        pgfVar.A1(pm.M(12.0f), pm.M(16.0f), false);
        pgfVar.j3.r = false;
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        pgfVar.setClipToPadding(false);
        pgfVar.setOverScrollMode(0);
        addView(pgfVar, g2i.c(-1.0f, -1));
        j35Var = ((e) gu0Var).glassEngine;
        j35Var.b(pgfVar);
        pgfVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        gu0 gu0Var = this.r;
        if (!gu0Var.S && !this.e && !this.f && !this.h) {
            boolean z2 = true;
            this.e = true;
            ?? tLMethod = new TLMethod();
            tLMethod.ton = true;
            int i4 = this.a;
            if (i4 == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod.inbound = z;
            if (i4 != 2) {
                z2 = false;
            }
            tLMethod.outbound = z2;
            i = ((e) gu0Var).currentAccount;
            tLMethod.peer = gg7.w1(i).n1(gu0Var.b);
            String str = this.d;
            tLMethod.offset = str;
            tLMethod.limit = 20;
            this.c.j3.O(false);
            i2 = ((e) gu0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ym(this, str, (byte) 6));
            i3 = ((e) gu0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, gu0Var.getClassGuid());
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
