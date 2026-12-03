package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tpa extends c4 {
    public static final Parcelable.Creator<tpa> CREATOR = new dgd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.n(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
