package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class jv7 extends b76 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public jv7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return b76.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final jv7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            jv7 jv7Var = (jv7) arrayList.get(i2);
            if (jv7Var.b == i) {
                return jv7Var;
            }
        }
        return null;
    }

    public final kv7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            kv7 kv7Var = (kv7) arrayList.get(i2);
            if (kv7Var.b == i) {
                return kv7Var;
            }
        }
        return null;
    }
}
