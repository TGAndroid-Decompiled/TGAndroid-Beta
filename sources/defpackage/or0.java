package defpackage;

import java.util.ArrayList;
public final class or0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new pr0[]{new rr0(4, 2131753052, 0)});
    }

    public final void b(qd qdVar) {
        if (qdVar != null) {
            pr0[][] pr0VarArr = (pr0[][]) qdVar.c;
            int length = pr0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = pr0VarArr[i].length;
                pr0[] pr0VarArr2 = new pr0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    pr0VarArr2[i2] = pr0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(pr0VarArr2);
                if ((qdVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final qd c() {
        ArrayList arrayList = this.a;
        return new qd((pr0[][]) arrayList.toArray(new pr0[arrayList.size()]), this.b, (byte) 2);
    }
}
