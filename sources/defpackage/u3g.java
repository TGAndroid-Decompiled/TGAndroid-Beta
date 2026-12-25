package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u3g extends c4 {
    public static final Parcelable.Creator<u3g> CREATOR = new grf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final arf[] h;
    public final String n;
    public final l6g r;

    public u3g(String str, String str2, boolean z, int i, boolean z2, String str3, arf[] arfVarArr, String str4, l6g l6gVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = arfVarArr;
        this.n = str4;
        this.r = l6gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3g)) {
            return false;
        }
        u3g u3gVar = (u3g) obj;
        if (this.c == u3gVar.c && this.d == u3gVar.d && this.e == u3gVar.e && lif.a(this.a, u3gVar.a) && lif.a(this.b, u3gVar.b) && lif.a(this.f, u3gVar.f) && lif.a(this.n, u3gVar.n) && lif.a(this.r, u3gVar.r) && Arrays.equals(this.h, u3gVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        nlf.l(parcel, 6, this.f);
        nlf.o(parcel, 7, this.h, i);
        nlf.l(parcel, 11, this.n);
        nlf.k(parcel, 12, this.r, i);
        nlf.s(parcel, r);
    }
}
