package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class led extends c4 {
    public static final Parcelable.Creator<led> CREATOR = new kcd((byte) 12);
    public final int a;
    public final ru2 b;
    public final ued c;

    public led(int i, ru2 ru2Var, ued uedVar) {
        this.a = i;
        this.b = ru2Var;
        this.c = uedVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 2, this.b, i);
        w4f.k(parcel, 3, this.c, i);
        w4f.s(parcel, r);
    }
}
