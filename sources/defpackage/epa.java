package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class epa extends c4 {
    public static final Parcelable.Creator<epa> CREATOR = new efd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.n(parcel, 1, this.a);
        x3f.s(parcel, r);
    }
}
