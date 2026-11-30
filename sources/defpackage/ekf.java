package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ekf extends c4 {
    public static final Parcelable.Creator<ekf> CREATOR = new q7f((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final k7f[] h;
    public final String n;
    public final vmf r;

    public ekf(String str, String str2, boolean z, int i, boolean z2, String str3, k7f[] k7fVarArr, String str4, vmf vmfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = k7fVarArr;
        this.n = str4;
        this.r = vmfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ekf)) {
            return false;
        }
        ekf ekfVar = (ekf) obj;
        if (this.c == ekfVar.c && this.d == ekfVar.d && this.e == ekfVar.e && txe.a(this.a, ekfVar.a) && txe.a(this.b, ekfVar.b) && txe.a(this.f, ekfVar.f) && txe.a(this.n, ekfVar.n) && txe.a(this.r, ekfVar.r) && Arrays.equals(this.h, ekfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        a1f.l(parcel, 6, this.f);
        a1f.o(parcel, 7, this.h, i);
        a1f.l(parcel, 11, this.n);
        a1f.k(parcel, 12, this.r, i);
        a1f.s(parcel, r);
    }
}
