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
    public final l8f c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final nt0 n;
    public final ru0 r;

    public qu0(ru0 ru0Var, Context context, int i) {
        super(context);
        int i2;
        ule uleVar;
        d65 d65Var;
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
        uleVar = ((e) ru0Var).resourceProvider;
        l8f l8fVar = new l8f(context, i2, classGuid, true, dVar, ag0Var, null, uleVar);
        this.c = l8fVar;
        l8fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
        l8fVar.j3.r = false;
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        l8fVar.setClipToPadding(false);
        l8fVar.setOverScrollMode(0);
        addView(l8fVar, euh.c(-1.0f, -1));
        d65Var = ((e) ru0Var).glassEngine;
        d65Var.b(l8fVar);
        l8fVar.l(new x(this, (byte) 9));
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
            tLMethod.peer = mk7.w1(i).n1(ru0Var.b);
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
