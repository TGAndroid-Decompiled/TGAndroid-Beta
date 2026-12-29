package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class f43 extends c4 {
    public static final Parcelable.Creator<f43> CREATOR = new y41((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public f43(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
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
        if (!inb.h(str3) && !inb.h(str4)) {
            z = true;
        } else {
            z = false;
        }
        z2 = (!inb.h(str) && str3.length() == 0 && str4.length() == 0) ? z2 : false;
        if (!z && !z2) {
            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
            zt6.x(sb, "Either type: ", str, ", or requestType: ", str3);
            ej6.j(zt6.q(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.b(parcel, 2, this.b);
        n0i.b(parcel, 3, this.c);
        n0i.l(parcel, 4, this.d);
        n0i.l(parcel, 5, this.e);
        n0i.l(parcel, 6, this.f);
        n0i.s(parcel, r);
    }
}
