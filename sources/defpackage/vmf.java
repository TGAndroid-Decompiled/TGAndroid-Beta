package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vmf extends c4 {
    public static final Parcelable.Creator<vmf> CREATOR = new haf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final baf[] h;
    public final String n;
    public final mpf r;

    public vmf(String str, String str2, boolean z, int i, boolean z2, String str3, baf[] bafVarArr, String str4, mpf mpfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = bafVarArr;
        this.n = str4;
        this.r = mpfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vmf)) {
            return false;
        }
        vmf vmfVar = (vmf) obj;
        if (this.c == vmfVar.c && this.d == vmfVar.d && this.e == vmfVar.e && o0f.a(this.a, vmfVar.a) && o0f.a(this.b, vmfVar.b) && o0f.a(this.f, vmfVar.f) && o0f.a(this.n, vmfVar.n) && o0f.a(this.r, vmfVar.r) && Arrays.equals(this.h, vmfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u3f.l(parcel, 6, this.f);
        u3f.o(parcel, 7, this.h, i);
        u3f.l(parcel, 11, this.n);
        u3f.k(parcel, 12, this.r, i);
        u3f.s(parcel, r);
    }
}
