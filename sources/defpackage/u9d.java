package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class u9d extends c4 {
    public static final Parcelable.Creator<u9d> CREATOR = new rz6((byte) 26);
    public final List a;

    public u9d(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.h(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
