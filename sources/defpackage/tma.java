package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class tma extends e4 {
    public static final Parcelable.Creator<tma> CREATOR = new pig((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.n(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
