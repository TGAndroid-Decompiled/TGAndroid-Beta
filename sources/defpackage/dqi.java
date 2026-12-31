package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class dqi extends e4 {
    public static final Parcelable.Creator<dqi> CREATOR = new kdi((byte) 25);
    public final ArrayList a;

    public dqi(ArrayList arrayList) {
        z6i.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dqi) {
            ArrayList arrayList = ((dqi) obj).a;
            ArrayList arrayList2 = this.a;
            if (arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.p(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
