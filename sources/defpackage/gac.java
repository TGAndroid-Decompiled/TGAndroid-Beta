package defpackage;
public final class gac {
    public static final gac d = new gac(new fac[0]);
    public static final String e;
    public final int a;
    public final mh9 b;
    public int c;

    static {
        String str = wkc.a;
        e = "0";
    }

    public gac(fac... facVarArr) {
        mh9 r = cu5.r(facVarArr);
        this.b = r;
        this.a = facVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((fac) r.get(i)).equals(r.get(i3))) {
                    ood.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final fac a(int i) {
        return (fac) this.b.get(i);
    }

    public final int b(fac facVar) {
        int indexOf = this.b.indexOf(facVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gac.class == obj.getClass()) {
                gac gacVar = (gac) obj;
                if (this.a == gacVar.a && this.b.equals(gacVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.c;
        if (i == 0) {
            int hashCode = this.b.hashCode();
            this.c = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b.toString();
    }
}
