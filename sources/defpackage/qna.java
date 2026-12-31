package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qna extends e4 {
    public static final Parcelable.Creator<qna> CREATOR = new veg((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final s29 r;

    public qna(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, s29 s29Var) {
        z6i.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = s29Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qna)) {
            return false;
        }
        qna qnaVar = (qna) obj;
        if (!t5i.a(this.a, qnaVar.a) || !t5i.a(this.b, qnaVar.b) || !t5i.a(this.c, qnaVar.c) || !t5i.a(this.d, qnaVar.d) || !t5i.a(this.e, qnaVar.e) || !t5i.a(this.f, qnaVar.f) || !t5i.a(this.h, qnaVar.h) || !t5i.a(this.n, qnaVar.n) || !t5i.a(this.r, qnaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.l(parcel, 3, this.c);
        o8i.l(parcel, 4, this.d);
        o8i.k(parcel, 5, this.e, i);
        o8i.l(parcel, 6, this.f);
        o8i.l(parcel, 7, this.h);
        o8i.l(parcel, 8, this.n);
        o8i.k(parcel, 9, this.r, i);
        o8i.s(parcel, r);
    }
}
