package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class nna implements Runnable {
    public final byte a;
    public final wpa b;
    public final TLMethod c;
    public final vh7 d;
    public final String e;
    public final ipa f;
    public final boolean h;
    public final ipa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public nna(wpa wpaVar, TLMethod tLMethod, vh7 vh7Var, String str, ipa ipaVar, boolean z, ipa ipaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = tLMethod;
        this.d = vh7Var;
        this.e = str;
        this.f = ipaVar;
        this.h = z;
        this.n = ipaVar2;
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
