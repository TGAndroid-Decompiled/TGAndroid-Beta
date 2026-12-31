package defpackage;
public final class j8f {
    public static final j8f d = new j8f(new i8f[0]);
    public static final String e;
    public final int a;
    public final wd9 b;
    public int c;

    static {
        String str = pjf.a;
        e = "0";
    }

    public j8f(i8f... i8fVarArr) {
        wd9 r = vr5.r(i8fVarArr);
        this.b = r;
        this.a = i8fVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((i8f) r.get(i)).equals(r.get(i3))) {
                    log.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final i8f a(int i) {
        return (i8f) this.b.get(i);
    }

    public final int b(i8f i8fVar) {
        int indexOf = this.b.indexOf(i8fVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j8f.class == obj.getClass()) {
                j8f j8fVar = (j8f) obj;
                if (this.a == j8fVar.a && this.b.equals(j8fVar.b)) {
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
