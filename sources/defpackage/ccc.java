package defpackage;
public final class ccc {
    public static final ccc d = new ccc(new bcc[0]);
    public static final String e;
    public final int a;
    public final ji9 b;
    public int c;

    static {
        String str = pmc.a;
        e = "0";
    }

    public ccc(bcc... bccVarArr) {
        ji9 r = zu5.r(bccVarArr);
        this.b = r;
        this.a = bccVarArr.length;
        int i = 0;
        while (i < r.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < r.d; i3++) {
                if (((bcc) r.get(i)).equals(r.get(i3))) {
                    lqd.d("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final bcc a(int i) {
        return (bcc) this.b.get(i);
    }

    public final int b(bcc bccVar) {
        int indexOf = this.b.indexOf(bccVar);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ccc.class == obj.getClass()) {
                ccc cccVar = (ccc) obj;
                if (this.a == cccVar.a && this.b.equals(cccVar.b)) {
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
