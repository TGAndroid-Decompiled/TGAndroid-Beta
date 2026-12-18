package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class uqd extends c4 {
    public static final Parcelable.Creator<uqd> CREATOR = new k97((byte) 26);
    public final List a;

    public uqd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.h(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
