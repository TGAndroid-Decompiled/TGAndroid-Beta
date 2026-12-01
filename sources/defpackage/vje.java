package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vje extends c4 {
    public static final Parcelable.Creator<vje> CREATOR = new a9e((byte) 14);
    public final int a;
    public final zod b;

    public vje(int i, zod zodVar) {
        this.a = i;
        this.b = zodVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.s(parcel, r);
    }
}
