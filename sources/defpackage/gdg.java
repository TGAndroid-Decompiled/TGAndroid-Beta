package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gdg extends c4 {
    public static final Parcelable.Creator<gdg> CREATOR = new zag((byte) 19);
    public final lgh a;
    public final lgh b;
    public final lgh c;
    public final int d;

    public gdg(lgh lghVar, lgh lghVar2, lgh lghVar3, int i) {
        this.a = lghVar;
        this.b = lghVar2;
        this.c = lghVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gdg) {
            gdg gdgVar = (gdg) obj;
            if (kxh.a(this.a, gdgVar.a) && kxh.a(this.b, gdgVar.b) && kxh.a(this.c, gdgVar.c) && this.d == gdgVar.d) {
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
        lgh lghVar = this.a;
        if (lghVar == null) {
            p = null;
        } else {
            p = lghVar.p();
        }
        String b = xug.b(p);
        lgh lghVar2 = this.b;
        if (lghVar2 == null) {
            p2 = null;
        } else {
            p2 = lghVar2.p();
        }
        String b2 = xug.b(p2);
        lgh lghVar3 = this.c;
        if (lghVar3 != null) {
            bArr = lghVar3.p();
        }
        String b3 = xug.b(bArr);
        StringBuilder n = mob.n("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        n.append(b3);
        n.append(", getPinUvAuthProtocol=");
        return mob.k(n, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = n0i.r(parcel, 20293);
        byte[] bArr = null;
        lgh lghVar = this.a;
        if (lghVar == null) {
            p = null;
        } else {
            p = lghVar.p();
        }
        n0i.c(parcel, 1, p);
        lgh lghVar2 = this.b;
        if (lghVar2 == null) {
            p2 = null;
        } else {
            p2 = lghVar2.p();
        }
        n0i.c(parcel, 2, p2);
        lgh lghVar3 = this.c;
        if (lghVar3 != null) {
            bArr = lghVar3.p();
        }
        n0i.c(parcel, 3, bArr);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }
}
