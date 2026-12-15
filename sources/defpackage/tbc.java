package defpackage;
public final class tbc {
    public static final tbc d = new tbc(new sbc[0]);
    public static final String e;
    public final int a;
    public final fi9 b;
    public int c;

    static {
        String str = gmc.a;
        e = "0";
    }

    public tbc(sbc... sbcVarArr) {
        fi9 r = wu5.r(sbcVarArr);
        this.b = r;
        this.a = sbcVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((sbc) r.get(i)).equals(r.get(i3))) {
                    zpd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final sbc a(int i) {
        return (sbc) this.b.get(i);
    }

    public final int b(sbc sbcVar) {
        int indexOf = this.b.indexOf(sbcVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tbc.class == obj.getClass()) {
                tbc tbcVar = (tbc) obj;
                if (this.a == tbcVar.a && this.b.equals(tbcVar.b)) {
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
