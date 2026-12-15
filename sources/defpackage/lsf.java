package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lsf extends c4 {
    public static final Parcelable.Creator<lsf> CREATOR = new wff((byte) 26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final qff[] h;
    public final String n;
    public final cvf r;

    public lsf(String str, String str2, boolean z, int i, boolean z2, String str3, qff[] qffVarArr, String str4, cvf cvfVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = qffVarArr;
        this.n = str4;
        this.r = cvfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lsf)) {
            return false;
        }
        lsf lsfVar = (lsf) obj;
        if (this.c == lsfVar.c && this.d == lsfVar.d && this.e == lsfVar.e && l6f.a(this.a, lsfVar.a) && l6f.a(this.b, lsfVar.b) && l6f.a(this.f, lsfVar.f) && l6f.a(this.n, lsfVar.n) && l6f.a(this.r, lsfVar.r) && Arrays.equals(this.h, lsfVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.l(parcel, 2, this.b);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q9f.l(parcel, 6, this.f);
        q9f.o(parcel, 7, this.h, i);
        q9f.l(parcel, 11, this.n);
        q9f.k(parcel, 12, this.r, i);
        q9f.s(parcel, r);
    }
}
