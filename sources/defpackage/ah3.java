package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class ah3 implements ps3, wt8, sm9, hyc, sj6, xu5, nzc, u94, mfa, pm2, x0d, je1 {
    public Object a;

    public ah3(byte b) {
        switch (b) {
            case 9:
                this.a = new uz4(5, 1.0f, false, (byte) 0);
                return;
            case 15:
                this.a = new jd8(10);
                return;
            case 25:
                this.a = new Bundle();
                return;
            default:
                this.a = new Object();
                return;
        }
    }

    public static void I0(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final float A0(np4 np4Var, np4 np4Var2) {
        int i = (int) np4Var.b;
        int i2 = (int) np4Var2.b;
        float S0 = S0((int) np4Var.a, i, (int) np4Var2.a, i2);
        float S02 = S0((int) np4Var2.a, i2, (int) np4Var.a, i);
        if (Float.isNaN(S0)) {
            return S02 / 7.0f;
        }
        if (Float.isNaN(S02)) {
            return S0 / 7.0f;
        }
        return (S0 + S02) / 14.0f;
    }

    @Override
    public final pe1 B() {
        vsb vsbVar = (vsb) this.a;
        vsbVar.T1 = true;
        return vsbVar.Y();
    }

    public final String B0(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            o86 o86Var = (o86) this.a;
            u86 u86Var = new u86(stringWriter, o86Var.a, o86Var.b, o86Var.c, o86Var.d);
            u86Var.h(obj);
            u86Var.j();
            u86Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    public final gk C0(float f, float f2, int i, int i2) {
        int i3;
        gk b;
        gk b2;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        ml0 ml0Var = (ml0) this.a;
        int min = Math.min(ml0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(ml0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                ml0 ml0Var2 = (ml0) this.a;
                hk hkVar = new hk(ml0Var2, max, max2, min, min2, f);
                int i5 = hkVar.e;
                int i6 = hkVar.c;
                int i7 = i5 + i6;
                int i8 = hkVar.f;
                int i9 = (i8 / 2) + hkVar.d;
                int[] iArr = new int[3];
                for (int i10 = 0; i10 < i8; i10++) {
                    if ((i10 & 1) == 0) {
                        i3 = (i10 + 1) / 2;
                    } else {
                        i3 = -((i10 + 1) / 2);
                    }
                    int i11 = i3 + i9;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i12 = i6;
                    while (i12 < i7 && !ml0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (ml0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (hkVar.a(iArr) && (b2 = hkVar.b(i11, i12, iArr)) != null) {
                                    return b2;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i13 = 1;
                            } else {
                                i13++;
                                iArr[i13] = iArr[i13] + 1;
                            }
                        } else {
                            if (i13 == 1) {
                                i13++;
                            }
                            iArr[i13] = iArr[i13] + 1;
                        }
                        i12++;
                    }
                    if (hkVar.a(iArr) && (b = hkVar.b(i11, i7, iArr)) != null) {
                        return b;
                    }
                }
                ArrayList arrayList = hkVar.b;
                if (!arrayList.isEmpty()) {
                    return (gk) arrayList.get(0);
                }
                throw d18.a();
            }
            throw d18.a();
        }
        throw d18.a();
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void D0(int i, long j) {
        ly6 ly6Var = (ly6) this.a;
        boolean z = false;
        if (i != 136) {
            if (i != 137) {
                if (i != 145) {
                    if (i != 146) {
                        if (i != 240) {
                            if (i != 241) {
                                if (i != 20529) {
                                    if (i != 20530) {
                                        if (i != 29636) {
                                            if (i != 29637) {
                                                switch (i) {
                                                    case 131:
                                                        int i2 = (int) j;
                                                        if (i2 != 1) {
                                                            if (i2 != 2) {
                                                                if (i2 != 17) {
                                                                    if (i2 != 33) {
                                                                        ly6Var.h(i);
                                                                        ly6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    ly6Var.h(i);
                                                                    ly6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                ly6Var.h(i);
                                                                ly6Var.B.f = 3;
                                                                return;
                                                            }
                                                            ly6Var.h(i);
                                                            ly6Var.B.f = 1;
                                                            return;
                                                        }
                                                        ly6Var.h(i);
                                                        ly6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        hy6 k = ly6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        ly6Var.X = ly6Var.p(j);
                                                        return;
                                                    case 159:
                                                        ly6Var.h(i);
                                                        ly6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        ly6Var.h(i);
                                                        ly6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!ly6Var.C) {
                                                            ly6Var.g(i);
                                                            ly6Var.H = ly6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        ly6Var.h(i);
                                                        ly6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        ly6Var.h(i);
                                                        ly6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        ly6Var.T = ly6Var.p(j);
                                                        return;
                                                    case 238:
                                                        ly6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!ly6Var.C) {
                                                            ly6Var.g(i);
                                                            ly6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        ly6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        ly6Var.h(i);
                                                        ly6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw md8.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw md8.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw md8.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw md8.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw md8.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        ly6Var.E = j + ly6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        ly6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        ly6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ly6Var.B.z = 1;
                                                                return;
                                                            }
                                                            ly6Var.B.z = 2;
                                                            return;
                                                        }
                                                        ly6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        ly6Var.h(i);
                                                        ly6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        ly6Var.h(i);
                                                        ly6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        ly6Var.h(i);
                                                        ly6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        ly6Var.h(i);
                                                        ky6 ky6Var = ly6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        ky6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        ly6Var.h(i);
                                                        ly6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        ly6Var.h(i);
                                                        ly6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        ly6Var.h(i);
                                                        ly6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        ly6Var.h(i);
                                                        ly6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        ly6Var.h(i);
                                                        ly6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        ly6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        ly6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        ly6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ly6Var.B.u = 2;
                                                                return;
                                                            }
                                                            ly6Var.B.u = 1;
                                                            return;
                                                        }
                                                        ly6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        ly6Var.h(i);
                                                        ly6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        ly6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                ly6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        ly6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ly6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                ly6Var.h(i);
                                                                int j2 = rp2.j((int) j);
                                                                if (j2 != -1) {
                                                                    ly6Var.B.B = j2;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                ly6Var.h(i);
                                                                int i6 = rp2.i((int) j);
                                                                if (i6 != -1) {
                                                                    ly6Var.B.A = i6;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                ly6Var.h(i);
                                                                ly6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                ly6Var.h(i);
                                                                ly6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            ly6Var.h(i);
                                            ly6Var.B.e = j;
                                            return;
                                        }
                                        ly6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw md8.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw md8.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!ly6Var.C) {
                                ly6Var.g(i);
                                if (ly6Var.J == -1) {
                                    ly6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!ly6Var.C) {
                            ly6Var.g(i);
                            if (ly6Var.K == -1) {
                                ly6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    ly6Var.k(i).c = j;
                    return;
                }
                ly6Var.k(i).b = j;
                return;
            }
            ly6Var.k(i).e = j;
            return;
        }
        ly6Var.h(i);
        ky6 ky6Var2 = ly6Var.B;
        if (j == 1) {
            z = true;
        }
        ky6Var2.b0 = z;
    }

    @Override
    public final View E(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final void E0(int i, int i2) {
        ((c55) this.a).u1.q(i + 1, i2);
    }

    @Override
    public final pe1 F() {
        dc8 dc8Var = ((vsb) this.a).v0;
        for (int i = 0; i < dc8Var.getChildCount(); i++) {
            if (dc8Var.getChildAt(i) instanceof pe1) {
                return (pe1) dc8Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void F0() {
        ((cx4) this.a).d.R();
    }

    public final void G0(it6 it6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        tt6 tt6Var = (tt6) this.a;
        boolean z5 = true;
        tt6Var.R = true;
        ut6 ut6Var = tt6Var.k0;
        ut6Var.N = false;
        ut6Var.J1(0, false);
        if (cm.O1()) {
            if (ut6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ut6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && ut6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && ut6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            rt6 rt6Var = tt6Var.a;
            if (rt6Var != null && "888".equals(rt6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (ut6Var.w) {
                ut6Var.r.clear();
                if (!z) {
                    ut6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    ut6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    ut6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    ut6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ut6Var.r.isEmpty()) {
                    SharedPreferences e1 = ep7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !ut6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ut6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ut6Var.getParentActivity().requestPermissions((String[]) ut6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                    alertDialog$Builder.j(on6.M0(2131751730, "Continue"), null);
                    int i2 = 2131623958;
                    ee eeVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        eeVar.X = on6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        eeVar.X = on6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624082;
                    } else {
                        eeVar.X = on6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = j6c.F5;
                    alertDialog$Builder.l(i2, 46, j6c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ut6Var.h = ut6Var.showDialog(eeVar);
                    tt6Var.R = true;
                    return;
                }
            }
            z5 = true;
        }
        st6 st6Var = new st6((byte) 0, this, it6Var);
        int i4 = it6.J;
        it6Var.h.b.a(z5, z5);
        cm.g3(st6Var, 400L);
    }

    @Override
    public final void H() {
        ((sr8) this.a).n0(null, true);
    }

    public final void H0(y77 y77Var, d77 d77Var, ArrayList arrayList) {
        la5 la5Var = (la5) this.a;
        if (y77Var == la5Var.y && d77Var != null) {
            g87 g87Var = la5Var.x.a;
            String d = d77Var.d();
            h87 h87Var = new h87(g87Var, d, la5Var.b(g87Var, d), false);
            h87Var.i(d77Var);
            if (la5Var.d != h87Var) {
                la5Var.h(la5Var, h87Var, la5Var.y, 3, la5Var.x, arrayList);
                la5Var.x = null;
                la5Var.y = null;
            }
        } else if (y77Var == la5Var.e) {
            if (d77Var != null) {
                la5Var.n(la5Var.d, d77Var);
            }
            la5Var.d.n(arrayList);
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    public final defpackage.es7 J0(defpackage.tf3 r17, defpackage.yw5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah3.J0(tf3, yw5, int):es7");
    }

    @Override
    public final long K() {
        gtb gtbVar = ((vsb) this.a).K1;
        if (gtbVar != null) {
            return gtbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void K0(int i, int i2) {
        ((c55) this.a).u1.n(i + 1, i2, null);
    }

    @Override
    public final View L() {
        return ((f14) this.a).M1;
    }

    public final void L0(String str, Bitmap bitmap) {
        rt rtVar = MediaMetadataCompat.d;
        if (rtVar.containsKey(str) && ((Integer) rtVar.get(str)).intValue() != 2) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    public final void M0(long j) {
        rt rtVar = MediaMetadataCompat.d;
        if (rtVar.containsKey("android.media.metadata.DURATION") && ((Integer) rtVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            nn6.k("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void N0(String str, String str2) {
        rt rtVar = MediaMetadataCompat.d;
        if (rtVar.containsKey(str) && ((Integer) rtVar.get(str)).intValue() != 1) {
            nn6.k(ny6.m("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final void O(int i, int i2) {
        ((c55) this.a).u1.p(i + 1, i2);
    }

    public final void O0() {
        it8 it8Var = (it8) this.a;
        it8Var.getClass();
        try {
            j6e j6eVar = (j6e) it8Var.b;
            Parcel R = j6eVar.R();
            int i = u6e.a;
            R.writeInt(0);
            j6eVar.V(R, 2);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void P0() {
        it8 it8Var = (it8) this.a;
        it8Var.getClass();
        try {
            j6e j6eVar = (j6e) it8Var.b;
            Parcel R = j6eVar.R();
            int i = u6e.a;
            R.writeInt(0);
            j6eVar.V(R, 3);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override
    public final int Q() {
        return 0;
    }

    public final void Q0() {
        it8 it8Var = (it8) this.a;
        it8Var.getClass();
        try {
            j6e j6eVar = (j6e) it8Var.b;
            Parcel R = j6eVar.R();
            int i = u6e.a;
            R.writeInt(0);
            j6eVar.V(R, 1);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final float R0(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ah3 ah3Var;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    ah3Var = this;
                } else {
                    z2 = false;
                    ah3Var = this;
                    i13 = abs;
                }
                if (z2 == ((ml0) ah3Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return cff.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return cff.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final FrameLayout S() {
        return (vsb) this.a;
    }

    public final float S0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        ml0 ml0Var = (ml0) this.a;
        float R0 = R0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ml0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = ml0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (R0(i, i2, (int) (((i5 - i) * f2) + i), i6) + R0) - 1.0f;
    }

    public final void T0(long j, int i, long j2) {
        ly6 ly6Var = (ly6) this.a;
        ly6Var.q0.getClass();
        if (i != 128) {
            if (i != 160) {
                if (i != 174) {
                    if (i != 187) {
                        if (i != 19899) {
                            if (i != 20533) {
                                if (i != 408125543) {
                                    if (i != 475249515) {
                                        if (i != 524531317) {
                                            if (i != 182) {
                                                if (i == 183 && !ly6Var.C) {
                                                    ly6Var.g(i);
                                                    ly6Var.I = -1;
                                                    ly6Var.J = -1L;
                                                    ly6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            ly6Var.A = obj;
                                            return;
                                        } else if (ly6Var.P != -1 && !ly6Var.S) {
                                            ly6Var.Q = true;
                                            return;
                                        } else {
                                            ly6Var.m();
                                            return;
                                        }
                                    } else if (!ly6Var.C) {
                                        ly6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = ly6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw md8.a("Multiple Segment elements not supported", null);
                                }
                                ly6Var.u = j;
                                ly6Var.t = j2;
                                return;
                            }
                            ly6Var.h(i);
                            ly6Var.B.j = true;
                            return;
                        }
                        ly6Var.D = -1;
                        ly6Var.E = -1L;
                        return;
                    } else if (!ly6Var.C) {
                        ly6Var.g(i);
                        ly6Var.H = -9223372036854775807L;
                        return;
                    } else {
                        return;
                    }
                }
                ?? obj2 = new Object();
                obj2.o = -1;
                obj2.p = -1;
                obj2.q = -1;
                obj2.r = -1;
                obj2.s = -1;
                obj2.t = 0;
                obj2.u = -1;
                obj2.v = 0.0f;
                obj2.w = 0.0f;
                obj2.x = 0.0f;
                obj2.y = null;
                obj2.z = -1;
                obj2.A = -1;
                obj2.B = -1;
                obj2.C = -1;
                obj2.D = 1000;
                obj2.E = 200;
                obj2.F = -1.0f;
                obj2.G = -1.0f;
                obj2.H = -1.0f;
                obj2.I = -1.0f;
                obj2.J = -1.0f;
                obj2.K = -1.0f;
                obj2.L = -1.0f;
                obj2.M = -1.0f;
                obj2.N = -1.0f;
                obj2.O = -1.0f;
                obj2.Q = 1;
                obj2.R = -1;
                obj2.S = -1;
                obj2.T = 8000;
                obj2.U = 0L;
                obj2.V = 0L;
                obj2.X = false;
                obj2.b0 = true;
                obj2.c0 = "eng";
                ly6Var.B = obj2;
                obj2.a = ly6Var.y;
                return;
            }
            ly6Var.f0 = false;
            ly6Var.g0 = 0L;
            return;
        }
        ly6Var.k(i).h = null;
        ly6Var.k(i).i = null;
    }

    @Override
    public final long U() {
        aqb aqbVar = ((vsb) this.a).P1;
        if (aqbVar == null) {
            return 0L;
        }
        return aqbVar.a0 * ((float) aqbVar.h0);
    }

    public final void U0(int i, String str) {
        ly6 ly6Var = (ly6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            ly6Var.h(i);
                            ly6Var.B.c0 = str;
                            return;
                        }
                        ly6Var.h(i);
                        ly6Var.B.b = str;
                        return;
                    }
                    ly6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw md8.a("DocType " + str + " not supported", null);
                } else {
                    ly6Var.y = str.equals("webm");
                    return;
                }
            }
            ly6Var.h(i);
            ly6Var.B.c = str;
            return;
        }
        ly6Var.k(i).h = str;
    }

    @Override
    public final int V() {
        return ((f14) this.a).N1;
    }

    public final void V0(tt5 tt5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((ekd) this.a).c) {
            }
            throw new u88(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), tt5Var);
        }
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final rv8 Z() {
        return null;
    }

    @Override
    public final void a() {
        vjd vjdVar = ((f14) this.a).l1;
        if (vjdVar != null && vjdVar.x) {
            vjdVar.a.f0();
            vjdVar.n();
            vjdVar.j0.d(true, true);
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean b0(float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        View view = null;
        kv6Var.S = null;
        int childCount = kv6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = kv6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !kv6Var.T.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c0() {
        rz6 rz6Var = (rz6) this.a;
        if (rz6Var.y1 != null) {
            rz6Var.Y0(0, 1);
        }
    }

    public final void d(int r23, int r24, defpackage.tf3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah3.d(int, int, tf3):void");
    }

    @Override
    public final boolean d0(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        cm.r(kv6Var.L);
        kv6.k(kv6Var);
        kv6Var.m(true, false, f);
        kv6Var.invalidate();
        kv6Var.U.a(true, true);
        return true;
    }

    @Override
    public final void e() {
        ((po4) this.a).m0.finish();
    }

    @Override
    public final void e0() {
        f14 f14Var = (f14) this.a;
        f14Var.L1 = null;
        f14Var.y0();
    }

    @Override
    public final boolean mo9f(float f, float f2, int i, View view) {
        po4 po4Var = (po4) this.a;
        if (view instanceof jwa) {
            po4Var.f(((jwa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof mwa) {
            po4Var.f(((mwa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof fwa) {
            po4Var.f(((fwa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof r03) {
            po4Var.f(((r03) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof yk3) {
                if (!po4Var.s0.k()) {
                    yk3 yk3Var = (yk3) view;
                    if (yk3Var.Y(f)) {
                        po4Var.m0.u(yk3Var);
                        return true;
                    }
                }
                po4Var.f(((yk3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final void h(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        kv6Var.m(false, true, f);
        cm.g3(kv6Var.L, 450L);
        View view2 = kv6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        kv6Var.S = null;
        kv6Var.invalidate();
        kv6Var.U.a(false, true);
    }

    @Override
    public final void h0() {
        ((f14) this.a).A0();
    }

    @Override
    public final int i0() {
        return ((f14) this.a).O1;
    }

    @Override
    public final void invalidate() {
        ((nt4) this.a).p.invalidate();
    }

    @Override
    public final void j(float f) {
        ((po4) this.a).m0.l(f);
    }

    @Override
    public final void j0(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        kv6Var.m(false, false, f);
        kv6Var.invalidate();
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0(z0d z0dVar) {
        rz6 rz6Var = (rz6) this.a;
        rz6Var.Q0 = rz6Var.e(z0dVar, z0dVar.a, false, 7001);
    }

    @Override
    public final void l0() {
        zc4 zc4Var = ((rz6) this.a).b0;
        if (zc4Var != null) {
            zc4Var.a();
        }
    }

    @Override
    public final long m0() {
        aqb aqbVar = ((vsb) this.a).P1;
        if (aqbVar == null) {
            return 0L;
        }
        return aqbVar.Z * ((float) aqbVar.h0);
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        lk6 lk6Var = (lk6) this.a;
        nk6 nk6Var = lk6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != fk6.c()) {
            fk6.g = dff.b(round, 0, 100);
            fk6.k();
            fk6.d(false);
            nk6Var.k0();
            ArrayList arrayList = nk6Var.s;
            if (arrayList.isEmpty()) {
                nk6Var.j0();
            } else if (arrayList.size() >= 2) {
                if (fk6.c() <= 0) {
                    a0 = on6.M0(2131748553, null);
                } else if (fk6.c() >= 100) {
                    a0 = on6.M0(2131748552, null);
                } else {
                    a0 = on6.a0(null, null, 2131748554, String.format("%d%%", Integer.valueOf(fk6.c())));
                }
                arrayList.set(1, new hk6(2, 0, 0, 0, a0));
                nk6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    lk6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void n0(pe1 pe1Var) {
        ((vsb) this.a).U(pe1Var);
    }

    @Override
    public final void o(boolean z) {
        gtb gtbVar = ((vsb) this.a).K1;
        if (gtbVar != null) {
            gtbVar.x(-8713, z);
        }
    }

    @Override
    public final a5a o0() {
        return null;
    }

    @Override
    public final void onFirstFrameRendered() {
        rz6 rz6Var = (rz6) this.a;
        Surface surface = rz6Var.y1;
        if (surface != null) {
            rz6Var.f1.J(surface);
            rz6Var.B1 = true;
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final void r(View view, float f, float f2) {
        kv6 kv6Var = (kv6) this.a;
        kv6.n(view, f, f2);
        kv6Var.m(false, true, f);
        cm.g3(kv6Var.L, 450L);
        kv6Var.S = null;
        kv6Var.invalidate();
        kv6Var.U.a(false, true);
    }

    @Override
    public final boolean r0() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final ca4 s0() {
        return ((sr8) this.a).w0;
    }

    @Override
    public final boolean t() {
        f14 f14Var = (f14) this.a;
        if (f14Var.M1 == f14Var.k1 && f14Var.w1 && "inapp".equals(ep7.s1(f14Var.a).q4.S0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final FrameLayout u() {
        return ((vsb) this.a).q1;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final void v0(long j) {
        vc4 vc4Var;
        gtb gtbVar = ((vsb) this.a).K1;
        if (gtbVar != null) {
            b0d b0dVar = gtbVar.e;
            if (b0dVar != null && ((vc4Var = b0dVar.d) == null || !vc4Var.c0())) {
                return;
            }
            gtbVar.m(j);
        }
    }

    @Override
    public final void w0(ca4 ca4Var) {
        ((vsb) this.a).v0(ca4Var);
    }

    @Override
    public final void x(int i, int i2) {
        ((c55) this.a).u1.j(i + 1, i2 + 1);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final f6c z() {
        return ((vsb) this.a).k1;
    }

    @Override
    public final void N() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void J(View view) {
    }

    @Override
    public final void P(au8 au8Var) {
    }

    @Override
    public final void W(float f) {
    }

    @Override
    public final void b(b1d b1dVar) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void f0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v(float f, float f2) {
    }

    public ah3(Object obj) {
        this.a = obj;
    }

    public ah3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        p97.B(bundle);
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
