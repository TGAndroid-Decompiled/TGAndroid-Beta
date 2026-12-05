package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class ldd extends c4 {
    public static final Parcelable.Creator<ldd> CREATOR = new u17((byte) 26);
    public final List a;

    public ldd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.h(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
