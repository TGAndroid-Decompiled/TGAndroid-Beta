package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public l93(uz5 uz5Var, boolean z, ht7 ht7Var, String str) {
        this.a = (byte) 1;
        this.d = uz5Var;
        this.b = z;
        this.e = ht7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l93.onClick(android.view.View):void");
    }

    public l93(m88 m88Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = m88Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public l93(mab mabVar, TLRPC.User user, int i, ewb ewbVar) {
        this.a = (byte) 7;
        this.d = mabVar;
        this.c = user;
        this.b = i;
        this.e = ewbVar;
    }

    public l93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
