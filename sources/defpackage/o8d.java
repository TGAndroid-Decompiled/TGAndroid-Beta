package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class o8d extends c4 {
    public static final Parcelable.Creator<o8d> CREATOR = new jz6((byte) 26);
    public final List a;

    public o8d(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.h(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
