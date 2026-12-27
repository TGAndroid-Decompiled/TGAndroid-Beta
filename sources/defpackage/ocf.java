package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class ocf extends c4 {
    public static final Parcelable.Creator<ocf> CREATOR = new oa7((byte) 26);
    public final List a;

    public ocf(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.h(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
