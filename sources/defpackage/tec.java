package defpackage;
public final class tec {
    public static final tec d = new tec(new sec[0]);
    public static final String e;
    public final int a;
    public final gk9 b;
    public int c;

    static {
        String str = spc.a;
        e = "0";
    }

    public tec(sec... secVarArr) {
        gk9 r = lv5.r(secVarArr);
        this.b = r;
        this.a = secVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((sec) r.get(i)).equals(r.get(i3))) {
                    rtd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final sec a(int i) {
        return (sec) this.b.get(i);
    }

    public final int b(sec secVar) {
        int indexOf = this.b.indexOf(secVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tec.class == obj.getClass()) {
                tec tecVar = (tec) obj;
                if (this.a == tecVar.a && this.b.equals(tecVar.b)) {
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
