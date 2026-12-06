package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class idd extends c4 {
    public static final Parcelable.Creator<idd> CREATOR = new a27((byte) 24);
    public final ArrayList a;

    public idd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u6f.r(parcel, 20293);
        u6f.p(parcel, 1, this.a);
        u6f.s(parcel, r);
    }
}
