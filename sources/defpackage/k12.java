package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k12 implements bl, ve {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public k12(n12 n12Var, View view, Object obj, String str, Object obj2, t17 t17Var, boolean z) {
        this.c = n12Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = t17Var;
        this.b = z;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((n12) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (t17) this.h, z2);
    }

    @Override
    public final void o(df dfVar, int i) {
        hk2 hk2Var = (hk2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        hk2Var.getClass();
        long j = ((TLRPC.User) this.d).id;
        int i2 = 1;
        if (hk2Var.h1 == 1) {
            i2 = 0;
        }
        hk2Var.F0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public k12(hk2 hk2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = hk2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
