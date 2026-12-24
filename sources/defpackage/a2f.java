package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a2f extends c4 {
    public static final Parcelable.Creator<a2f> CREATOR = new gre((byte) 14);
    public final int a;
    public final f7e b;

    public a2f(int i, f7e f7eVar) {
        this.a = i;
        this.b = f7eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
