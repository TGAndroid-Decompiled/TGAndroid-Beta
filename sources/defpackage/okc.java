package defpackage;
public final class okc {
    public static final okc d = new okc(new nkc[0]);
    public static final String e;
    public final int a;
    public final hp9 b;
    public int c;

    static {
        String str = ovc.a;
        e = "0";
    }

    public okc(nkc... nkcVarArr) {
        hp9 r = uz5.r(nkcVarArr);
        this.b = r;
        this.a = nkcVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((nkc) r.get(i)).equals(r.get(i3))) {
                    v0e.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final nkc a(int i) {
        return (nkc) this.b.get(i);
    }

    public final int b(nkc nkcVar) {
        int indexOf = this.b.indexOf(nkcVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && okc.class == obj.getClass()) {
                okc okcVar = (okc) obj;
                if (this.a == okcVar.a && this.b.equals(okcVar.b)) {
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
