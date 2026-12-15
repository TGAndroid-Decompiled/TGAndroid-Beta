package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mn7 extends c4 {
    public static final Parcelable.Creator<mn7> CREATOR = new rgd((byte) 5);
    public final int a;
    public final boolean b;

    public mn7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m9f.s(parcel, r);
    }
}
