package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public final class ci0 extends c4 {
    public static final Parcelable.Creator<ci0> CREATOR = new ydd((byte) 19);
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final ArrayList f;
    public final boolean h;

    public ci0(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        n4f.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.a = z;
        if (z) {
            n4f.i(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.b = str;
        this.c = str2;
        this.d = z2;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f = arrayList2;
        this.e = str3;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ci0) {
            ci0 ci0Var = (ci0) obj;
            if (this.a == ci0Var.a && k3f.a(this.b, ci0Var.b) && k3f.a(this.c, ci0Var.c) && this.d == ci0Var.d && k3f.a(this.e, ci0Var.e) && k3f.a(this.f, ci0Var.f) && this.h == ci0Var.h) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, this.c, Boolean.valueOf(this.d), this.e, this.f, Boolean.valueOf(this.h)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.l(parcel, 2, this.b);
        q6f.l(parcel, 3, this.c);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.l(parcel, 5, this.e);
        q6f.n(parcel, 6, this.f);
        q6f.q(parcel, 7, 4);
        parcel.writeInt(this.h ? 1 : 0);
        q6f.s(parcel, r);
    }
}
