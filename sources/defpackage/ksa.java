package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ksa extends c4 {
    public static final Parcelable.Creator<ksa> CREATOR = new rid((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.n(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
