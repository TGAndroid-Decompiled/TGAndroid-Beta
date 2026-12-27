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
public final class l67 {
    public static final l67 g = new y57().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final g67 b;
    public final f67 c;
    public final t67 d;
    public final b67 e;
    public final h67 f;

    public l67(String str, b67 b67Var, g67 g67Var, f67 f67Var, t67 t67Var, h67 h67Var) {
        this.a = str;
        this.b = g67Var;
        this.c = f67Var;
        this.d = t67Var;
        this.e = b67Var;
        this.f = h67Var;
    }

    public static l67 a(int i2, Bundle bundle) {
        f67 f67Var;
        t67 b;
        boolean z;
        b67 b67Var;
        h67 h67Var;
        Map b2;
        byte[] bArr;
        d67 d67Var;
        x57 x57Var;
        tq9 g2;
        tq9 b3;
        g67 g67Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            f67Var = f67.f;
        } else {
            e67 e67Var = new e67();
            String str = f67.g;
            f67 f67Var2 = f67.f;
            e67Var.a = bundle2.getLong(str, f67Var2.a);
            e67Var.b = bundle2.getLong(f67.h, f67Var2.b);
            e67Var.c = bundle2.getLong(f67.i, f67Var2.c);
            e67Var.d = bundle2.getFloat(f67.j, f67Var2.d);
            e67Var.e = bundle2.getFloat(f67.k, f67Var2.e);
            f67Var = new f67(e67Var);
        }
        f67 f67Var3 = f67Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = t67.M;
        } else {
            b = t67.b(i2, bundle3);
        }
        t67 t67Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            b67Var = b67.r;
        } else {
            z57 z57Var = new z57();
            String str2 = a67.j;
            a67 a67Var = a67.i;
            long j2 = a67Var.a;
            long j3 = a67Var.d;
            long j4 = a67Var.b;
            long X = ghe.X(bundle4.getLong(str2, j2));
            boolean z2 = true;
            if (X >= 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.f(z);
            z57Var.a = X;
            z57Var.a(ghe.X(bundle4.getLong(a67.k, a67Var.c)));
            z57Var.c = bundle4.getBoolean(a67.l, a67Var.e);
            z57Var.d = bundle4.getBoolean(a67.m, a67Var.f);
            z57Var.e = bundle4.getBoolean(a67.n, a67Var.g);
            z57Var.f = bundle4.getBoolean(a67.q, a67Var.h);
            long j5 = bundle4.getLong(a67.o, j4);
            if (j5 != j4) {
                if (j5 < 0) {
                    z2 = false;
                }
                i4h.f(z2);
                z57Var.a = j5;
            }
            long j6 = bundle4.getLong(a67.p, j3);
            if (j6 != j3) {
                z57Var.a(j6);
            }
            b67Var = new a67(z57Var);
        }
        b67 b67Var2 = b67Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            h67Var = h67.d;
        } else {
            t63 t63Var = new t63((byte) 22, false);
            t63Var.b = (Uri) bundle5.getParcelable(h67.e);
            t63Var.c = bundle5.getString(h67.f);
            t63Var.d = ghe.p(bundle5.getBundle(h67.g));
            h67Var = new h67(t63Var);
        }
        h67 h67Var2 = h67Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            g67Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(g67.k);
            if (bundle7 == null) {
                d67Var = null;
            } else {
                String string2 = bundle7.getString(d67.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(d67.j);
                String str3 = d67.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = yq9.h;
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
                    b2 = x06.b(hashMap);
                }
                boolean z3 = bundle7.getBoolean(d67.l, false);
                boolean z4 = bundle7.getBoolean(d67.m, false);
                boolean z5 = bundle7.getBoolean(d67.n, false);
                String str5 = d67.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                t06 q = t06.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(d67.p);
                c67 c67Var = new c67();
                c67Var.a = fromString;
                c67Var.b = uri;
                c67Var.c = x06.b(b2);
                c67Var.d = z3;
                c67Var.f = z5;
                c67Var.e = z4;
                c67Var.g = t06.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                c67Var.h = bArr;
                d67Var = new d67(c67Var);
            }
            Bundle bundle10 = bundle6.getBundle(g67.l);
            if (bundle10 == null) {
                x57Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(x57.b);
                uri2.getClass();
                kc5 kc5Var = new kc5((byte) 9);
                kc5Var.b = uri2;
                x57Var = new x57(kc5Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(g67.m);
            if (parcelableArrayList == null) {
                vv4 vv4Var = t06.b;
                g2 = tq9.e;
            } else {
                r06 p = t06.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new lwb(bundle11.getInt(lwb.d, 0), bundle11.getInt(lwb.e, 0), bundle11.getInt(lwb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            tq9 tq9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(g67.o);
            if (parcelableArrayList2 == null) {
                vv4 vv4Var2 = t06.b;
                b3 = tq9.e;
            } else {
                b3 = y51.b(new j61((byte) 11), parcelableArrayList2);
            }
            tq9 tq9Var2 = b3;
            long j7 = bundle6.getLong(g67.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(g67.i);
            uri3.getClass();
            g67Var = new g67(uri3, bundle6.getString(g67.j), d67Var, x57Var, tq9Var, bundle6.getString(g67.n), tq9Var2, j7);
        }
        return new l67(string, b67Var2, g67Var, f67Var3, t67Var, h67Var2);
    }

    public final Bundle b(int i2, boolean z) {
        g67 g67Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        f67 f67Var = f67.f;
        f67 f67Var2 = this.c;
        if (!f67Var2.equals(f67Var)) {
            bundle.putBundle(i, f67Var2.b());
        }
        t67 t67Var = t67.M;
        t67 t67Var2 = this.d;
        if (!t67Var2.equals(t67Var)) {
            bundle.putBundle(j, t67Var2.c(i2));
        }
        a67 a67Var = a67.i;
        b67 b67Var = this.e;
        if (!b67Var.equals(a67Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = b67Var.a;
            if (j2 != a67Var.a) {
                bundle2.putLong(a67.j, j2);
            }
            long j3 = b67Var.c;
            if (j3 != a67Var.c) {
                bundle2.putLong(a67.k, j3);
            }
            long j4 = b67Var.b;
            if (j4 != a67Var.b) {
                bundle2.putLong(a67.o, j4);
            }
            long j5 = b67Var.d;
            if (j5 != a67Var.d) {
                bundle2.putLong(a67.p, j5);
            }
            boolean z2 = b67Var.e;
            if (z2 != a67Var.e) {
                bundle2.putBoolean(a67.l, z2);
            }
            boolean z3 = b67Var.f;
            if (z3 != a67Var.f) {
                bundle2.putBoolean(a67.m, z3);
            }
            boolean z4 = b67Var.g;
            if (z4 != a67Var.g) {
                bundle2.putBoolean(a67.n, z4);
            }
            boolean z5 = b67Var.h;
            if (z5 != a67Var.h) {
                bundle2.putBoolean(a67.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        h67 h67Var = h67.d;
        h67 h67Var2 = this.f;
        if (!h67Var2.equals(h67Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = h67Var2.a;
            if (uri != null) {
                bundle3.putParcelable(h67.e, uri);
            }
            String str2 = h67Var2.b;
            if (str2 != null) {
                bundle3.putString(h67.f, str2);
            }
            Bundle bundle4 = h67Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(h67.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (g67Var = this.b) != null) {
            t06 t06Var = g67Var.g;
            List list = g67Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(g67.i, g67Var.a);
            String str3 = g67Var.b;
            if (str3 != null) {
                bundle5.putString(g67.j, str3);
            }
            d67 d67Var = g67Var.c;
            if (d67Var != null) {
                String str4 = g67.k;
                t06 t06Var2 = d67Var.g;
                x06 x06Var = d67Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(d67.i, d67Var.a.toString());
                Uri uri2 = d67Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(d67.j, uri2);
                }
                if (!x06Var.isEmpty()) {
                    String str5 = d67.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : x06Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = d67Var.d;
                if (z6) {
                    bundle6.putBoolean(d67.l, z6);
                }
                boolean z7 = d67Var.e;
                if (z7) {
                    bundle6.putBoolean(d67.m, z7);
                }
                boolean z8 = d67Var.f;
                if (z8) {
                    bundle6.putBoolean(d67.n, z8);
                }
                if (!t06Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(d67.o, new ArrayList<>(t06Var2));
                }
                byte[] bArr = d67Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(d67.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            x57 x57Var = g67Var.d;
            if (x57Var != null) {
                String str6 = g67.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(x57.b, x57Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(g67.m, y51.e(list, new j61((byte) 9)));
            }
            String str7 = g67Var.f;
            if (str7 != null) {
                bundle5.putString(g67.n, str7);
            }
            if (!t06Var.isEmpty()) {
                bundle5.putParcelableArrayList(g67.o, y51.e(t06Var, new j61((byte) 10)));
            }
            long j6 = g67Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(g67.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l67) {
                l67 l67Var = (l67) obj;
                if (Objects.equals(this.a, l67Var.a) && this.e.equals(l67Var.e) && Objects.equals(this.b, l67Var.b) && this.c.equals(l67Var.c) && Objects.equals(this.d, l67Var.d) && Objects.equals(this.f, l67Var.f)) {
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
        g67 g67Var = this.b;
        if (g67Var != null) {
            i2 = g67Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
