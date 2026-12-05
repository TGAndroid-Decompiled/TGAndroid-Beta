package defpackage;
public final class g9c {
    public static final g9c d = new g9c(new f9c[0]);
    public static final String e;
    public final int a;
    public final yf9 b;
    public int c;

    static {
        String str = wjc.a;
        e = "0";
    }

    public g9c(f9c... f9cVarArr) {
        yf9 r = rs5.r(f9cVarArr);
        this.b = r;
        this.a = f9cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((f9c) r.get(i)).equals(r.get(i3))) {
                    qnd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final f9c a(int i) {
        return (f9c) this.b.get(i);
    }

    public final int b(f9c f9cVar) {
        int indexOf = this.b.indexOf(f9cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && g9c.class == obj.getClass()) {
                g9c g9cVar = (g9c) obj;
                if (this.a == g9cVar.a && this.b.equals(g9cVar.b)) {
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
