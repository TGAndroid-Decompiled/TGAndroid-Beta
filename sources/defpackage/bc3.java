package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bc3 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bc3(y66 y66Var, boolean z, s18 s18Var, String str) {
        this.a = (byte) 1;
        this.d = y66Var;
        this.b = z;
        this.e = s18Var;
        this.c = str;
    }

    @Override
    public final void onClick(android.view.View r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc3.onClick(android.view.View):void");
    }

    public bc3(rh8 rh8Var, e8c e8cVar, ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        this.d = rh8Var;
        this.c = arrayList;
        this.e = e8cVar;
        this.b = z;
    }

    public bc3(olb olbVar, TLRPC.User user, int i, krd krdVar) {
        this.a = (byte) 7;
        this.d = olbVar;
        this.c = user;
        this.b = i;
        this.e = krdVar;
    }

    public bc3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }
}
