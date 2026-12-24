package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
public final class ie7 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ie7(qe7 qe7Var, boolean z, he7 he7Var, String str, boolean z2) {
        this.d = qe7Var;
        this.b = z;
        this.e = he7Var;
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
                qe7 qe7Var = (qe7) obj3;
                qe7Var.getClass();
                cn.g3(new n47(qe7Var, this.b, (he7) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                meb mebVar = (meb) obj3;
                mebVar.getClass();
                cn.g3(new n47(mebVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TLMethod_payments_saveStarGift) obj));
                return;
        }
    }

    public ie7(meb mebVar, boolean z, TLRPC.Document document, boolean z2, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = mebVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = tLMethod_payments_saveStarGift;
    }
}
