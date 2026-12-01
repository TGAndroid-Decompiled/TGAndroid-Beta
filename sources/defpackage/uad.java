package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class uad extends c4 {
    public static final Parcelable.Creator<uad> CREATOR = new p07((byte) 26);
    public final List a;

    public uad(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.h(parcel, 1, this.a);
        u3f.s(parcel, r);
    }
}
