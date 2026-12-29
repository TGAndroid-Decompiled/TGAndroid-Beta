package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tbh extends c4 {
    public static final Parcelable.Creator<tbh> CREATOR = new o4h((byte) 19);
    public final ayh[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public tbh(ayh[] ayhVarArr, String str, boolean z, Account account) {
        this.a = ayhVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tbh) {
            tbh tbhVar = (tbh) obj;
            if (kxh.a(this.b, tbhVar.b) && kxh.a(Boolean.valueOf(this.c), Boolean.valueOf(tbhVar.c)) && kxh.a(this.d, tbhVar.d) && Arrays.equals(this.a, tbhVar.a)) {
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
        int r = n0i.r(parcel, 20293);
        n0i.o(parcel, 1, this.a, i);
        n0i.l(parcel, 2, this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.k(parcel, 4, this.d, i);
        n0i.s(parcel, r);
    }
}
