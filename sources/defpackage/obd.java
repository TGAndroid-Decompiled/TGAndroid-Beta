package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class obd extends c4 {
    public static final Parcelable.Creator<obd> CREATOR = new j17((byte) 24);
    public final ArrayList a;

    public obd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.p(parcel, 1, this.a);
        w4f.s(parcel, r);
    }
}
