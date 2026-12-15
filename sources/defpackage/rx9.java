package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class rx9 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rx9(int i, o61 o61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, vy0[] vy0VarArr) {
        this.e = o61Var;
        this.f = vy0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx9.run():void");
    }

    public rx9(fy9 fy9Var, zw9 zw9Var, boolean z, File file, boolean z2, int i, by9 by9Var) {
        this.e = fy9Var;
        this.f = zw9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = by9Var;
    }

    public rx9(qga qgaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = qgaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
