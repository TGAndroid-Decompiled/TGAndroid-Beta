package defpackage;

import java.util.ArrayList;
public final class bs0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new cs0[]{new es0(4, 2131753020, 0)});
    }

    public final void b(ne neVar) {
        if (neVar != null) {
            cs0[][] cs0VarArr = (cs0[][]) neVar.c;
            int length = cs0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = cs0VarArr[i].length;
                cs0[] cs0VarArr2 = new cs0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    cs0VarArr2[i2] = cs0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(cs0VarArr2);
                if ((neVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final ne c() {
        ArrayList arrayList = this.a;
        return new ne((cs0[][]) arrayList.toArray(new cs0[arrayList.size()]), this.b, (byte) 2);
    }
}
