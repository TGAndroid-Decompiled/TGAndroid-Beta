package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class epe extends c4 {
    public static final Parcelable.Creator<epe> CREATOR = new oue((byte) 1);
    public final int a;
    public final boolean b;

    public epe(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.s(parcel, r);
    }
}
