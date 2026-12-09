package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class n93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public n93(wz5 wz5Var, boolean z, tt7 tt7Var, String str) {
        this.a = (byte) 1;
        this.d = wz5Var;
        this.b = z;
        this.e = tt7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n93.onClick(android.view.View):void");
    }

    public n93(w88 w88Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = w88Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public n93(qab qabVar, TLRPC.User user, int i, iwb iwbVar) {
        this.a = (byte) 7;
        this.d = qabVar;
        this.c = user;
        this.b = i;
        this.e = iwbVar;
    }

    public n93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
