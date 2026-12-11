package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class udd extends c4 {
    public static final Parcelable.Creator<udd> CREATOR = new s27((byte) 24);
    public final ArrayList a;

    public udd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.p(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
