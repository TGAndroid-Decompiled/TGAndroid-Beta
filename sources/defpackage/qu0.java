package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class qu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final t4f c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final nt0 n;
    public final ru0 r;

    public qu0(ru0 ru0Var, Context context, int i) {
        super(context);
        int i2;
        wie wieVar;
        c65 c65Var;
        this.r = ru0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new nt0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) ru0Var).currentAccount;
        int classGuid = ru0Var.getClassGuid();
        d dVar = new d(this, (byte) 18);
        ag0 ag0Var = new ag0(this, (byte) 15);
        wieVar = ((e) ru0Var).resourceProvider;
        t4f t4fVar = new t4f(context, i2, classGuid, true, dVar, ag0Var, null, wieVar);
        this.c = t4fVar;
        t4fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
        t4fVar.j3.r = false;
        t4fVar.setCaptureSectionsDecoratorAllowed(true);
        t4fVar.setClipToPadding(false);
        t4fVar.setOverScrollMode(0);
        addView(t4fVar, nqh.c(-1.0f, -1));
        c65Var = ((e) ru0Var).glassEngine;
        c65Var.b(t4fVar);
        t4fVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        ru0 ru0Var = this.r;
        if (!ru0Var.S && !this.e && !this.f && !this.h) {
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
            i = ((e) ru0Var).currentAccount;
            tLMethod.peer = gj7.w1(i).n1(ru0Var.b);
            String str = this.d;
            tLMethod.offset = str;
            tLMethod.limit = 20;
            this.c.j3.O(false);
            i2 = ((e) ru0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wm(this, str, (byte) 6));
            i3 = ((e) ru0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, ru0Var.getClassGuid());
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
