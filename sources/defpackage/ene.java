package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ene extends c4 {
    public static final Parcelable.Creator<ene> CREATOR = new yge((byte) 25);
    public final int a;
    public final String b;

    public ene(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.l(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
