package defpackage;
public final class ecc {
    public static final ecc d = new ecc(new dcc[0]);
    public static final String e;
    public final int a;
    public final li9 b;
    public int c;

    static {
        String str = smc.a;
        e = "0";
    }

    public ecc(dcc... dccVarArr) {
        li9 r = bv5.r(dccVarArr);
        this.b = r;
        this.a = dccVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((dcc) r.get(i)).equals(r.get(i3))) {
                    nqd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final dcc a(int i) {
        return (dcc) this.b.get(i);
    }

    public final int b(dcc dccVar) {
        int indexOf = this.b.indexOf(dccVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ecc.class == obj.getClass()) {
                ecc eccVar = (ecc) obj;
                if (this.a == eccVar.a && this.b.equals(eccVar.b)) {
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
