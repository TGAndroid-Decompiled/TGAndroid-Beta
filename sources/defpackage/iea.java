package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class iea implements Runnable {
    public final byte a;
    public final nga b;
    public final TLObject c;
    public final xa7 d;
    public final String e;
    public final zfa f;
    public final boolean h;
    public final zfa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public iea(nga ngaVar, TLObject tLObject, xa7 xa7Var, String str, zfa zfaVar, boolean z, zfa zfaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = tLObject;
        this.d = xa7Var;
        this.e = str;
        this.f = zfaVar;
        this.h = z;
        this.n = zfaVar2;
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
