package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jk2 extends c4 {
    public static final Parcelable.Creator<jk2> CREATOR = new f41((byte) 8);
    public final boolean a;

    public jk2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.s(parcel, r);
    }
}
