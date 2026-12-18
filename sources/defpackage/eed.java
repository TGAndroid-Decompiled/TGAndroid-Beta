package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class eed implements rvc {
    public final byte a;
    public final jed b;
    public final k21 c;
    public final c d;

    public eed(jed jedVar, k21 k21Var, c cVar, byte b) {
        this.a = b;
        this.b = jedVar;
        this.c = k21Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        k21 k21Var = this.c;
        jed jedVar = this.b;
        switch (b) {
            case 0:
                pd5 pd5Var = (pd5) obj;
                String str2 = (String) obj2;
                k21Var.c(false);
                if (pd5Var == null) {
                    d51 b0 = d51.b0(jedVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                red redVar = new red();
                redVar.h = true;
                ArrayList arrayList = redVar.a;
                arrayList.clear();
                if (!pd5Var.d()) {
                    arrayList.addAll(pd5Var.h());
                }
                redVar.h0();
                redVar.f = new mad(jedVar, cVar, (byte) 12);
                jedVar.presentFragment(redVar);
                return;
            default:
                md5 md5Var = (md5) obj;
                String str3 = (String) obj2;
                k21Var.c(false);
                if (md5Var == null) {
                    d51 b02 = d51.b0(jedVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (jedVar.f) {
                    md5Var.close();
                    return;
                } else {
                    jedVar.e.add(md5Var);
                    red redVar2 = new red();
                    pd5 pd5Var2 = md5Var.b;
                    ArrayList arrayList2 = redVar2.a;
                    arrayList2.clear();
                    if (!pd5Var2.d()) {
                        arrayList2.addAll(pd5Var2.h());
                    }
                    redVar2.h0();
                    redVar2.f = new i4d(jedVar, cVar, md5Var, (byte) 14);
                    jedVar.presentFragment(redVar2);
                    return;
                }
        }
    }
}
