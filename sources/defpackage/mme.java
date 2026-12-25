package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class mme extends c4 {
    public static final Parcelable.Creator<mme> CREATOR = new yge((byte) 23);
    public final int a;
    public final ArrayList b;

    public mme(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.p(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
