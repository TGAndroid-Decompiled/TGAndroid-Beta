package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tvf extends c4 {
    public static final Parcelable.Creator<tvf> CREATOR = new ejf((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final yif[] h;
    public final String n;
    public final kyf r;

    public tvf(String str, String str2, boolean z, int i, boolean z2, String str3, yif[] yifVarArr, String str4, kyf kyfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = yifVarArr;
        this.n = str4;
        this.r = kyfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tvf)) {
            return false;
        }
        tvf tvfVar = (tvf) obj;
        if (this.c == tvfVar.c && this.d == tvfVar.d && this.e == tvfVar.e && o9f.a(this.a, tvfVar.a) && o9f.a(this.b, tvfVar.b) && o9f.a(this.f, tvfVar.f) && o9f.a(this.n, tvfVar.n) && o9f.a(this.r, tvfVar.r) && Arrays.equals(this.h, tvfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.l(parcel, 2, this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        ucf.l(parcel, 6, this.f);
        ucf.o(parcel, 7, this.h, i);
        ucf.l(parcel, 11, this.n);
        ucf.k(parcel, 12, this.r, i);
        ucf.s(parcel, r);
    }
}
