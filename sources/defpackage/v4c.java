package defpackage;
public final class v4c {
    public static final v4c d = new v4c(new u4c[0]);
    public static final String e;
    public final int a;
    public final bc9 b;
    public int c;

    static {
        String str = ifc.a;
        e = "0";
    }

    public v4c(u4c... u4cVarArr) {
        bc9 r = kq5.r(u4cVarArr);
        this.b = r;
        this.a = u4cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((u4c) r.get(i)).equals(r.get(i3))) {
                    rid.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final u4c a(int i) {
        return (u4c) this.b.get(i);
    }

    public final int b(u4c u4cVar) {
        int indexOf = this.b.indexOf(u4cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && v4c.class == obj.getClass()) {
                v4c v4cVar = (v4c) obj;
                if (this.a == v4cVar.a && this.b.equals(v4cVar.b)) {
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
