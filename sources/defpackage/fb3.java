package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fb3 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fb3(y56 y56Var, boolean z, k08 k08Var, String str) {
        this.a = (byte) 1;
        this.d = y56Var;
        this.b = z;
        this.e = k08Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb3.onClick(android.view.View):void");
    }

    public fb3(lg8 lg8Var, ArrayList arrayList, TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        this.a = (byte) 2;
        this.d = lg8Var;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    public fb3(xjb xjbVar, TLRPC.User user, int i, f6c f6cVar) {
        this.a = (byte) 7;
        this.d = xjbVar;
        this.c = user;
        this.b = i;
        this.e = f6cVar;
    }

    public fb3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
