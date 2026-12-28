package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class c70 extends f70 {
    public static final Parcelable.Creator<c70> CREATOR = new sjh((byte) 12);
    public final rch a;
    public final rch b;
    public final rch c;
    public final rch d;
    public final rch e;

    public c70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        rch o;
        dvh.h(bArr);
        rch o2 = rch.o(bArr.length, bArr);
        dvh.h(bArr2);
        rch o3 = rch.o(bArr2.length, bArr2);
        dvh.h(bArr3);
        rch o4 = rch.o(bArr3.length, bArr3);
        dvh.h(bArr4);
        rch o5 = rch.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = rch.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", grg.b(this.b.p()));
            jSONObject.put("authenticatorData", grg.b(this.c.p()));
            jSONObject.put("signature", grg.b(this.d.p()));
            rch rchVar = this.e;
            if (rchVar != null) {
                if (rchVar == null) {
                    p = null;
                } else {
                    p = rchVar.p();
                }
                jSONObject.put("userHandle", grg.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            wte.i("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c70) {
            c70 c70Var = (c70) obj;
            if (tth.a(this.a, c70Var.a) && tth.a(this.b, c70Var.b) && tth.a(this.c, c70Var.c) && tth.a(this.d, c70Var.d) && tth.a(this.e, c70Var.e)) {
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
        y7g y7gVar = new y7g(getClass().getSimpleName(), (byte) 7);
        x8h x8hVar = o9h.d;
        byte[] p2 = this.a.p();
        y7gVar.c(x8hVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        y7gVar.c(x8hVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        y7gVar.c(x8hVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        y7gVar.c(x8hVar.c(p5.length, p5), "signature");
        rch rchVar = this.e;
        if (rchVar == null) {
            p = null;
        } else {
            p = rchVar.p();
        }
        if (p != null) {
            y7gVar.c(x8hVar.c(p.length, p), "userHandle");
        }
        return y7gVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 2, this.a.p());
        wwh.c(parcel, 3, this.b.p());
        wwh.c(parcel, 4, this.c.p());
        wwh.c(parcel, 5, this.d.p());
        rch rchVar = this.e;
        if (rchVar == null) {
            p = null;
        } else {
            p = rchVar.p();
        }
        wwh.c(parcel, 6, p);
        wwh.s(parcel, r);
    }
}
