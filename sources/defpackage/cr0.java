package defpackage;

import java.util.ArrayList;
public final class cr0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new dr0[]{new fr0(4, 2131753050, 0)});
    }

    public final void b(ld ldVar) {
        if (ldVar != null) {
            dr0[][] dr0VarArr = (dr0[][]) ldVar.c;
            int length = dr0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = dr0VarArr[i].length;
                dr0[] dr0VarArr2 = new dr0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    dr0VarArr2[i2] = dr0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(dr0VarArr2);
                if ((ldVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final ld c() {
        ArrayList arrayList = this.a;
        return new ld((dr0[][]) arrayList.toArray(new dr0[arrayList.size()]), this.b, (byte) 2);
    }
}
