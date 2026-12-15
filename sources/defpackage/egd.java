package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class egd extends c4 {
    public static final Parcelable.Creator<egd> CREATOR = new q37((byte) 26);
    public final List a;

    public egd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.h(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
