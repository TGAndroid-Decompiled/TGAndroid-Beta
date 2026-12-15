package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v69 extends c4 {
    public static final Parcelable.Creator<v69> CREATOR = new dkd((byte) 24);
    public final String a;
    public final String b;
    public final wpe c;
    public final k60 d;
    public final j60 e;
    public final l60 f;
    public final h60 h;
    public final String n;

    public v69(String str, String str2, byte[] bArr, k60 k60Var, j60 j60Var, l60 l60Var, h60 h60Var, String str3) {
        wpe o;
        boolean z;
        if (bArr == null) {
            o = null;
        } else {
            o = wpe.o(bArr.length, bArr);
        }
        boolean z2 = false;
        if ((k60Var != null && j60Var == null && l60Var == null) || ((k60Var == null && j60Var != null && l60Var == null) || (k60Var == null && j60Var == null && l60Var != null))) {
            z = true;
        } else {
            z = false;
        }
        z6f.a("Must provide a response object.", z);
        if (l60Var != null || (str != null && o != null)) {
            z2 = true;
        }
        z6f.a("Must provide id and rawId if not an error response.", z2);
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
        if (obj instanceof v69) {
            v69 v69Var = (v69) obj;
            if (x5f.a(this.a, v69Var.a) && x5f.a(this.b, v69Var.b) && x5f.a(this.c, v69Var.c) && x5f.a(this.d, v69Var.d) && x5f.a(this.e, v69Var.e) && x5f.a(this.f, v69Var.f) && x5f.a(this.h, v69Var.h) && x5f.a(this.n, v69Var.n)) {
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
        wpe wpeVar = this.c;
        if (wpeVar == null) {
            p = null;
        } else {
            p = wpeVar.p();
        }
        String b = i3e.b(p);
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(this.e);
        String valueOf3 = String.valueOf(this.f);
        String valueOf4 = String.valueOf(this.h);
        StringBuilder l = c4c.l("PublicKeyCredential{\n id='", this.a, "', \n type='", this.b, "', \n rawId=");
        a37.u(l, b, ", \n registerResponse=", valueOf, ", \n signResponse=");
        a37.u(l, valueOf2, ", \n errorResponse=", valueOf3, ", \n extensionsClientOutputs=");
        l.append(valueOf4);
        l.append(", \n authenticatorAttachment='");
        l.append(this.n);
        l.append("'}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        txe txeVar = (txe) exe.b.a.a;
        txe.a.e();
        throw null;
    }
}
