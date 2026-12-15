package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ota extends c4 {
    public static final Parcelable.Creator<ota> CREATOR = new mkd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.n(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
