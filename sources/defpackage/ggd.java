package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class ggd extends c4 {
    public static final Parcelable.Creator<ggd> CREATOR = new r37((byte) 26);
    public final List a;

    public ggd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.h(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
