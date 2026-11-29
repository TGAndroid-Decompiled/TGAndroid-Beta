package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class nr9 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public nr9(int i, c61 c61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, my0[] my0VarArr) {
        this.e = c61Var;
        this.f = my0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr9.run():void");
    }

    public nr9(bs9 bs9Var, vq9 vq9Var, boolean z, File file, boolean z2, int i, xr9 xr9Var) {
        this.e = bs9Var;
        this.f = vq9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = xr9Var;
    }

    public nr9(jaa jaaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = jaaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
