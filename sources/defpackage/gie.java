package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gie extends c4 {
    public static final Parcelable.Creator<gie> CREATOR = new yge((byte) 3);
    public final int a;
    public final b0e b;

    public gie(int i, b0e b0eVar) {
        this.a = i;
        this.b = b0eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.s(parcel, r);
    }
}
