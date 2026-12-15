package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class vfd extends c4 {
    public static final Parcelable.Creator<vfd> CREATOR = new n37((byte) 26);
    public final List a;

    public vfd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.h(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
