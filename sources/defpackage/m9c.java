package defpackage;
public final class m9c {
    public static final m9c d = new m9c(new l9c[0]);
    public static final String e;
    public final int a;
    public final ig9 b;
    public int c;

    static {
        String str = dkc.a;
        e = "0";
    }

    public m9c(l9c... l9cVarArr) {
        ig9 r = ys5.r(l9cVarArr);
        this.b = r;
        this.a = l9cVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((l9c) r.get(i)).equals(r.get(i3))) {
                    vnd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final l9c a(int i) {
        return (l9c) this.b.get(i);
    }

    public final int b(l9c l9cVar) {
        int indexOf = this.b.indexOf(l9cVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && m9c.class == obj.getClass()) {
                m9c m9cVar = (m9c) obj;
                if (this.a == m9cVar.a && this.b.equals(m9cVar.b)) {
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
