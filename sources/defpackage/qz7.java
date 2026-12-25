package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qz7 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qz7(int i, d81 d81Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, h01[] h01VarArr) {
        this.e = d81Var;
        this.h = h01VarArr;
        this.d = i;
        this.b = z;
        this.n = starsSubscription;
        this.c = z2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz7.run():void");
    }

    public qz7(o08 o08Var, TLObject tLObject, k08 k08Var, int i, boolean z, String str, boolean z2) {
        this.e = o08Var;
        this.f = tLObject;
        this.h = k08Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public qz7(f6a f6aVar, y4a y4aVar, boolean z, File file, boolean z2, int i, b6a b6aVar) {
        this.e = f6aVar;
        this.f = y4aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = b6aVar;
    }

    public qz7(epa epaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = epaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
