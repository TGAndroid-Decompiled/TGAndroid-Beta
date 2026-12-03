package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g3f extends c4 {
    public static final Parcelable.Creator<g3f> CREATOR = new yse((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        v4f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.s(parcel, r);
    }
}
