package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class kv5 extends c4 {
    public static final Parcelable.Creator<kv5> CREATOR = new c8f((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.h(parcel, 2, this.a);
        m1f.l(parcel, 4, this.b);
        m1f.l(parcel, 5, this.c);
        m1f.h(parcel, 6, this.d);
        boolean z = this.e;
        m1f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        m1f.l(parcel, 8, this.f);
        m1f.s(parcel, r);
    }
}
