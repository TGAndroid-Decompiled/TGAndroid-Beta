package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r12 implements cl, we {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public r12(u12 u12Var, View view, Object obj, String str, Object obj2, a27 a27Var, boolean z) {
        this.c = u12Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = a27Var;
        this.b = z;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((u12) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (a27) this.h, z2);
    }

    @Override
    public final void y(ef efVar, int i) {
        qk2 qk2Var = (qk2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        qk2Var.getClass();
        long j = ((TLRPC.User) this.d).id;
        int i2 = 1;
        if (qk2Var.h1 == 1) {
            i2 = 0;
        }
        qk2Var.F0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public r12(qk2 qk2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = qk2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
