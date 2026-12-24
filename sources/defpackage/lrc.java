package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lrc extends c4 {
    public static final Parcelable.Creator<lrc> CREATOR = new w47((byte) 23);
    public final int a;
    public final String b;
    public final int c;

    public lrc(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lrc)) {
            return false;
        }
        lrc lrcVar = (lrc) obj;
        if (this.a == lrcVar.a && ry5.a(this.b, lrcVar.b) && this.c == lrcVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return xu2.h(this.a * 31, 31, this.b) + this.c;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.l(parcel, 2, this.b);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        vcf.s(parcel, r);
    }
}
