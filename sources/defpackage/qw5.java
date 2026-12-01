package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class qw5 extends c4 {
    public static final Parcelable.Creator<qw5> CREATOR = new haf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.h(parcel, 2, this.a);
        u3f.l(parcel, 4, this.b);
        u3f.l(parcel, 5, this.c);
        u3f.h(parcel, 6, this.d);
        boolean z = this.e;
        u3f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        u3f.l(parcel, 8, this.f);
        u3f.s(parcel, r);
    }
}
