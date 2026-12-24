package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class rgd implements dyc {
    public final byte a;
    public final wgd b;
    public final l31 c;
    public final c d;

    public rgd(wgd wgdVar, l31 l31Var, c cVar, byte b) {
        this.a = b;
        this.b = wgdVar;
        this.c = l31Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        l31 l31Var = this.c;
        wgd wgdVar = this.b;
        switch (b) {
            case 0:
                ye5 ye5Var = (ye5) obj;
                String str2 = (String) obj2;
                l31Var.c(false);
                if (ye5Var == null) {
                    d61 b0 = d61.b0(wgdVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                ehd ehdVar = new ehd();
                ehdVar.h = true;
                ArrayList arrayList = ehdVar.a;
                arrayList.clear();
                if (!ye5Var.e()) {
                    arrayList.addAll(ye5Var.i());
                }
                ehdVar.h0();
                ehdVar.f = new a9d(wgdVar, cVar, (byte) 23);
                wgdVar.presentFragment(ehdVar);
                return;
            default:
                ve5 ve5Var = (ve5) obj;
                String str3 = (String) obj2;
                l31Var.c(false);
                if (ve5Var == null) {
                    d61 b02 = d61.b0(wgdVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (wgdVar.f) {
                    ve5Var.close();
                    return;
                } else {
                    wgdVar.e.add(ve5Var);
                    ehd ehdVar2 = new ehd();
                    ye5 ye5Var2 = ve5Var.b;
                    ArrayList arrayList2 = ehdVar2.a;
                    arrayList2.clear();
                    if (!ye5Var2.e()) {
                        arrayList2.addAll(ye5Var2.i());
                    }
                    ehdVar2.h0();
                    ehdVar2.f = new d0d(wgdVar, cVar, ve5Var, (byte) 22);
                    wgdVar.presentFragment(ehdVar2);
                    return;
                }
        }
    }
}
