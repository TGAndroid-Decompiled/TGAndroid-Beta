package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f1e extends c4 {
    public static final Parcelable.Creator<f1e> CREATOR = new exd((byte) 12);
    public final int a;
    public final boolean b;

    public f1e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.s(parcel, r);
    }
}
