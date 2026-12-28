package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class p2g extends c4 {
    public static final Parcelable.Creator<p2g> CREATOR = new r37((byte) 24);
    public final ArrayList a;

    public p2g(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.p(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
