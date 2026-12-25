package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
public final class sd7 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sd7(be7 be7Var, boolean z, rd7 rd7Var, String str, boolean z2) {
        this.d = be7Var;
        this.b = z;
        this.e = rd7Var;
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
                be7 be7Var = (be7) obj3;
                be7Var.getClass();
                cn.g3(new z37(be7Var, this.b, (rd7) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                ndb ndbVar = (ndb) obj3;
                ndbVar.getClass();
                cn.g3(new z37(ndbVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TLMethod_payments_saveStarGift) obj));
                return;
        }
    }

    public sd7(ndb ndbVar, boolean z, TLRPC.Document document, boolean z2, TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift) {
        this.d = ndbVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = tLMethod_payments_saveStarGift;
    }
}
