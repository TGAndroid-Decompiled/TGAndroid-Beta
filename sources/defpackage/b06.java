package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class b06 extends c4 {
    public static final Parcelable.Creator<b06> CREATOR = new uff((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.h(parcel, 2, this.a);
        o9f.l(parcel, 4, this.b);
        o9f.l(parcel, 5, this.c);
        o9f.h(parcel, 6, this.d);
        boolean z = this.e;
        o9f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        o9f.l(parcel, 8, this.f);
        o9f.s(parcel, r);
    }
}
