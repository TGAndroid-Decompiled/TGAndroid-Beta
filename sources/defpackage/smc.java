package defpackage;
public final class smc {
    public static final smc d = new smc(new rmc[0]);
    public static final String e;
    public final int a;
    public final zq9 b;
    public int c;

    static {
        String str = ayc.a;
        e = "0";
    }

    public smc(rmc... rmcVarArr) {
        zq9 r = b16.r(rmcVarArr);
        this.b = r;
        this.a = rmcVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((rmc) r.get(i)).equals(r.get(i3))) {
                    j3e.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final rmc a(int i) {
        return (rmc) this.b.get(i);
    }

    public final int b(rmc rmcVar) {
        int indexOf = this.b.indexOf(rmcVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && smc.class == obj.getClass()) {
                smc smcVar = (smc) obj;
                if (this.a == smcVar.a && this.b.equals(smcVar.b)) {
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
