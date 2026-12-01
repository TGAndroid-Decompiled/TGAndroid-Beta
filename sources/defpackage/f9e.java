package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class f9e extends c4 {
    public static final Parcelable.Creator<f9e> CREATOR = new z8e((byte) 12);
    public final yke a;
    public final yke b;

    public f9e(yke ykeVar, yke ykeVar2) {
        this.a = ykeVar;
        this.b = ykeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f9e) {
            f9e f9eVar = (f9e) obj;
            if (r0f.a(this.a, f9eVar.a) && r0f.a(this.b, f9eVar.b)) {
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
        int r = x3f.r(parcel, 20293);
        byte[] bArr = null;
        yke ykeVar = this.a;
        if (ykeVar == null) {
            p = null;
        } else {
            p = ykeVar.p();
        }
        x3f.c(parcel, 1, p);
        yke ykeVar2 = this.b;
        if (ykeVar2 != null) {
            bArr = ykeVar2.p();
        }
        x3f.c(parcel, 2, bArr);
        x3f.s(parcel, r);
    }
}
