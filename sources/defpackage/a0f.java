package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class a0f implements jhe {
    public final byte a;
    public final f0f b;
    public final f31 c;
    public final c d;

    public a0f(f0f f0fVar, f31 f31Var, c cVar, byte b) {
        this.a = b;
        this.b = f0fVar;
        this.c = f31Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        f31 f31Var = this.c;
        f0f f0fVar = this.b;
        switch (b) {
            case 0:
                re5 re5Var = (re5) obj;
                String str2 = (String) obj2;
                f31Var.c(false);
                if (re5Var == null) {
                    x51 b0 = x51.b0(f0fVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                m0f m0fVar = new m0f();
                m0fVar.h = true;
                ArrayList arrayList = m0fVar.a;
                arrayList.clear();
                if (!re5Var.e()) {
                    arrayList.addAll(re5Var.i());
                }
                m0fVar.i0();
                m0fVar.f = new lse(f0fVar, cVar, (byte) 23);
                f0fVar.presentFragment(m0fVar);
                return;
            default:
                oe5 oe5Var = (oe5) obj;
                String str3 = (String) obj2;
                f31Var.c(false);
                if (oe5Var == null) {
                    x51 b02 = x51.b0(f0fVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (f0fVar.f) {
                    oe5Var.close();
                    return;
                } else {
                    f0fVar.e.add(oe5Var);
                    m0f m0fVar2 = new m0f();
                    re5 re5Var2 = oe5Var.b;
                    ArrayList arrayList2 = m0fVar2.a;
                    arrayList2.clear();
                    if (!re5Var2.e()) {
                        arrayList2.addAll(re5Var2.i());
                    }
                    m0fVar2.i0();
                    m0fVar2.f = new yle(f0fVar, cVar, oe5Var, (byte) 20);
                    f0fVar.presentFragment(m0fVar2);
                    return;
                }
        }
    }
}
