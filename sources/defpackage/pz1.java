package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pz1 implements ok, re {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public pz1(sz1 sz1Var, View view, Object obj, String str, Object obj2, uu6 uu6Var, boolean z) {
        this.c = sz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = uu6Var;
        this.b = z;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((sz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (uu6) this.h, z2);
    }

    @Override
    public final void u(ze zeVar, int i) {
        uh2 uh2Var = (uh2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        uh2Var.getClass();
        long j = ((qzc) this.d).id;
        int i2 = 1;
        if (uh2Var.h1 == 1) {
            i2 = 0;
        }
        uh2Var.F0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public pz1(uh2 uh2Var, qzc qzcVar, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = uh2Var;
        this.d = qzcVar;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
