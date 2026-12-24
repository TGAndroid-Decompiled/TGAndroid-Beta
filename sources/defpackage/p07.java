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
public final class p07 {
    public static final p07 g = new c07().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final k07 b;
    public final j07 c;
    public final x07 d;
    public final f07 e;
    public final l07 f;

    public p07(String str, f07 f07Var, k07 k07Var, j07 j07Var, x07 x07Var, l07 l07Var) {
        this.a = str;
        this.b = k07Var;
        this.c = j07Var;
        this.d = x07Var;
        this.e = f07Var;
        this.f = l07Var;
    }

    public static p07 a(int i2, Bundle bundle) {
        j07 j07Var;
        x07 b;
        boolean z;
        boolean z2;
        boolean z3;
        f07 f07Var;
        l07 l07Var;
        Map b2;
        byte[] bArr;
        h07 h07Var;
        b07 b07Var;
        gk9 f;
        gk9 b3;
        k07 k07Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            j07Var = j07.f;
        } else {
            i07 i07Var = new i07();
            String str = j07.g;
            j07 j07Var2 = j07.f;
            i07Var.a = bundle2.getLong(str, j07Var2.a);
            i07Var.b = bundle2.getLong(j07.h, j07Var2.b);
            i07Var.c = bundle2.getLong(j07.i, j07Var2.c);
            i07Var.d = bundle2.getFloat(j07.j, j07Var2.d);
            i07Var.e = bundle2.getFloat(j07.k, j07Var2.e);
            j07Var = new j07(i07Var);
        }
        j07 j07Var3 = j07Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = x07.M;
        } else {
            b = x07.b(i2, bundle3);
        }
        x07 x07Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            f07Var = f07.r;
        } else {
            d07 d07Var = new d07();
            String str2 = e07.j;
            e07 e07Var = e07.i;
            long j2 = e07Var.a;
            long j3 = e07Var.d;
            long j4 = e07Var.b;
            long T = spc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            uaf.f(z);
            d07Var.a = T;
            long T2 = spc.T(bundle4.getLong(e07.k, e07Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            uaf.f(z2);
            d07Var.b = T2;
            d07Var.c = bundle4.getBoolean(e07.l, e07Var.e);
            d07Var.d = bundle4.getBoolean(e07.m, e07Var.f);
            d07Var.e = bundle4.getBoolean(e07.n, e07Var.g);
            d07Var.f = bundle4.getBoolean(e07.q, e07Var.h);
            long j5 = bundle4.getLong(e07.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                uaf.f(z3);
                d07Var.a = j5;
            }
            long j6 = bundle4.getLong(e07.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                uaf.f(z4);
                d07Var.b = j6;
            }
            f07Var = new e07(d07Var);
        }
        f07 f07Var2 = f07Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            l07Var = l07.d;
        } else {
            ue3 ue3Var = new ue3((byte) 18, false);
            ue3Var.b = (Uri) bundle5.getParcelable(l07.e);
            ue3Var.c = bundle5.getString(l07.f);
            ue3Var.d = spc.o(bundle5.getBundle(l07.g));
            l07Var = new l07(ue3Var);
        }
        l07 l07Var2 = l07Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            k07Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(k07.k);
            if (bundle7 == null) {
                h07Var = null;
            } else {
                String string2 = bundle7.getString(h07.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(h07.j);
                String str3 = h07.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = lk9.h;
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
                    b2 = pv5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(h07.l, false);
                boolean z6 = bundle7.getBoolean(h07.m, false);
                boolean z7 = bundle7.getBoolean(h07.n, false);
                String str5 = h07.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                lv5 q = lv5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(h07.p);
                g07 g07Var = new g07();
                g07Var.a = fromString;
                g07Var.b = uri;
                g07Var.c = pv5.b(b2);
                g07Var.d = z5;
                g07Var.f = z7;
                g07Var.e = z6;
                g07Var.g = lv5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                g07Var.h = bArr;
                h07Var = new h07(g07Var);
            }
            Bundle bundle10 = bundle6.getBundle(k07.l);
            if (bundle10 == null) {
                b07Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(b07.b);
                uri2.getClass();
                gm3 gm3Var = new gm3((byte) 20, false);
                gm3Var.b = uri2;
                b07Var = new b07(gm3Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(k07.m);
            if (parcelableArrayList == null) {
                jv5 jv5Var = lv5.b;
                f = gk9.e;
            } else {
                iv5 p = lv5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new xob(bundle11.getInt(xob.d, 0), bundle11.getInt(xob.e, 0), bundle11.getInt(xob.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            gk9 gk9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(k07.o);
            if (parcelableArrayList2 == null) {
                jv5 jv5Var2 = lv5.b;
                b3 = gk9.e;
            } else {
                b3 = k41.b(new v41((byte) 11), parcelableArrayList2);
            }
            gk9 gk9Var2 = b3;
            long j7 = bundle6.getLong(k07.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(k07.i);
            uri3.getClass();
            k07Var = new k07(uri3, bundle6.getString(k07.j), h07Var, b07Var, gk9Var, bundle6.getString(k07.n), gk9Var2, j7);
        }
        return new p07(string, f07Var2, k07Var, j07Var3, x07Var, l07Var2);
    }

    public final Bundle b(int i2, boolean z) {
        k07 k07Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        j07 j07Var = j07.f;
        j07 j07Var2 = this.c;
        if (!j07Var2.equals(j07Var)) {
            bundle.putBundle(i, j07Var2.b());
        }
        x07 x07Var = x07.M;
        x07 x07Var2 = this.d;
        if (!x07Var2.equals(x07Var)) {
            bundle.putBundle(j, x07Var2.c(i2));
        }
        e07 e07Var = e07.i;
        f07 f07Var = this.e;
        if (!f07Var.equals(e07Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = f07Var.a;
            if (j2 != e07Var.a) {
                bundle2.putLong(e07.j, j2);
            }
            long j3 = f07Var.c;
            if (j3 != e07Var.c) {
                bundle2.putLong(e07.k, j3);
            }
            long j4 = f07Var.b;
            if (j4 != e07Var.b) {
                bundle2.putLong(e07.o, j4);
            }
            long j5 = f07Var.d;
            if (j5 != e07Var.d) {
                bundle2.putLong(e07.p, j5);
            }
            boolean z2 = f07Var.e;
            if (z2 != e07Var.e) {
                bundle2.putBoolean(e07.l, z2);
            }
            boolean z3 = f07Var.f;
            if (z3 != e07Var.f) {
                bundle2.putBoolean(e07.m, z3);
            }
            boolean z4 = f07Var.g;
            if (z4 != e07Var.g) {
                bundle2.putBoolean(e07.n, z4);
            }
            boolean z5 = f07Var.h;
            if (z5 != e07Var.h) {
                bundle2.putBoolean(e07.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        l07 l07Var = l07.d;
        l07 l07Var2 = this.f;
        if (!l07Var2.equals(l07Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = l07Var2.a;
            if (uri != null) {
                bundle3.putParcelable(l07.e, uri);
            }
            String str2 = l07Var2.b;
            if (str2 != null) {
                bundle3.putString(l07.f, str2);
            }
            Bundle bundle4 = l07Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(l07.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (k07Var = this.b) != null) {
            lv5 lv5Var = k07Var.g;
            List list = k07Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(k07.i, k07Var.a);
            String str3 = k07Var.b;
            if (str3 != null) {
                bundle5.putString(k07.j, str3);
            }
            h07 h07Var = k07Var.c;
            if (h07Var != null) {
                String str4 = k07.k;
                lv5 lv5Var2 = h07Var.g;
                pv5 pv5Var = h07Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(h07.i, h07Var.a.toString());
                Uri uri2 = h07Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(h07.j, uri2);
                }
                if (!pv5Var.isEmpty()) {
                    String str5 = h07.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : pv5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = h07Var.d;
                if (z6) {
                    bundle6.putBoolean(h07.l, z6);
                }
                boolean z7 = h07Var.e;
                if (z7) {
                    bundle6.putBoolean(h07.m, z7);
                }
                boolean z8 = h07Var.f;
                if (z8) {
                    bundle6.putBoolean(h07.n, z8);
                }
                if (!lv5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(h07.o, new ArrayList<>(lv5Var2));
                }
                byte[] bArr = h07Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(h07.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            b07 b07Var = k07Var.d;
            if (b07Var != null) {
                String str6 = k07.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(b07.b, b07Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(k07.m, k41.c(list, new v41((byte) 9)));
            }
            String str7 = k07Var.f;
            if (str7 != null) {
                bundle5.putString(k07.n, str7);
            }
            if (!lv5Var.isEmpty()) {
                bundle5.putParcelableArrayList(k07.o, k41.c(lv5Var, new v41((byte) 10)));
            }
            long j6 = k07Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(k07.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                if (Objects.equals(this.a, p07Var.a) && this.e.equals(p07Var.e) && Objects.equals(this.b, p07Var.b) && this.c.equals(p07Var.c) && Objects.equals(this.d, p07Var.d) && Objects.equals(this.f, p07Var.f)) {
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
        k07 k07Var = this.b;
        if (k07Var != null) {
            i2 = k07Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
