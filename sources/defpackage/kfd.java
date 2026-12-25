package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class kfd implements vwc {
    public final byte a;
    public final pfd b;
    public final j31 c;
    public final c d;

    public kfd(pfd pfdVar, j31 j31Var, c cVar, byte b) {
        this.a = b;
        this.b = pfdVar;
        this.c = j31Var;
        this.d = cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "NULL_ERROR";
        c cVar = this.d;
        j31 j31Var = this.c;
        pfd pfdVar = this.b;
        switch (b) {
            case 0:
                ue5 ue5Var = (ue5) obj;
                String str2 = (String) obj2;
                j31Var.c(false);
                if (ue5Var == null) {
                    b61 b0 = b61.b0(pfdVar);
                    if (str2 != null) {
                        str = str2;
                    }
                    b0.f0(str, false);
                    return;
                }
                wfd wfdVar = new wfd();
                wfdVar.h = true;
                ArrayList arrayList = wfdVar.a;
                arrayList.clear();
                if (!ue5Var.e()) {
                    arrayList.addAll(ue5Var.i());
                }
                wfdVar.h0();
                wfdVar.f = new l9d(pfdVar, cVar, (byte) 21);
                pfdVar.presentFragment(wfdVar);
                return;
            default:
                re5 re5Var = (re5) obj;
                String str3 = (String) obj2;
                j31Var.c(false);
                if (re5Var == null) {
                    b61 b02 = b61.b0(pfdVar);
                    if (str3 != null) {
                        str = str3;
                    }
                    b02.f0(str, false);
                    return;
                } else if (pfdVar.f) {
                    re5Var.close();
                    return;
                } else {
                    pfdVar.e.add(re5Var);
                    wfd wfdVar2 = new wfd();
                    ue5 ue5Var2 = re5Var.b;
                    ArrayList arrayList2 = wfdVar2.a;
                    arrayList2.clear();
                    if (!ue5Var2.e()) {
                        arrayList2.addAll(ue5Var2.i());
                    }
                    wfdVar2.h0();
                    wfdVar2.f = new l1d(pfdVar, cVar, re5Var, (byte) 19);
                    pfdVar.presentFragment(wfdVar2);
                    return;
                }
        }
    }
}
