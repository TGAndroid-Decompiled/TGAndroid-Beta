package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kxd extends c4 {
    public static final Parcelable.Creator<kxd> CREATOR = new evd((byte) 19);
    public final q0f a;
    public final q0f b;
    public final q0f c;
    public final int d;

    public kxd(q0f q0fVar, q0f q0fVar2, q0f q0fVar3, int i) {
        this.a = q0fVar;
        this.b = q0fVar2;
        this.c = q0fVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kxd) {
            kxd kxdVar = (kxd) obj;
            if (ghf.a(this.a, kxdVar.a) && ghf.a(this.b, kxdVar.b) && ghf.a(this.c, kxdVar.c) && this.d == kxdVar.d) {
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
        q0f q0fVar = this.a;
        if (q0fVar == null) {
            p = null;
        } else {
            p = q0fVar.p();
        }
        String b = oee.b(p);
        q0f q0fVar2 = this.b;
        if (q0fVar2 == null) {
            p2 = null;
        } else {
            p2 = q0fVar2.p();
        }
        String b2 = oee.b(p2);
        q0f q0fVar3 = this.c;
        if (q0fVar3 != null) {
            bArr = q0fVar3.p();
        }
        String b3 = oee.b(bArr);
        StringBuilder j = cyb.j("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        j.append(b3);
        j.append(", getPinUvAuthProtocol=");
        return cyb.h(j, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = hkf.r(parcel, 20293);
        byte[] bArr = null;
        q0f q0fVar = this.a;
        if (q0fVar == null) {
            p = null;
        } else {
            p = q0fVar.p();
        }
        hkf.c(parcel, 1, p);
        q0f q0fVar2 = this.b;
        if (q0fVar2 == null) {
            p2 = null;
        } else {
            p2 = q0fVar2.p();
        }
        hkf.c(parcel, 2, p2);
        q0f q0fVar3 = this.c;
        if (q0fVar3 != null) {
            bArr = q0fVar3.p();
        }
        hkf.c(parcel, 3, bArr);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }
}
