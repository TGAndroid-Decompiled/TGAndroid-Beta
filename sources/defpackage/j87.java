package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j87 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public j87(q87 q87Var, boolean z, i87 i87Var, String str, boolean z2) {
        this.d = q87Var;
        this.b = z;
        this.e = i87Var;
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
                q87 q87Var = (q87) obj3;
                q87Var.getClass();
                nm.h3(new ry6(q87Var, this.b, (i87) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                v4b v4bVar = (v4b) obj3;
                v4bVar.getClass();
                nm.h3(new ry6(v4bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (s9e) obj));
                return;
        }
    }

    public j87(v4b v4bVar, boolean z, TLRPC.Document document, boolean z2, s9e s9eVar) {
        this.d = v4bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = s9eVar;
    }
}
