package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lye extends c4 {
    public static final Parcelable.Creator<lye> CREATOR = new gre((byte) 19);
    public final tkf[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public lye(tkf[] tkfVarArr, String str, boolean z, Account account) {
        this.a = tkfVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lye) {
            lye lyeVar = (lye) obj;
            if (tjf.a(this.b, lyeVar.b) && tjf.a(Boolean.valueOf(this.c), Boolean.valueOf(lyeVar.c)) && tjf.a(this.d, lyeVar.d) && Arrays.equals(this.a, lyeVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Boolean.valueOf(this.c), this.d, Integer.valueOf(Arrays.hashCode(this.a))});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.o(parcel, 1, this.a, i);
        umf.l(parcel, 2, this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.k(parcel, 4, this.d, i);
        umf.s(parcel, r);
    }
}
