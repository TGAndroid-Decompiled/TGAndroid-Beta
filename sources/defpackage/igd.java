package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class igd extends c4 {
    public static final Parcelable.Creator<igd> CREATOR = new t37((byte) 26);
    public final List a;

    public igd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.h(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
