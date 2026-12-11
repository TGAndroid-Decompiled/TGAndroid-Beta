package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class m5f extends c4 {
    public static final Parcelable.Creator<m5f> CREATOR = new eve((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        i7f.s(parcel, r);
    }
}
