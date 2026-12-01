package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class p5e extends c4 {
    public static final Parcelable.Creator<p5e> CREATOR = new a0e((byte) 23);
    public final int a;
    public final ArrayList b;

    public p5e(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.p(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
