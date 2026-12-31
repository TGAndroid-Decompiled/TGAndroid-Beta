package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class of1 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final Object f;
    public final Object g;

    public of1(qf1 qf1Var, String str, int i, boolean z, sad sadVar, boolean z2) {
        this.f = qf1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = sadVar;
        this.e = z2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                pm.h3(new pf1((qf1) obj2, this.d, tLObject, this.b, this.c, jxbVar, (sad) obj, this.e));
                return;
            default:
                pm.h3(new vp7((rq7) obj2, tLObject, (nq7) obj, this.b, this.c, this.d, this.e));
                return;
        }
    }

    public of1(rq7 rq7Var, nq7 nq7Var, int i, boolean z, String str, boolean z2) {
        this.f = rq7Var;
        this.g = nq7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
