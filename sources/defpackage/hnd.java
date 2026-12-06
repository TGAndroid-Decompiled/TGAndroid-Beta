package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hnd extends c4 {
    public static final Parcelable.Creator<hnd> CREATOR = new pmd((byte) 6);
    public final smd a;
    public final smd b;

    public hnd(smd smdVar, smd smdVar2) {
        this.a = smdVar;
        this.b = smdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hnd)) {
            return false;
        }
        hnd hndVar = (hnd) obj;
        if (we1.d(this.a, hndVar.a) && we1.d(this.b, hndVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.k(parcel, 3, this.b, i);
        u6f.s(parcel, r);
    }
}
