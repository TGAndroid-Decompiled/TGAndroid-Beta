package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class oyc implements ohc {
    public final byte a;
    public final syc b;
    public final x01 c;
    public final c d;

    public oyc(syc sycVar, x01 x01Var, c cVar, byte b) {
        this.a = b;
        this.b = sycVar;
        this.c = x01Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        x01 x01Var = this.c;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                r55 r55Var = (r55) obj;
                String str2 = (String) obj2;
                x01Var.c(false);
                if (r55Var == null) {
                    p31 b0 = p31.b0(sycVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                azc azcVar = new azc();
                azcVar.h = true;
                ArrayList arrayList = azcVar.a;
                arrayList.clear();
                if (!r55Var.d()) {
                    arrayList.addAll(r55Var.f());
                }
                azcVar.a0();
                azcVar.f = new olc(sycVar, cVar, (byte) 29);
                sycVar.presentFragment(azcVar);
                return;
            default:
                o55 o55Var = (o55) obj;
                String str3 = (String) obj2;
                x01Var.c(false);
                if (o55Var == null) {
                    p31 b02 = p31.b0(sycVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (sycVar.f) {
                    o55Var.close();
                    return;
                } else {
                    sycVar.e.add(o55Var);
                    azc azcVar2 = new azc();
                    r55 r55Var2 = o55Var.b;
                    ArrayList arrayList2 = azcVar2.a;
                    arrayList2.clear();
                    if (!r55Var2.d()) {
                        arrayList2.addAll(r55Var2.f());
                    }
                    azcVar2.a0();
                    azcVar2.f = new pxc(sycVar, cVar, o55Var, (byte) 4);
                    sycVar.presentFragment(azcVar2);
                    return;
                }
        }
    }
}
