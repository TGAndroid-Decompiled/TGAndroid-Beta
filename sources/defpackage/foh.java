package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class foh extends e4 {
    public static final Parcelable.Creator<foh> CREATOR = new cch((byte) 17);
    public final int a;
    public final w2h b;

    public foh(int i, w2h w2hVar) {
        this.a = i;
        this.b = w2hVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.s(parcel, r);
    }
}
