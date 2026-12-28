package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c77 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public c77(k77 k77Var, boolean z, b77 b77Var, String str, boolean z2) {
        this.d = k77Var;
        this.b = z;
        this.e = b77Var;
        this.f = str;
        this.c = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                k77 k77Var = (k77) obj3;
                k77Var.getClass();
                nm.h3(new lx6(k77Var, this.b, (b77) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                c3b c3bVar = (c3b) obj3;
                c3bVar.getClass();
                nm.h3(new lx6(c3bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (v6e) obj));
                return;
        }
    }

    public c77(c3b c3bVar, boolean z, TLRPC.Document document, boolean z2, v6e v6eVar) {
        this.d = c3bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = v6eVar;
    }
}
