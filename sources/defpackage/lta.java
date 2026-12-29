package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class lta extends c4 {
    public static final Parcelable.Creator<lta> CREATOR = new zag((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.n(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
