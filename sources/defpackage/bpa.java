package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class bpa extends c4 {
    public static final Parcelable.Creator<bpa> CREATOR = new bfd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.n(parcel, 1, this.a);
        u3f.s(parcel, r);
    }
}
