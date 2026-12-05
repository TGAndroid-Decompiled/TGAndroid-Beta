package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public d93(ny5 ny5Var, boolean z, hs7 hs7Var, String str) {
        this.a = (byte) 1;
        this.d = ny5Var;
        this.b = z;
        this.e = hs7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d93.onClick(android.view.View):void");
    }

    public d93(k78 k78Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = k78Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public d93(m9b m9bVar, TLRPC.User user, int i, hvb hvbVar) {
        this.a = (byte) 7;
        this.d = m9bVar;
        this.c = user;
        this.b = i;
        this.e = hvbVar;
    }

    public d93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
