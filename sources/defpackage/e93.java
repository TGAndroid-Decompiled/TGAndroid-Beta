package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e93(b68 b68Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 1;
        this.c = b68Var;
        this.d = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e93.onClick(android.view.View):void");
    }

    public e93(z7b z7bVar, TLRPC.User user, int i, stb stbVar) {
        this.a = (byte) 6;
        this.c = z7bVar;
        this.d = user;
        this.b = i;
        this.e = stbVar;
    }

    public e93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
