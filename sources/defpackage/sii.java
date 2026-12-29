package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class sii extends c4 {
    public static final Parcelable.Creator<sii> CREATOR = new w5i((byte) 25);
    public final ArrayList a;

    public sii(ArrayList arrayList) {
        ryh.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sii) {
            ArrayList arrayList = ((sii) obj).a;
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
        int r = n0i.r(parcel, 20293);
        n0i.p(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
