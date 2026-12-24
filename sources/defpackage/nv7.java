package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class nv7 extends j76 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public nv7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return j76.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final nv7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            nv7 nv7Var = (nv7) arrayList.get(i2);
            if (nv7Var.b == i) {
                return nv7Var;
            }
        }
        return null;
    }

    public final ov7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ov7 ov7Var = (ov7) arrayList.get(i2);
            if (ov7Var.b == i) {
                return ov7Var;
            }
        }
        return null;
    }
}
