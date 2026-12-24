package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ege extends c4 {
    public static final Parcelable.Creator<ege> CREATOR = new u8e((byte) 28);
    public final int a;
    public final String b;

    public ege(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.l(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
