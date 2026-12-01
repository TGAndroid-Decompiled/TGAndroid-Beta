package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class pad extends c4 {
    public static final Parcelable.Creator<pad> CREATOR = new p07((byte) 24);
    public final ArrayList a;

    public pad(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = y3f.r(parcel, 20293);
        y3f.p(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
