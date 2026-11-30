package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class lkf extends c4 {
    public static final Parcelable.Creator<lkf> CREATOR = new q7f((byte) 25);
    public final ArrayList a;

    public lkf(ArrayList arrayList) {
        vye.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lkf) {
            ArrayList arrayList = ((lkf) obj).a;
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
        int r = a1f.r(parcel, 20293);
        a1f.p(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
