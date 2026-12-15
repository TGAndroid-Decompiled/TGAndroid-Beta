package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jsf extends c4 {
    public static final Parcelable.Creator<jsf> CREATOR = new uff((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final off[] h;
    public final String n;
    public final avf r;

    public jsf(String str, String str2, boolean z, int i, boolean z2, String str3, off[] offVarArr, String str4, avf avfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = offVarArr;
        this.n = str4;
        this.r = avfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jsf)) {
            return false;
        }
        jsf jsfVar = (jsf) obj;
        if (this.c == jsfVar.c && this.d == jsfVar.d && this.e == jsfVar.e && j6f.a(this.a, jsfVar.a) && j6f.a(this.b, jsfVar.b) && j6f.a(this.f, jsfVar.f) && j6f.a(this.n, jsfVar.n) && j6f.a(this.r, jsfVar.r) && Arrays.equals(this.h, jsfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.l(parcel, 2, this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o9f.l(parcel, 6, this.f);
        o9f.o(parcel, 7, this.h, i);
        o9f.l(parcel, 11, this.n);
        o9f.k(parcel, 12, this.r, i);
        o9f.s(parcel, r);
    }
}
