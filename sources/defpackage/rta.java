package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class rta extends c4 {
    public static final Parcelable.Creator<rta> CREATOR = new qkd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.n(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
