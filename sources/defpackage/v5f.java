package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v5f extends c4 {
    public static final Parcelable.Creator<v5f> CREATOR = new mve((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.s(parcel, r);
    }
}
