package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class b4g extends c4 {
    public static final Parcelable.Creator<b4g> CREATOR = new grf((byte) 25);
    public final ArrayList a;

    public b4g(ArrayList arrayList) {
        rjf.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b4g) {
            ArrayList arrayList = ((b4g) obj).a;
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
        int r = nlf.r(parcel, 20293);
        nlf.p(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
