package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class st7 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public st7(int i, l61 l61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, ry0[] ry0VarArr) {
        this.e = l61Var;
        this.h = ry0VarArr;
        this.d = i;
        this.b = z;
        this.n = starsSubscription;
        this.c = z2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st7.run():void");
    }

    public st7(su7 su7Var, TLObject tLObject, ou7 ou7Var, int i, boolean z, String str, boolean z2) {
        this.e = su7Var;
        this.f = tLObject;
        this.h = ou7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public st7(c0a c0aVar, xy9 xy9Var, boolean z, File file, boolean z2, int i, yz9 yz9Var) {
        this.e = c0aVar;
        this.f = xy9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = yz9Var;
    }

    public st7(pia piaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = piaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
