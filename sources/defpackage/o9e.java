package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o9e extends c4 {
    public static final Parcelable.Creator<o9e> CREATOR = new p2e((byte) 27);
    public final int a;
    public final wle b;

    public o9e(int i, wle wleVar) {
        this.a = i;
        this.b = wleVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
