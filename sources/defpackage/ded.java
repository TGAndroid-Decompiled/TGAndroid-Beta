package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class ded extends c4 {
    public static final Parcelable.Creator<ded> CREATOR = new s27((byte) 26);
    public final List a;

    public ded(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.h(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
