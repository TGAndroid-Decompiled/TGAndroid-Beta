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
public final class nx6 {
    public static final nx6 g = new ax6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final ix6 b;
    public final hx6 c;
    public final vx6 d;
    public final dx6 e;
    public final jx6 f;

    public nx6(String str, dx6 dx6Var, ix6 ix6Var, hx6 hx6Var, vx6 vx6Var, jx6 jx6Var) {
        this.a = str;
        this.b = ix6Var;
        this.c = hx6Var;
        this.d = vx6Var;
        this.e = dx6Var;
        this.f = jx6Var;
    }

    public static nx6 a(int i2, Bundle bundle) {
        hx6 hx6Var;
        vx6 b;
        boolean z;
        boolean z2;
        boolean z3;
        dx6 dx6Var;
        jx6 jx6Var;
        Map b2;
        byte[] bArr;
        fx6 fx6Var;
        zw6 zw6Var;
        yf9 f;
        yf9 b3;
        ix6 ix6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            hx6Var = hx6.f;
        } else {
            gx6 gx6Var = new gx6();
            String str = hx6.g;
            hx6 hx6Var2 = hx6.f;
            gx6Var.a = bundle2.getLong(str, hx6Var2.a);
            gx6Var.b = bundle2.getLong(hx6.h, hx6Var2.b);
            gx6Var.c = bundle2.getLong(hx6.i, hx6Var2.c);
            gx6Var.d = bundle2.getFloat(hx6.j, hx6Var2.d);
            gx6Var.e = bundle2.getFloat(hx6.k, hx6Var2.e);
            hx6Var = new hx6(gx6Var);
        }
        hx6 hx6Var3 = hx6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = vx6.M;
        } else {
            b = vx6.b(i2, bundle3);
        }
        vx6 vx6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            dx6Var = dx6.r;
        } else {
            bx6 bx6Var = new bx6();
            String str2 = cx6.j;
            cx6 cx6Var = cx6.i;
            long j2 = cx6Var.a;
            long j3 = cx6Var.d;
            long j4 = cx6Var.b;
            long T = wjc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            q4f.f(z);
            bx6Var.a = T;
            long T2 = wjc.T(bundle4.getLong(cx6.k, cx6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            q4f.f(z2);
            bx6Var.b = T2;
            bx6Var.c = bundle4.getBoolean(cx6.l, cx6Var.e);
            bx6Var.d = bundle4.getBoolean(cx6.m, cx6Var.f);
            bx6Var.e = bundle4.getBoolean(cx6.n, cx6Var.g);
            bx6Var.f = bundle4.getBoolean(cx6.q, cx6Var.h);
            long j5 = bundle4.getLong(cx6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                q4f.f(z3);
                bx6Var.a = j5;
            }
            long j6 = bundle4.getLong(cx6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                q4f.f(z4);
                bx6Var.b = j6;
            }
            dx6Var = new cx6(bx6Var);
        }
        dx6 dx6Var2 = dx6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            jx6Var = jx6.d;
        } else {
            oo3 oo3Var = new oo3((byte) 17, false);
            oo3Var.b = (Uri) bundle5.getParcelable(jx6.e);
            oo3Var.c = bundle5.getString(jx6.f);
            oo3Var.d = wjc.o(bundle5.getBundle(jx6.g));
            jx6Var = new jx6(oo3Var);
        }
        jx6 jx6Var2 = jx6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            ix6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(ix6.k);
            if (bundle7 == null) {
                fx6Var = null;
            } else {
                String string2 = bundle7.getString(fx6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(fx6.j);
                String str3 = fx6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = dg9.h;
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
                    b2 = vs5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(fx6.l, false);
                boolean z6 = bundle7.getBoolean(fx6.m, false);
                boolean z7 = bundle7.getBoolean(fx6.n, false);
                String str5 = fx6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                rs5 q = rs5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(fx6.p);
                ex6 ex6Var = new ex6();
                ex6Var.a = fromString;
                ex6Var.b = uri;
                ex6Var.c = vs5.b(b2);
                ex6Var.d = z5;
                ex6Var.f = z7;
                ex6Var.e = z6;
                ex6Var.g = rs5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                ex6Var.h = bArr;
                fx6Var = new fx6(ex6Var);
            }
            Bundle bundle10 = bundle6.getBundle(ix6.l);
            if (bundle10 == null) {
                zw6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(zw6.b);
                uri2.getClass();
                qj4 qj4Var = new qj4((byte) 16, false);
                qj4Var.b = uri2;
                zw6Var = new zw6(qj4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(ix6.m);
            if (parcelableArrayList == null) {
                ps5 ps5Var = rs5.b;
                f = yf9.e;
            } else {
                os5 p = rs5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new bkb(bundle11.getInt(bkb.d, 0), bundle11.getInt(bkb.e, 0), bundle11.getInt(bkb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            yf9 yf9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ix6.o);
            if (parcelableArrayList2 == null) {
                ps5 ps5Var2 = rs5.b;
                b3 = yf9.e;
            } else {
                b3 = d41.b(new o41((byte) 11), parcelableArrayList2);
            }
            yf9 yf9Var2 = b3;
            long j7 = bundle6.getLong(ix6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(ix6.i);
            uri3.getClass();
            ix6Var = new ix6(uri3, bundle6.getString(ix6.j), fx6Var, zw6Var, yf9Var, bundle6.getString(ix6.n), yf9Var2, j7);
        }
        return new nx6(string, dx6Var2, ix6Var, hx6Var3, vx6Var, jx6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        ix6 ix6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        hx6 hx6Var = hx6.f;
        hx6 hx6Var2 = this.c;
        if (!hx6Var2.equals(hx6Var)) {
            bundle.putBundle(i, hx6Var2.b());
        }
        vx6 vx6Var = vx6.M;
        vx6 vx6Var2 = this.d;
        if (!vx6Var2.equals(vx6Var)) {
            bundle.putBundle(j, vx6Var2.c(i2));
        }
        cx6 cx6Var = cx6.i;
        dx6 dx6Var = this.e;
        if (!dx6Var.equals(cx6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = dx6Var.a;
            if (j2 != cx6Var.a) {
                bundle2.putLong(cx6.j, j2);
            }
            long j3 = dx6Var.c;
            if (j3 != cx6Var.c) {
                bundle2.putLong(cx6.k, j3);
            }
            long j4 = dx6Var.b;
            if (j4 != cx6Var.b) {
                bundle2.putLong(cx6.o, j4);
            }
            long j5 = dx6Var.d;
            if (j5 != cx6Var.d) {
                bundle2.putLong(cx6.p, j5);
            }
            boolean z2 = dx6Var.e;
            if (z2 != cx6Var.e) {
                bundle2.putBoolean(cx6.l, z2);
            }
            boolean z3 = dx6Var.f;
            if (z3 != cx6Var.f) {
                bundle2.putBoolean(cx6.m, z3);
            }
            boolean z4 = dx6Var.g;
            if (z4 != cx6Var.g) {
                bundle2.putBoolean(cx6.n, z4);
            }
            boolean z5 = dx6Var.h;
            if (z5 != cx6Var.h) {
                bundle2.putBoolean(cx6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        jx6 jx6Var = jx6.d;
        jx6 jx6Var2 = this.f;
        if (!jx6Var2.equals(jx6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = jx6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(jx6.e, uri);
            }
            String str2 = jx6Var2.b;
            if (str2 != null) {
                bundle3.putString(jx6.f, str2);
            }
            Bundle bundle4 = jx6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(jx6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (ix6Var = this.b) != null) {
            rs5 rs5Var = ix6Var.g;
            List list = ix6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(ix6.i, ix6Var.a);
            String str3 = ix6Var.b;
            if (str3 != null) {
                bundle5.putString(ix6.j, str3);
            }
            fx6 fx6Var = ix6Var.c;
            if (fx6Var != null) {
                String str4 = ix6.k;
                rs5 rs5Var2 = fx6Var.g;
                vs5 vs5Var = fx6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(fx6.i, fx6Var.a.toString());
                Uri uri2 = fx6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(fx6.j, uri2);
                }
                if (!vs5Var.isEmpty()) {
                    String str5 = fx6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : vs5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = fx6Var.d;
                if (z6) {
                    bundle6.putBoolean(fx6.l, z6);
                }
                boolean z7 = fx6Var.e;
                if (z7) {
                    bundle6.putBoolean(fx6.m, z7);
                }
                boolean z8 = fx6Var.f;
                if (z8) {
                    bundle6.putBoolean(fx6.n, z8);
                }
                if (!rs5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(fx6.o, new ArrayList<>(rs5Var2));
                }
                byte[] bArr = fx6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(fx6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            zw6 zw6Var = ix6Var.d;
            if (zw6Var != null) {
                String str6 = ix6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(zw6.b, zw6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(ix6.m, d41.c(list, new o41((byte) 9)));
            }
            String str7 = ix6Var.f;
            if (str7 != null) {
                bundle5.putString(ix6.n, str7);
            }
            if (!rs5Var.isEmpty()) {
                bundle5.putParcelableArrayList(ix6.o, d41.c(rs5Var, new o41((byte) 10)));
            }
            long j6 = ix6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(ix6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nx6) {
                nx6 nx6Var = (nx6) obj;
                if (Objects.equals(this.a, nx6Var.a) && this.e.equals(nx6Var.e) && Objects.equals(this.b, nx6Var.b) && this.c.equals(nx6Var.c) && Objects.equals(this.d, nx6Var.d) && Objects.equals(this.f, nx6Var.f)) {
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
        ix6 ix6Var = this.b;
        if (ix6Var != null) {
            i2 = ix6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
