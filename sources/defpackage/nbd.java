package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class nbd extends c4 {
    public static final Parcelable.Creator<nbd> CREATOR = new i17((byte) 24);
    public final ArrayList a;

    public nbd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = v4f.r(parcel, 20293);
        v4f.p(parcel, 1, this.a);
        v4f.s(parcel, r);
    }
}
