package defpackage;
public final class b0f {
    public static final b0f d = new b0f(new a0f[0]);
    public static final String e;
    public final int a;
    public final gj9 b;
    public int c;

    static {
        String str = lbf.a;
        e = "0";
    }

    public b0f(a0f... a0fVarArr) {
        gj9 r = fv5.r(a0fVarArr);
        this.b = r;
        this.a = a0fVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((a0f) r.get(i)).equals(r.get(i3))) {
                    tgg.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final a0f a(int i) {
        return (a0f) this.b.get(i);
    }

    public final int b(a0f a0fVar) {
        int indexOf = this.b.indexOf(a0fVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b0f.class == obj.getClass()) {
                b0f b0fVar = (b0f) obj;
                if (this.a == b0fVar.a && this.b.equals(b0fVar.b)) {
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
