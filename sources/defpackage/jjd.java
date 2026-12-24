package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class jjd extends c4 {
    public static final Parcelable.Creator<jjd> CREATOR = new w47((byte) 24);
    public final ArrayList a;

    public jjd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.p(parcel, 1, this.a);
        ucf.s(parcel, r);
    }
}
