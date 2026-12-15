package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
public final class vj3 implements Runnable {
    public final byte a = 0;
    public final nm3 b;
    public final ArrayList c;
    public final int d;
    public final boolean e;
    public final HashSet f;

    public vj3(nm3 nm3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = nm3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Z3(this.d, this.c, this.e, this.f);
                return;
            default:
                this.b.L4(this.c, this.d, false, this.e, this.f);
                return;
        }
    }

    public vj3(nm3 nm3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = nm3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
