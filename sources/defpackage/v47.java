package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v47 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public v47(d57 d57Var, boolean z, u47 u47Var, String str, boolean z2) {
        this.d = d57Var;
        this.b = z;
        this.e = u47Var;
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
                d57 d57Var = (d57) obj3;
                d57Var.getClass();
                pl.e3(new cv6(d57Var, this.b, (u47) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                q0b q0bVar = (q0b) obj3;
                q0bVar.getClass();
                pl.e3(new cv6(q0bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public v47(q0b q0bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = q0bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
