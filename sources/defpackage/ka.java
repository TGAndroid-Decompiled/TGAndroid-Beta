package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class ka extends uhh {
    public final byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ka(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                la laVar = (la) this.b.get(i);
                la laVar2 = (la) this.c.get(i2);
                if (laVar.a != laVar2.a) {
                    return false;
                }
                return laVar.a(laVar2);
            default:
                return true;
        }
    }

    @Override
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                la laVar = (la) this.b.get(i);
                la laVar2 = (la) this.c.get(i2);
                if (laVar.a != laVar2.a) {
                    return false;
                }
                return laVar.equals(laVar2);
            default:
                kve kveVar = (kve) this.b.get(i);
                kve kveVar2 = (kve) this.c.get(i2);
                if (kveVar.a != kveVar2.a || !Objects.equals(kveVar.b, kveVar2.b)) {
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

    public ka() {
    }
}
