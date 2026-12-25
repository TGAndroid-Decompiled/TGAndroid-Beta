package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p12 implements cl, we {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public p12(s12 s12Var, View view, Object obj, String str, Object obj2, l17 l17Var, boolean z) {
        this.c = s12Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = l17Var;
        this.b = z;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((s12) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (l17) this.h, z2);
    }

    @Override
    public final void y(ef efVar, int i) {
        ok2 ok2Var = (ok2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ok2Var.getClass();
        long j = ((TLRPC.User) this.d).id;
        int i2 = 1;
        if (ok2Var.h1 == 1) {
            i2 = 0;
        }
        ok2Var.F0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public p12(ok2 ok2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ok2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
