package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class iwc implements kfc {
    public final byte a;
    public final mwc b;
    public final l11 c;
    public final c d;

    public iwc(mwc mwcVar, l11 l11Var, c cVar, byte b) {
        this.a = b;
        this.b = mwcVar;
        this.c = l11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        l11 l11Var = this.c;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                v45 v45Var = (v45) obj;
                String str2 = (String) obj2;
                l11Var.c(false);
                if (v45Var == null) {
                    d41 b0 = d41.b0(mwcVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                vwc vwcVar = new vwc();
                vwcVar.h = true;
                ArrayList arrayList = vwcVar.a;
                arrayList.clear();
                if (!v45Var.d()) {
                    arrayList.addAll(v45Var.f());
                }
                vwcVar.a0();
                vwcVar.f = new xmc(mwcVar, cVar, (byte) 25);
                mwcVar.presentFragment(vwcVar);
                return;
            default:
                s45 s45Var = (s45) obj;
                String str3 = (String) obj2;
                l11Var.c(false);
                if (s45Var == null) {
                    d41 b02 = d41.b0(mwcVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (mwcVar.f) {
                    s45Var.close();
                    return;
                } else {
                    mwcVar.e.add(s45Var);
                    vwc vwcVar2 = new vwc();
                    v45 v45Var2 = s45Var.b;
                    ArrayList arrayList2 = vwcVar2.a;
                    arrayList2.clear();
                    if (!v45Var2.d()) {
                        arrayList2.addAll(v45Var2.f());
                    }
                    vwcVar2.a0();
                    vwcVar2.f = new c9c(mwcVar, cVar, s45Var, (byte) 28);
                    mwcVar.presentFragment(vwcVar2);
                    return;
                }
        }
    }
}
