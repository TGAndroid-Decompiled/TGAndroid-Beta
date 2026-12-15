package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dee extends c4 {
    public static final Parcelable.Creator<dee> CREATOR = new xde((byte) 12);
    public final wpe a;
    public final wpe b;

    public dee(wpe wpeVar, wpe wpeVar2) {
        this.a = wpeVar;
        this.b = wpeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dee) {
            dee deeVar = (dee) obj;
            if (x5f.a(this.a, deeVar.a) && x5f.a(this.b, deeVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = c9f.r(parcel, 20293);
        byte[] bArr = null;
        wpe wpeVar = this.a;
        if (wpeVar == null) {
            p = null;
        } else {
            p = wpeVar.p();
        }
        c9f.c(parcel, 1, p);
        wpe wpeVar2 = this.b;
        if (wpeVar2 != null) {
            bArr = wpeVar2.p();
        }
        c9f.c(parcel, 2, bArr);
        c9f.s(parcel, r);
    }
}
