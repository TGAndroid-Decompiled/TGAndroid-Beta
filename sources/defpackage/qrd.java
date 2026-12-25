package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class qrd extends c4 {
    public static final Parcelable.Creator<qrd> CREATOR = new ha7((byte) 24);
    public final ArrayList a;

    public qrd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.p(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
