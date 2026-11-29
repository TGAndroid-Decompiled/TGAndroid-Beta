package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class p33 extends c4 {
    public static final Parcelable.Creator<p33> CREATOR = new g41((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public p33(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
        boolean z;
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        boolean z2 = true;
        if (!egb.h(str3) && !egb.h(str4)) {
            z = true;
        } else {
            z = false;
        }
        z2 = (!egb.h(str) && str3.length() == 0 && str4.length() == 0) ? z2 : false;
        if (!z && !z2) {
            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
            ow6.u(sb, "Either type: ", str, ", or requestType: ", str3);
            no5.i(ow6.o(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.b(parcel, 2, this.b);
        m1f.b(parcel, 3, this.c);
        m1f.l(parcel, 4, this.d);
        m1f.l(parcel, 5, this.e);
        m1f.l(parcel, 6, this.f);
        m1f.s(parcel, r);
    }
}
