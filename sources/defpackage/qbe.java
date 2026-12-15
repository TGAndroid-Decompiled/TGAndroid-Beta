package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qbe extends c4 {
    public static final Parcelable.Creator<qbe> CREATOR = new k5e((byte) 25);
    public final int a;
    public final String b;

    public qbe(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.l(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
