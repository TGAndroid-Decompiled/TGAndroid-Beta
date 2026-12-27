package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class a08 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public a08(int i, z71 z71Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, d01[] d01VarArr) {
        this.e = z71Var;
        this.h = d01VarArr;
        this.d = i;
        this.b = z;
        this.n = starsSubscription;
        this.c = z2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a08.run():void");
    }

    public a08(y08 y08Var, TLObject tLObject, u08 u08Var, int i, boolean z, String str, boolean z2) {
        this.e = y08Var;
        this.f = tLObject;
        this.h = u08Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public a08(y6a y6aVar, q5a q5aVar, boolean z, File file, boolean z2, int i, u6a u6aVar) {
        this.e = y6aVar;
        this.f = q5aVar;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = u6aVar;
    }

    public a08(wpa wpaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = wpaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
