package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gwc extends c4 {
    public static final Parcelable.Creator<gwc> CREATOR = new pzd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public gwc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gwc)) {
            return false;
        }
        gwc gwcVar = (gwc) obj;
        if (this.a != gwcVar.a || this.b != gwcVar.b || this.c != gwcVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        hkf.s(parcel, r);
    }
}
