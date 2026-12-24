package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class d7d implements vpc {
    public final byte a;
    public final h7d b;
    public final r11 c;
    public final c d;

    public d7d(h7d h7dVar, r11 r11Var, c cVar, byte b) {
        this.a = b;
        this.b = h7dVar;
        this.c = r11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        r11 r11Var = this.c;
        h7d h7dVar = this.b;
        switch (b) {
            case 0:
                j95 j95Var = (j95) obj;
                String str2 = (String) obj2;
                r11Var.c(false);
                if (j95Var == null) {
                    j41 b0 = j41.b0(h7dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                o7d o7dVar = new o7d();
                o7dVar.h = true;
                ArrayList arrayList = o7dVar.a;
                arrayList.clear();
                if (!j95Var.e()) {
                    arrayList.addAll(j95Var.g());
                }
                o7dVar.a0();
                o7dVar.f = new c5d(h7dVar, cVar, (byte) 7);
                h7dVar.presentFragment(o7dVar);
                return;
            default:
                g95 g95Var = (g95) obj;
                String str3 = (String) obj2;
                r11Var.c(false);
                if (g95Var == null) {
                    j41 b02 = j41.b0(h7dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (h7dVar.f) {
                    g95Var.close();
                    return;
                } else {
                    h7dVar.e.add(g95Var);
                    o7d o7dVar2 = new o7d();
                    j95 j95Var2 = g95Var.b;
                    ArrayList arrayList2 = o7dVar2.a;
                    arrayList2.clear();
                    if (!j95Var2.e()) {
                        arrayList2.addAll(j95Var2.g());
                    }
                    o7dVar2.a0();
                    o7dVar2.f = new ptc(h7dVar, cVar, g95Var, (byte) 19);
                    h7dVar.presentFragment(o7dVar2);
                    return;
                }
        }
    }
}
