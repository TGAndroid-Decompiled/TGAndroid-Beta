package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qz1 implements ok, re {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qz1(tz1 tz1Var, View view, Object obj, String str, Object obj2, bw6 bw6Var, boolean z) {
        this.c = tz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = bw6Var;
        this.b = z;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((tz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (bw6) this.h, z2);
    }

    @Override
    public final void u(ze zeVar, int i) {
        vh2 vh2Var = (vh2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        vh2Var.getClass();
        long j = ((k2d) this.d).id;
        int i2 = 1;
        if (vh2Var.h1 == 1) {
            i2 = 0;
        }
        vh2Var.F0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public qz1(vh2 vh2Var, k2d k2dVar, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = vh2Var;
        this.d = k2dVar;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
