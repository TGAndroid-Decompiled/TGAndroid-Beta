package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b4e extends c4 {
    public static final Parcelable.Creator<b4e> CREATOR = new zzd((byte) 12);
    public final int a;
    public final boolean b;

    public b4e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x3f.s(parcel, r);
    }
}
