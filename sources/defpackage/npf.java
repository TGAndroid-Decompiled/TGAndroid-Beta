package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class npf extends c4 {
    public static final Parcelable.Creator<npf> CREATOR = new zcf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final tcf[] h;
    public final String n;
    public final esf r;

    public npf(String str, String str2, boolean z, int i, boolean z2, String str3, tcf[] tcfVarArr, String str4, esf esfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = tcfVarArr;
        this.n = str4;
        this.r = esfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof npf)) {
            return false;
        }
        npf npfVar = (npf) obj;
        if (this.c == npfVar.c && this.d == npfVar.d && this.e == npfVar.e && k3f.a(this.a, npfVar.a) && k3f.a(this.b, npfVar.b) && k3f.a(this.f, npfVar.f) && k3f.a(this.n, npfVar.n) && k3f.a(this.r, npfVar.r) && Arrays.equals(this.h, npfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q6f.l(parcel, 6, this.f);
        q6f.o(parcel, 7, this.h, i);
        q6f.l(parcel, 11, this.n);
        q6f.k(parcel, 12, this.r, i);
        q6f.s(parcel, r);
    }
}
