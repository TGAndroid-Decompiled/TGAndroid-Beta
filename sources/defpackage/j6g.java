package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class j6g extends c4 {
    public static final Parcelable.Creator<j6g> CREATOR = new y47((byte) 24);
    public final ArrayList a;

    public j6g(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.p(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
