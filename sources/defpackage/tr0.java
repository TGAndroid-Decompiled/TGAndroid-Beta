package defpackage;

import java.util.ArrayList;
public final class tr0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new ur0[]{new wr0(4, 2131753020, 0)});
    }

    public final void b(pe peVar) {
        if (peVar != null) {
            ur0[][] ur0VarArr = (ur0[][]) peVar.c;
            int length = ur0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = ur0VarArr[i].length;
                ur0[] ur0VarArr2 = new ur0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    ur0VarArr2[i2] = ur0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(ur0VarArr2);
                if ((peVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final pe c() {
        ArrayList arrayList = this.a;
        return new pe((ur0[][]) arrayList.toArray(new ur0[arrayList.size()]), this.b, (byte) 2);
    }
}
