package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class po7 extends c4 {
    public static final Parcelable.Creator<po7> CREATOR = new w47((byte) 29);
    public final boolean a;
    public final int b;

    public po7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        ucf.s(parcel, r);
    }
}
