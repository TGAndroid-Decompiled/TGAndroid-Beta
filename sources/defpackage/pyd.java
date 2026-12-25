package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pyd extends c4 {
    public static final Parcelable.Creator<pyd> CREATOR = new jwd((byte) 19);
    public final v1f a;
    public final v1f b;
    public final v1f c;
    public final int d;

    public pyd(v1f v1fVar, v1f v1fVar2, v1f v1fVar3, int i) {
        this.a = v1fVar;
        this.b = v1fVar2;
        this.c = v1fVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pyd) {
            pyd pydVar = (pyd) obj;
            if (lif.a(this.a, pydVar.a) && lif.a(this.b, pydVar.b) && lif.a(this.c, pydVar.c) && this.d == pydVar.d) {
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
        v1f v1fVar = this.a;
        if (v1fVar == null) {
            p = null;
        } else {
            p = v1fVar.p();
        }
        String b = zfe.b(p);
        v1f v1fVar2 = this.b;
        if (v1fVar2 == null) {
            p2 = null;
        } else {
            p2 = v1fVar2.p();
        }
        String b2 = zfe.b(p2);
        v1f v1fVar3 = this.c;
        if (v1fVar3 != null) {
            bArr = v1fVar3.p();
        }
        String b3 = zfe.b(bArr);
        StringBuilder m = bxb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return bxb.j(m, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = nlf.r(parcel, 20293);
        byte[] bArr = null;
        v1f v1fVar = this.a;
        if (v1fVar == null) {
            p = null;
        } else {
            p = v1fVar.p();
        }
        nlf.c(parcel, 1, p);
        v1f v1fVar2 = this.b;
        if (v1fVar2 == null) {
            p2 = null;
        } else {
            p2 = v1fVar2.p();
        }
        nlf.c(parcel, 2, p2);
        v1f v1fVar3 = this.c;
        if (v1fVar3 != null) {
            bArr = v1fVar3.p();
        }
        nlf.c(parcel, 3, bArr);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.s(parcel, r);
    }
}
