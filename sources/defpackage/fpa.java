package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class fpa extends c4 {
    public static final Parcelable.Creator<fpa> CREATOR = new ffd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.n(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
