package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class hw9 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public hw9(int i, l61 l61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, vy0[] vy0VarArr) {
        this.e = l61Var;
        this.f = vy0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw9.run():void");
    }

    public hw9(ww9 ww9Var, pv9 pv9Var, boolean z, File file, boolean z2, int i, sw9 sw9Var) {
        this.e = ww9Var;
        this.f = pv9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = sw9Var;
    }

    public hw9(ifa ifaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ifaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
