package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class gk7 extends mw5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public gk7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return mw5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final gk7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            gk7 gk7Var = (gk7) arrayList.get(i2);
            if (gk7Var.b == i) {
                return gk7Var;
            }
        }
        return null;
    }

    public final hk7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            hk7 hk7Var = (hk7) arrayList.get(i2);
            if (hk7Var.b == i) {
                return hk7Var;
            }
        }
        return null;
    }
}
