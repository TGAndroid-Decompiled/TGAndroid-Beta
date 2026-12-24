package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class nf9 extends c4 {
    public static final Parcelable.Creator<nf9> CREATOR = new sxd((byte) 23);
    public final qf9 a;
    public final tf9 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final y70 h;
    public final Integer n;
    public final afc r;
    public final u00 s;
    public final r70 w;
    public final String x;
    public final ResultReceiver y;

    public nf9(qf9 qf9Var, tf9 tf9Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, y70 y70Var, Integer num, afc afcVar, String str, r70 r70Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                nf9 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.n = b.n;
                this.r = b.r;
                this.s = b.s;
                this.w = b.w;
                this.x = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        zkf.h(qf9Var);
        this.a = qf9Var;
        zkf.h(tf9Var);
        this.b = tf9Var;
        zkf.h(bArr);
        this.c = bArr;
        zkf.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = y70Var;
        this.n = num;
        this.r = afcVar;
        if (str != null) {
            try {
                this.s = u00.a(str);
            } catch (t00 e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = r70Var;
        this.x = null;
    }

    public static defpackage.nf9 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf9.b(org.json.JSONObject):nf9");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nf9) {
            nf9 nf9Var = (nf9) obj;
            ArrayList arrayList = nf9Var.f;
            ArrayList arrayList2 = nf9Var.d;
            if (tjf.a(this.a, nf9Var.a) && tjf.a(this.b, nf9Var.b) && Arrays.equals(this.c, nf9Var.c) && tjf.a(this.e, nf9Var.e)) {
                ArrayList arrayList3 = this.d;
                if (arrayList3.containsAll(arrayList2) && arrayList2.containsAll(arrayList3)) {
                    ArrayList arrayList4 = this.f;
                    if (arrayList4 == null) {
                        if (arrayList != null) {
                            return false;
                        }
                    } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
                        return false;
                    }
                    if (tjf.a(this.h, nf9Var.h) && tjf.a(this.n, nf9Var.n) && tjf.a(this.r, nf9Var.r) && tjf.a(this.s, nf9Var.s) && tjf.a(this.w, nf9Var.w) && tjf.a(this.x, nf9Var.x)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = ehe.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = xyb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        yz6.v(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        l.append(this.e);
        l.append(", \n excludeList=");
        l.append(valueOf4);
        l.append(", \n authenticatorSelection=");
        l.append(valueOf5);
        l.append(", \n requestId=");
        l.append(this.n);
        l.append(", \n tokenBinding=");
        l.append(valueOf6);
        l.append(", \n attestationConveyancePreference=");
        l.append(valueOf7);
        l.append(", \n authenticationExtensions=");
        l.append(valueOf8);
        l.append("}");
        return l.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.k(parcel, 3, this.b, i);
        umf.c(parcel, 4, this.c);
        umf.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            umf.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        umf.p(parcel, 7, this.f);
        umf.k(parcel, 8, this.h, i);
        umf.i(parcel, 9, this.n);
        umf.k(parcel, 10, this.r, i);
        u00 u00Var = this.s;
        if (u00Var == null) {
            str = null;
        } else {
            str = u00Var.a;
        }
        umf.l(parcel, 11, str);
        umf.k(parcel, 12, this.w, i);
        umf.l(parcel, 13, this.x);
        umf.k(parcel, 14, this.y, i);
        umf.s(parcel, r);
    }

    public nf9(String str) {
        try {
            nf9 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.n = b.n;
            this.r = b.r;
            this.s = b.s;
            this.w = b.w;
            this.x = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
