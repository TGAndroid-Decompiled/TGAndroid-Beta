package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class syc extends c4 {
    public static final Parcelable.Creator<syc> CREATOR = new d2e((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public syc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof syc)) {
            return false;
        }
        syc sycVar = (syc) obj;
        if (this.a != sycVar.a || this.b != sycVar.b || this.c != sycVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
