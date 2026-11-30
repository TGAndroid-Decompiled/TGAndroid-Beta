package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class c8d extends c4 {
    public static final Parcelable.Creator<c8d> CREATOR = new qy6((byte) 26);
    public final List a;

    public c8d(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.h(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
