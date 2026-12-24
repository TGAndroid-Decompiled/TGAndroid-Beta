package defpackage;

import java.util.ArrayList;
public final class et0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new ft0[]{new ht0(4, 2131753020, 0)});
    }

    public final void b(re reVar) {
        if (reVar != null) {
            ft0[][] ft0VarArr = (ft0[][]) reVar.c;
            int length = ft0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = ft0VarArr[i].length;
                ft0[] ft0VarArr2 = new ft0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    ft0VarArr2[i2] = ft0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(ft0VarArr2);
                if ((reVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final re c() {
        ArrayList arrayList = this.a;
        return new re((ft0[][]) arrayList.toArray(new ft0[arrayList.size()]), this.b, (byte) 2);
    }
}
