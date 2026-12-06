package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class f1d implements fkc {
    public final byte a;
    public final j1d b;
    public final p11 c;
    public final c d;

    public f1d(j1d j1dVar, p11 p11Var, c cVar, byte b) {
        this.a = b;
        this.b = j1dVar;
        this.c = p11Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        p11 p11Var = this.c;
        j1d j1dVar = this.b;
        switch (b) {
            case 0:
                b75 b75Var = (b75) obj;
                String str2 = (String) obj2;
                p11Var.c(false);
                if (b75Var == null) {
                    h41 b0 = h41.b0(j1dVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                q1d q1dVar = new q1d();
                q1dVar.h = true;
                ArrayList arrayList = q1dVar.a;
                arrayList.clear();
                if (!b75Var.d()) {
                    arrayList.addAll(b75Var.f());
                }
                q1dVar.a0();
                q1dVar.f = new pxc(j1dVar, cVar, (byte) 10);
                j1dVar.presentFragment(q1dVar);
                return;
            default:
                y65 y65Var = (y65) obj;
                String str3 = (String) obj2;
                p11Var.c(false);
                if (y65Var == null) {
                    h41 b02 = h41.b0(j1dVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (j1dVar.f) {
                    y65Var.close();
                    return;
                } else {
                    j1dVar.e.add(y65Var);
                    q1d q1dVar2 = new q1d();
                    b75 b75Var2 = y65Var.b;
                    ArrayList arrayList2 = q1dVar2.a;
                    arrayList2.clear();
                    if (!b75Var2.d()) {
                        arrayList2.addAll(b75Var2.f());
                    }
                    q1dVar2.a0();
                    q1dVar2.f = new azc(j1dVar, cVar, y65Var, (byte) 6);
                    j1dVar.presentFragment(q1dVar2);
                    return;
                }
        }
    }
}
