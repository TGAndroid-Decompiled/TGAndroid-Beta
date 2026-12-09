package defpackage;

import java.util.ArrayList;
public final class nr0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new or0[]{new qr0(4, 2131753051, 0)});
    }

    public final void b(qd qdVar) {
        if (qdVar != null) {
            or0[][] or0VarArr = (or0[][]) qdVar.c;
            int length = or0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = or0VarArr[i].length;
                or0[] or0VarArr2 = new or0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    or0VarArr2[i2] = or0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(or0VarArr2);
                if ((qdVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final qd c() {
        ArrayList arrayList = this.a;
        return new qd((or0[][]) arrayList.toArray(new or0[arrayList.size()]), this.b, (byte) 2);
    }
}
