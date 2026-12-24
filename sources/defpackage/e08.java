package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e08 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public e08(int i, f81 f81Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, i01[] i01VarArr) {
        this.e = f81Var;
        this.h = i01VarArr;
        this.d = i;
        this.b = z;
        this.n = starsSubscription;
        this.c = z2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e08.run():void");
    }

    public e08(c18 c18Var, TLObject tLObject, y08 y08Var, int i, boolean z, String str, boolean z2) {
        this.e = c18Var;
        this.f = tLObject;
        this.h = y08Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public e08(f7a f7aVar, z5a z5aVar, boolean z, File file, boolean z2, int i, b7a b7aVar) {
        this.e = f7aVar;
        this.f = z5aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = b7aVar;
    }

    public e08(eqa eqaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = eqaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
