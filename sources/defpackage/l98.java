package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class l98 extends c4 {
    public static final Parcelable.Creator<l98> CREATOR = new shd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q6f.b(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
