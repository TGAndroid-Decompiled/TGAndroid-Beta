package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kd9 extends e4 {
    public static final Parcelable.Creator<kd9> CREATOR = new cti((byte) 10);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public int f;
    public final String h;

    public kd9(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.h = "fcm-25.1.3";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.l(parcel, 3, this.c);
        o8i.l(parcel, 4, this.d);
        o8i.l(parcel, 5, this.e);
        int i2 = this.f;
        o8i.q(parcel, 6, 4);
        parcel.writeInt(i2);
        o8i.l(parcel, 7, this.h);
        o8i.s(parcel, r);
    }

    public kd9(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.h = str6;
    }
}
