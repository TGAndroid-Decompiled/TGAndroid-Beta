package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tnd extends c4 {
    public static final Parcelable.Creator<tnd> CREATOR = new bnd((byte) 6);
    public final end a;
    public final end b;

    public tnd(end endVar, end endVar2) {
        this.a = endVar;
        this.b = endVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tnd)) {
            return false;
        }
        tnd tndVar = (tnd) obj;
        if (af1.d(this.a, tndVar.a) && af1.d(this.b, tndVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.k(parcel, 3, this.b, i);
        i7f.s(parcel, r);
    }
}
