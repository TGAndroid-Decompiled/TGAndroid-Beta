package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class aqf extends c4 {
    public static final Parcelable.Creator<aqf> CREATOR = new fdf((byte) 25);
    public final ArrayList a;

    public aqf(ArrayList arrayList) {
        r4f.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aqf) {
            ArrayList arrayList = ((aqf) obj).a;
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
        int r = u6f.r(parcel, 20293);
        u6f.p(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
