package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class csa extends c4 {
    public static final Parcelable.Creator<csa> CREATOR = new jid((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.n(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
