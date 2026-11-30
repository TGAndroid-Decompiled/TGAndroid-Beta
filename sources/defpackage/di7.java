package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class di7 extends c4 {
    public static final Parcelable.Creator<di7> CREATOR = new qy6((byte) 29);
    public final boolean a;
    public final int b;

    public di7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.s(parcel, r);
    }
}
