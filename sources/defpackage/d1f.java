package defpackage;

import j$.util.Objects;
public final class d1f {
    public final int a;
    public final String b;
    public final String c;
    public final int d;

    public d1f(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final ur a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.c = this.b;
        obj.d = this.c;
        obj.b = this.d;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1f)) {
            return false;
        }
        d1f d1fVar = (d1f) obj;
        if (this.a == d1fVar.a && Objects.equals(this.b, d1fVar.b) && Objects.equals(this.c, d1fVar.c) && this.d == d1fVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = this.a * 31;
        int i3 = 0;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = (i2 + i) * 31;
        String str2 = this.c;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return ((i4 + i3) * 31) + this.d;
    }

    public final String toString() {
        return "TransformationRequest{outputHeight=" + this.a + ", audioMimeType='" + this.b + "', videoMimeType='" + this.c + "', hdrMode=" + this.d + '}';
    }
}
