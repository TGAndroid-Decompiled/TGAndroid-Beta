package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fk2 extends c4 {
    public static final Parcelable.Creator<fk2> CREATOR = new e41((byte) 6);
    public final boolean a;

    public fk2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.s(parcel, r);
    }
}
