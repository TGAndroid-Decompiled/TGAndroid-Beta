package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tpf extends c4 {
    public static final Parcelable.Creator<tpf> CREATOR = new fdf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final zcf[] h;
    public final String n;
    public final ksf r;

    public tpf(String str, String str2, boolean z, int i, boolean z2, String str3, zcf[] zcfVarArr, String str4, ksf ksfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = zcfVarArr;
        this.n = str4;
        this.r = ksfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tpf)) {
            return false;
        }
        tpf tpfVar = (tpf) obj;
        if (this.c == tpfVar.c && this.d == tpfVar.d && this.e == tpfVar.e && o3f.a(this.a, tpfVar.a) && o3f.a(this.b, tpfVar.b) && o3f.a(this.f, tpfVar.f) && o3f.a(this.n, tpfVar.n) && o3f.a(this.r, tpfVar.r) && Arrays.equals(this.h, tpfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u6f.l(parcel, 6, this.f);
        u6f.o(parcel, 7, this.h, i);
        u6f.l(parcel, 11, this.n);
        u6f.k(parcel, 12, this.r, i);
        u6f.s(parcel, r);
    }
}
