package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class me9 extends c4 {
    public static final Parcelable.Creator<me9> CREATOR = new jwd((byte) 24);
    public final String a;
    public final String b;
    public final v1f c;
    public final v70 d;
    public final u70 e;
    public final w70 f;
    public final s70 h;
    public final String n;

    public me9(String str, String str2, byte[] bArr, v70 v70Var, u70 u70Var, w70 w70Var, s70 s70Var, String str3) {
        v1f o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = v1f.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((v70Var != null && u70Var == null && w70Var == null) || ((v70Var == null && u70Var != null && w70Var == null) || (v70Var == null && u70Var == null && w70Var != null))) {
            z = true;
        } else {
            z = false;
        }
        rjf.a("Must provide a response object.", z);
        if (w70Var != null || (str != null && o != null)) {
            z2 = true;
        }
        rjf.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = v70Var;
        this.e = u70Var;
        this.f = w70Var;
        this.h = s70Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof me9) {
            me9 me9Var = (me9) obj;
            if (lif.a(this.a, me9Var.a) && lif.a(this.b, me9Var.b) && lif.a(this.c, me9Var.c) && lif.a(this.d, me9Var.d) && lif.a(this.e, me9Var.e) && lif.a(this.f, me9Var.f) && lif.a(this.h, me9Var.h) && lif.a(this.n, me9Var.n)) {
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
        v1f v1fVar = this.c;
        if (v1fVar == null) {
            p = null;
        } else {
            p = v1fVar.p();
        }
        String b = zfe.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder m = bxb.m("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        jz6.w(m, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        jz6.w(m, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        m.append(valueOf4);
        m.append(", \n authenticatorAttachment='");
        m.append(this.n);
        m.append("'}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        s9f s9fVar = (s9f) d9f.b.a.a;
        s9f.a.a();
        throw null;
    }
}
