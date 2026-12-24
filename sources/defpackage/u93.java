package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u93(g16 g16Var, boolean z, nv7 nv7Var, String str) {
        this.a = (byte) 1;
        this.d = g16Var;
        this.b = z;
        this.e = nv7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u93.onClick(android.view.View):void");
    }

    public u93(jb8 jb8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = jb8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public u93(ydb ydbVar, TLRPC.User user, int i, k0c k0cVar) {
        this.a = (byte) 7;
        this.d = ydbVar;
        this.c = user;
        this.b = i;
        this.e = k0cVar;
    }

    public u93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
