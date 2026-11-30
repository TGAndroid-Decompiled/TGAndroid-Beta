package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ted extends c4 {
    public static final Parcelable.Creator<ted> CREATOR = new jcd((byte) 19);
    public final die a;
    public final die b;
    public final die c;
    public final int d;

    public ted(die dieVar, die dieVar2, die dieVar3, int i) {
        this.a = dieVar;
        this.b = dieVar2;
        this.c = dieVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ted) {
            ted tedVar = (ted) obj;
            if (txe.a(this.a, tedVar.a) && txe.a(this.b, tedVar.b) && txe.a(this.c, tedVar.c) && this.d == tedVar.d) {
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
        die dieVar = this.a;
        if (dieVar == null) {
            p = null;
        } else {
            p = dieVar.p();
        }
        String b = ivd.b(p);
        die dieVar2 = this.b;
        if (dieVar2 == null) {
            p2 = null;
        } else {
            p2 = dieVar2.p();
        }
        String b2 = ivd.b(p2);
        die dieVar3 = this.c;
        if (dieVar3 != null) {
            bArr = dieVar3.p();
        }
        String b3 = ivd.b(bArr);
        StringBuilder l = mqb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ck9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = a1f.r(parcel, 20293);
        byte[] bArr = null;
        die dieVar = this.a;
        if (dieVar == null) {
            p = null;
        } else {
            p = dieVar.p();
        }
        a1f.c(parcel, 1, p);
        die dieVar2 = this.b;
        if (dieVar2 == null) {
            p2 = null;
        } else {
            p2 = dieVar2.p();
        }
        a1f.c(parcel, 2, p2);
        die dieVar3 = this.c;
        if (dieVar3 != null) {
            bArr = dieVar3.p();
        }
        a1f.c(parcel, 3, bArr);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.s(parcel, r);
    }
}
