package defpackage;

import java.util.ArrayList;
public final class ir0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new jr0[]{new lr0(4, 2131753051, 0)});
    }

    public final void b(rd rdVar) {
        if (rdVar != null) {
            jr0[][] jr0VarArr = (jr0[][]) rdVar.c;
            int length = jr0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = jr0VarArr[i].length;
                jr0[] jr0VarArr2 = new jr0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    jr0VarArr2[i2] = jr0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(jr0VarArr2);
                if ((rdVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final rd c() {
        ArrayList arrayList = this.a;
        return new rd((jr0[][]) arrayList.toArray(new jr0[arrayList.size()]), this.b, (byte) 2);
    }
}
