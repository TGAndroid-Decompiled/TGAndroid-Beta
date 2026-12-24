package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class fga implements Runnable {
    public final byte a;
    public final pia b;
    public final TLMethod c;
    public final fc7 d;
    public final String e;
    public final bia f;
    public final boolean h;
    public final bia n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public fga(pia piaVar, TLMethod tLMethod, fc7 fc7Var, String str, bia biaVar, boolean z, bia biaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = tLMethod;
        this.d = fc7Var;
        this.e = str;
        this.f = biaVar;
        this.h = z;
        this.n = biaVar2;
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
