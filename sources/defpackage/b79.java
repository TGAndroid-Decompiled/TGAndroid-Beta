package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class b79 extends c4 {
    public static final Parcelable.Creator<b79> CREATOR = new qkd((byte) 24);
    public final String a;
    public final String b;
    public final kqe c;
    public final k60 d;
    public final j60 e;
    public final l60 f;
    public final h60 h;
    public final String n;

    public b79(String str, String str2, byte[] bArr, k60 k60Var, j60 j60Var, l60 l60Var, h60 h60Var, String str3) {
        kqe o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = kqe.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((k60Var != null && j60Var == null && l60Var == null) || ((k60Var == null && j60Var != null && l60Var == null) || (k60Var == null && j60Var == null && l60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        n7f.a("Must provide a response object.", z);
        if (l60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        n7f.a("Must provide id and rawId if not an error response.", z2);
        this.a = str;
        this.b = str2;
        this.c = o;
        this.d = k60Var;
        this.e = j60Var;
        this.f = l60Var;
        this.h = h60Var;
        this.n = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b79) {
            b79 b79Var = (b79) obj;
            if (l6f.a(this.a, b79Var.a) && l6f.a(this.b, b79Var.b) && l6f.a(this.c, b79Var.c) && l6f.a(this.d, b79Var.d) && l6f.a(this.e, b79Var.e) && l6f.a(this.f, b79Var.f) && l6f.a(this.h, b79Var.h) && l6f.a(this.n, b79Var.n)) {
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
        kqe kqeVar = this.c;
        if (kqeVar == null) {
            p = null;
        } else {
            p = kqeVar.p();
        }
        String b = w3e.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = n4c.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        g37.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        g37.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        hye hyeVar = (hye) sxe.b.a.a;
        hye.a.e();
        throw null;
    }
}
