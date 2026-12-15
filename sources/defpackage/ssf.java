package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class ssf extends c4 {
    public static final Parcelable.Creator<ssf> CREATOR = new wff((byte) 25);
    public final ArrayList a;

    public ssf(ArrayList arrayList) {
        n7f.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ssf) {
            ArrayList arrayList = ((ssf) obj).a;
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
        int r = q9f.r(parcel, 20293);
        q9f.p(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
