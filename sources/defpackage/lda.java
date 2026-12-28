package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class lda implements Runnable {
    public final byte a;
    public final vfa b;
    public final TLMethod c;
    public final xa7 d;
    public final String e;
    public final hfa f;
    public final boolean h;
    public final hfa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public lda(vfa vfaVar, TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, boolean z, hfa hfaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = tLMethod;
        this.d = xa7Var;
        this.e = str;
        this.f = hfaVar;
        this.h = z;
        this.n = hfaVar2;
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
