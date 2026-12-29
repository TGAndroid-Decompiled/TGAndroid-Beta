package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class s6g extends c4 {
    public static final Parcelable.Creator<s6g> CREATOR = new y47((byte) 26);
    public final List a;

    public s6g(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.h(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
