package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class pb8 extends c4 {
    public static final Parcelable.Creator<pb8> CREATOR = new f7g((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        wwh.b(parcel, 3, this.b);
        wwh.s(parcel, r);
    }
}
