package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i93 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i93(sy5 sy5Var, boolean z, ns7 ns7Var, String str) {
        this.a = (byte) 1;
        this.d = sy5Var;
        this.b = z;
        this.e = ns7Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i93.onClick(android.view.View):void");
    }

    public i93(r78 r78Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = r78Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public i93(v9b v9bVar, TLRPC.User user, int i, nvb nvbVar) {
        this.a = (byte) 7;
        this.d = v9bVar;
        this.c = user;
        this.b = i;
        this.e = nvbVar;
    }

    public i93(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
