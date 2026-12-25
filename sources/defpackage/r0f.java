package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r0f extends c4 {
    public static final Parcelable.Creator<r0f> CREATOR = new xpe((byte) 14);
    public final int a;
    public final w5e b;

    public r0f(int i, w5e w5eVar) {
        this.a = i;
        this.b = w5eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.s(parcel, r);
    }
}
