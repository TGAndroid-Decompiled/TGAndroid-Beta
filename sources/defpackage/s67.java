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
public final class s67 {
    public static final s67 g = new f67().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final n67 b;
    public final m67 c;
    public final a77 d;
    public final i67 e;
    public final o67 f;

    public s67(String str, i67 i67Var, n67 n67Var, m67 m67Var, a77 a77Var, o67 o67Var) {
        this.a = str;
        this.b = n67Var;
        this.c = m67Var;
        this.d = a77Var;
        this.e = i67Var;
        this.f = o67Var;
    }

    public static s67 a(int i2, Bundle bundle) {
        m67 m67Var;
        a77 b;
        boolean z;
        i67 i67Var;
        o67 o67Var;
        Map b2;
        byte[] bArr;
        k67 k67Var;
        e67 e67Var;
        zq9 g2;
        zq9 b3;
        n67 n67Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            m67Var = m67.f;
        } else {
            l67 l67Var = new l67();
            String str = m67.g;
            m67 m67Var2 = m67.f;
            l67Var.a = bundle2.getLong(str, m67Var2.a);
            l67Var.b = bundle2.getLong(m67.h, m67Var2.b);
            l67Var.c = bundle2.getLong(m67.i, m67Var2.c);
            l67Var.d = bundle2.getFloat(m67.j, m67Var2.d);
            l67Var.e = bundle2.getFloat(m67.k, m67Var2.e);
            m67Var = new m67(l67Var);
        }
        m67 m67Var3 = m67Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = a77.M;
        } else {
            b = a77.b(i2, bundle3);
        }
        a77 a77Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            i67Var = i67.r;
        } else {
            g67 g67Var = new g67();
            String str2 = h67.j;
            h67 h67Var = h67.i;
            long j2 = h67Var.a;
            long j3 = h67Var.d;
            long j4 = h67Var.b;
            long X = ayc.X(bundle4.getLong(str2, j2));
            boolean z2 = true;
            if (X >= 0) {
                z = true;
            } else {
                z = false;
            }
            alf.f(z);
            g67Var.a = X;
            g67Var.a(ayc.X(bundle4.getLong(h67.k, h67Var.c)));
            g67Var.c = bundle4.getBoolean(h67.l, h67Var.e);
            g67Var.d = bundle4.getBoolean(h67.m, h67Var.f);
            g67Var.e = bundle4.getBoolean(h67.n, h67Var.g);
            g67Var.f = bundle4.getBoolean(h67.q, h67Var.h);
            long j5 = bundle4.getLong(h67.o, j4);
            if (j5 != j4) {
                if (j5 < 0) {
                    z2 = false;
                }
                alf.f(z2);
                g67Var.a = j5;
            }
            long j6 = bundle4.getLong(h67.p, j3);
            if (j6 != j3) {
                g67Var.a(j6);
            }
            i67Var = new h67(g67Var);
        }
        i67 i67Var2 = i67Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            o67Var = o67.d;
        } else {
            b73 b73Var = new b73((byte) 22, false);
            b73Var.b = (Uri) bundle5.getParcelable(o67.e);
            b73Var.c = bundle5.getString(o67.f);
            b73Var.d = ayc.p(bundle5.getBundle(o67.g));
            o67Var = new o67(b73Var);
        }
        o67 o67Var2 = o67Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            n67Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(n67.k);
            if (bundle7 == null) {
                k67Var = null;
            } else {
                String string2 = bundle7.getString(k67.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(k67.j);
                String str3 = k67.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = er9.h;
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
                    b2 = f16.b(hashMap);
                }
                boolean z3 = bundle7.getBoolean(k67.l, false);
                boolean z4 = bundle7.getBoolean(k67.m, false);
                boolean z5 = bundle7.getBoolean(k67.n, false);
                String str5 = k67.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                b16 q = b16.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(k67.p);
                j67 j67Var = new j67();
                j67Var.a = fromString;
                j67Var.b = uri;
                j67Var.c = f16.b(b2);
                j67Var.d = z3;
                j67Var.f = z5;
                j67Var.e = z4;
                j67Var.g = b16.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                j67Var.h = bArr;
                k67Var = new k67(j67Var);
            }
            Bundle bundle10 = bundle6.getBundle(n67.l);
            if (bundle10 == null) {
                e67Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(e67.b);
                uri2.getClass();
                lo4 lo4Var = new lo4((byte) 18, false);
                lo4Var.b = uri2;
                e67Var = new e67(lo4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(n67.m);
            if (parcelableArrayList == null) {
                bw4 bw4Var = b16.b;
                g2 = zq9.e;
            } else {
                z06 p = b16.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new swb(bundle11.getInt(swb.d, 0), bundle11.getInt(swb.e, 0), bundle11.getInt(swb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            zq9 zq9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(n67.o);
            if (parcelableArrayList2 == null) {
                bw4 bw4Var2 = b16.b;
                b3 = zq9.e;
            } else {
                b3 = e61.b(new p61((byte) 11), parcelableArrayList2);
            }
            zq9 zq9Var2 = b3;
            long j7 = bundle6.getLong(n67.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(n67.i);
            uri3.getClass();
            n67Var = new n67(uri3, bundle6.getString(n67.j), k67Var, e67Var, zq9Var, bundle6.getString(n67.n), zq9Var2, j7);
        }
        return new s67(string, i67Var2, n67Var, m67Var3, a77Var, o67Var2);
    }

    public final Bundle b(int i2, boolean z) {
        n67 n67Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        m67 m67Var = m67.f;
        m67 m67Var2 = this.c;
        if (!m67Var2.equals(m67Var)) {
            bundle.putBundle(i, m67Var2.b());
        }
        a77 a77Var = a77.M;
        a77 a77Var2 = this.d;
        if (!a77Var2.equals(a77Var)) {
            bundle.putBundle(j, a77Var2.c(i2));
        }
        h67 h67Var = h67.i;
        i67 i67Var = this.e;
        if (!i67Var.equals(h67Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = i67Var.a;
            if (j2 != h67Var.a) {
                bundle2.putLong(h67.j, j2);
            }
            long j3 = i67Var.c;
            if (j3 != h67Var.c) {
                bundle2.putLong(h67.k, j3);
            }
            long j4 = i67Var.b;
            if (j4 != h67Var.b) {
                bundle2.putLong(h67.o, j4);
            }
            long j5 = i67Var.d;
            if (j5 != h67Var.d) {
                bundle2.putLong(h67.p, j5);
            }
            boolean z2 = i67Var.e;
            if (z2 != h67Var.e) {
                bundle2.putBoolean(h67.l, z2);
            }
            boolean z3 = i67Var.f;
            if (z3 != h67Var.f) {
                bundle2.putBoolean(h67.m, z3);
            }
            boolean z4 = i67Var.g;
            if (z4 != h67Var.g) {
                bundle2.putBoolean(h67.n, z4);
            }
            boolean z5 = i67Var.h;
            if (z5 != h67Var.h) {
                bundle2.putBoolean(h67.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        o67 o67Var = o67.d;
        o67 o67Var2 = this.f;
        if (!o67Var2.equals(o67Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = o67Var2.a;
            if (uri != null) {
                bundle3.putParcelable(o67.e, uri);
            }
            String str2 = o67Var2.b;
            if (str2 != null) {
                bundle3.putString(o67.f, str2);
            }
            Bundle bundle4 = o67Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(o67.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (n67Var = this.b) != null) {
            b16 b16Var = n67Var.g;
            List list = n67Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(n67.i, n67Var.a);
            String str3 = n67Var.b;
            if (str3 != null) {
                bundle5.putString(n67.j, str3);
            }
            k67 k67Var = n67Var.c;
            if (k67Var != null) {
                String str4 = n67.k;
                b16 b16Var2 = k67Var.g;
                f16 f16Var = k67Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(k67.i, k67Var.a.toString());
                Uri uri2 = k67Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(k67.j, uri2);
                }
                if (!f16Var.isEmpty()) {
                    String str5 = k67.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : f16Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = k67Var.d;
                if (z6) {
                    bundle6.putBoolean(k67.l, z6);
                }
                boolean z7 = k67Var.e;
                if (z7) {
                    bundle6.putBoolean(k67.m, z7);
                }
                boolean z8 = k67Var.f;
                if (z8) {
                    bundle6.putBoolean(k67.n, z8);
                }
                if (!b16Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(k67.o, new ArrayList<>(b16Var2));
                }
                byte[] bArr = k67Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(k67.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            e67 e67Var = n67Var.d;
            if (e67Var != null) {
                String str6 = n67.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(e67.b, e67Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(n67.m, e61.c(list, new p61((byte) 9)));
            }
            String str7 = n67Var.f;
            if (str7 != null) {
                bundle5.putString(n67.n, str7);
            }
            if (!b16Var.isEmpty()) {
                bundle5.putParcelableArrayList(n67.o, e61.c(b16Var, new p61((byte) 10)));
            }
            long j6 = n67Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(n67.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof s67) {
                s67 s67Var = (s67) obj;
                if (Objects.equals(this.a, s67Var.a) && this.e.equals(s67Var.e) && Objects.equals(this.b, s67Var.b) && this.c.equals(s67Var.c) && Objects.equals(this.d, s67Var.d) && Objects.equals(this.f, s67Var.f)) {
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
        n67 n67Var = this.b;
        if (n67Var != null) {
            i2 = n67Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
