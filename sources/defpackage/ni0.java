package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public final class ni0 extends c4 {
    public static final Parcelable.Creator<ni0> CREATOR = new igd((byte) 19);
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final ArrayList f;
    public final boolean h;

    public ni0(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        z6f.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.a = z;
        if (z) {
            z6f.i(str, "serverClientId must be provided if Google ID tokens are requested");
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
        if (obj instanceof ni0) {
            ni0 ni0Var = (ni0) obj;
            if (this.a == ni0Var.a && x5f.a(this.b, ni0Var.b) && x5f.a(this.c, ni0Var.c) && this.d == ni0Var.d && x5f.a(this.e, ni0Var.e) && x5f.a(this.f, ni0Var.f) && this.h == ni0Var.h) {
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
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9f.l(parcel, 2, this.b);
        c9f.l(parcel, 3, this.c);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9f.l(parcel, 5, this.e);
        c9f.n(parcel, 6, this.f);
        c9f.q(parcel, 7, 4);
        parcel.writeInt(this.h ? 1 : 0);
        c9f.s(parcel, r);
    }
}
