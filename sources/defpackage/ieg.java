package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class ieg extends e4 {
    public static final Parcelable.Creator<ieg> CREATOR = new a17((byte) 26);
    public final List a;

    public ieg(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.h(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
