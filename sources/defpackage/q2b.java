package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class q2b extends c4 {
    public static final Parcelable.Creator<q2b> CREATOR = new zgf((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.n(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
