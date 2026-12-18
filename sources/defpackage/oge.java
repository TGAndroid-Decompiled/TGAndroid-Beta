package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class oge extends c4 {
    public static final Parcelable.Creator<oge> CREATOR = new rfe((byte) 2);
    public final int a;
    public final ArrayList b;

    public oge(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.p(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
