package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.p;
public final class ii implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ii(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                Context context = (Context) obj3;
                ua3 ua3Var = (ua3) obj2;
                hi hiVar = (hi) obj;
                int i3 = ((int[]) obj4)[i];
                if (i3 == 100) {
                    new rk(context, i3, ua3Var, hiVar).show();
                    return;
                } else {
                    hiVar.a(Integer.valueOf(i3), "");
                    return;
                }
            default:
                p pVar = (p) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ij8 ij8Var = new ij8(pVar, (Runnable) obj3);
                s6c s6cVar = pVar.C0;
                if (s6cVar == null && pVar.B0 == null) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                if ((s6cVar == null && pVar.B0 == null) || i != 0) {
                    if (i >= i2 && i < arrayList.size() + i2) {
                        s6c s6cVar2 = (s6c) arrayList.get(i - i2);
                        pVar.C0 = s6cVar2;
                        ij8Var.d(null, s6cVar2.title, true, null, s6cVar2);
                        return;
                    } else if (i < arrayList2.size() - 1) {
                        p pVar2 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 2, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                        pVar2.g1 = pVar.g1;
                        pVar2.h1 = pVar.h1;
                        pVar2.J0 = pVar.G0.additional_methods.get((i - arrayList.size()) - i2);
                        pVar2.X = ij8Var;
                        pVar.presentFragment(pVar2);
                        return;
                    } else if (i == arrayList2.size() - 1) {
                        p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 2, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                        pVar3.g1 = pVar.g1;
                        pVar3.h1 = pVar.h1;
                        pVar3.X = ij8Var;
                        pVar.presentFragment(pVar3);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
