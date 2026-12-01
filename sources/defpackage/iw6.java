package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
public final class iw6 {
    public static final iw6 g = new vv6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final dw6 b;
    public final cw6 c;
    public final qw6 d;
    public final yv6 e;
    public final ew6 f;

    public iw6(String str, yv6 yv6Var, dw6 dw6Var, cw6 cw6Var, qw6 qw6Var, ew6 ew6Var) {
        this.a = str;
        this.b = dw6Var;
        this.c = cw6Var;
        this.d = qw6Var;
        this.e = yv6Var;
        this.f = ew6Var;
    }

    public static iw6 a(int i2, Bundle bundle) {
        cw6 cw6Var;
        qw6 b;
        boolean z;
        boolean z2;
        boolean z3;
        yv6 yv6Var;
        ew6 ew6Var;
        Map b2;
        byte[] bArr;
        aw6 aw6Var;
        uv6 uv6Var;
        de9 f;
        de9 b3;
        dw6 dw6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            cw6Var = cw6.f;
        } else {
            bw6 bw6Var = new bw6();
            String str = cw6.g;
            cw6 cw6Var2 = cw6.f;
            bw6Var.a = bundle2.getLong(str, cw6Var2.a);
            bw6Var.b = bundle2.getLong(cw6.h, cw6Var2.b);
            bw6Var.c = bundle2.getLong(cw6.i, cw6Var2.c);
            bw6Var.d = bundle2.getFloat(cw6.j, cw6Var2.d);
            bw6Var.e = bundle2.getFloat(cw6.k, cw6Var2.e);
            cw6Var = new cw6(bw6Var);
        }
        cw6 cw6Var3 = cw6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = qw6.M;
        } else {
            b = qw6.b(i2, bundle3);
        }
        qw6 qw6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            yv6Var = yv6.r;
        } else {
            wv6 wv6Var = new wv6();
            String str2 = xv6.j;
            xv6 xv6Var = xv6.i;
            long j2 = xv6Var.a;
            long j3 = xv6Var.d;
            long j4 = xv6Var.b;
            long T = mhc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            y1f.f(z);
            wv6Var.a = T;
            long T2 = mhc.T(bundle4.getLong(xv6.k, xv6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            y1f.f(z2);
            wv6Var.b = T2;
            wv6Var.c = bundle4.getBoolean(xv6.l, xv6Var.e);
            wv6Var.d = bundle4.getBoolean(xv6.m, xv6Var.f);
            wv6Var.e = bundle4.getBoolean(xv6.n, xv6Var.g);
            wv6Var.f = bundle4.getBoolean(xv6.q, xv6Var.h);
            long j5 = bundle4.getLong(xv6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                y1f.f(z3);
                wv6Var.a = j5;
            }
            long j6 = bundle4.getLong(xv6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                y1f.f(z4);
                wv6Var.b = j6;
            }
            yv6Var = new xv6(wv6Var);
        }
        yv6 yv6Var2 = yv6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            ew6Var = ew6.d;
        } else {
            un3 un3Var = new un3((byte) 17, false);
            un3Var.b = (Uri) bundle5.getParcelable(ew6.e);
            un3Var.c = bundle5.getString(ew6.f);
            un3Var.d = mhc.o(bundle5.getBundle(ew6.g));
            ew6Var = new ew6(un3Var);
        }
        ew6 ew6Var2 = ew6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            dw6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(dw6.k);
            if (bundle7 == null) {
                aw6Var = null;
            } else {
                String string2 = bundle7.getString(aw6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(aw6.j);
                String str3 = aw6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = ie9.h;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str4 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str4);
                            if (string3 != null) {
                                hashMap.put(str4, string3);
                            }
                        }
                    }
                    b2 = sr5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(aw6.l, false);
                boolean z6 = bundle7.getBoolean(aw6.m, false);
                boolean z7 = bundle7.getBoolean(aw6.n, false);
                String str5 = aw6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                or5 q = or5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(aw6.p);
                zv6 zv6Var = new zv6();
                zv6Var.a = fromString;
                zv6Var.b = uri;
                zv6Var.c = sr5.b(b2);
                zv6Var.d = z5;
                zv6Var.f = z7;
                zv6Var.e = z6;
                zv6Var.g = or5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                zv6Var.h = bArr;
                aw6Var = new aw6(zv6Var);
            }
            Bundle bundle10 = bundle6.getBundle(dw6.l);
            if (bundle10 == null) {
                uv6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(uv6.b);
                uri2.getClass();
                li4 li4Var = new li4((byte) 16, false);
                li4Var.b = uri2;
                uv6Var = new uv6(li4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(dw6.m);
            if (parcelableArrayList == null) {
                mr5 mr5Var = or5.b;
                f = de9.e;
            } else {
                lr5 p = or5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new vhb(bundle11.getInt(vhb.d, 0), bundle11.getInt(vhb.e, 0), bundle11.getInt(vhb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            de9 de9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(dw6.o);
            if (parcelableArrayList2 == null) {
                mr5 mr5Var2 = or5.b;
                b3 = de9.e;
            } else {
                b3 = q31.b(new b41((byte) 11), parcelableArrayList2);
            }
            de9 de9Var2 = b3;
            long j7 = bundle6.getLong(dw6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(dw6.i);
            uri3.getClass();
            dw6Var = new dw6(uri3, bundle6.getString(dw6.j), aw6Var, uv6Var, de9Var, bundle6.getString(dw6.n), de9Var2, j7);
        }
        return new iw6(string, yv6Var2, dw6Var, cw6Var3, qw6Var, ew6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        dw6 dw6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        cw6 cw6Var = cw6.f;
        cw6 cw6Var2 = this.c;
        if (!cw6Var2.equals(cw6Var)) {
            bundle.putBundle(i, cw6Var2.b());
        }
        qw6 qw6Var = qw6.M;
        qw6 qw6Var2 = this.d;
        if (!qw6Var2.equals(qw6Var)) {
            bundle.putBundle(j, qw6Var2.c(i2));
        }
        xv6 xv6Var = xv6.i;
        yv6 yv6Var = this.e;
        if (!yv6Var.equals(xv6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = yv6Var.a;
            if (j2 != xv6Var.a) {
                bundle2.putLong(xv6.j, j2);
            }
            long j3 = yv6Var.c;
            if (j3 != xv6Var.c) {
                bundle2.putLong(xv6.k, j3);
            }
            long j4 = yv6Var.b;
            if (j4 != xv6Var.b) {
                bundle2.putLong(xv6.o, j4);
            }
            long j5 = yv6Var.d;
            if (j5 != xv6Var.d) {
                bundle2.putLong(xv6.p, j5);
            }
            boolean z2 = yv6Var.e;
            if (z2 != xv6Var.e) {
                bundle2.putBoolean(xv6.l, z2);
            }
            boolean z3 = yv6Var.f;
            if (z3 != xv6Var.f) {
                bundle2.putBoolean(xv6.m, z3);
            }
            boolean z4 = yv6Var.g;
            if (z4 != xv6Var.g) {
                bundle2.putBoolean(xv6.n, z4);
            }
            boolean z5 = yv6Var.h;
            if (z5 != xv6Var.h) {
                bundle2.putBoolean(xv6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        ew6 ew6Var = ew6.d;
        ew6 ew6Var2 = this.f;
        if (!ew6Var2.equals(ew6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = ew6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(ew6.e, uri);
            }
            String str2 = ew6Var2.b;
            if (str2 != null) {
                bundle3.putString(ew6.f, str2);
            }
            Bundle bundle4 = ew6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(ew6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (dw6Var = this.b) != null) {
            or5 or5Var = dw6Var.g;
            List list = dw6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(dw6.i, dw6Var.a);
            String str3 = dw6Var.b;
            if (str3 != null) {
                bundle5.putString(dw6.j, str3);
            }
            aw6 aw6Var = dw6Var.c;
            if (aw6Var != null) {
                String str4 = dw6.k;
                or5 or5Var2 = aw6Var.g;
                sr5 sr5Var = aw6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(aw6.i, aw6Var.a.toString());
                Uri uri2 = aw6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(aw6.j, uri2);
                }
                if (!sr5Var.isEmpty()) {
                    String str5 = aw6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : sr5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = aw6Var.d;
                if (z6) {
                    bundle6.putBoolean(aw6.l, z6);
                }
                boolean z7 = aw6Var.e;
                if (z7) {
                    bundle6.putBoolean(aw6.m, z7);
                }
                boolean z8 = aw6Var.f;
                if (z8) {
                    bundle6.putBoolean(aw6.n, z8);
                }
                if (!or5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(aw6.o, new ArrayList<>(or5Var2));
                }
                byte[] bArr = aw6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(aw6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            uv6 uv6Var = dw6Var.d;
            if (uv6Var != null) {
                String str6 = dw6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(uv6.b, uv6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(dw6.m, q31.c(list, new b41((byte) 9)));
            }
            String str7 = dw6Var.f;
            if (str7 != null) {
                bundle5.putString(dw6.n, str7);
            }
            if (!or5Var.isEmpty()) {
                bundle5.putParcelableArrayList(dw6.o, q31.c(or5Var, new b41((byte) 10)));
            }
            long j6 = dw6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(dw6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof iw6) {
                iw6 iw6Var = (iw6) obj;
                if (Objects.equals(this.a, iw6Var.a) && this.e.equals(iw6Var.e) && Objects.equals(this.b, iw6Var.b) && this.c.equals(iw6Var.c) && Objects.equals(this.d, iw6Var.d) && Objects.equals(this.f, iw6Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.a.hashCode() * 31;
        dw6 dw6Var = this.b;
        if (dw6Var != null) {
            i2 = dw6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
