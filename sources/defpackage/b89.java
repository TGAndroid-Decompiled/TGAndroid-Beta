package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b89 extends c4 {
    public static final Parcelable.Creator<b89> CREATOR = new zag((byte) 24);
    public final String a;
    public final String b;
    public final lgh c;
    public final d70 d;
    public final c70 e;
    public final e70 f;
    public final a70 h;
    public final String n;

    public b89(String str, String str2, byte[] bArr, d70 d70Var, c70 c70Var, e70 e70Var, a70 a70Var, String str3) {
        lgh o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = lgh.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((d70Var != null && c70Var == null && e70Var == null) || ((d70Var == null && c70Var != null && e70Var == null) || (d70Var == null && c70Var == null && e70Var != null))) {
            z = true;
        } else {
            z = false;
        }
        ryh.a("Must provide a response object.", z);
        if (e70Var != null || (str != null && o != null)) {
            z2 = true;
        }
        ryh.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = d70Var;
        this.e = c70Var;
        this.f = e70Var;
        this.h = a70Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b89) {
            b89 b89Var = (b89) obj;
            if (kxh.a(this.a, b89Var.a) && kxh.a(this.b, b89Var.b) && kxh.a(this.c, b89Var.c) && kxh.a(this.d, b89Var.d) && kxh.a(this.e, b89Var.e) && kxh.a(this.f, b89Var.f) && kxh.a(this.h, b89Var.h) && kxh.a(this.n, b89Var.n)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.e, this.d, this.f, this.h, this.n});
    }

    public final String toString() {
        byte[] p;
        lgh lghVar = this.c;
        if (lghVar == null) {
            p = null;
        } else {
            p = lghVar.p();
        }
        String b = xug.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder n = mob.n("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        zt6.x(n, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        zt6.x(n, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        n.append(valueOf4);
        n.append(", \n authenticatorAttachment='");
        n.append(this.n);
        n.append("'}");
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        ioh iohVar = (ioh) tnh.b.a.a;
        ioh.a.a();
        throw null;
    }
}
