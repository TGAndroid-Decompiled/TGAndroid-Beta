package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class un7 extends zz5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public un7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return zz5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final un7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            un7 un7Var = (un7) arrayList.get(i2);
            if (un7Var.b == i) {
                return un7Var;
            }
        }
        return null;
    }

    public final vn7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vn7 vn7Var = (vn7) arrayList.get(i2);
            if (vn7Var.b == i) {
                return vn7Var;
            }
        }
        return null;
    }
}
