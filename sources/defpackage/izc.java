package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class izc implements iic {
    public final byte a;
    public final mzc b;
    public final j11 c;
    public final c d;

    public izc(mzc mzcVar, j11 j11Var, c cVar, byte b) {
        this.a = b;
        this.b = mzcVar;
        this.c = j11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        j11 j11Var = this.c;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                l65 l65Var = (l65) obj;
                String str2 = (String) obj2;
                j11Var.c(false);
                if (l65Var == null) {
                    b41 b0 = b41.b0(mzcVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                uzc uzcVar = new uzc();
                uzcVar.h = true;
                ArrayList arrayList = uzcVar.a;
                arrayList.clear();
                if (!l65Var.d()) {
                    arrayList.addAll(l65Var.f());
                }
                uzcVar.a0();
                uzcVar.f = new imc(mzcVar, cVar, (byte) 29);
                mzcVar.presentFragment(uzcVar);
                return;
            default:
                i65 i65Var = (i65) obj;
                String str3 = (String) obj2;
                j11Var.c(false);
                if (i65Var == null) {
                    b41 b02 = b41.b0(mzcVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (mzcVar.f) {
                    i65Var.close();
                    return;
                } else {
                    mzcVar.e.add(i65Var);
                    uzc uzcVar2 = new uzc();
                    l65 l65Var2 = i65Var.b;
                    ArrayList arrayList2 = uzcVar2.a;
                    arrayList2.clear();
                    if (!l65Var2.d()) {
                        arrayList2.addAll(l65Var2.f());
                    }
                    uzcVar2.a0();
                    uzcVar2.f = new kyc(mzcVar, cVar, i65Var, (byte) 4);
                    mzcVar.presentFragment(uzcVar2);
                    return;
                }
        }
    }
}
