package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hsf extends c4 {
    public static final Parcelable.Creator<hsf> CREATOR = new sff((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final mff[] h;
    public final String n;
    public final yuf r;

    public hsf(String str, String str2, boolean z, int i, boolean z2, String str3, mff[] mffVarArr, String str4, yuf yufVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = mffVarArr;
        this.n = str4;
        this.r = yufVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hsf)) {
            return false;
        }
        hsf hsfVar = (hsf) obj;
        if (this.c == hsfVar.c && this.d == hsfVar.d && this.e == hsfVar.e && h6f.a(this.a, hsfVar.a) && h6f.a(this.b, hsfVar.b) && h6f.a(this.f, hsfVar.f) && h6f.a(this.n, hsfVar.n) && h6f.a(this.r, hsfVar.r) && Arrays.equals(this.h, hsfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.l(parcel, 2, this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m9f.l(parcel, 6, this.f);
        m9f.o(parcel, 7, this.h, i);
        m9f.l(parcel, 11, this.n);
        m9f.k(parcel, 12, this.r, i);
        m9f.s(parcel, r);
    }
}
