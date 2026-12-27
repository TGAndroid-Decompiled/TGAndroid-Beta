package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ae7 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ae7(ie7 ie7Var, boolean z, zd7 zd7Var, String str, boolean z2) {
        this.d = ie7Var;
        this.b = z;
        this.e = zd7Var;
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
                ie7 ie7Var = (ie7) obj3;
                ie7Var.getClass();
                an.h3(new g47(ie7Var, this.b, (zd7) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                geb gebVar = (geb) obj3;
                gebVar.getClass();
                an.h3(new g47(gebVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (xed) obj));
                return;
        }
    }

    public ae7(geb gebVar, boolean z, TLRPC.Document document, boolean z2, xed xedVar) {
        this.d = gebVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = xedVar;
    }
}
