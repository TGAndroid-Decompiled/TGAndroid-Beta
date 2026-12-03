package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qz1 implements pj, nd {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qz1(tz1 tz1Var, View view, Object obj, String str, Object obj2, ms6 ms6Var, boolean z) {
        this.c = tz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = ms6Var;
        this.b = z;
    }

    @Override
    public final void n(qd qdVar, int i) {
        sh2 sh2Var = (sh2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        sh2Var.getClass();
        long j = ((TLRPC.User) this.d).id;
        int i2 = 1;
        if (sh2Var.e1 == 1) {
            i2 = 0;
        }
        sh2Var.x0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((tz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (ms6) this.h, z2);
    }

    public qz1(sh2 sh2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = sh2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
