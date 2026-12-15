package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mle extends c4 {
    public static final Parcelable.Creator<mle> CREATOR = new hee((byte) 19);
    public final v7f[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public mle(v7f[] v7fVarArr, String str, boolean z, Account account) {
        this.a = v7fVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mle) {
            mle mleVar = (mle) obj;
            if (h6f.a(this.b, mleVar.b) && h6f.a(Boolean.valueOf(this.c), Boolean.valueOf(mleVar.c)) && h6f.a(this.d, mleVar.d) && Arrays.equals(this.a, mleVar.a)) {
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
        int r = m9f.r(parcel, 20293);
        m9f.o(parcel, 1, this.a, i);
        m9f.l(parcel, 2, this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m9f.k(parcel, 4, this.d, i);
        m9f.s(parcel, r);
    }
}
