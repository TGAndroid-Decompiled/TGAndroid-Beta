package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class roe extends c4 {
    public static final Parcelable.Creator<roe> CREATOR = new mce((byte) 17);
    public final int a;
    public final g3e b;

    public roe(int i, g3e g3eVar) {
        this.a = i;
        this.b = g3eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
