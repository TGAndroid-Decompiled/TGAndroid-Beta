package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class jma implements Runnable {
    public final byte a;
    public final noa b;
    public final TLObject c;
    public final ug7 d;
    public final String e;
    public final zna f;
    public final boolean h;
    public final zna n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public jma(noa noaVar, TLObject tLObject, ug7 ug7Var, String str, zna znaVar, boolean z, zna znaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = tLObject;
        this.d = ug7Var;
        this.e = str;
        this.f = znaVar;
        this.h = z;
        this.n = znaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
            case 1:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
            default:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                return;
        }
    }
}
