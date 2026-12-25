package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class i73 extends c4 {
    public static final Parcelable.Creator<i73> CREATOR = new e61((byte) 13);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final String f;

    public i73(String str, Bundle bundle, Bundle bundle2, String str2, String str3, String str4) {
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
        if (!fwb.h(str3) && !fwb.h(str4)) {
            z = true;
        } else {
            z = false;
        }
        z2 = (!fwb.h(str) && str3.length() == 0 && str4.length() == 0) ? z2 : false;
        if (!z && !z2) {
            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str).length() + 31 + String.valueOf(str3).length() + 19 + 69);
            jz6.w(sb, "Either type: ", str, ", or requestType: ", str3);
            to6.k(jz6.p(" and protocolType: ", str4, " must be specified, but at least one contains an invalid blank value.", sb));
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.b(parcel, 2, this.b);
        nlf.b(parcel, 3, this.c);
        nlf.l(parcel, 4, this.d);
        nlf.l(parcel, 5, this.e);
        nlf.l(parcel, 6, this.f);
        nlf.s(parcel, r);
    }
}
