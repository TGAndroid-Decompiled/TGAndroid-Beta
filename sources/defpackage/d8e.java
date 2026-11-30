package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d8e extends c4 {
    public static final Parcelable.Creator<d8e> CREATOR = new w7e((byte) 12);
    public final wje a;
    public final wje b;

    public d8e(wje wjeVar, wje wjeVar2) {
        this.a = wjeVar;
        this.b = wjeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d8e) {
            d8e d8eVar = (d8e) obj;
            if (nze.a(this.a, d8eVar.a) && nze.a(this.b, d8eVar.b)) {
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
        int r = u2f.r(parcel, 20293);
        byte[] bArr = null;
        wje wjeVar = this.a;
        if (wjeVar == null) {
            p = null;
        } else {
            p = wjeVar.p();
        }
        u2f.c(parcel, 1, p);
        wje wjeVar2 = this.b;
        if (wjeVar2 != null) {
            bArr = wjeVar2.p();
        }
        u2f.c(parcel, 2, bArr);
        u2f.s(parcel, r);
    }
}
