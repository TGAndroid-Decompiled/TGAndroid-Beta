package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
public final class la extends mre {
    public final byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public la(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                ma maVar = (ma) this.b.get(i);
                ma maVar2 = (ma) this.c.get(i2);
                if (maVar.a != maVar2.a) {
                    return false;
                }
                return maVar.a(maVar2);
            default:
                return true;
        }
    }

    @Override
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                ma maVar = (ma) this.b.get(i);
                ma maVar2 = (ma) this.c.get(i2);
                if (maVar.a != maVar2.a) {
                    return false;
                }
                return maVar.equals(maVar2);
            default:
                c8c c8cVar = (c8c) this.b.get(i);
                c8c c8cVar2 = (c8c) this.c.get(i2);
                if (c8cVar.a != c8cVar2.a || !Objects.equals(c8cVar.b, c8cVar2.b)) {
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

    public la() {
    }
}
