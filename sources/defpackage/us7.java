package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class us7 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public us7(int i, v61 v61Var, qqc qqcVar, TLObject tLObject, boolean z, boolean z2, dz0[] dz0VarArr) {
        this.e = v61Var;
        this.h = dz0VarArr;
        this.d = i;
        this.b = z;
        this.n = qqcVar;
        this.c = z2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us7.run():void");
    }

    public us7(st7 st7Var, TLObject tLObject, ot7 ot7Var, int i, boolean z, String str, boolean z2) {
        this.e = st7Var;
        this.f = tLObject;
        this.h = ot7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public us7(ox9 ox9Var, iw9 iw9Var, boolean z, File file, boolean z2, int i, lx9 lx9Var) {
        this.e = ox9Var;
        this.f = iw9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = lx9Var;
    }

    public us7(vfa vfaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = vfaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
