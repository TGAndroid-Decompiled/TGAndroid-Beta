package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class l19 extends c4 {
    public static final Parcelable.Creator<l19> CREATOR = new bed((byte) 23);
    public final o19 a;
    public final r19 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final e50 h;
    public final Integer n;
    public final yxb r;
    public final dy s;
    public final x40 w;
    public final String x;
    public final ResultReceiver y;

    public l19(o19 o19Var, r19 r19Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, e50 e50Var, Integer num, yxb yxbVar, String str, x40 x40Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                l19 b = b(new JSONObject(str2));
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
        r0f.h(o19Var);
        this.a = o19Var;
        r0f.h(r19Var);
        this.b = r19Var;
        r0f.h(bArr);
        this.c = bArr;
        r0f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = e50Var;
        this.n = num;
        this.r = yxbVar;
        if (str != null) {
            try {
                this.s = dy.a(str);
            } catch (cy e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = x40Var;
        this.x = null;
    }

    public static defpackage.l19 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l19.b(org.json.JSONObject):l19");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l19) {
            l19 l19Var = (l19) obj;
            ArrayList arrayList = l19Var.f;
            ArrayList arrayList2 = l19Var.d;
            if (nze.a(this.a, l19Var.a) && nze.a(this.b, l19Var.b) && Arrays.equals(this.c, l19Var.c) && nze.a(this.e, l19Var.e)) {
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
                    if (nze.a(this.h, l19Var.h) && nze.a(this.n, l19Var.n) && nze.a(this.r, l19Var.r) && nze.a(this.s, l19Var.s) && nze.a(this.w, l19Var.w) && nze.a(this.x, l19Var.x)) {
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
        String b = hxd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder m = irb.m("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        uv6.v(m, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        m.append(this.e);
        m.append(", \n excludeList=");
        m.append(valueOf4);
        m.append(", \n authenticatorSelection=");
        m.append(valueOf5);
        m.append(", \n requestId=");
        m.append(this.n);
        m.append(", \n tokenBinding=");
        m.append(valueOf6);
        m.append(", \n attestationConveyancePreference=");
        m.append(valueOf7);
        m.append(", \n authenticationExtensions=");
        m.append(valueOf8);
        m.append("}");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.k(parcel, 3, this.b, i);
        u2f.c(parcel, 4, this.c);
        u2f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            u2f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        u2f.p(parcel, 7, this.f);
        u2f.k(parcel, 8, this.h, i);
        u2f.i(parcel, 9, this.n);
        u2f.k(parcel, 10, this.r, i);
        dy dyVar = this.s;
        if (dyVar == null) {
            str = null;
        } else {
            str = dyVar.a;
        }
        u2f.l(parcel, 11, str);
        u2f.k(parcel, 12, this.w, i);
        u2f.l(parcel, 13, this.x);
        u2f.k(parcel, 14, this.y, i);
        u2f.s(parcel, r);
    }

    public l19(String str) {
        try {
            l19 b = b(new JSONObject(str));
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
