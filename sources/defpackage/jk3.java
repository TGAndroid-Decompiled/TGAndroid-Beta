package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
public final class jk3 implements Runnable {
    public final byte a = 0;
    public final zm3 b;
    public final ArrayList c;
    public final int d;
    public final boolean e;
    public final HashSet f;

    public jk3(zm3 zm3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = zm3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.g4(this.d, this.c, this.e, this.f);
                return;
            default:
                this.b.S4(this.c, this.d, false, this.e, this.f);
                return;
        }
    }

    public jk3(zm3 zm3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = zm3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
