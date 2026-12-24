package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d1g extends c4 {
    public static final Parcelable.Creator<d1g> CREATOR = new ynd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public d1g(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d1g)) {
            return false;
        }
        d1g d1gVar = (d1g) obj;
        if (this.a == d1gVar.a && this.b == d1gVar.b && this.c == d1gVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        vcf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        vcf.s(parcel, r);
    }
}
