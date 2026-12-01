package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class o29 extends c4 {
    public static final Parcelable.Creator<o29> CREATOR = new efd((byte) 23);
    public final r29 a;
    public final u29 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final o50 h;
    public final Integer n;
    public final ezb r;
    public final py s;
    public final h50 w;
    public final String x;
    public final ResultReceiver y;

    public o29(r29 r29Var, u29 u29Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, o50 o50Var, Integer num, ezb ezbVar, String str, h50 h50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                o29 b = b(new JSONObject(str2));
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
        w1f.h(r29Var);
        this.a = r29Var;
        w1f.h(u29Var);
        this.b = u29Var;
        w1f.h(bArr);
        this.c = bArr;
        w1f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = o50Var;
        this.n = num;
        this.r = ezbVar;
        if (str != null) {
            try {
                this.s = py.a(str);
            } catch (oy e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = h50Var;
        this.x = null;
    }

    public static defpackage.o29 b(org.json.JSONObject r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o29.b(org.json.JSONObject):o29");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o29) {
            o29 o29Var = (o29) obj;
            ArrayList arrayList = o29Var.f;
            ArrayList arrayList2 = o29Var.d;
            if (r0f.a(this.a, o29Var.a) && r0f.a(this.b, o29Var.b) && Arrays.equals(this.c, o29Var.c) && r0f.a(this.e, o29Var.e)) {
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
                    if (r0f.a(this.h, o29Var.h) && r0f.a(this.n, o29Var.n) && r0f.a(this.r, o29Var.r) && r0f.a(this.s, o29Var.s) && r0f.a(this.w, o29Var.w) && r0f.a(this.x, o29Var.x)) {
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
        String b = kyd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder m = nsb.m("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        sw6.v(m, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.k(parcel, 3, this.b, i);
        x3f.c(parcel, 4, this.c);
        x3f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            x3f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        x3f.p(parcel, 7, this.f);
        x3f.k(parcel, 8, this.h, i);
        x3f.i(parcel, 9, this.n);
        x3f.k(parcel, 10, this.r, i);
        py pyVar = this.s;
        if (pyVar == null) {
            str = null;
        } else {
            str = pyVar.a;
        }
        x3f.l(parcel, 11, str);
        x3f.k(parcel, 12, this.w, i);
        x3f.l(parcel, 13, this.x);
        x3f.k(parcel, 14, this.y, i);
        x3f.s(parcel, r);
    }

    public o29(String str) {
        try {
            o29 b = b(new JSONObject(str));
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
