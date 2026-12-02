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
public final class cx6 {
    public static final cx6 g = new pw6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final xw6 b;
    public final ww6 c;
    public final kx6 d;
    public final sw6 e;
    public final yw6 f;

    public cx6(String str, sw6 sw6Var, xw6 xw6Var, ww6 ww6Var, kx6 kx6Var, yw6 yw6Var) {
        this.a = str;
        this.b = xw6Var;
        this.c = ww6Var;
        this.d = kx6Var;
        this.e = sw6Var;
        this.f = yw6Var;
    }

    public static cx6 a(int i2, Bundle bundle) {
        ww6 ww6Var;
        kx6 b;
        boolean z;
        boolean z2;
        boolean z3;
        sw6 sw6Var;
        yw6 yw6Var;
        Map b2;
        byte[] bArr;
        uw6 uw6Var;
        ow6 ow6Var;
        te9 f;
        te9 b3;
        xw6 xw6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            ww6Var = ww6.f;
        } else {
            vw6 vw6Var = new vw6();
            String str = ww6.g;
            ww6 ww6Var2 = ww6.f;
            vw6Var.a = bundle2.getLong(str, ww6Var2.a);
            vw6Var.b = bundle2.getLong(ww6.h, ww6Var2.b);
            vw6Var.c = bundle2.getLong(ww6.i, ww6Var2.c);
            vw6Var.d = bundle2.getFloat(ww6.j, ww6Var2.d);
            vw6Var.e = bundle2.getFloat(ww6.k, ww6Var2.e);
            ww6Var = new ww6(vw6Var);
        }
        ww6 ww6Var3 = ww6Var;
        Bundle bundle3 = bundle.getBundle(j);
        if (bundle3 == null) {
            b = kx6.M;
        } else {
            b = kx6.b(i2, bundle3);
        }
        kx6 kx6Var = b;
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            sw6Var = sw6.r;
        } else {
            qw6 qw6Var = new qw6();
            String str2 = rw6.j;
            rw6 rw6Var = rw6.i;
            long j2 = rw6Var.a;
            long j3 = rw6Var.d;
            long j4 = rw6Var.b;
            long T = hic.T(bundle4.getLong(str2, j2));
            boolean z4 = true;
            if (T >= 0) {
                z = true;
            } else {
                z = false;
            }
            w2f.f(z);
            qw6Var.a = T;
            long T2 = hic.T(bundle4.getLong(rw6.k, rw6Var.c));
            if (T2 != Long.MIN_VALUE && T2 < 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            w2f.f(z2);
            qw6Var.b = T2;
            qw6Var.c = bundle4.getBoolean(rw6.l, rw6Var.e);
            qw6Var.d = bundle4.getBoolean(rw6.m, rw6Var.f);
            qw6Var.e = bundle4.getBoolean(rw6.n, rw6Var.g);
            qw6Var.f = bundle4.getBoolean(rw6.q, rw6Var.h);
            long j5 = bundle4.getLong(rw6.o, j4);
            if (j5 != j4) {
                if (j5 >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                w2f.f(z3);
                qw6Var.a = j5;
            }
            long j6 = bundle4.getLong(rw6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z4 = false;
                }
                w2f.f(z4);
                qw6Var.b = j6;
            }
            sw6Var = new rw6(qw6Var);
        }
        sw6 sw6Var2 = sw6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            yw6Var = yw6.d;
        } else {
            no3 no3Var = new no3((byte) 17, false);
            no3Var.b = (Uri) bundle5.getParcelable(yw6.e);
            no3Var.c = bundle5.getString(yw6.f);
            no3Var.d = hic.o(bundle5.getBundle(yw6.g));
            yw6Var = new yw6(no3Var);
        }
        yw6 yw6Var2 = yw6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            xw6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(xw6.k);
            if (bundle7 == null) {
                uw6Var = null;
            } else {
                String string2 = bundle7.getString(uw6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(uw6.j);
                String str3 = uw6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b2 = ye9.h;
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
                    b2 = ns5.b(hashMap);
                }
                boolean z5 = bundle7.getBoolean(uw6.l, false);
                boolean z6 = bundle7.getBoolean(uw6.m, false);
                boolean z7 = bundle7.getBoolean(uw6.n, false);
                String str5 = uw6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                js5 q = js5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(uw6.p);
                tw6 tw6Var = new tw6();
                tw6Var.a = fromString;
                tw6Var.b = uri;
                tw6Var.c = ns5.b(b2);
                tw6Var.d = z5;
                tw6Var.f = z7;
                tw6Var.e = z6;
                tw6Var.g = js5.q(q);
                if (byteArray != null) {
                    bArr = Arrays.copyOf(byteArray, byteArray.length);
                } else {
                    bArr = null;
                }
                tw6Var.h = bArr;
                uw6Var = new uw6(tw6Var);
            }
            Bundle bundle10 = bundle6.getBundle(xw6.l);
            if (bundle10 == null) {
                ow6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(ow6.b);
                uri2.getClass();
                gj4 gj4Var = new gj4((byte) 16, false);
                gj4Var.b = uri2;
                ow6Var = new ow6(gj4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(xw6.m);
            if (parcelableArrayList == null) {
                hs5 hs5Var = js5.b;
                f = te9.e;
            } else {
                gs5 p = js5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new oib(bundle11.getInt(oib.d, 0), bundle11.getInt(oib.e, 0), bundle11.getInt(oib.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            te9 te9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(xw6.o);
            if (parcelableArrayList2 == null) {
                hs5 hs5Var2 = js5.b;
                b3 = te9.e;
            } else {
                b3 = c41.b(new n41((byte) 11), parcelableArrayList2);
            }
            te9 te9Var2 = b3;
            long j7 = bundle6.getLong(xw6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(xw6.i);
            uri3.getClass();
            xw6Var = new xw6(uri3, bundle6.getString(xw6.j), uw6Var, ow6Var, te9Var, bundle6.getString(xw6.n), te9Var2, j7);
        }
        return new cx6(string, sw6Var2, xw6Var, ww6Var3, kx6Var, yw6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        xw6 xw6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        ww6 ww6Var = ww6.f;
        ww6 ww6Var2 = this.c;
        if (!ww6Var2.equals(ww6Var)) {
            bundle.putBundle(i, ww6Var2.b());
        }
        kx6 kx6Var = kx6.M;
        kx6 kx6Var2 = this.d;
        if (!kx6Var2.equals(kx6Var)) {
            bundle.putBundle(j, kx6Var2.c(i2));
        }
        rw6 rw6Var = rw6.i;
        sw6 sw6Var = this.e;
        if (!sw6Var.equals(rw6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = sw6Var.a;
            if (j2 != rw6Var.a) {
                bundle2.putLong(rw6.j, j2);
            }
            long j3 = sw6Var.c;
            if (j3 != rw6Var.c) {
                bundle2.putLong(rw6.k, j3);
            }
            long j4 = sw6Var.b;
            if (j4 != rw6Var.b) {
                bundle2.putLong(rw6.o, j4);
            }
            long j5 = sw6Var.d;
            if (j5 != rw6Var.d) {
                bundle2.putLong(rw6.p, j5);
            }
            boolean z2 = sw6Var.e;
            if (z2 != rw6Var.e) {
                bundle2.putBoolean(rw6.l, z2);
            }
            boolean z3 = sw6Var.f;
            if (z3 != rw6Var.f) {
                bundle2.putBoolean(rw6.m, z3);
            }
            boolean z4 = sw6Var.g;
            if (z4 != rw6Var.g) {
                bundle2.putBoolean(rw6.n, z4);
            }
            boolean z5 = sw6Var.h;
            if (z5 != rw6Var.h) {
                bundle2.putBoolean(rw6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        yw6 yw6Var = yw6.d;
        yw6 yw6Var2 = this.f;
        if (!yw6Var2.equals(yw6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = yw6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(yw6.e, uri);
            }
            String str2 = yw6Var2.b;
            if (str2 != null) {
                bundle3.putString(yw6.f, str2);
            }
            Bundle bundle4 = yw6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(yw6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (xw6Var = this.b) != null) {
            js5 js5Var = xw6Var.g;
            List list = xw6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(xw6.i, xw6Var.a);
            String str3 = xw6Var.b;
            if (str3 != null) {
                bundle5.putString(xw6.j, str3);
            }
            uw6 uw6Var = xw6Var.c;
            if (uw6Var != null) {
                String str4 = xw6.k;
                js5 js5Var2 = uw6Var.g;
                ns5 ns5Var = uw6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(uw6.i, uw6Var.a.toString());
                Uri uri2 = uw6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(uw6.j, uri2);
                }
                if (!ns5Var.isEmpty()) {
                    String str5 = uw6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : ns5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = uw6Var.d;
                if (z6) {
                    bundle6.putBoolean(uw6.l, z6);
                }
                boolean z7 = uw6Var.e;
                if (z7) {
                    bundle6.putBoolean(uw6.m, z7);
                }
                boolean z8 = uw6Var.f;
                if (z8) {
                    bundle6.putBoolean(uw6.n, z8);
                }
                if (!js5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(uw6.o, new ArrayList<>(js5Var2));
                }
                byte[] bArr = uw6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(uw6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            ow6 ow6Var = xw6Var.d;
            if (ow6Var != null) {
                String str6 = xw6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(ow6.b, ow6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(xw6.m, c41.c(list, new n41((byte) 9)));
            }
            String str7 = xw6Var.f;
            if (str7 != null) {
                bundle5.putString(xw6.n, str7);
            }
            if (!js5Var.isEmpty()) {
                bundle5.putParcelableArrayList(xw6.o, c41.c(js5Var, new n41((byte) 10)));
            }
            long j6 = xw6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(xw6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cx6) {
                cx6 cx6Var = (cx6) obj;
                if (Objects.equals(this.a, cx6Var.a) && this.e.equals(cx6Var.e) && Objects.equals(this.b, cx6Var.b) && this.c.equals(cx6Var.c) && Objects.equals(this.d, cx6Var.d) && Objects.equals(this.f, cx6Var.f)) {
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
        xw6 xw6Var = this.b;
        if (xw6Var != null) {
            i2 = xw6Var.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.d.hashCode();
        return this.f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + i2) * 31)) * 31)) * 31)) * 31);
    }
}
