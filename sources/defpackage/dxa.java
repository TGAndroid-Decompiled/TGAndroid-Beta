package defpackage;

import java.util.ArrayList;
public final class dxa {
    public final xk a;
    public final jqd b;
    public final wk c;

    public dxa(xk xkVar, jqd jqdVar) {
        long j;
        this.a = xkVar;
        this.b = jqdVar;
        l0b[][] l0bVarArr = l0b.S;
        if (jqdVar != null) {
            ArrayList<i9c> arrayList = jqdVar.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                i9c i9cVar = arrayList.get(i);
                i++;
                j += i9cVar.amount;
            }
        } else {
            j = 0;
        }
        xk xkVar2 = xk.a;
        if (xkVar == xkVar2) {
            this.c = wk.h(j, xkVar2);
            return;
        }
        xk xkVar3 = xk.b;
        if (xkVar == xkVar3) {
            this.c = wk.j(j, xkVar3);
        } else {
            this.c = wk.j(0L, xkVar2);
        }
    }
}
