package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class lta extends c4 {
    public static final Parcelable.Creator<lta> CREATOR = new dkd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.n(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
