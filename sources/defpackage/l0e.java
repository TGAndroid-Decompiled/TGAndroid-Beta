package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l0e extends c4 {
    public static final Parcelable.Creator<l0e> CREATOR = new zzd((byte) 1);
    public final int a;
    public final int b;

    public l0e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        x3f.s(parcel, r);
    }
}
