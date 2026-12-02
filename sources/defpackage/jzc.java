package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class jzc implements jic {
    public final byte a;
    public final nzc b;
    public final j11 c;
    public final c d;

    public jzc(nzc nzcVar, j11 j11Var, c cVar, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = j11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        j11 j11Var = this.c;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                m65 m65Var = (m65) obj;
                String str2 = (String) obj2;
                j11Var.c(false);
                if (m65Var == null) {
                    b41 b0 = b41.b0(nzcVar);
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
                if (!m65Var.d()) {
                    arrayList.addAll(m65Var.f());
                }
                vzcVar.a0();
                vzcVar.f = new jmc(nzcVar, cVar, (byte) 29);
                nzcVar.presentFragment(vzcVar);
                return;
            default:
                j65 j65Var = (j65) obj;
                String str3 = (String) obj2;
                j11Var.c(false);
                if (j65Var == null) {
                    b41 b02 = b41.b0(nzcVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (nzcVar.f) {
                    j65Var.close();
                    return;
                } else {
                    nzcVar.e.add(j65Var);
                    vzc vzcVar2 = new vzc();
                    m65 m65Var2 = j65Var.b;
                    ArrayList arrayList2 = vzcVar2.a;
                    arrayList2.clear();
                    if (!m65Var2.d()) {
                        arrayList2.addAll(m65Var2.f());
                    }
                    vzcVar2.a0();
                    vzcVar2.f = new lyc(nzcVar, cVar, j65Var, (byte) 4);
                    nzcVar.presentFragment(vzcVar2);
                    return;
                }
        }
    }
}
