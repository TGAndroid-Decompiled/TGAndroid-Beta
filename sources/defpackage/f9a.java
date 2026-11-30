package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class f9a implements Runnable {
    public final byte a;
    public final kba b;
    public final TLObject c;
    public final a77 d;
    public final String e;
    public final vaa f;
    public final boolean h;
    public final vaa n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public f9a(kba kbaVar, TLObject tLObject, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = tLObject;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.h = z;
        this.n = vaaVar2;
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
