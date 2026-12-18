package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class d5a implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public d5a(int i, f71 f71Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, jz0[] jz0VarArr) {
        this.e = f71Var;
        this.f = jz0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5a.run():void");
    }

    public d5a(r5a r5aVar, k4a k4aVar, boolean z, File file, boolean z2, int i, n5a n5aVar) {
        this.e = r5aVar;
        this.f = k4aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = n5aVar;
    }

    public d5a(noa noaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = noaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
