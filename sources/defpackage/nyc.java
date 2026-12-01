package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class nyc implements lhc {
    public final byte a;
    public final ryc b;
    public final x01 c;
    public final c d;

    public nyc(ryc rycVar, x01 x01Var, c cVar, byte b) {
        this.a = b;
        this.b = rycVar;
        this.c = x01Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        x01 x01Var = this.c;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                s55 s55Var = (s55) obj;
                String str2 = (String) obj2;
                x01Var.c(false);
                if (s55Var == null) {
                    p31 b0 = p31.b0(rycVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                yyc yycVar = new yyc();
                yycVar.h = true;
                ArrayList arrayList = yycVar.a;
                arrayList.clear();
                if (!s55Var.d()) {
                    arrayList.addAll(s55Var.f());
                }
                yycVar.Z();
                yycVar.f = new roc(rycVar, cVar, (byte) 28);
                rycVar.presentFragment(yycVar);
                return;
            default:
                p55 p55Var = (p55) obj;
                String str3 = (String) obj2;
                x01Var.c(false);
                if (p55Var == null) {
                    p31 b02 = p31.b0(rycVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (rycVar.f) {
                    p55Var.close();
                    return;
                } else {
                    rycVar.e.add(p55Var);
                    yyc yycVar2 = new yyc();
                    s55 s55Var2 = p55Var.b;
                    ArrayList arrayList2 = yycVar2.a;
                    arrayList2.clear();
                    if (!s55Var2.d()) {
                        arrayList2.addAll(s55Var2.f());
                    }
                    yycVar2.Z();
                    yycVar2.f = new pxc(rycVar, cVar, p55Var, (byte) 3);
                    rycVar.presentFragment(yycVar2);
                    return;
                }
        }
    }
}
