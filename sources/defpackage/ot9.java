package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ot9 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ot9(int i, o51 o51Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, yx0[] yx0VarArr) {
        this.e = o51Var;
        this.f = yx0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ot9.run():void");
    }

    public ot9(cu9 cu9Var, ws9 ws9Var, boolean z, File file, boolean z2, int i, yt9 yt9Var) {
        this.e = cu9Var;
        this.f = ws9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = yt9Var;
    }

    public ot9(nca ncaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ncaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
