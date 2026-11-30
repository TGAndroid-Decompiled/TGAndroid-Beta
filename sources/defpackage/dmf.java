package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class dmf extends c4 {
    public static final Parcelable.Creator<dmf> CREATOR = new i9f((byte) 25);
    public final ArrayList a;

    public dmf(ArrayList arrayList) {
        r0f.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dmf) {
            ArrayList arrayList = ((dmf) obj).a;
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
        int r = u2f.r(parcel, 20293);
        u2f.p(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
