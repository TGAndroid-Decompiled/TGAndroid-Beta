package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hua extends c4 {
    public static final Parcelable.Creator<hua> CREATOR = new f7g((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final b89 r;

    public hua(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, b89 b89Var) {
        ryh.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = b89Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hua)) {
            return false;
        }
        hua huaVar = (hua) obj;
        if (!kxh.a(this.a, huaVar.a) || !kxh.a(this.b, huaVar.b) || !kxh.a(this.c, huaVar.c) || !kxh.a(this.d, huaVar.d) || !kxh.a(this.e, huaVar.e) || !kxh.a(this.f, huaVar.f) || !kxh.a(this.h, huaVar.h) || !kxh.a(this.n, huaVar.n) || !kxh.a(this.r, huaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.l(parcel, 2, this.b);
        n0i.l(parcel, 3, this.c);
        n0i.l(parcel, 4, this.d);
        n0i.k(parcel, 5, this.e, i);
        n0i.l(parcel, 6, this.f);
        n0i.l(parcel, 7, this.h);
        n0i.l(parcel, 8, this.n);
        n0i.k(parcel, 9, this.r, i);
        n0i.s(parcel, r);
    }
}
