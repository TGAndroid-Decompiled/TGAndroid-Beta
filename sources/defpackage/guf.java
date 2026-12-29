package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class guf implements nbf {
    public final byte a;
    public final luf b;
    public final e21 c;
    public final c d;

    public guf(luf lufVar, e21 e21Var, c cVar, byte b) {
        this.a = b;
        this.b = lufVar;
        this.c = e21Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        e21 e21Var = this.c;
        luf lufVar = this.b;
        switch (b) {
            case 0:
                pa5 pa5Var = (pa5) obj;
                String str2 = (String) obj2;
                e21Var.c(false);
                if (pa5Var == null) {
                    v41 b0 = v41.b0(lufVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                suf sufVar = new suf();
                sufVar.h = true;
                ArrayList arrayList = sufVar.a;
                arrayList.clear();
                if (!pa5Var.e()) {
                    arrayList.addAll(pa5Var.i());
                }
                sufVar.i0();
                sufVar.f = new lkf(lufVar, cVar, (byte) 27);
                lufVar.presentFragment(sufVar);
                return;
            default:
                ma5 ma5Var = (ma5) obj;
                String str3 = (String) obj2;
                e21Var.c(false);
                if (ma5Var == null) {
                    v41 b02 = v41.b0(lufVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (lufVar.f) {
                    ma5Var.close();
                    return;
                } else {
                    lufVar.e.add(ma5Var);
                    suf sufVar2 = new suf();
                    pa5 pa5Var2 = ma5Var.b;
                    ArrayList arrayList2 = sufVar2.a;
                    arrayList2.clear();
                    if (!pa5Var2.e()) {
                        arrayList2.addAll(pa5Var2.i());
                    }
                    sufVar2.i0();
                    sufVar2.f = new def(lufVar, cVar, ma5Var, (byte) 21);
                    lufVar.presentFragment(sufVar2);
                    return;
                }
        }
    }
}
