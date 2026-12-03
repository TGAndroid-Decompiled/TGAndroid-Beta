package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class jzc implements jic {
    public final byte a;
    public final nzc b;
    public final k11 c;
    public final c d;

    public jzc(nzc nzcVar, k11 k11Var, c cVar, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = k11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        k11 k11Var = this.c;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                n65 n65Var = (n65) obj;
                String str2 = (String) obj2;
                k11Var.c(false);
                if (n65Var == null) {
                    c41 b0 = c41.b0(nzcVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                vzc vzcVar = new vzc();
                vzcVar.h = true;
                ArrayList arrayList = vzcVar.a;
                arrayList.clear();
                if (!n65Var.d()) {
                    arrayList.addAll(n65Var.f());
                }
                vzcVar.a0();
                vzcVar.f = new jmc(nzcVar, cVar, (byte) 29);
                nzcVar.presentFragment(vzcVar);
                return;
            default:
                k65 k65Var = (k65) obj;
                String str3 = (String) obj2;
                k11Var.c(false);
                if (k65Var == null) {
                    c41 b02 = c41.b0(nzcVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (nzcVar.f) {
                    k65Var.close();
                    return;
                } else {
                    nzcVar.e.add(k65Var);
                    vzc vzcVar2 = new vzc();
                    n65 n65Var2 = k65Var.b;
                    ArrayList arrayList2 = vzcVar2.a;
                    arrayList2.clear();
                    if (!n65Var2.d()) {
                        arrayList2.addAll(n65Var2.f());
                    }
                    vzcVar2.a0();
                    vzcVar2.f = new lyc(nzcVar, cVar, k65Var, (byte) 4);
                    nzcVar.presentFragment(vzcVar2);
                    return;
                }
        }
    }
}
