package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class kyc implements ihc {
    public final byte a;
    public final oyc b;
    public final x01 c;
    public final c d;

    public kyc(oyc oycVar, x01 x01Var, c cVar, byte b) {
        this.a = b;
        this.b = oycVar;
        this.c = x01Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        x01 x01Var = this.c;
        oyc oycVar = this.b;
        switch (b) {
            case 0:
                r55 r55Var = (r55) obj;
                String str2 = (String) obj2;
                x01Var.c(false);
                if (r55Var == null) {
                    p31 b0 = p31.b0(oycVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                vyc vycVar = new vyc();
                vycVar.h = true;
                ArrayList arrayList = vycVar.a;
                arrayList.clear();
                if (!r55Var.d()) {
                    arrayList.addAll(r55Var.f());
                }
                vycVar.Z();
                vycVar.f = new ooc(oycVar, cVar, (byte) 28);
                oycVar.presentFragment(vycVar);
                return;
            default:
                o55 o55Var = (o55) obj;
                String str3 = (String) obj2;
                x01Var.c(false);
                if (o55Var == null) {
                    p31 b02 = p31.b0(oycVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (oycVar.f) {
                    o55Var.close();
                    return;
                } else {
                    oycVar.e.add(o55Var);
                    vyc vycVar2 = new vyc();
                    r55 r55Var2 = o55Var.b;
                    ArrayList arrayList2 = vycVar2.a;
                    arrayList2.clear();
                    if (!r55Var2.d()) {
                        arrayList2.addAll(r55Var2.f());
                    }
                    vycVar2.Z();
                    vycVar2.f = new mxc(oycVar, cVar, o55Var, (byte) 3);
                    oycVar.presentFragment(vycVar2);
                    return;
                }
        }
    }
}
