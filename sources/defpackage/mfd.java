package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class mfd extends c4 {
    public static final Parcelable.Creator<mfd> CREATOR = new n37((byte) 24);
    public final ArrayList a;

    public mfd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = c9f.r(parcel, 20293);
        c9f.p(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
