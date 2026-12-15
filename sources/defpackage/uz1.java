package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uz1 implements bk, vd {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public uz1(xz1 xz1Var, View view, Object obj, String str, Object obj2, qu6 qu6Var, boolean z) {
        this.c = xz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = qu6Var;
        this.b = z;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((xz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (qu6) this.h, z2);
    }

    @Override
    public final void o(de deVar, int i) {
        ji2 ji2Var = (ji2) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ji2Var.getClass();
        long j = ((TLRPC.User) this.d).id;
        int i2 = 1;
        if (ji2Var.e1 == 1) {
            i2 = 0;
        }
        ji2Var.y0(j, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public uz1(ji2 ji2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ji2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
