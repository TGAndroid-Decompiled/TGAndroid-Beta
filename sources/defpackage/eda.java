package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class eda implements Runnable {
    public final byte a;
    public final ifa b;
    public final TLObject c;
    public final ca7 d;
    public final String e;
    public final uea f;
    public final boolean h;
    public final uea n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public eda(ifa ifaVar, TLObject tLObject, ca7 ca7Var, String str, uea ueaVar, boolean z, uea ueaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = tLObject;
        this.d = ca7Var;
        this.e = str;
        this.f = ueaVar;
        this.h = z;
        this.n = ueaVar2;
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
