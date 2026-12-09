package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
public final class i33 extends c4 {
    public static final Parcelable.Creator<i33> CREATOR = new p41((byte) 11);
    public final String a;
    public final Bundle b;
    public final Bundle c;
    public final String d;
    public final String e;
    public final ResultReceiver f;

    public i33(String str, Bundle bundle, Bundle bundle2, String str2, String str3, ResultReceiver resultReceiver) {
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
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.b(parcel, 2, this.b);
        r7f.b(parcel, 3, this.c);
        r7f.l(parcel, 4, this.d);
        r7f.l(parcel, 5, this.e);
        r7f.k(parcel, 6, this.f, i);
        r7f.s(parcel, r);
    }
}
