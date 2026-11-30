package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b3e extends c4 {
    public static final Parcelable.Creator<b3e> CREATOR = new exd((byte) 24);
    public final int a;
    public final xwd b;

    public b3e(int i, xwd xwdVar) {
        this.a = i;
        this.b = xwdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
