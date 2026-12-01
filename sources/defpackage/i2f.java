package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i2f extends c4 {
    public static final Parcelable.Creator<i2f> CREATOR = new zre((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = this.a;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.s(parcel, r);
    }
}
