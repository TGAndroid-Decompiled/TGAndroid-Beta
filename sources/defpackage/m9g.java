package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m9g extends c4 {
    public static final Parcelable.Creator<m9g> CREATOR = new f7g((byte) 19);
    public final rch a;
    public final rch b;
    public final rch c;
    public final int d;

    public m9g(rch rchVar, rch rchVar2, rch rchVar3, int i) {
        this.a = rchVar;
        this.b = rchVar2;
        this.c = rchVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m9g) {
            m9g m9gVar = (m9g) obj;
            if (tth.a(this.a, m9gVar.a) && tth.a(this.b, m9gVar.b) && tth.a(this.c, m9gVar.c) && this.d == m9gVar.d) {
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
        rch rchVar = this.a;
        if (rchVar == null) {
            p = null;
        } else {
            p = rchVar.p();
        }
        String b = grg.b(p);
        rch rchVar2 = this.b;
        if (rchVar2 == null) {
            p2 = null;
        } else {
            p2 = rchVar2.p();
        }
        String b2 = grg.b(p2);
        rch rchVar3 = this.c;
        if (rchVar3 != null) {
            bArr = rchVar3.p();
        }
        String b3 = grg.b(bArr);
        StringBuilder n = emb.n("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        n.append(b3);
        n.append(", getPinUvAuthProtocol=");
        return emb.k(n, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = wwh.r(parcel, 20293);
        byte[] bArr = null;
        rch rchVar = this.a;
        if (rchVar == null) {
            p = null;
        } else {
            p = rchVar.p();
        }
        wwh.c(parcel, 1, p);
        rch rchVar2 = this.b;
        if (rchVar2 == null) {
            p2 = null;
        } else {
            p2 = rchVar2.p();
        }
        wwh.c(parcel, 2, p2);
        rch rchVar3 = this.c;
        if (rchVar3 != null) {
            bArr = rchVar3.p();
        }
        wwh.c(parcel, 3, bArr);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.s(parcel, r);
    }
}
