package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class sra extends c4 {
    public static final Parcelable.Creator<sra> CREATOR = new f7g((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.n(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
