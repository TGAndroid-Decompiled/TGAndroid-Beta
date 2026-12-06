package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class rdd extends c4 {
    public static final Parcelable.Creator<rdd> CREATOR = new a27((byte) 26);
    public final List a;

    public rdd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.h(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
