package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class k5g extends c4 {
    public static final Parcelable.Creator<k5g> CREATOR = new psf((byte) 25);
    public final ArrayList a;

    public k5g(ArrayList arrayList) {
        zkf.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k5g) {
            ArrayList arrayList = ((k5g) obj).a;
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
        int r = umf.r(parcel, 20293);
        umf.p(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
