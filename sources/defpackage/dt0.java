package defpackage;

import java.util.ArrayList;
public final class dt0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new et0[]{new gt0(4, 2131753020, 0)});
    }

    public final void b(re reVar) {
        if (reVar != null) {
            et0[][] et0VarArr = (et0[][]) reVar.c;
            int length = et0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = et0VarArr[i].length;
                et0[] et0VarArr2 = new et0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    et0VarArr2[i2] = et0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(et0VarArr2);
                if ((reVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final re c() {
        ArrayList arrayList = this.a;
        return new re((et0[][]) arrayList.toArray(new et0[arrayList.size()]), this.b, (byte) 2);
    }
}
