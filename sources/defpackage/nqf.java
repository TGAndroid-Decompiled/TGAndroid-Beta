package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class nqf implements w7f {
    public final byte a;
    public final sqf b;
    public final d21 c;
    public final c d;

    public nqf(sqf sqfVar, d21 d21Var, c cVar, byte b) {
        this.a = b;
        this.b = sqfVar;
        this.c = d21Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        d21 d21Var = this.c;
        sqf sqfVar = this.b;
        switch (b) {
            case 0:
                oa5 oa5Var = (oa5) obj;
                String str2 = (String) obj2;
                d21Var.c(false);
                if (oa5Var == null) {
                    u41 b0 = u41.b0(sqfVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                zqf zqfVar = new zqf();
                zqfVar.h = true;
                ArrayList arrayList = zqfVar.a;
                arrayList.clear();
                if (!oa5Var.e()) {
                    arrayList.addAll(oa5Var.i());
                }
                zqfVar.i0();
                zqfVar.f = new qkf(sqfVar, cVar, (byte) 20);
                sqfVar.presentFragment(zqfVar);
                return;
            default:
                la5 la5Var = (la5) obj;
                String str3 = (String) obj2;
                d21Var.c(false);
                if (la5Var == null) {
                    u41 b02 = u41.b0(sqfVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (sqfVar.f) {
                    la5Var.close();
                    return;
                } else {
                    sqfVar.e.add(la5Var);
                    zqf zqfVar2 = new zqf();
                    oa5 oa5Var2 = la5Var.b;
                    ArrayList arrayList2 = zqfVar2.a;
                    arrayList2.clear();
                    if (!oa5Var2.e()) {
                        arrayList2.addAll(oa5Var2.i());
                    }
                    zqfVar2.i0();
                    zqfVar2.f = new ocf(sqfVar, cVar, la5Var, (byte) 19);
                    sqfVar.presentFragment(zqfVar2);
                    return;
                }
        }
    }
}
