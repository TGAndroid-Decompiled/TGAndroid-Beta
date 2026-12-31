package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hjh extends e4 {
    public static final Parcelable.Creator<hjh> CREATOR = new cch((byte) 19);
    public final o5i[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public hjh(o5i[] o5iVarArr, String str, boolean z, Account account) {
        this.a = o5iVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hjh) {
            hjh hjhVar = (hjh) obj;
            if (t5i.a(this.b, hjhVar.b) && t5i.a(Boolean.valueOf(this.c), Boolean.valueOf(hjhVar.c)) && t5i.a(this.d, hjhVar.d) && Arrays.equals(this.a, hjhVar.a)) {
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
        int r = o8i.r(parcel, 20293);
        o8i.o(parcel, 1, this.a, i);
        o8i.l(parcel, 2, this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.k(parcel, 4, this.d, i);
        o8i.s(parcel, r);
    }
}
