package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class b47 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public b47(j47 j47Var, boolean z, a47 a47Var, String str, boolean z2) {
        this.d = j47Var;
        this.b = z;
        this.e = a47Var;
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
                j47 j47Var = (j47) obj3;
                j47Var.getClass();
                gl.d3(new iu6(j47Var, this.b, (a47) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                wza wzaVar = (wza) obj3;
                wzaVar.getClass();
                gl.d3(new iu6(wzaVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public b47(wza wzaVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = wzaVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
