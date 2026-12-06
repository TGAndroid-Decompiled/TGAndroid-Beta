package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ikd extends c4 {
    public static final Parcelable.Creator<ikd> CREATOR = new yhd((byte) 19);
    public final sne a;
    public final sne b;
    public final sne c;
    public final int d;

    public ikd(sne sneVar, sne sneVar2, sne sneVar3, int i) {
        this.a = sneVar;
        this.b = sneVar2;
        this.c = sneVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ikd) {
            ikd ikdVar = (ikd) obj;
            if (o3f.a(this.a, ikdVar.a) && o3f.a(this.b, ikdVar.b) && o3f.a(this.c, ikdVar.c) && this.d == ikdVar.d) {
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
        sne sneVar = this.a;
        if (sneVar == null) {
            p = null;
        } else {
            p = sneVar.p();
        }
        String b = e1e.b(p);
        sne sneVar2 = this.b;
        if (sneVar2 == null) {
            p2 = null;
        } else {
            p2 = sneVar2.p();
        }
        String b2 = e1e.b(p2);
        sne sneVar3 = this.c;
        if (sneVar3 != null) {
            bArr = sneVar3.p();
        }
        String b3 = e1e.b(bArr);
        StringBuilder l = pvb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return to9.l(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = u6f.r(parcel, 20293);
        byte[] bArr = null;
        sne sneVar = this.a;
        if (sneVar == null) {
            p = null;
        } else {
            p = sneVar.p();
        }
        u6f.c(parcel, 1, p);
        sne sneVar2 = this.b;
        if (sneVar2 == null) {
            p2 = null;
        } else {
            p2 = sneVar2.p();
        }
        u6f.c(parcel, 2, p2);
        sne sneVar3 = this.c;
        if (sneVar3 != null) {
            bArr = sneVar3.p();
        }
        u6f.c(parcel, 3, bArr);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }
}
