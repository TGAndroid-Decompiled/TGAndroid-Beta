package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class nag extends c4 {
    public static final Parcelable.Creator<nag> CREATOR = new sxd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public nag(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nag)) {
            return false;
        }
        nag nagVar = (nag) obj;
        if (this.a == nagVar.a && this.b == nagVar.b && this.c == nagVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.s(parcel, r);
    }
}
