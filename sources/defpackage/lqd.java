package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class lqd extends c4 {
    public static final Parcelable.Creator<lqd> CREATOR = new k97((byte) 24);
    public final ArrayList a;

    public lqd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.p(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
