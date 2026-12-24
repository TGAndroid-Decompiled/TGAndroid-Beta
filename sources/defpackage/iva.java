package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class iva extends c4 {
    public static final Parcelable.Creator<iva> CREATOR = new ynd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.n(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
