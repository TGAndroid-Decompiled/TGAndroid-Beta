package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s6e extends c4 {
    public static final Parcelable.Creator<s6e> CREATOR = new k5e((byte) 3);
    public final int a;
    public final kod b;

    public s6e(int i, kod kodVar) {
        this.a = i;
        this.b = kodVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
