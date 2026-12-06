package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class isa extends c4 {
    public static final Parcelable.Creator<isa> CREATOR = new eed((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final v49 r;

    public isa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, v49 v49Var) {
        r4f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = v49Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof isa)) {
            return false;
        }
        isa isaVar = (isa) obj;
        if (!o3f.a(this.a, isaVar.a) || !o3f.a(this.b, isaVar.b) || !o3f.a(this.c, isaVar.c) || !o3f.a(this.d, isaVar.d) || !o3f.a(this.e, isaVar.e) || !o3f.a(this.f, isaVar.f) || !o3f.a(this.h, isaVar.h) || !o3f.a(this.n, isaVar.n) || !o3f.a(this.r, isaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.l(parcel, 3, this.c);
        u6f.l(parcel, 4, this.d);
        u6f.k(parcel, 5, this.e, i);
        u6f.l(parcel, 6, this.f);
        u6f.l(parcel, 7, this.h);
        u6f.l(parcel, 8, this.n);
        u6f.k(parcel, 9, this.r, i);
        u6f.s(parcel, r);
    }
}
