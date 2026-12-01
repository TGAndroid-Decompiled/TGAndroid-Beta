package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class gnf extends c4 {
    public static final Parcelable.Creator<gnf> CREATOR = new laf((byte) 25);
    public final ArrayList a;

    public gnf(ArrayList arrayList) {
        x1f.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gnf) {
            ArrayList arrayList = ((gnf) obj).a;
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
        int r = y3f.r(parcel, 20293);
        y3f.p(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
