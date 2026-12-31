package defpackage;

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oy1 implements qk, te {
    public final String a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public oy1(ry1 ry1Var, View view, Object obj, String str, Object obj2, ds6 ds6Var, boolean z) {
        this.c = ry1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = ds6Var;
        this.b = z;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        boolean z2 = this.b;
        ((ry1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (ds6) this.h, z2);
    }

    @Override
    public final void q(bf bfVar, int i) {
        ig2 ig2Var = (ig2) this.c;
        TLObject tLObject = (TLObject) this.e;
        jqb jqbVar = (jqb) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ig2Var.getClass();
        long j = ((s8d) this.d).id;
        int i2 = 1;
        if (ig2Var.h1 == 1) {
            i2 = 0;
        }
        ig2Var.E0(j, tLObject, jqbVar, tL_chatBannedRights, this.a, this.b, i2, false);
    }

    public oy1(ig2 ig2Var, s8d s8dVar, TLObject tLObject, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ig2Var;
        this.d = s8dVar;
        this.e = tLObject;
        this.f = jqbVar;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
