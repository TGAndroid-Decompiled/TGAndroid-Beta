package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ccf extends c4 {
    public static final Parcelable.Creator<ccf> CREATOR = new mfg((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public ccf(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ccf)) {
            return false;
        }
        ccf ccfVar = (ccf) obj;
        if (this.a != ccfVar.a || this.b != ccfVar.b || this.c != ccfVar.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
