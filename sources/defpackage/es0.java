package defpackage;

import java.util.ArrayList;
public final class es0 {
    public final ArrayList a = new ArrayList();
    public int b;

    public final void a() {
        this.a.add(new fs0[]{new hs0(4, 2131753052, 0)});
    }

    public final void b(rd rdVar) {
        if (rdVar != null) {
            fs0[][] fs0VarArr = (fs0[][]) rdVar.c;
            int length = fs0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = fs0VarArr[i].length;
                fs0[] fs0VarArr2 = new fs0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    fs0VarArr2[i2] = fs0VarArr[i][i2];
                }
                ArrayList arrayList = this.a;
                arrayList.add(fs0VarArr2);
                if ((rdVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final rd c() {
        ArrayList arrayList = this.a;
        return new rd((fs0[][]) arrayList.toArray(new fs0[arrayList.size()]), this.b, (byte) 2);
    }
}
