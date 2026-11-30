package defpackage;
public final class s5c {
    public static final s5c d = new s5c(new r5c[0]);
    public static final String e;
    public final int a;
    public final yc9 b;
    public int c;

    static {
        String str = egc.a;
        e = "0";
    }

    public s5c(r5c... r5cVarArr) {
        yc9 r = sq5.r(r5cVarArr);
        this.b = r;
        this.a = r5cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((r5c) r.get(i)).equals(r.get(i3))) {
                    xjd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final r5c a(int i) {
        return (r5c) this.b.get(i);
    }

    public final int b(r5c r5cVar) {
        int indexOf = this.b.indexOf(r5cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s5c.class == obj.getClass()) {
                s5c s5cVar = (s5c) obj;
                if (this.a == s5cVar.a && this.b.equals(s5cVar.b)) {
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
