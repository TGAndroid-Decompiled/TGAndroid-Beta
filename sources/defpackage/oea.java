package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
public final class oea implements Runnable {
    public final byte a;
    public final tga b;
    public final TLObject c;
    public final db7 d;
    public final String e;
    public final fga f;
    public final boolean h;
    public final fga n;
    public final Object r;
    public final HashMap s;
    public final boolean w;

    public oea(tga tgaVar, TLObject tLObject, db7 db7Var, String str, fga fgaVar, boolean z, fga fgaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = tLObject;
        this.d = db7Var;
        this.e = str;
        this.f = fgaVar;
        this.h = z;
        this.n = fgaVar2;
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
