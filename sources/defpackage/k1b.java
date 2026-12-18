package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class k1b extends c4 {
    public static final Parcelable.Creator<k1b> CREATOR = new evd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.n(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
