package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class evf extends c4 {
    public static final Parcelable.Creator<evf> CREATOR = new yhd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public evf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof evf)) {
            return false;
        }
        evf evfVar = (evf) obj;
        if (this.a == evfVar.a && this.b == evfVar.b && this.c == evfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.s(parcel, r);
    }
}
