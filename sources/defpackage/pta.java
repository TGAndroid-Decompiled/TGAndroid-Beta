package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class pta extends c4 {
    public static final Parcelable.Creator<pta> CREATOR = new okd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.n(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
