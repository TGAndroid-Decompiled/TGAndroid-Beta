package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nd9 extends c4 {
    public static final Parcelable.Creator<nd9> CREATOR = new bqf((byte) 10);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public final String h;

    public nd9(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.h = "fcm-25.1.3";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.l(parcel, 3, this.c);
        u3f.l(parcel, 4, this.d);
        u3f.l(parcel, 5, this.e);
        int i2 = this.f;
        u3f.q(parcel, 6, 4);
        parcel.writeInt(i2);
        u3f.l(parcel, 7, this.h);
        u3f.s(parcel, r);
    }

    public nd9(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.h = str6;
    }
}
