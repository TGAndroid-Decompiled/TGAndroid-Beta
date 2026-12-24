package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new t0f((byte) 12);
    public final ste a;
    public final ste b;
    public final ste c;
    public final ste d;
    public final ste e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        ste o;
        raf.h(bArr);
        ste o2 = ste.o(bArr.length, bArr);
        raf.h(bArr2);
        ste o3 = ste.o(bArr2.length, bArr2);
        raf.h(bArr3);
        ste o4 = ste.o(bArr3.length, bArr3);
        raf.h(bArr4);
        ste o5 = ste.o(bArr4.length, bArr4);
        if (bArr5 == null) {
            o = null;
        } else {
            o = ste.o(bArr5.length, bArr5);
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
            jSONObject.put("clientDataJSON", e7e.b(this.b.p()));
            jSONObject.put("authenticatorData", e7e.b(this.c.p()));
            jSONObject.put("signature", e7e.b(this.d.p()));
            ste steVar = this.e;
            if (steVar != null) {
                if (steVar == null) {
                    p = null;
                } else {
                    p = steVar.p();
                }
                jSONObject.put("userHandle", e7e.b(p));
            }
            return jSONObject;
        } catch (JSONException e) {
            gic.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j60) {
            j60 j60Var = (j60) obj;
            if (o9f.a(this.a, j60Var.a) && o9f.a(this.b, j60Var.b) && o9f.a(this.c, j60Var.c) && o9f.a(this.d, j60Var.d) && o9f.a(this.e, j60Var.e)) {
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
        on9 on9Var = new on9(getClass().getSimpleName(), (byte) 29);
        xpe xpeVar = oqe.d;
        byte[] p2 = this.a.p();
        on9Var.O(xpeVar.c(p2.length, p2), "keyHandle");
        byte[] p3 = this.b.p();
        on9Var.O(xpeVar.c(p3.length, p3), "clientDataJSON");
        byte[] p4 = this.c.p();
        on9Var.O(xpeVar.c(p4.length, p4), "authenticatorData");
        byte[] p5 = this.d.p();
        on9Var.O(xpeVar.c(p5.length, p5), "signature");
        ste steVar = this.e;
        if (steVar == null) {
            p = null;
        } else {
            p = steVar.p();
        }
        if (p != null) {
            on9Var.O(xpeVar.c(p.length, p), "userHandle");
        }
        return on9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 2, this.a.p());
        ucf.c(parcel, 3, this.b.p());
        ucf.c(parcel, 4, this.c.p());
        ucf.c(parcel, 5, this.d.p());
        ste steVar = this.e;
        if (steVar == null) {
            p = null;
        } else {
            p = steVar.p();
        }
        ucf.c(parcel, 6, p);
        ucf.s(parcel, r);
    }
}
