package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class vp7 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public vp7(int i, k61 k61Var, fyc fycVar, TLObject tLObject, boolean z, boolean z2, sy0[] sy0VarArr) {
        this.e = k61Var;
        this.h = sy0VarArr;
        this.d = i;
        this.b = z;
        this.n = fycVar;
        this.c = z2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp7.run():void");
    }

    public vp7(rq7 rq7Var, TLObject tLObject, nq7 nq7Var, int i, boolean z, String str, boolean z2) {
        this.e = rq7Var;
        this.f = tLObject;
        this.h = nq7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public vp7(kt9 kt9Var, ds9 ds9Var, boolean z, File file, boolean z2, int i, ht9 ht9Var) {
        this.e = kt9Var;
        this.f = ds9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = ht9Var;
    }

    public vp7(hba hbaVar, boolean z, fac facVar, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = hbaVar;
        this.b = z;
        this.f = facVar;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
