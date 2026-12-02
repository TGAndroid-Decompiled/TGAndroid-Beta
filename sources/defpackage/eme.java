package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eme extends c4 {
    public static final Parcelable.Creator<eme> CREATOR = new z9e((byte) 17);
    public final int a;
    public final t0e b;

    public eme(int i, t0e t0eVar) {
        this.a = i;
        this.b = t0eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.s(parcel, r);
    }
}
