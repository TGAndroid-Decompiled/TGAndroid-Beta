package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ora extends c4 {
    public static final Parcelable.Creator<ora> CREATOR = new yhd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.n(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
