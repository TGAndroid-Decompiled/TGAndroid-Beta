package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hc3 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hc3(d76 d76Var, boolean z, j18 j18Var, String str) {
        this.a = (byte) 1;
        this.d = d76Var;
        this.b = z;
        this.e = j18Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc3.onClick(android.view.View):void");
    }

    public hc3(wg8 wg8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = wg8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public hc3(wkb wkbVar, TLRPC.User user, int i, z6c z6cVar) {
        this.a = (byte) 7;
        this.d = wkbVar;
        this.c = user;
        this.b = i;
        this.e = z6cVar;
    }

    public hc3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
