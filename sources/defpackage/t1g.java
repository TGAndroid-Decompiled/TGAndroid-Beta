package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class t1g extends c4 {
    public static final Parcelable.Creator<t1g> CREATOR = new psf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final nef c;

    public t1g(int i, ArrayList arrayList, nef nefVar) {
        this.a = i;
        this.b = arrayList;
        this.c = nefVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.p(parcel, 2, this.b);
        umf.k(parcel, 3, this.c, i);
        umf.s(parcel, r);
    }
}
