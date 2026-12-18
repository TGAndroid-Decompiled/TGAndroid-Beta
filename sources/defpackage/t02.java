package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t02 implements ck, wd {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public t02(w02 w02Var, View view, Object obj, String str, Object obj2, p07 p07Var, boolean z) {
        this.c = w02Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = p07Var;
        this.b = z;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((w02) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (p07) this.h, z2);
    }

    @Override
    public final void p(ee eeVar, int i) {
        mj2 mj2Var = (mj2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        mj2Var.getClass();
        long j = ((TLRPC.User) this.d).id;
        int i2 = 1;
        if (mj2Var.h1 == 1) {
            i2 = 0;
        }
        mj2Var.F0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public t02(mj2 mj2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = mj2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
