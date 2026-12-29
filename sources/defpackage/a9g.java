package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a9g extends c4 {
    public static final Parcelable.Creator<a9g> CREATOR = new f7g((byte) 11);
    public final int a;
    public final p9g b;

    public a9g(int i, p9g p9gVar) {
        this.a = i;
        this.b = p9gVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 2, this.b, i);
        n0i.s(parcel, r);
    }
}
