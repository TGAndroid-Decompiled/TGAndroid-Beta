package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class byd extends c4 {
    public static final Parcelable.Creator<byd> CREATOR = new exd((byte) 2);
    public final int a;
    public final ArrayList b;

    public byd(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.p(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
