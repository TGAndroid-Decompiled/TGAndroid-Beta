package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class fcf extends c4 {
    public static final Parcelable.Creator<fcf> CREATOR = new oa7((byte) 24);
    public final ArrayList a;

    public fcf(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.p(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
