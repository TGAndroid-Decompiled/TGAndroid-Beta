package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class ma extends rte {
    public final byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ma(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                na naVar = (na) this.b.get(i);
                na naVar2 = (na) this.c.get(i2);
                if (naVar.a != naVar2.a) {
                    return false;
                }
                return naVar.a(naVar2);
            default:
                return true;
        }
    }

    @Override
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                na naVar = (na) this.b.get(i);
                na naVar2 = (na) this.c.get(i2);
                if (naVar.a != naVar2.a) {
                    return false;
                }
                return naVar.equals(naVar2);
            default:
                iac iacVar = (iac) this.b.get(i);
                iac iacVar2 = (iac) this.c.get(i2);
                if (iacVar.a != iacVar2.a || !Objects.equals(iacVar.b, iacVar2.b)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int c() {
        switch (this.a) {
            case 0:
                return this.c.size();
            default:
                return this.c.size();
        }
    }

    @Override
    public final int d() {
        switch (this.a) {
            case 0:
                return this.b.size();
            default:
                return this.b.size();
        }
    }

    public ma() {
    }
}
