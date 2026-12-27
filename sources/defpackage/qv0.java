package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class qv0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final cee c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final lu0 n;
    public final rv0 r;

    public qv0(rv0 rv0Var, Context context, int i) {
        super(context);
        int i2;
        krd krdVar;
        ea5 ea5Var;
        this.r = rv0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new lu0(this, (byte) 3);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) rv0Var).currentAccount;
        int classGuid = rv0Var.getClassGuid();
        d dVar = new d(this, (byte) 18);
        tg0 tg0Var = new tg0(this, (byte) 15);
        krdVar = ((e) rv0Var).resourceProvider;
        cee ceeVar = new cee(context, i2, classGuid, true, dVar, tg0Var, null, krdVar);
        this.c = ceeVar;
        ceeVar.A1(an.M(12.0f), an.M(16.0f), false);
        ceeVar.j3.r = false;
        ceeVar.setCaptureSectionsDecoratorAllowed(true);
        ceeVar.setClipToPadding(false);
        ceeVar.setOverScrollMode(0);
        addView(ceeVar, tzg.c(-1.0f, -1));
        ea5Var = ((e) rv0Var).glassEngine;
        ea5Var.b(ceeVar);
        ceeVar.l(new x(this, (byte) 9));
    }

    public final void a() {
        boolean z;
        int i;
        int i2;
        int i3;
        rv0 rv0Var = this.r;
        if (!rv0Var.S && !this.e && !this.f && !this.h) {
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
            i = ((e) rv0Var).currentAccount;
            tLMethod.peer = kq7.w1(i).n1(rv0Var.b);
            String str = this.d;
            tLMethod.offset = str;
            tLMethod.limit = 20;
            this.c.j3.O(false);
            i2 = ((e) rv0Var).currentAccount;
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new jn(this, str, (byte) 6));
            i3 = ((e) rv0Var).currentAccount;
            ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, rv0Var.getClassGuid());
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
