package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class vne extends c4 {
    public static final Parcelable.Creator<vne> CREATOR = new hie((byte) 23);
    public final int a;
    public final ArrayList b;

    public vne(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.p(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
