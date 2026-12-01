package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class lhd extends c4 {
    public static final Parcelable.Creator<lhd> CREATOR = new bfd((byte) 19);
    public final vke a;
    public final vke b;
    public final vke c;
    public final int d;

    public lhd(vke vkeVar, vke vkeVar2, vke vkeVar3, int i) {
        this.a = vkeVar;
        this.b = vkeVar2;
        this.c = vkeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lhd) {
            lhd lhdVar = (lhd) obj;
            if (o0f.a(this.a, lhdVar.a) && o0f.a(this.b, lhdVar.b) && o0f.a(this.c, lhdVar.c) && this.d == lhdVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        byte[] p;
        byte[] p2;
        byte[] bArr = null;
        vke vkeVar = this.a;
        if (vkeVar == null) {
            p = null;
        } else {
            p = vkeVar.p();
        }
        String b = hyd.b(p);
        vke vkeVar2 = this.b;
        if (vkeVar2 == null) {
            p2 = null;
        } else {
            p2 = vkeVar2.p();
        }
        String b2 = hyd.b(p2);
        vke vkeVar3 = this.c;
        if (vkeVar3 != null) {
            bArr = vkeVar3.p();
        }
        String b3 = hyd.b(bArr);
        StringBuilder m = ksb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return jm9.k(m, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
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
        if (vkeVar2 == null) {
            p2 = null;
        } else {
            p2 = vkeVar2.p();
        }
        u3f.c(parcel, 2, p2);
        vke vkeVar3 = this.c;
        if (vkeVar3 != null) {
            bArr = vkeVar3.p();
        }
        u3f.c(parcel, 3, bArr);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u3f.s(parcel, r);
    }
}
