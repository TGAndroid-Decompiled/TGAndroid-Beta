package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class txd extends c4 implements Parcelable {
    public static final Parcelable.Creator<txd> CREATOR = new psd((byte) 25);
    public final String a;
    public final String b;
    public final String c;

    public txd(String str, String str2, String str3) {
        saf.h(str);
        this.a = str;
        saf.h(str2);
        this.b = str2;
        saf.h(str3);
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof txd)) {
            return false;
        }
        txd txdVar = (txd) obj;
        if (this.a.equals(txdVar.a) && p9f.a(txdVar.b, this.b) && p9f.a(txdVar.c, this.c)) {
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
        return o40.l(m0c.l("Channel{token=", trim, ", nodeId=", this.b, ", path="), this.c, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.l(parcel, 4, this.c);
        vcf.s(parcel, r);
    }
}
