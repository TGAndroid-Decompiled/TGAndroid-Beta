package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mqf extends c4 implements Parcelable {
    public static final Parcelable.Creator<mqf> CREATOR = new klf((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public mqf(String str, String str2, String str3) {
        g4h.h(str);
        this.a = str;
        g4h.h(str2);
        this.b = str2;
        g4h.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mqf)) {
            return false;
        }
        mqf mqfVar = (mqf) obj;
        if (this.a.equals(mqfVar.a) && a3h.a(mqfVar.b, this.b) && a3h.a(mqfVar.c, this.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.a;
        int i = 0;
        for (char c : str.toCharArray()) {
            i += c;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length > 25) {
            trim = trim.substring(0, 10) + "..." + trim.substring(length - 10, length) + "::" + i;
        }
        return w50.k(ayb.m("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.s(parcel, r);
    }
}
