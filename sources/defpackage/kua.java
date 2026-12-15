package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kua extends c4 {
    public static final Parcelable.Creator<kua> CREATOR = new tgd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final z69 r;

    public kua(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, z69 z69Var) {
        l7f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = z69Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kua)) {
            return false;
        }
        kua kuaVar = (kua) obj;
        if (!j6f.a(this.a, kuaVar.a) || !j6f.a(this.b, kuaVar.b) || !j6f.a(this.c, kuaVar.c) || !j6f.a(this.d, kuaVar.d) || !j6f.a(this.e, kuaVar.e) || !j6f.a(this.f, kuaVar.f) || !j6f.a(this.h, kuaVar.h) || !j6f.a(this.n, kuaVar.n) || !j6f.a(this.r, kuaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.l(parcel, 2, this.b);
        o9f.l(parcel, 3, this.c);
        o9f.l(parcel, 4, this.d);
        o9f.k(parcel, 5, this.e, i);
        o9f.l(parcel, 6, this.f);
        o9f.l(parcel, 7, this.h);
        o9f.l(parcel, 8, this.n);
        o9f.k(parcel, 9, this.r, i);
        o9f.s(parcel, r);
    }
}
