package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class bra extends c4 {
    public static final Parcelable.Creator<bra> CREATOR = new shd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.n(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
