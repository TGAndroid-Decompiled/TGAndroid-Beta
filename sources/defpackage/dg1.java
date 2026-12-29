package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dg1 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final Object f;
    public final Object g;

    public dg1(fg1 fg1Var, String str, int i, boolean z, a4d a4dVar, boolean z2) {
        this.f = fg1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = a4dVar;
        this.e = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                nm.h3(new eg1((fg1) obj2, this.d, tLObject, this.b, this.c, tL_error, (a4d) obj, this.e));
                return;
            default:
                nm.h3(new zt7((xu7) obj2, tLObject, (tu7) obj, this.b, this.c, this.d, this.e));
                return;
        }
    }

    public dg1(xu7 xu7Var, tu7 tu7Var, int i, boolean z, String str, boolean z2) {
        this.f = xu7Var;
        this.g = tu7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
