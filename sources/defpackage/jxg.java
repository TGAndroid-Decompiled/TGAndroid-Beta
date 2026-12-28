package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class jxg extends c4 {
    public static final Parcelable.Creator<jxg> CREATOR = new urg((byte) 23);
    public final int a;
    public final ArrayList b;

    public jxg(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.p(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
