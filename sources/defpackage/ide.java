package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ide extends c4 {
    public static final Parcelable.Creator<ide> CREATOR = new d6e((byte) 19);
    public final tze[] a;
    public final String b;
    public final boolean c;
    public final Account d;

    public ide(tze[] tzeVarArr, String str, boolean z, Account account) {
        this.a = tzeVarArr;
        this.b = str;
        this.c = z;
        this.d = account;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ide) {
            ide ideVar = (ide) obj;
            if (txe.a(this.b, ideVar.b) && txe.a(Boolean.valueOf(this.c), Boolean.valueOf(ideVar.c)) && txe.a(this.d, ideVar.d) && Arrays.equals(this.a, ideVar.a)) {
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
        int r = a1f.r(parcel, 20293);
        a1f.o(parcel, 1, this.a, i);
        a1f.l(parcel, 2, this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.k(parcel, 4, this.d, i);
        a1f.s(parcel, r);
    }
}
