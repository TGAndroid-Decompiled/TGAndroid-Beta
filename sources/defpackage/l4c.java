package defpackage;
public final class l4c {
    public static final l4c d = new l4c(new k4c[0]);
    public static final String e;
    public final int a;
    public final rb9 b;
    public int c;

    static {
        String str = xec.a;
        e = "0";
    }

    public l4c(k4c... k4cVarArr) {
        rb9 r = op5.r(k4cVarArr);
        this.b = r;
        this.a = k4cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((k4c) r.get(i)).equals(r.get(i3))) {
                    bid.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final k4c a(int i) {
        return (k4c) this.b.get(i);
    }

    public final int b(k4c k4cVar) {
        int indexOf = this.b.indexOf(k4cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && l4c.class == obj.getClass()) {
                l4c l4cVar = (l4c) obj;
                if (this.a == l4cVar.a && this.b.equals(l4cVar.b)) {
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
