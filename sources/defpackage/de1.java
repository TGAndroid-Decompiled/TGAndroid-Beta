package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class de1 extends c4 {
    public static final Parcelable.Creator<de1> CREATOR = new obe((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.h(parcel, 1, this.a);
        boolean z = this.b;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        q6f.s(parcel, r);
    }
}
