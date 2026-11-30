package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
public final class k13 extends c4 {
    public static final Parcelable.Creator<k13> CREATOR = new h31((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public k13(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
        str.getClass();
        bundle.getClass();
        bundle2.getClass();
        this.a = str;
        this.b = bundle;
        this.c = bundle2;
        this.d = str2;
        this.e = str3;
        this.f = resultReceiver;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.b(parcel, 2, this.b);
        u2f.b(parcel, 3, this.c);
        u2f.l(parcel, 4, this.d);
        u2f.l(parcel, 5, this.e);
        u2f.k(parcel, 6, this.f, i);
        u2f.s(parcel, r);
    }
}
