package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class uc7 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public uc7(cd7 cd7Var, boolean z, tc7 tc7Var, String str, boolean z2) {
        this.d = cd7Var;
        this.b = z;
        this.e = tc7Var;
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
                cd7 cd7Var = (cd7) obj3;
                cd7Var.getClass();
                cm.f3(new e37(cd7Var, this.b, (tc7) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                pcb pcbVar = (pcb) obj3;
                pcbVar.getClass();
                cm.f3(new e37(pcbVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public uc7(pcb pcbVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = pcbVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
