package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class q23 extends e4 {
    public static final Parcelable.Creator<q23> CREATOR = new m41((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public q23(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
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
        if (!zfb.h(str3) && !zfb.h(str4)) {
            z = true;
        } else {
            z = false;
        }
        z2 = (!zfb.h(str) && str3.length() == 0 && str4.length() == 0) ? z2 : false;
        if (!z && !z2) {
            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
            dd8.r(sb, "Either type: ", str, ", or requestType: ", str3);
            qf6.j(zo6.q(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.b(parcel, 2, this.b);
        o8i.b(parcel, 3, this.c);
        o8i.l(parcel, 4, this.d);
        o8i.l(parcel, 5, this.e);
        o8i.l(parcel, 6, this.f);
        o8i.s(parcel, r);
    }
}
