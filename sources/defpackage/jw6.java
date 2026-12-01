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
public final class jw6 {
    public static final jw6 g = new wv6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final ew6 b;
    public final dw6 c;
    public final rw6 d;
    public final zv6 e;
    public final fw6 f;

    public jw6(String str, zv6 zv6Var, ew6 ew6Var, dw6 dw6Var, rw6 rw6Var, fw6 fw6Var) {
        this.a = str;
        this.b = ew6Var;
        this.c = dw6Var;
        this.d = rw6Var;
        this.e = zv6Var;
        this.f = fw6Var;
    }

    public static jw6 a(int i2, Bundle bundle) {
        dw6 dw6Var;
        rw6 b;
        boolean z;
        boolean z2;
        boolean z3;
        zv6 zv6Var;
        fw6 fw6Var;
        Map b2;
        byte[] bArr;
        bw6 bw6Var;
        vv6 vv6Var;
        ce9 f;
        ce9 b3;
        ew6 ew6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            dw6Var = dw6.f;
        } else {
            cw6 cw6Var = new cw6();
            String str = dw6.g;
            dw6 dw6Var2 = dw6.f;
            cw6Var.a = bundle2.getLong(str, dw6Var2.a);
            cw6Var.b = bundle2.getLong(dw6.h, dw6Var2.b);
            cw6Var.c = bundle2.getLong(dw6.i, dw6Var2.c);
            cw6Var.d = bundle2.getFloat(dw6.j, dw6Var2.d);
            cw6Var.e = bundle2.getFloat(dw6.k, dw6Var2.e);
            dw6Var = new dw6(cw6Var);
        }
        dw6 dw6Var3 = dw6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = rw6.M;
        } else {
            b = rw6.b(i2, bundle3);
        }
        rw6 rw6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            zv6Var = zv6.r;
        } else {
            xv6 xv6Var = new xv6();
            String str2 = yv6.j;
            yv6 yv6Var = yv6.i;
            long j2 = yv6Var.a;
            long j3 = yv6Var.d;
            long j4 = yv6Var.b;
            long T = jhc.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            x1f.f(z);
            xv6Var.a = T;
            long T2 = jhc.T(bundle4.getLong(yv6.k, yv6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            x1f.f(z2);
            xv6Var.b = T2;
            xv6Var.c = bundle4.getBoolean(yv6.l, yv6Var.e);
            xv6Var.d = bundle4.getBoolean(yv6.m, yv6Var.f);
            xv6Var.e = bundle4.getBoolean(yv6.n, yv6Var.g);
            xv6Var.f = bundle4.getBoolean(yv6.q, yv6Var.h);
            long j5 = bundle4.getLong(yv6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                x1f.f(z3);
                xv6Var.a = j5;
            }
            long j6 = bundle4.getLong(yv6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                x1f.f(z4);
                xv6Var.b = j6;
            }
            zv6Var = new yv6(xv6Var);
        }
        zv6 zv6Var2 = zv6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            fw6Var = fw6.d;
        } else {
            vn3 vn3Var = new vn3((byte) 17, false);
            vn3Var.b = (Uri) bundle5.getParcelable(fw6.e);
            vn3Var.c = bundle5.getString(fw6.f);
            vn3Var.d = jhc.o(bundle5.getBundle(fw6.g));
            fw6Var = new fw6(vn3Var);
        }
        fw6 fw6Var2 = fw6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            ew6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(ew6.k);
            if (bundle7 == null) {
                bw6Var = null;
            } else {
                String string2 = bundle7.getString(bw6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(bw6.j);
                String str3 = bw6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = he9.h;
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
                    b2 = tr5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(bw6.l, false);
                boolean z6 = bundle7.getBoolean(bw6.m, false);
                boolean z7 = bundle7.getBoolean(bw6.n, false);
                String str5 = bw6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                pr5 q = pr5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(bw6.p);
                aw6 aw6Var = new aw6();
                aw6Var.a = fromString;
                aw6Var.b = uri;
                aw6Var.c = tr5.b(b2);
                aw6Var.d = z5;
                aw6Var.f = z7;
                aw6Var.e = z6;
                aw6Var.g = pr5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                aw6Var.h = bArr;
                bw6Var = new bw6(aw6Var);
            }
            Bundle bundle10 = bundle6.getBundle(ew6.l);
            if (bundle10 == null) {
                vv6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(vv6.b);
                uri2.getClass();
                mi4 mi4Var = new mi4((byte) 16, false);
                mi4Var.b = uri2;
                vv6Var = new vv6(mi4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(ew6.m);
            if (parcelableArrayList == null) {
                nr5 nr5Var = pr5.b;
                f = ce9.e;
            } else {
                mr5 p = pr5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new uhb(bundle11.getInt(uhb.d, 0), bundle11.getInt(uhb.e, 0), bundle11.getInt(uhb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            ce9 ce9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ew6.o);
            if (parcelableArrayList2 == null) {
                nr5 nr5Var2 = pr5.b;
                b3 = ce9.e;
            } else {
                b3 = q31.b(new b41((byte) 11), parcelableArrayList2);
            }
            ce9 ce9Var2 = b3;
            long j7 = bundle6.getLong(ew6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(ew6.i);
            uri3.getClass();
            ew6Var = new ew6(uri3, bundle6.getString(ew6.j), bw6Var, vv6Var, ce9Var, bundle6.getString(ew6.n), ce9Var2, j7);
        }
        return new jw6(string, zv6Var2, ew6Var, dw6Var3, rw6Var, fw6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        ew6 ew6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        dw6 dw6Var = dw6.f;
        dw6 dw6Var2 = this.c;
        if (!dw6Var2.equals(dw6Var)) {
            bundle.putBundle(i, dw6Var2.b());
        }
        rw6 rw6Var = rw6.M;
        rw6 rw6Var2 = this.d;
        if (!rw6Var2.equals(rw6Var)) {
            bundle.putBundle(j, rw6Var2.c(i2));
        }
        yv6 yv6Var = yv6.i;
        zv6 zv6Var = this.e;
        if (!zv6Var.equals(yv6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = zv6Var.a;
            if (j2 != yv6Var.a) {
                bundle2.putLong(yv6.j, j2);
            }
            long j3 = zv6Var.c;
            if (j3 != yv6Var.c) {
                bundle2.putLong(yv6.k, j3);
            }
            long j4 = zv6Var.b;
            if (j4 != yv6Var.b) {
                bundle2.putLong(yv6.o, j4);
            }
            long j5 = zv6Var.d;
            if (j5 != yv6Var.d) {
                bundle2.putLong(yv6.p, j5);
            }
            boolean z2 = zv6Var.e;
            if (z2 != yv6Var.e) {
                bundle2.putBoolean(yv6.l, z2);
            }
            boolean z3 = zv6Var.f;
            if (z3 != yv6Var.f) {
                bundle2.putBoolean(yv6.m, z3);
            }
            boolean z4 = zv6Var.g;
            if (z4 != yv6Var.g) {
                bundle2.putBoolean(yv6.n, z4);
            }
            boolean z5 = zv6Var.h;
            if (z5 != yv6Var.h) {
                bundle2.putBoolean(yv6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        fw6 fw6Var = fw6.d;
        fw6 fw6Var2 = this.f;
        if (!fw6Var2.equals(fw6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = fw6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(fw6.e, uri);
            }
            String str2 = fw6Var2.b;
            if (str2 != null) {
                bundle3.putString(fw6.f, str2);
            }
            Bundle bundle4 = fw6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(fw6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (ew6Var = this.b) != null) {
            pr5 pr5Var = ew6Var.g;
            List list = ew6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(ew6.i, ew6Var.a);
            String str3 = ew6Var.b;
            if (str3 != null) {
                bundle5.putString(ew6.j, str3);
            }
            bw6 bw6Var = ew6Var.c;
            if (bw6Var != null) {
                String str4 = ew6.k;
                pr5 pr5Var2 = bw6Var.g;
                tr5 tr5Var = bw6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(bw6.i, bw6Var.a.toString());
                Uri uri2 = bw6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(bw6.j, uri2);
                }
                if (!tr5Var.isEmpty()) {
                    String str5 = bw6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : tr5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = bw6Var.d;
                if (z6) {
                    bundle6.putBoolean(bw6.l, z6);
                }
                boolean z7 = bw6Var.e;
                if (z7) {
                    bundle6.putBoolean(bw6.m, z7);
                }
                boolean z8 = bw6Var.f;
                if (z8) {
                    bundle6.putBoolean(bw6.n, z8);
                }
                if (!pr5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(bw6.o, new ArrayList<>(pr5Var2));
                }
                byte[] bArr = bw6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(bw6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            vv6 vv6Var = ew6Var.d;
            if (vv6Var != null) {
                String str6 = ew6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(vv6.b, vv6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(ew6.m, q31.c(list, new b41((byte) 9)));
            }
            String str7 = ew6Var.f;
            if (str7 != null) {
                bundle5.putString(ew6.n, str7);
            }
            if (!pr5Var.isEmpty()) {
                bundle5.putParcelableArrayList(ew6.o, q31.c(pr5Var, new b41((byte) 10)));
            }
            long j6 = ew6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(ew6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jw6) {
                jw6 jw6Var = (jw6) obj;
                if (Objects.equals(this.a, jw6Var.a) && this.e.equals(jw6Var.e) && Objects.equals(this.b, jw6Var.b) && this.c.equals(jw6Var.c) && Objects.equals(this.d, jw6Var.d) && Objects.equals(this.f, jw6Var.f)) {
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
        ew6 ew6Var = this.b;
        if (ew6Var != null) {
            i2 = ew6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
