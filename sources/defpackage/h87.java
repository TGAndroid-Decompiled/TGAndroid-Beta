package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
public final class h87 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public h87(p87 p87Var, boolean z, g87 g87Var, String str, boolean z2) {
        this.d = p87Var;
        this.b = z;
        this.e = g87Var;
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
                p87 p87Var = (p87) obj3;
                p87Var.getClass();
                bm.g3(new ly6(p87Var, this.b, (g87) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                o6b o6bVar = (o6b) obj3;
                o6bVar.getClass();
                bm.g3(new ly6(o6bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TLMethod_payments_saveStarGift) obj));
                return;
        }
    }

    public h87(o6b o6bVar, boolean z, TLRPC.Document document, boolean z2, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = o6bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = tLMethod_payments_saveStarGift;
    }
}
