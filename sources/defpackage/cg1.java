package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cg1 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final Object f;
    public final Object g;

    public cg1(eg1 eg1Var, String str, int i, boolean z, g1d g1dVar, boolean z2) {
        this.f = eg1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = g1dVar;
        this.e = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                nm.h3(new dg1((eg1) obj2, this.d, tLObject, this.b, this.c, tL_error, (g1d) obj, this.e));
                return;
            default:
                nm.h3(new us7((st7) obj2, tLObject, (ot7) obj, this.b, this.c, this.d, this.e));
                return;
        }
    }

    public cg1(st7 st7Var, ot7 ot7Var, int i, boolean z, String str, boolean z2) {
        this.f = st7Var;
        this.g = ot7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
