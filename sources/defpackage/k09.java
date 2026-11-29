package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class k09 extends c4 {
    public static final Parcelable.Creator<k09> CREATOR = new vcd((byte) 23);
    public final n09 a;
    public final q09 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final e60 h;
    public final Integer n;
    public final bxb r;
    public final dz s;
    public final x50 w;
    public final String x;
    public final ResultReceiver y;

    public k09(n09 n09Var, q09 q09Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, e60 e60Var, Integer num, bxb bxbVar, String str, x50 x50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                k09 b = b(new JSONObject(str2));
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
        hze.h(n09Var);
        this.a = n09Var;
        hze.h(q09Var);
        this.b = q09Var;
        hze.h(bArr);
        this.c = bArr;
        hze.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = e60Var;
        this.n = num;
        this.r = bxbVar;
        if (str != null) {
            try {
                this.s = dz.a(str);
            } catch (cz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = x50Var;
        this.x = null;
    }

    public static defpackage.k09 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k09.b(org.json.JSONObject):k09");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k09) {
            k09 k09Var = (k09) obj;
            ArrayList arrayList = k09Var.f;
            ArrayList arrayList2 = k09Var.d;
            if (fye.a(this.a, k09Var.a) && fye.a(this.b, k09Var.b) && Arrays.equals(this.c, k09Var.c) && fye.a(this.e, k09Var.e)) {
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
                    if (fye.a(this.h, k09Var.h) && fye.a(this.n, k09Var.n) && fye.a(this.r, k09Var.r) && fye.a(this.s, k09Var.s) && fye.a(this.w, k09Var.w) && fye.a(this.x, k09Var.x)) {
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
        String b = awd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = yqb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ow6.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.k(parcel, 3, this.b, i);
        m1f.c(parcel, 4, this.c);
        m1f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            m1f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        m1f.p(parcel, 7, this.f);
        m1f.k(parcel, 8, this.h, i);
        m1f.i(parcel, 9, this.n);
        m1f.k(parcel, 10, this.r, i);
        dz dzVar = this.s;
        if (dzVar == null) {
            str = null;
        } else {
            str = dzVar.a;
        }
        m1f.l(parcel, 11, str);
        m1f.k(parcel, 12, this.w, i);
        m1f.l(parcel, 13, this.x);
        m1f.k(parcel, 14, this.y, i);
        m1f.s(parcel, r);
    }

    public k09(String str) {
        try {
            k09 b = b(new JSONObject(str));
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
