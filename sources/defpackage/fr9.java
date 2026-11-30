package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fr9 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public fr9(int i, d51 d51Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, nx0[] nx0VarArr) {
        this.e = d51Var;
        this.f = nx0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr9.run():void");
    }

    public fr9(tr9 tr9Var, lq9 lq9Var, boolean z, File file, boolean z2, int i, pr9 pr9Var) {
        this.e = tr9Var;
        this.f = lq9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = pr9Var;
    }

    public fr9(eaa eaaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = eaaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
