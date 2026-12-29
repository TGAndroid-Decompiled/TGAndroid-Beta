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
public final class u07 {
    public static final u07 g = new h07().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final p07 b;
    public final o07 c;
    public final c17 d;
    public final k07 e;
    public final q07 f;

    public u07(String str, k07 k07Var, p07 p07Var, o07 o07Var, c17 c17Var, q07 q07Var) {
        this.a = str;
        this.b = p07Var;
        this.c = o07Var;
        this.d = c17Var;
        this.e = k07Var;
        this.f = q07Var;
    }

    public static u07 a(int i2, Bundle bundle) {
        o07 o07Var;
        c17 b;
        boolean z;
        k07 k07Var;
        q07 q07Var;
        Map b2;
        byte[] bArr;
        m07 m07Var;
        g07 g07Var;
        gj9 g2;
        gj9 b3;
        p07 p07Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            o07Var = o07.f;
        } else {
            n07 n07Var = new n07();
            String str = o07.g;
            o07 o07Var2 = o07.f;
            n07Var.a = bundle2.getLong(str, o07Var2.a);
            n07Var.b = bundle2.getLong(o07.h, o07Var2.b);
            n07Var.c = bundle2.getLong(o07.i, o07Var2.c);
            n07Var.d = bundle2.getFloat(o07.j, o07Var2.d);
            n07Var.e = bundle2.getFloat(o07.k, o07Var2.e);
            o07Var = new o07(n07Var);
        }
        o07 o07Var3 = o07Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = c17.M;
        } else {
            b = c17.b(i2, bundle3);
        }
        c17 c17Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            k07Var = k07.r;
        } else {
            i07 i07Var = new i07();
            String str2 = j07.j;
            j07 j07Var = j07.i;
            long j2 = j07Var.a;
            long j3 = j07Var.d;
            long j4 = j07Var.b;
            long X = lbf.X(bundle4.getLong(str2, j2));
            boolean z2 = true;
            if (X >= 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.f(z);
            i07Var.a = X;
            i07Var.a(lbf.X(bundle4.getLong(j07.k, j07Var.c)));
            i07Var.c = bundle4.getBoolean(j07.l, j07Var.e);
            i07Var.d = bundle4.getBoolean(j07.m, j07Var.f);
            i07Var.e = bundle4.getBoolean(j07.n, j07Var.g);
            i07Var.f = bundle4.getBoolean(j07.q, j07Var.h);
            long j5 = bundle4.getLong(j07.o, j4);
            if (j5 != j4) {
                if (j5 < 0) {
                    z2 = false;
                }
                wyh.f(z2);
                i07Var.a = j5;
            }
            long j6 = bundle4.getLong(j07.p, j3);
            if (j6 != j3) {
                i07Var.a(j6);
            }
            k07Var = new j07(i07Var);
        }
        k07 k07Var2 = k07Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            q07Var = q07.d;
        } else {
            cl2 cl2Var = new cl2((byte) 26, false);
            cl2Var.b = (Uri) bundle5.getParcelable(q07.e);
            cl2Var.c = bundle5.getString(q07.f);
            cl2Var.d = lbf.p(bundle5.getBundle(q07.g));
            q07Var = new q07(cl2Var);
        }
        q07 q07Var2 = q07Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            p07Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(p07.k);
            if (bundle7 == null) {
                m07Var = null;
            } else {
                String string2 = bundle7.getString(m07.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(m07.j);
                String str3 = m07.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = lj9.h;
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
                    b2 = jv5.b(hashMap);
                }
                boolean z3 = bundle7.getBoolean(m07.l, false);
                boolean z4 = bundle7.getBoolean(m07.m, false);
                boolean z5 = bundle7.getBoolean(m07.n, false);
                String str5 = m07.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                fv5 q = fv5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(m07.p);
                l07 l07Var = new l07();
                l07Var.a = fromString;
                l07Var.b = uri;
                l07Var.c = jv5.b(b2);
                l07Var.d = z3;
                l07Var.f = z5;
                l07Var.e = z4;
                l07Var.g = fv5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                l07Var.h = bArr;
                m07Var = new m07(l07Var);
            }
            Bundle bundle10 = bundle6.getBundle(p07.l);
            if (bundle10 == null) {
                g07Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(g07.b);
                uri2.getClass();
                zd3 zd3Var = new zd3((byte) 28);
                zd3Var.b = uri2;
                g07Var = new g07(zd3Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(p07.m);
            if (parcelableArrayList == null) {
                yr4 yr4Var = fv5.b;
                g2 = gj9.e;
            } else {
                dv5 p = fv5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new smb(bundle11.getInt(smb.d, 0), bundle11.getInt(smb.e, 0), bundle11.getInt(smb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            gj9 gj9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(p07.o);
            if (parcelableArrayList2 == null) {
                yr4 yr4Var2 = fv5.b;
                b3 = gj9.e;
            } else {
                b3 = w41.b(new h51((byte) 11), parcelableArrayList2);
            }
            gj9 gj9Var2 = b3;
            long j7 = bundle6.getLong(p07.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(p07.i);
            uri3.getClass();
            p07Var = new p07(uri3, bundle6.getString(p07.j), m07Var, g07Var, gj9Var, bundle6.getString(p07.n), gj9Var2, j7);
        }
        return new u07(string, k07Var2, p07Var, o07Var3, c17Var, q07Var2);
    }

    public final Bundle b(int i2, boolean z) {
        p07 p07Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        o07 o07Var = o07.f;
        o07 o07Var2 = this.c;
        if (!o07Var2.equals(o07Var)) {
            bundle.putBundle(i, o07Var2.b());
        }
        c17 c17Var = c17.M;
        c17 c17Var2 = this.d;
        if (!c17Var2.equals(c17Var)) {
            bundle.putBundle(j, c17Var2.c(i2));
        }
        j07 j07Var = j07.i;
        k07 k07Var = this.e;
        if (!k07Var.equals(j07Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = k07Var.a;
            if (j2 != j07Var.a) {
                bundle2.putLong(j07.j, j2);
            }
            long j3 = k07Var.c;
            if (j3 != j07Var.c) {
                bundle2.putLong(j07.k, j3);
            }
            long j4 = k07Var.b;
            if (j4 != j07Var.b) {
                bundle2.putLong(j07.o, j4);
            }
            long j5 = k07Var.d;
            if (j5 != j07Var.d) {
                bundle2.putLong(j07.p, j5);
            }
            boolean z2 = k07Var.e;
            if (z2 != j07Var.e) {
                bundle2.putBoolean(j07.l, z2);
            }
            boolean z3 = k07Var.f;
            if (z3 != j07Var.f) {
                bundle2.putBoolean(j07.m, z3);
            }
            boolean z4 = k07Var.g;
            if (z4 != j07Var.g) {
                bundle2.putBoolean(j07.n, z4);
            }
            boolean z5 = k07Var.h;
            if (z5 != j07Var.h) {
                bundle2.putBoolean(j07.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        q07 q07Var = q07.d;
        q07 q07Var2 = this.f;
        if (!q07Var2.equals(q07Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = q07Var2.a;
            if (uri != null) {
                bundle3.putParcelable(q07.e, uri);
            }
            String str2 = q07Var2.b;
            if (str2 != null) {
                bundle3.putString(q07.f, str2);
            }
            Bundle bundle4 = q07Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(q07.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (p07Var = this.b) != null) {
            fv5 fv5Var = p07Var.g;
            List list = p07Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(p07.i, p07Var.a);
            String str3 = p07Var.b;
            if (str3 != null) {
                bundle5.putString(p07.j, str3);
            }
            m07 m07Var = p07Var.c;
            if (m07Var != null) {
                String str4 = p07.k;
                fv5 fv5Var2 = m07Var.g;
                jv5 jv5Var = m07Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(m07.i, m07Var.a.toString());
                Uri uri2 = m07Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(m07.j, uri2);
                }
                if (!jv5Var.isEmpty()) {
                    String str5 = m07.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : jv5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = m07Var.d;
                if (z6) {
                    bundle6.putBoolean(m07.l, z6);
                }
                boolean z7 = m07Var.e;
                if (z7) {
                    bundle6.putBoolean(m07.m, z7);
                }
                boolean z8 = m07Var.f;
                if (z8) {
                    bundle6.putBoolean(m07.n, z8);
                }
                if (!fv5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(m07.o, new ArrayList<>(fv5Var2));
                }
                byte[] bArr = m07Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(m07.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            g07 g07Var = p07Var.d;
            if (g07Var != null) {
                String str6 = p07.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(g07.b, g07Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(p07.m, w41.e(list, new h51((byte) 9)));
            }
            String str7 = p07Var.f;
            if (str7 != null) {
                bundle5.putString(p07.n, str7);
            }
            if (!fv5Var.isEmpty()) {
                bundle5.putParcelableArrayList(p07.o, w41.e(fv5Var, new h51((byte) 10)));
            }
            long j6 = p07Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(p07.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof u07) {
                u07 u07Var = (u07) obj;
                if (Objects.equals(this.a, u07Var.a) && this.e.equals(u07Var.e) && Objects.equals(this.b, u07Var.b) && this.c.equals(u07Var.c) && Objects.equals(this.d, u07Var.d) && Objects.equals(this.f, u07Var.f)) {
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
        p07 p07Var = this.b;
        if (p07Var != null) {
            i2 = p07Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
