package defpackage;

import j$.util.Objects;
public final class tnc extends us5 {
    public final String b;
    public final String c;

    public tnc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tnc.class == obj.getClass()) {
                tnc tncVar = (tnc) obj;
                if (this.a.equals(tncVar.a) && Objects.equals(this.b, tncVar.b) && this.c.equals(tncVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int h = xu2.h(527, 31, this.a);
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return this.c.hashCode() + ((h + i) * 31);
    }

    @Override
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
