package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i69 extends c4 {
    public static final Parcelable.Creator<i69> CREATOR = new f7g((byte) 24);
    public final String a;
    public final String b;
    public final rch c;
    public final d70 d;
    public final c70 e;
    public final e70 f;
    public final a70 h;
    public final String n;

    public i69(String str, String str2, byte[] bArr, d70 d70Var, c70 c70Var, e70 e70Var, a70 a70Var, String str3) {
        rch o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = rch.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((d70Var != null && c70Var == null && e70Var == null) || ((d70Var == null && c70Var != null && e70Var == null) || (d70Var == null && c70Var == null && e70Var != null))) {
            z = true;
        } else {
            z = false;
        }
        dvh.a("Must provide a response object.", z);
        if (e70Var != null || (str != null && o != null)) {
            z2 = true;
        }
        dvh.a("Must provide id and rawId if not an error response.", z2);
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
        if (obj instanceof i69) {
            i69 i69Var = (i69) obj;
            if (tth.a(this.a, i69Var.a) && tth.a(this.b, i69Var.b) && tth.a(this.c, i69Var.c) && tth.a(this.d, i69Var.d) && tth.a(this.e, i69Var.e) && tth.a(this.f, i69Var.f) && tth.a(this.h, i69Var.h) && tth.a(this.n, i69Var.n)) {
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
        rch rchVar = this.c;
        if (rchVar == null) {
            p = null;
        } else {
            p = rchVar.p();
        }
        String b = grg.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder n = emb.n("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        ss6.x(n, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        ss6.x(n, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        n.append(valueOf4);
        n.append(", \n authenticatorAttachment='");
        n.append(this.n);
        n.append("'}");
        return n.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        okh okhVar = (okh) zjh.b.a.a;
        okh.a.a();
        throw null;
    }
}
