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
public final class bx6 {
    public static final bx6 g = new ow6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final ww6 b;
    public final vw6 c;
    public final jx6 d;
    public final rw6 e;
    public final xw6 f;

    public bx6(String str, rw6 rw6Var, ww6 ww6Var, vw6 vw6Var, jx6 jx6Var, xw6 xw6Var) {
        this.a = str;
        this.b = ww6Var;
        this.c = vw6Var;
        this.d = jx6Var;
        this.e = rw6Var;
        this.f = xw6Var;
    }

    public static bx6 a(int i2, Bundle bundle) {
        vw6 vw6Var;
        jx6 b;
        boolean z;
        boolean z2;
        boolean z3;
        rw6 rw6Var;
        xw6 xw6Var;
        Map b2;
        byte[] bArr;
        tw6 tw6Var;
        nw6 nw6Var;
        se9 f;
        se9 b3;
        ww6 ww6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            vw6Var = vw6.f;
        } else {
            uw6 uw6Var = new uw6();
            String str = vw6.g;
            vw6 vw6Var2 = vw6.f;
            uw6Var.a = bundle2.getLong(str, vw6Var2.a);
            uw6Var.b = bundle2.getLong(vw6.h, vw6Var2.b);
            uw6Var.c = bundle2.getLong(vw6.i, vw6Var2.c);
            uw6Var.d = bundle2.getFloat(vw6.j, vw6Var2.d);
            uw6Var.e = bundle2.getFloat(vw6.k, vw6Var2.e);
            vw6Var = new vw6(uw6Var);
        }
        vw6 vw6Var3 = vw6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = jx6.M;
        } else {
            b = jx6.b(i2, bundle3);
        }
        jx6 jx6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            rw6Var = rw6.r;
        } else {
            pw6 pw6Var = new pw6();
            String str2 = qw6.j;
            qw6 qw6Var = qw6.i;
            long j2 = qw6Var.a;
            long j3 = qw6Var.d;
            long j4 = qw6Var.b;
            long T = gic.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            v2f.f(z);
            pw6Var.a = T;
            long T2 = gic.T(bundle4.getLong(qw6.k, qw6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            v2f.f(z2);
            pw6Var.b = T2;
            pw6Var.c = bundle4.getBoolean(qw6.l, qw6Var.e);
            pw6Var.d = bundle4.getBoolean(qw6.m, qw6Var.f);
            pw6Var.e = bundle4.getBoolean(qw6.n, qw6Var.g);
            pw6Var.f = bundle4.getBoolean(qw6.q, qw6Var.h);
            long j5 = bundle4.getLong(qw6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v2f.f(z3);
                pw6Var.a = j5;
            }
            long j6 = bundle4.getLong(qw6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                v2f.f(z4);
                pw6Var.b = j6;
            }
            rw6Var = new qw6(pw6Var);
        }
        rw6 rw6Var2 = rw6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            xw6Var = xw6.d;
        } else {
            no3 no3Var = new no3((byte) 17, false);
            no3Var.b = (Uri) bundle5.getParcelable(xw6.e);
            no3Var.c = bundle5.getString(xw6.f);
            no3Var.d = gic.o(bundle5.getBundle(xw6.g));
            xw6Var = new xw6(no3Var);
        }
        xw6 xw6Var2 = xw6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            ww6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(ww6.k);
            if (bundle7 == null) {
                tw6Var = null;
            } else {
                String string2 = bundle7.getString(tw6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(tw6.j);
                String str3 = tw6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = xe9.h;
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
                    b2 = ms5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(tw6.l, false);
                boolean z6 = bundle7.getBoolean(tw6.m, false);
                boolean z7 = bundle7.getBoolean(tw6.n, false);
                String str5 = tw6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                is5 q = is5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(tw6.p);
                sw6 sw6Var = new sw6();
                sw6Var.a = fromString;
                sw6Var.b = uri;
                sw6Var.c = ms5.b(b2);
                sw6Var.d = z5;
                sw6Var.f = z7;
                sw6Var.e = z6;
                sw6Var.g = is5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                sw6Var.h = bArr;
                tw6Var = new tw6(sw6Var);
            }
            Bundle bundle10 = bundle6.getBundle(ww6.l);
            if (bundle10 == null) {
                nw6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(nw6.b);
                uri2.getClass();
                fj4 fj4Var = new fj4((byte) 16, false);
                fj4Var.b = uri2;
                nw6Var = new nw6(fj4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(ww6.m);
            if (parcelableArrayList == null) {
                gs5 gs5Var = is5.b;
                f = se9.e;
            } else {
                fs5 p = is5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new nib(bundle11.getInt(nib.d, 0), bundle11.getInt(nib.e, 0), bundle11.getInt(nib.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            se9 se9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ww6.o);
            if (parcelableArrayList2 == null) {
                gs5 gs5Var2 = is5.b;
                b3 = se9.e;
            } else {
                b3 = c41.b(new n41((byte) 11), parcelableArrayList2);
            }
            se9 se9Var2 = b3;
            long j7 = bundle6.getLong(ww6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(ww6.i);
            uri3.getClass();
            ww6Var = new ww6(uri3, bundle6.getString(ww6.j), tw6Var, nw6Var, se9Var, bundle6.getString(ww6.n), se9Var2, j7);
        }
        return new bx6(string, rw6Var2, ww6Var, vw6Var3, jx6Var, xw6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        ww6 ww6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        vw6 vw6Var = vw6.f;
        vw6 vw6Var2 = this.c;
        if (!vw6Var2.equals(vw6Var)) {
            bundle.putBundle(i, vw6Var2.b());
        }
        jx6 jx6Var = jx6.M;
        jx6 jx6Var2 = this.d;
        if (!jx6Var2.equals(jx6Var)) {
            bundle.putBundle(j, jx6Var2.c(i2));
        }
        qw6 qw6Var = qw6.i;
        rw6 rw6Var = this.e;
        if (!rw6Var.equals(qw6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = rw6Var.a;
            if (j2 != qw6Var.a) {
                bundle2.putLong(qw6.j, j2);
            }
            long j3 = rw6Var.c;
            if (j3 != qw6Var.c) {
                bundle2.putLong(qw6.k, j3);
            }
            long j4 = rw6Var.b;
            if (j4 != qw6Var.b) {
                bundle2.putLong(qw6.o, j4);
            }
            long j5 = rw6Var.d;
            if (j5 != qw6Var.d) {
                bundle2.putLong(qw6.p, j5);
            }
            boolean z2 = rw6Var.e;
            if (z2 != qw6Var.e) {
                bundle2.putBoolean(qw6.l, z2);
            }
            boolean z3 = rw6Var.f;
            if (z3 != qw6Var.f) {
                bundle2.putBoolean(qw6.m, z3);
            }
            boolean z4 = rw6Var.g;
            if (z4 != qw6Var.g) {
                bundle2.putBoolean(qw6.n, z4);
            }
            boolean z5 = rw6Var.h;
            if (z5 != qw6Var.h) {
                bundle2.putBoolean(qw6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        xw6 xw6Var = xw6.d;
        xw6 xw6Var2 = this.f;
        if (!xw6Var2.equals(xw6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = xw6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(xw6.e, uri);
            }
            String str2 = xw6Var2.b;
            if (str2 != null) {
                bundle3.putString(xw6.f, str2);
            }
            Bundle bundle4 = xw6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(xw6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (ww6Var = this.b) != null) {
            is5 is5Var = ww6Var.g;
            List list = ww6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(ww6.i, ww6Var.a);
            String str3 = ww6Var.b;
            if (str3 != null) {
                bundle5.putString(ww6.j, str3);
            }
            tw6 tw6Var = ww6Var.c;
            if (tw6Var != null) {
                String str4 = ww6.k;
                is5 is5Var2 = tw6Var.g;
                ms5 ms5Var = tw6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(tw6.i, tw6Var.a.toString());
                Uri uri2 = tw6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(tw6.j, uri2);
                }
                if (!ms5Var.isEmpty()) {
                    String str5 = tw6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : ms5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = tw6Var.d;
                if (z6) {
                    bundle6.putBoolean(tw6.l, z6);
                }
                boolean z7 = tw6Var.e;
                if (z7) {
                    bundle6.putBoolean(tw6.m, z7);
                }
                boolean z8 = tw6Var.f;
                if (z8) {
                    bundle6.putBoolean(tw6.n, z8);
                }
                if (!is5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(tw6.o, new ArrayList<>(is5Var2));
                }
                byte[] bArr = tw6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(tw6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            nw6 nw6Var = ww6Var.d;
            if (nw6Var != null) {
                String str6 = ww6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(nw6.b, nw6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(ww6.m, c41.c(list, new n41((byte) 9)));
            }
            String str7 = ww6Var.f;
            if (str7 != null) {
                bundle5.putString(ww6.n, str7);
            }
            if (!is5Var.isEmpty()) {
                bundle5.putParcelableArrayList(ww6.o, c41.c(is5Var, new n41((byte) 10)));
            }
            long j6 = ww6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(ww6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bx6) {
                bx6 bx6Var = (bx6) obj;
                if (Objects.equals(this.a, bx6Var.a) && this.e.equals(bx6Var.e) && Objects.equals(this.b, bx6Var.b) && this.c.equals(bx6Var.c) && Objects.equals(this.d, bx6Var.d) && Objects.equals(this.f, bx6Var.f)) {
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
        ww6 ww6Var = this.b;
        if (ww6Var != null) {
            i2 = ww6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
