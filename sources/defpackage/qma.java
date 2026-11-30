package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class qma extends c4 {
    public static final Parcelable.Creator<qma> CREATOR = new jcd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.n(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
