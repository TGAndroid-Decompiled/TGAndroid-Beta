package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ne1 extends c4 {
    public static final Parcelable.Creator<ne1> CREATOR = new mce((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.h(parcel, 1, this.a);
        boolean z = this.b;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        r7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        r7f.s(parcel, r);
    }
}
