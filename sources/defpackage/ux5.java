package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ux5 extends c4 {
    public static final Parcelable.Creator<ux5> CREATOR = new zcf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.h(parcel, 2, this.a);
        q6f.l(parcel, 4, this.b);
        q6f.l(parcel, 5, this.c);
        q6f.h(parcel, 6, this.d);
        boolean z = this.e;
        q6f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.l(parcel, 8, this.f);
        q6f.s(parcel, r);
    }
}
