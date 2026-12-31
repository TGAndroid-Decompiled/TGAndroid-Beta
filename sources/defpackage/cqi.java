package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class cqi extends e4 {
    public static final Parcelable.Creator<cqi> CREATOR = new kdi((byte) 24);
    public final boolean a;
    public final ArrayList b;

    public cqi(ArrayList arrayList, boolean z) {
        this.a = z;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && cqi.class == obj.getClass()) {
                cqi cqiVar = (cqi) obj;
                if (this.a == cqiVar.a) {
                    ArrayList arrayList = cqiVar.b;
                    ArrayList arrayList2 = this.b;
                    if (arrayList2 != arrayList) {
                        if (arrayList2 != null && arrayList2.equals(arrayList)) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.b);
        return "AppWearDetailsParcelable{isWatchface=" + this.a + ", watchfaceCategories=" + valueOf + "}";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.n(parcel, 2, this.b);
        o8i.s(parcel, r);
    }
}
