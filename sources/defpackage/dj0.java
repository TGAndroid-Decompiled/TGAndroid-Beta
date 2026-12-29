package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public final class dj0 extends c4 {
    public static final Parcelable.Creator<dj0> CREATOR = new f7g((byte) 19);
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final ArrayList f;
    public final boolean h;

    public dj0(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        ryh.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.a = z;
        if (z) {
            ryh.i(str, "serverClientId must be provided if Google ID tokens are requested");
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
        if (obj instanceof dj0) {
            dj0 dj0Var = (dj0) obj;
            if (this.a == dj0Var.a && kxh.a(this.b, dj0Var.b) && kxh.a(this.c, dj0Var.c) && this.d == dj0Var.d && kxh.a(this.e, dj0Var.e) && kxh.a(this.f, dj0Var.f) && this.h == dj0Var.h) {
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
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.l(parcel, 2, this.b);
        n0i.l(parcel, 3, this.c);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.l(parcel, 5, this.e);
        n0i.n(parcel, 6, this.f);
        n0i.q(parcel, 7, 4);
        parcel.writeInt(this.h ? 1 : 0);
        n0i.s(parcel, r);
    }
}
