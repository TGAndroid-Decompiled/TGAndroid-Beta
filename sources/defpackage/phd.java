package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class phd extends c4 {
    public static final Parcelable.Creator<phd> CREATOR = new ffd((byte) 19);
    public final zke a;
    public final zke b;
    public final zke c;
    public final int d;

    public phd(zke zkeVar, zke zkeVar2, zke zkeVar3, int i) {
        this.a = zkeVar;
        this.b = zkeVar2;
        this.c = zkeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof phd) {
            phd phdVar = (phd) obj;
            if (s0f.a(this.a, phdVar.a) && s0f.a(this.b, phdVar.b) && s0f.a(this.c, phdVar.c) && this.d == phdVar.d) {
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
        zke zkeVar = this.a;
        if (zkeVar == null) {
            p = null;
        } else {
            p = zkeVar.p();
        }
        String b = lyd.b(p);
        zke zkeVar2 = this.b;
        if (zkeVar2 == null) {
            p2 = null;
        } else {
            p2 = zkeVar2.p();
        }
        String b2 = lyd.b(p2);
        zke zkeVar3 = this.c;
        if (zkeVar3 != null) {
            bArr = zkeVar3.p();
        }
        String b3 = lyd.b(bArr);
        StringBuilder m = psb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return nm9.k(m, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = y3f.r(parcel, 20293);
        byte[] bArr = null;
        zke zkeVar = this.a;
        if (zkeVar == null) {
            p = null;
        } else {
            p = zkeVar.p();
        }
        y3f.c(parcel, 1, p);
        zke zkeVar2 = this.b;
        if (zkeVar2 == null) {
            p2 = null;
        } else {
            p2 = zkeVar2.p();
        }
        y3f.c(parcel, 2, p2);
        zke zkeVar3 = this.c;
        if (zkeVar3 != null) {
            bArr = zkeVar3.p();
        }
        y3f.c(parcel, 3, bArr);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        y3f.s(parcel, r);
    }
}
