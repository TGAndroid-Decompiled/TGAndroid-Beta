package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class itd extends c4 {
    public static final Parcelable.Creator<itd> CREATOR = new wa7((byte) 26);
    public final List a;

    public itd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.h(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
