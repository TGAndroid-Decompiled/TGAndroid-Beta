package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class auh extends c4 {
    public static final Parcelable.Creator<auh> CREATOR = new sjh((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.s(parcel, r);
    }
}
