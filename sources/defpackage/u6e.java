package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u6e extends c4 {
    public static final Parcelable.Creator<u6e> CREATOR = new m5e((byte) 3);
    public final int a;
    public final mod b;

    public u6e(int i, mod modVar) {
        this.a = i;
        this.b = modVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 3, this.b, i);
        q9f.s(parcel, r);
    }
}
