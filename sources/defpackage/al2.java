package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class al2 extends c4 {
    public static final Parcelable.Creator<al2> CREATOR = new m41((byte) 6);
    public final boolean a;

    public al2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        ucf.s(parcel, r);
    }
}
