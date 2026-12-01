package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class c9e extends c4 {
    public static final Parcelable.Creator<c9e> CREATOR = new w8e((byte) 12);
    public final vke a;
    public final vke b;

    public c9e(vke vkeVar, vke vkeVar2) {
        this.a = vkeVar;
        this.b = vkeVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c9e) {
            c9e c9eVar = (c9e) obj;
            if (o0f.a(this.a, c9eVar.a) && o0f.a(this.b, c9eVar.b)) {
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
        int r = u3f.r(parcel, 20293);
        byte[] bArr = null;
        vke vkeVar = this.a;
        if (vkeVar == null) {
            p = null;
        } else {
            p = vkeVar.p();
        }
        u3f.c(parcel, 1, p);
        vke vkeVar2 = this.b;
        if (vkeVar2 != null) {
            bArr = vkeVar2.p();
        }
        u3f.c(parcel, 2, bArr);
        u3f.s(parcel, r);
    }
}
