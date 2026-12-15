package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class txf extends c4 {
    public static final Parcelable.Creator<txf> CREATOR = new okd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public txf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof txf)) {
            return false;
        }
        txf txfVar = (txf) obj;
        if (this.a == txfVar.a && this.b == txfVar.b && this.c == txfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.s(parcel, r);
    }
}
