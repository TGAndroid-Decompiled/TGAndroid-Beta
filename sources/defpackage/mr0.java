package defpackage;

import java.util.ArrayList;
public final class mr0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new nr0[]{new pr0(4, 2131753052, 0)});
    }

    public final void b(qd qdVar) {
        if (qdVar != null) {
            nr0[][] nr0VarArr = (nr0[][]) qdVar.c;
            int length = nr0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = nr0VarArr[i].length;
                nr0[] nr0VarArr2 = new nr0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    nr0VarArr2[i2] = nr0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(nr0VarArr2);
                if ((qdVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final qd c() {
        ArrayList arrayList = this.a;
        return new qd((nr0[][]) arrayList.toArray(new nr0[arrayList.size()]), this.b, (byte) 2);
    }
}
