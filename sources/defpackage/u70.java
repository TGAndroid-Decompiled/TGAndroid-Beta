package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class u70 extends x70 {
    public static final Parcelable.Creator<u70> CREATOR = new faf((byte) 12);
    public final e3f a;
    public final e3f b;
    public final e3f c;
    public final e3f d;
    public final e3f e;

    public u70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        e3f o;
        zkf.h(bArr);
        e3f o2 = e3f.o(bArr.length, bArr);
        zkf.h(bArr2);
        e3f o3 = e3f.o(bArr2.length, bArr2);
        zkf.h(bArr3);
        e3f o4 = e3f.o(bArr3.length, bArr3);
        zkf.h(bArr4);
        e3f o5 = e3f.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = e3f.o(bArr5.length, bArr5);
        }
        this.a = o2;
        this.b = o3;
        this.c = o4;
        this.d = o5;
        this.e = o;
    }

    public final JSONObject b() {
        byte[] p;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ehe.b(this.b.p()));
            jSONObject.put("authenticatorData", ehe.b(this.c.p()));
            jSONObject.put("signature", ehe.b(this.d.p()));
            e3f e3fVar = this.e;
            if (e3fVar != null) {
                if (e3fVar == null) {
                    p = null;
                } else {
                    p = e3fVar.p();
                }
                jSONObject.put("userHandle", ehe.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            w5c.i("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u70) {
            u70 u70Var = (u70) obj;
            if (tjf.a(this.a, u70Var.a) && tjf.a(this.b, u70Var.b) && tjf.a(this.c, u70Var.c) && tjf.a(this.d, u70Var.d) && tjf.a(this.e, u70Var.e)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        byte[] p;
        g5e g5eVar = new g5e(getClass().getSimpleName(), (byte) 2);
        jze jzeVar = a0f.d;
        byte[] p2 = this.a.p();
        g5eVar.b(jzeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        g5eVar.b(jzeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        g5eVar.b(jzeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        g5eVar.b(jzeVar.c(p5.length, p5), "signature");
        e3f e3fVar = this.e;
        if (e3fVar == null) {
            p = null;
        } else {
            p = e3fVar.p();
        }
        if (p != null) {
            g5eVar.b(jzeVar.c(p.length, p), "userHandle");
        }
        return g5eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 2, this.a.p());
        umf.c(parcel, 3, this.b.p());
        umf.c(parcel, 4, this.c.p());
        umf.c(parcel, 5, this.d.p());
        e3f e3fVar = this.e;
        if (e3fVar == null) {
            p = null;
        } else {
            p = e3fVar.p();
        }
        umf.c(parcel, 6, p);
        umf.s(parcel, r);
    }
}
