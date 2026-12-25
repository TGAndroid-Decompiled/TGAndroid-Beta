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
public final class d67 {
    public static final d67 g = new q57().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final y57 b;
    public final x57 c;
    public final l67 d;
    public final t57 e;
    public final z57 f;

    public d67(String str, t57 t57Var, y57 y57Var, x57 x57Var, l67 l67Var, z57 z57Var) {
        this.a = str;
        this.b = y57Var;
        this.c = x57Var;
        this.d = l67Var;
        this.e = t57Var;
        this.f = z57Var;
    }

    public static d67 a(int i2, Bundle bundle) {
        x57 x57Var;
        l67 b;
        boolean z;
        t57 t57Var;
        z57 z57Var;
        Map b2;
        byte[] bArr;
        v57 v57Var;
        p57 p57Var;
        zp9 g2;
        zp9 b3;
        y57 y57Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            x57Var = x57.f;
        } else {
            w57 w57Var = new w57();
            String str = x57.g;
            x57 x57Var2 = x57.f;
            w57Var.a = bundle2.getLong(str, x57Var2.a);
            w57Var.b = bundle2.getLong(x57.h, x57Var2.b);
            w57Var.c = bundle2.getLong(x57.i, x57Var2.c);
            w57Var.d = bundle2.getFloat(x57.j, x57Var2.d);
            w57Var.e = bundle2.getFloat(x57.k, x57Var2.e);
            x57Var = new x57(w57Var);
        }
        x57 x57Var3 = x57Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = l67.M;
        } else {
            b = l67.b(i2, bundle3);
        }
        l67 l67Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            t57Var = t57.r;
        } else {
            r57 r57Var = new r57();
            String str2 = s57.j;
            s57 s57Var = s57.i;
            long j2 = s57Var.a;
            long j3 = s57Var.d;
            long j4 = s57Var.b;
            long X = swc.X(bundle4.getLong(str2, j2));
            boolean z2 = true;
            if (X >= 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.f(z);
            r57Var.a = X;
            r57Var.a(swc.X(bundle4.getLong(s57.k, s57Var.c)));
            r57Var.c = bundle4.getBoolean(s57.l, s57Var.e);
            r57Var.d = bundle4.getBoolean(s57.m, s57Var.f);
            r57Var.e = bundle4.getBoolean(s57.n, s57Var.g);
            r57Var.f = bundle4.getBoolean(s57.q, s57Var.h);
            long j5 = bundle4.getLong(s57.o, j4);
            if (j5 != j4) {
                if (j5 < 0) {
                    z2 = false;
                }
                tjf.f(z2);
                r57Var.a = j5;
            }
            long j6 = bundle4.getLong(s57.p, j3);
            if (j6 != j3) {
                r57Var.a(j6);
            }
            t57Var = new s57(r57Var);
        }
        t57 t57Var2 = t57Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            z57Var = z57.d;
        } else {
            z63 z63Var = new z63((byte) 22, false);
            z63Var.b = (Uri) bundle5.getParcelable(z57.e);
            z63Var.c = bundle5.getString(z57.f);
            z63Var.d = swc.p(bundle5.getBundle(z57.g));
            z57Var = new z57(z63Var);
        }
        z57 z57Var2 = z57Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            y57Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(y57.k);
            if (bundle7 == null) {
                v57Var = null;
            } else {
                String string2 = bundle7.getString(v57.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(v57.j);
                String str3 = v57.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = eq9.h;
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
                    b2 = b16.b(hashMap);
                }
                boolean z3 = bundle7.getBoolean(v57.l, false);
                boolean z4 = bundle7.getBoolean(v57.m, false);
                boolean z5 = bundle7.getBoolean(v57.n, false);
                String str5 = v57.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                x06 q = x06.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(v57.p);
                u57 u57Var = new u57();
                u57Var.a = fromString;
                u57Var.b = uri;
                u57Var.c = b16.b(b2);
                u57Var.d = z3;
                u57Var.f = z5;
                u57Var.e = z4;
                u57Var.g = x06.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                u57Var.h = bArr;
                v57Var = new v57(u57Var);
            }
            Bundle bundle10 = bundle6.getBundle(y57.l);
            if (bundle10 == null) {
                p57Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(p57.b);
                uri2.getClass();
                jo4 jo4Var = new jo4((byte) 18, false);
                jo4Var.b = uri2;
                p57Var = new p57(jo4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(y57.m);
            if (parcelableArrayList == null) {
                zv4 zv4Var = x06.b;
                g2 = zp9.e;
            } else {
                v06 p = x06.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new uvb(bundle11.getInt(uvb.d, 0), bundle11.getInt(uvb.e, 0), bundle11.getInt(uvb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            zp9 zp9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(y57.o);
            if (parcelableArrayList2 == null) {
                zv4 zv4Var2 = x06.b;
                b3 = zp9.e;
            } else {
                b3 = c61.b(new n61((byte) 11), parcelableArrayList2);
            }
            zp9 zp9Var2 = b3;
            long j7 = bundle6.getLong(y57.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(y57.i);
            uri3.getClass();
            y57Var = new y57(uri3, bundle6.getString(y57.j), v57Var, p57Var, zp9Var, bundle6.getString(y57.n), zp9Var2, j7);
        }
        return new d67(string, t57Var2, y57Var, x57Var3, l67Var, z57Var2);
    }

    public final Bundle b(int i2, boolean z) {
        y57 y57Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        x57 x57Var = x57.f;
        x57 x57Var2 = this.c;
        if (!x57Var2.equals(x57Var)) {
            bundle.putBundle(i, x57Var2.b());
        }
        l67 l67Var = l67.M;
        l67 l67Var2 = this.d;
        if (!l67Var2.equals(l67Var)) {
            bundle.putBundle(j, l67Var2.c(i2));
        }
        s57 s57Var = s57.i;
        t57 t57Var = this.e;
        if (!t57Var.equals(s57Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = t57Var.a;
            if (j2 != s57Var.a) {
                bundle2.putLong(s57.j, j2);
            }
            long j3 = t57Var.c;
            if (j3 != s57Var.c) {
                bundle2.putLong(s57.k, j3);
            }
            long j4 = t57Var.b;
            if (j4 != s57Var.b) {
                bundle2.putLong(s57.o, j4);
            }
            long j5 = t57Var.d;
            if (j5 != s57Var.d) {
                bundle2.putLong(s57.p, j5);
            }
            boolean z2 = t57Var.e;
            if (z2 != s57Var.e) {
                bundle2.putBoolean(s57.l, z2);
            }
            boolean z3 = t57Var.f;
            if (z3 != s57Var.f) {
                bundle2.putBoolean(s57.m, z3);
            }
            boolean z4 = t57Var.g;
            if (z4 != s57Var.g) {
                bundle2.putBoolean(s57.n, z4);
            }
            boolean z5 = t57Var.h;
            if (z5 != s57Var.h) {
                bundle2.putBoolean(s57.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        z57 z57Var = z57.d;
        z57 z57Var2 = this.f;
        if (!z57Var2.equals(z57Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = z57Var2.a;
            if (uri != null) {
                bundle3.putParcelable(z57.e, uri);
            }
            String str2 = z57Var2.b;
            if (str2 != null) {
                bundle3.putString(z57.f, str2);
            }
            Bundle bundle4 = z57Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(z57.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (y57Var = this.b) != null) {
            x06 x06Var = y57Var.g;
            List list = y57Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(y57.i, y57Var.a);
            String str3 = y57Var.b;
            if (str3 != null) {
                bundle5.putString(y57.j, str3);
            }
            v57 v57Var = y57Var.c;
            if (v57Var != null) {
                String str4 = y57.k;
                x06 x06Var2 = v57Var.g;
                b16 b16Var = v57Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(v57.i, v57Var.a.toString());
                Uri uri2 = v57Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(v57.j, uri2);
                }
                if (!b16Var.isEmpty()) {
                    String str5 = v57.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : b16Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = v57Var.d;
                if (z6) {
                    bundle6.putBoolean(v57.l, z6);
                }
                boolean z7 = v57Var.e;
                if (z7) {
                    bundle6.putBoolean(v57.m, z7);
                }
                boolean z8 = v57Var.f;
                if (z8) {
                    bundle6.putBoolean(v57.n, z8);
                }
                if (!x06Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(v57.o, new ArrayList<>(x06Var2));
                }
                byte[] bArr = v57Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(v57.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            p57 p57Var = y57Var.d;
            if (p57Var != null) {
                String str6 = y57.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(p57.b, p57Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(y57.m, c61.c(list, new n61((byte) 9)));
            }
            String str7 = y57Var.f;
            if (str7 != null) {
                bundle5.putString(y57.n, str7);
            }
            if (!x06Var.isEmpty()) {
                bundle5.putParcelableArrayList(y57.o, c61.c(x06Var, new n61((byte) 10)));
            }
            long j6 = y57Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(y57.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d67) {
                d67 d67Var = (d67) obj;
                if (Objects.equals(this.a, d67Var.a) && this.e.equals(d67Var.e) && Objects.equals(this.b, d67Var.b) && this.c.equals(d67Var.c) && Objects.equals(this.d, d67Var.d) && Objects.equals(this.f, d67Var.f)) {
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
        y57 y57Var = this.b;
        if (y57Var != null) {
            i2 = y57Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
