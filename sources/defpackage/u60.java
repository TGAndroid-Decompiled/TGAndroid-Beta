package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class u60 extends x60 {
    public static final Parcelable.Creator<u60> CREATOR = new s7f((byte) 12);
    public final q0f a;
    public final q0f b;
    public final q0f c;
    public final q0f d;
    public final q0f e;

    public u60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        q0f o;
        mif.h(bArr);
        q0f o2 = q0f.o(bArr.length, bArr);
        mif.h(bArr2);
        q0f o3 = q0f.o(bArr2.length, bArr2);
        mif.h(bArr3);
        q0f o4 = q0f.o(bArr3.length, bArr3);
        mif.h(bArr4);
        q0f o5 = q0f.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = q0f.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", oee.b(this.b.p()));
            jSONObject.put("authenticatorData", oee.b(this.c.p()));
            jSONObject.put("signature", oee.b(this.d.p()));
            q0f q0fVar = this.e;
            if (q0fVar != null) {
                if (q0fVar == null) {
                    p = null;
                } else {
                    p = q0fVar.p();
                }
                jSONObject.put("userHandle", oee.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            nhc.k("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u60) {
            u60 u60Var = (u60) obj;
            if (ghf.a(this.a, u60Var.a) && ghf.a(this.b, u60Var.b) && ghf.a(this.c, u60Var.c) && ghf.a(this.d, u60Var.d) && ghf.a(this.e, u60Var.e)) {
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
        r2e r2eVar = new r2e(getClass().getSimpleName(), (byte) 2);
        vwe vweVar = mxe.d;
        byte[] p2 = this.a.p();
        r2eVar.b(vweVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        r2eVar.b(vweVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        r2eVar.b(vweVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        r2eVar.b(vweVar.c(p5.length, p5), "signature");
        q0f q0fVar = this.e;
        if (q0fVar == null) {
            p = null;
        } else {
            p = q0fVar.p();
        }
        if (p != null) {
            r2eVar.b(vweVar.c(p.length, p), "userHandle");
        }
        return r2eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = hkf.r(parcel, 20293);
        hkf.c(parcel, 2, this.a.p());
        hkf.c(parcel, 3, this.b.p());
        hkf.c(parcel, 4, this.c.p());
        hkf.c(parcel, 5, this.d.p());
        q0f q0fVar = this.e;
        if (q0fVar == null) {
            p = null;
        } else {
            p = q0fVar.p();
        }
        hkf.c(parcel, 6, p);
        hkf.s(parcel, r);
    }
}
