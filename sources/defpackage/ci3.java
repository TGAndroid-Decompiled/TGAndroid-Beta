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
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public final class ci3 implements ut3, iu8, ln9, gzc, zk6, aw5, m0d, za4, cga, qn2, w1d, hf1, md1, zva {
    public Object a;

    public ci3(byte b) {
        switch (b) {
            case 8:
                this.a = new x05(5, 1.0f, false, (byte) 0);
                return;
            case 14:
                this.a = new yd8(10);
                return;
            case 23:
                this.a = new Bundle();
                return;
            default:
                this.a = new Object();
                return;
        }
    }

    public static void O0(String str, TreeMap treeMap) {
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
    public final nf1 A() {
        ytb ytbVar = (ytb) this.a;
        ytbVar.V1 = true;
        return ytbVar.Y();
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void B0(hb4 hb4Var) {
        ((ytb) this.a).v0(hb4Var);
    }

    @Override
    public final void C0(int i, int i2) {
        ((g65) this.a).t1.q(i + 1, i2);
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean D0() {
        return true;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final nf1 F() {
        tc8 tc8Var = ((ytb) this.a).v0;
        for (int i = 0; i < tc8Var.getChildCount(); i++) {
            if (tc8Var.getChildAt(i) instanceof nf1) {
                return (nf1) tc8Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void G() {
        ((fs8) this.a).o0(null, true);
    }

    public final float G0(rq4 rq4Var, rq4 rq4Var2) {
        int i = (int) rq4Var.b;
        int i2 = (int) rq4Var2.b;
        float Y0 = Y0((int) rq4Var.a, i, (int) rq4Var2.a, i2);
        float Y02 = Y0((int) rq4Var2.a, i2, (int) rq4Var.a, i);
        if (Float.isNaN(Y0)) {
            return Y02 / 7.0f;
        }
        if (Float.isNaN(Y02)) {
            return Y0 / 7.0f;
        }
        return (Y0 + Y02) / 14.0f;
    }

    @Override
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    public final String H0(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            t96 t96Var = (t96) this.a;
            z96 z96Var = new z96(stringWriter, t96Var.a, t96Var.b, t96Var.c, t96Var.d);
            z96Var.h(obj);
            z96Var.j();
            z96Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final gl I0(float f, float f2, int i, int i2) {
        int i3;
        gl b;
        gl b2;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        mm0 mm0Var = (mm0) this.a;
        int min = Math.min(mm0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(mm0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                mm0 mm0Var2 = (mm0) this.a;
                hl hlVar = new hl(mm0Var2, max, max2, min, min2, f);
                int i5 = hlVar.e;
                int i6 = hlVar.c;
                int i7 = i5 + i6;
                int i8 = hlVar.f;
                int i9 = (i8 / 2) + hlVar.d;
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
                    while (i12 < i7 && !mm0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (mm0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (hlVar.a(iArr) && (b2 = hlVar.b(i11, i12, iArr)) != null) {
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
                    if (hlVar.a(iArr) && (b = hlVar.b(i11, i7, iArr)) != null) {
                        return b;
                    }
                }
                ArrayList arrayList = hlVar.b;
                if (!arrayList.isEmpty()) {
                    return (gl) arrayList.get(0);
                }
                throw e28.a();
            }
            throw e28.a();
        }
        throw e28.a();
    }

    @Override
    public final void J0(nv7 nv7Var) {
        wg8 wg8Var = (wg8) this.a;
        if (!TextUtils.isEmpty(nv7Var.b)) {
            wg8Var.c0[0].setText(nv7Var.b);
        }
        if (!TextUtils.isEmpty(nv7Var.d)) {
            wg8Var.c0[1].setText(nv7Var.d);
        }
        if (!TextUtils.isEmpty(nv7Var.c)) {
            wg8Var.c0[2].setText(nv7Var.c);
        }
        int i = nv7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    wg8Var.x = "female";
                    wg8Var.c0[4].setText(uo6.M0(2131747134, null));
                }
            } else {
                wg8Var.x = "male";
                wg8Var.c0[4].setText(uo6.M0(2131747073, null));
            }
        }
        if (!TextUtils.isEmpty(nv7Var.m)) {
            String str = nv7Var.m;
            wg8Var.s = str;
            String str2 = (String) wg8Var.c1.get(str);
            if (str2 != null) {
                wg8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(nv7Var.l)) {
            String str3 = nv7Var.l;
            wg8Var.w = str3;
            String str4 = (String) wg8Var.c1.get(str3);
            if (str4 != null) {
                wg8Var.c0[6].setText(str4);
            }
        }
        int i2 = nv7Var.k;
        if (i2 > 0 && nv7Var.j > 0 && nv7Var.i > 0) {
            wg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(nv7Var.j), Integer.valueOf(nv7Var.i)));
        }
    }

    @Override
    public final long K() {
        jub jubVar = ((ytb) this.a).M1;
        if (jubVar != null) {
            return jubVar.getCurrentPosition();
        }
        return 0L;
    }

    public final void K0(int i, long j) {
        hz6 hz6Var = (hz6) this.a;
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
                                                                        hz6Var.h(i);
                                                                        hz6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    hz6Var.h(i);
                                                                    hz6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                hz6Var.h(i);
                                                                hz6Var.B.f = 3;
                                                                return;
                                                            }
                                                            hz6Var.h(i);
                                                            hz6Var.B.f = 1;
                                                            return;
                                                        }
                                                        hz6Var.h(i);
                                                        hz6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        dz6 k = hz6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        hz6Var.X = hz6Var.p(j);
                                                        return;
                                                    case 159:
                                                        hz6Var.h(i);
                                                        hz6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        hz6Var.h(i);
                                                        hz6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!hz6Var.C) {
                                                            hz6Var.g(i);
                                                            hz6Var.H = hz6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        hz6Var.h(i);
                                                        hz6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        hz6Var.h(i);
                                                        hz6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        hz6Var.T = hz6Var.p(j);
                                                        return;
                                                    case 238:
                                                        hz6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!hz6Var.C) {
                                                            hz6Var.g(i);
                                                            hz6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        hz6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        hz6Var.h(i);
                                                        hz6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw be8.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw be8.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw be8.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw be8.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw be8.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        hz6Var.E = j + hz6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        hz6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        hz6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                hz6Var.B.z = 1;
                                                                return;
                                                            }
                                                            hz6Var.B.z = 2;
                                                            return;
                                                        }
                                                        hz6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        hz6Var.h(i);
                                                        hz6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        hz6Var.h(i);
                                                        hz6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        hz6Var.h(i);
                                                        hz6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        hz6Var.h(i);
                                                        gz6 gz6Var = hz6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        gz6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        hz6Var.h(i);
                                                        hz6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        hz6Var.h(i);
                                                        hz6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        hz6Var.h(i);
                                                        hz6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        hz6Var.h(i);
                                                        hz6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        hz6Var.h(i);
                                                        hz6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        hz6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        hz6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        hz6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                hz6Var.B.u = 2;
                                                                return;
                                                            }
                                                            hz6Var.B.u = 1;
                                                            return;
                                                        }
                                                        hz6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        hz6Var.h(i);
                                                        hz6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        hz6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                hz6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        hz6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                hz6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                hz6Var.h(i);
                                                                int j2 = rq2.j((int) j);
                                                                if (j2 != -1) {
                                                                    hz6Var.B.B = j2;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                hz6Var.h(i);
                                                                int i6 = rq2.i((int) j);
                                                                if (i6 != -1) {
                                                                    hz6Var.B.A = i6;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                hz6Var.h(i);
                                                                hz6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                hz6Var.h(i);
                                                                hz6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            hz6Var.h(i);
                                            hz6Var.B.e = j;
                                            return;
                                        }
                                        hz6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw be8.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw be8.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!hz6Var.C) {
                                hz6Var.g(i);
                                if (hz6Var.J == -1) {
                                    hz6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!hz6Var.C) {
                            hz6Var.g(i);
                            if (hz6Var.K == -1) {
                                hz6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    hz6Var.k(i).c = j;
                    return;
                }
                hz6Var.k(i).b = j;
                return;
            }
            hz6Var.k(i).e = j;
            return;
        }
        hz6Var.h(i);
        gz6 gz6Var2 = hz6Var.B;
        if (j == 1) {
            z = true;
        }
        gz6Var2.b0 = z;
    }

    @Override
    public final boolean L(String str, fd1 fd1Var) {
        return false;
    }

    public final void L0() {
        ((ey4) this.a).d.R();
    }

    @Override
    public final void M(int i, int i2) {
        ((g65) this.a).t1.p(i + 1, i2);
    }

    public final void M0(pu6 pu6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        av6 av6Var = (av6) this.a;
        boolean z5 = true;
        av6Var.R = true;
        bv6 bv6Var = av6Var.m0;
        bv6Var.N = false;
        bv6Var.R1(0, false);
        if (cn.P1()) {
            if (bv6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (bv6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && bv6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && bv6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            yu6 yu6Var = av6Var.a;
            if (yu6Var != null && "888".equals(yu6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (bv6Var.w) {
                bv6Var.r.clear();
                if (!z) {
                    bv6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    bv6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    bv6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    bv6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!bv6Var.r.isEmpty()) {
                    SharedPreferences g1 = cq7.g1();
                    if (!g1.getBoolean("firstlogin", true) && !bv6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !bv6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            bv6Var.getParentActivity().requestPermissions((String[]) bv6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                    g1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131751694, "Continue"), null);
                    int i2 = 2131623958;
                    ef efVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        efVar.X = uo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        efVar.X = uo6.M0(2131754228, "AllowReadCall");
                        i2 = 2131624083;
                    } else {
                        efVar.X = uo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = d7c.F5;
                    alertDialog$Builder.l(i2, 46, d7c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    bv6Var.h = bv6Var.showDialog(efVar);
                    av6Var.R = true;
                    return;
                }
            }
            z5 = true;
        }
        zu6 zu6Var = new zu6((byte) 0, this, pu6Var);
        int i4 = pu6.J;
        pu6Var.h.b.a(z5, z5);
        cn.h3(zu6Var, 400L);
    }

    @Override
    public final boolean N() {
        return false;
    }

    public final void N0(u87 u87Var, z77 z77Var, ArrayList arrayList) {
        sb5 sb5Var = (sb5) this.a;
        if (u87Var == sb5Var.y && z77Var != null) {
            d97 d97Var = sb5Var.x.a;
            String d = z77Var.d();
            e97 e97Var = new e97(d97Var, d, sb5Var.b(d97Var, d), false);
            e97Var.i(z77Var);
            if (sb5Var.d != e97Var) {
                sb5Var.h(sb5Var, e97Var, sb5Var.y, 3, sb5Var.x, arrayList);
                sb5Var.x = null;
                sb5Var.y = null;
            }
        } else if (u87Var == sb5Var.e) {
            if (z77Var != null) {
                sb5Var.n(sb5Var.d, z77Var);
            }
            sb5Var.d.n(arrayList);
        }
    }

    public final defpackage.ct7 P0(defpackage.vg3 r17, defpackage.by5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci3.P0(vg3, by5, int):ct7");
    }

    @Override
    public final View Q() {
        return ((l24) this.a).M1;
    }

    public final void Q0(String str, Bitmap bitmap) {
        ru ruVar = MediaMetadataCompat.d;
        if (ruVar.containsKey(str) && ((Integer) ruVar.get(str)).intValue() != 2) {
            to6.k(jz6.n("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final boolean R() {
        return false;
    }

    public final void R0(long j) {
        ru ruVar = MediaMetadataCompat.d;
        if (ruVar.containsKey("android.media.metadata.DURATION") && ((Integer) ruVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            to6.k("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void S0(String str, String str2) {
        ru ruVar = MediaMetadataCompat.d;
        if (ruVar.containsKey(str) && ((Integer) ruVar.get(str)).intValue() != 1) {
            to6.k(jz6.n("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final int T() {
        return 0;
    }

    public final void T0() {
        dv8 dv8Var = (dv8) this.a;
        dv8Var.getClass();
        try {
            p7e p7eVar = (p7e) dv8Var.b;
            Parcel R = p7eVar.R();
            int i = a8e.a;
            R.writeInt(0);
            p7eVar.V(R, 2);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void U0() {
        dv8 dv8Var = (dv8) this.a;
        dv8Var.getClass();
        try {
            p7e p7eVar = (p7e) dv8Var.b;
            Parcel R = p7eVar.R();
            int i = a8e.a;
            R.writeInt(0);
            p7eVar.V(R, 3);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override
    public final FrameLayout V() {
        return (ytb) this.a;
    }

    @Override
    public final void V0(int i, int i2) {
        ((g65) this.a).t1.n(i + 1, i2, null);
    }

    public final void W0() {
        dv8 dv8Var = (dv8) this.a;
        dv8Var.getClass();
        try {
            p7e p7eVar = (p7e) dv8Var.b;
            Parcel R = p7eVar.R();
            int i = a8e.a;
            R.writeInt(0);
            p7eVar.V(R, 1);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override
    public final long X() {
        crb crbVar = ((ytb) this.a).R1;
        if (crbVar == null) {
            return 0L;
        }
        return crbVar.a0 * ((float) crbVar.h0);
    }

    public final float X0(int i, int i2, int i3, int i4) {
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
        ci3 ci3Var;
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
                    ci3Var = this;
                } else {
                    z2 = false;
                    ci3Var = this;
                    i13 = abs;
                }
                if (z2 == ((mm0) ci3Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return hgf.b(i18, i19, i5, i6);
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
            return hgf.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final int Y() {
        return ((l24) this.a).N1;
    }

    public final float Y0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        mm0 mm0Var = (mm0) this.a;
        float X0 = X0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = mm0Var.a;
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
            int i10 = mm0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (X0(i, i2, (int) (((i5 - i) * f2) + i), i6) + X0) - 1.0f;
    }

    public final void Z0(long j, int i, long j2) {
        hz6 hz6Var = (hz6) this.a;
        hz6Var.q0.getClass();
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
                                                if (i == 183 && !hz6Var.C) {
                                                    hz6Var.g(i);
                                                    hz6Var.I = -1;
                                                    hz6Var.J = -1L;
                                                    hz6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            hz6Var.A = obj;
                                            return;
                                        } else if (hz6Var.P != -1 && !hz6Var.S) {
                                            hz6Var.Q = true;
                                            return;
                                        } else {
                                            hz6Var.m();
                                            return;
                                        }
                                    } else if (!hz6Var.C) {
                                        hz6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = hz6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw be8.a("Multiple Segment elements not supported", null);
                                }
                                hz6Var.u = j;
                                hz6Var.t = j2;
                                return;
                            }
                            hz6Var.h(i);
                            hz6Var.B.j = true;
                            return;
                        }
                        hz6Var.D = -1;
                        hz6Var.E = -1L;
                        return;
                    } else if (!hz6Var.C) {
                        hz6Var.g(i);
                        hz6Var.H = -9223372036854775807L;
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
                hz6Var.B = obj2;
                obj2.a = hz6Var.y;
                return;
            }
            hz6Var.f0 = false;
            hz6Var.g0 = 0L;
            return;
        }
        hz6Var.k(i).h = null;
        hz6Var.k(i).i = null;
    }

    @Override
    public final void a() {
        bld bldVar = ((l24) this.a).l1;
        if (bldVar != null && bldVar.x) {
            bldVar.a.f0();
            bldVar.n();
            bldVar.j0.d(true, true);
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void a1(int i, String str) {
        hz6 hz6Var = (hz6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            hz6Var.h(i);
                            hz6Var.B.c0 = str;
                            return;
                        }
                        hz6Var.h(i);
                        hz6Var.B.b = str;
                        return;
                    }
                    hz6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw be8.a("DocType " + str + " not supported", null);
                } else {
                    hz6Var.y = str.equals("webm");
                    return;
                }
            }
            hz6Var.h(i);
            hz6Var.B.c = str;
            return;
        }
        hz6Var.k(i).h = str;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    public final void b1(wu5 wu5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((lld) this.a).c) {
            }
            throw new l98(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), wu5Var);
        }
    }

    @Override
    public final ew8 c0() {
        return null;
    }

    public final void d(int r23, int r24, defpackage.vg3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci3.d(int, int, vg3):void");
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void e() {
        ((vp4) this.a).m0.finish();
    }

    @Override
    public final int e0() {
        return 0;
    }

    @Override
    public final boolean mo10f(float f, float f2, int i, View view) {
        vp4 vp4Var = (vp4) this.a;
        if (view instanceof zwa) {
            vp4Var.f(((zwa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof cxa) {
            vp4Var.f(((cxa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof vwa) {
            vp4Var.f(((vwa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof r13) {
            vp4Var.f(((r13) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof am3) {
                if (!vp4Var.s0.r()) {
                    am3 am3Var = (am3) view;
                    if (am3Var.W(f)) {
                        vp4Var.m0.K(am3Var);
                        return true;
                    }
                }
                vp4Var.f(((am3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final boolean f0(float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        View view = null;
        rw6Var.S = null;
        int childCount = rw6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = rw6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !rw6Var.T.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void g0() {
        l24 l24Var = (l24) this.a;
        l24Var.L1 = null;
        l24Var.A0();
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
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        rw6Var.m(false, true, f);
        cn.h3(rw6Var.L, 450L);
        View view2 = rw6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        rw6Var.S = null;
        rw6Var.invalidate();
        rw6Var.U.a(false, true);
    }

    @Override
    public final void h0() {
        n07 n07Var = (n07) this.a;
        if (n07Var.y1 != null) {
            n07Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        cn.r(rw6Var.L);
        rw6.k(rw6Var);
        rw6Var.m(true, false, f);
        rw6Var.invalidate();
        rw6Var.U.a(true, true);
        return true;
    }

    @Override
    public final void invalidate() {
        ((qu4) this.a).p.invalidate();
    }

    @Override
    public final void j(float f) {
        ((vp4) this.a).m0.r(f);
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0(y1d y1dVar) {
        n07 n07Var = (n07) this.a;
        n07Var.Q0 = n07Var.e(y1dVar, y1dVar.a, false, 7001);
    }

    @Override
    public final void l0() {
        ce4 ce4Var = ((n07) this.a).b0;
        if (ce4Var != null) {
            ce4Var.a();
        }
    }

    @Override
    public final long m0() {
        crb crbVar = ((ytb) this.a).R1;
        if (crbVar == null) {
            return 0L;
        }
        return crbVar.Z * ((float) crbVar.h0);
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        sl6 sl6Var = (sl6) this.a;
        ul6 ul6Var = sl6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != ml6.c()) {
            ml6.g = igf.b(round, 0, 100);
            ml6.k();
            ml6.d(false);
            ul6Var.k0();
            ArrayList arrayList = ul6Var.s;
            if (arrayList.isEmpty()) {
                ul6Var.j0();
            } else if (arrayList.size() >= 2) {
                if (ml6.c() <= 0) {
                    a0 = uo6.M0(2131748510, null);
                } else if (ml6.c() >= 100) {
                    a0 = uo6.M0(2131748509, null);
                } else {
                    a0 = uo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(ml6.c())));
                }
                arrayList.set(1, new ol6(2, 0, 0, 0, a0));
                ul6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    sl6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void n0() {
        ((l24) this.a).B0();
    }

    @Override
    public final void o(boolean z) {
        jub jubVar = ((ytb) this.a).M1;
        if (jubVar != null) {
            jubVar.x(-8713, z);
        }
    }

    @Override
    public final void o0(nf1 nf1Var) {
        ((ytb) this.a).U(nf1Var);
    }

    @Override
    public final void onFirstFrameRendered() {
        n07 n07Var = (n07) this.a;
        Surface surface = n07Var.y1;
        if (surface != null) {
            n07Var.f1.D(surface);
            n07Var.B1 = true;
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final boolean p0() {
        ((jm8) this.a).C0();
        return true;
    }

    @Override
    public final void q(View view, float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        rw6Var.m(false, true, f);
        cn.h3(rw6Var.L, 450L);
        rw6Var.S = null;
        rw6Var.invalidate();
        rw6Var.U.a(false, true);
    }

    @Override
    public final int q0() {
        return ((l24) this.a).O1;
    }

    @Override
    public final void r0(View view, float f, float f2) {
        rw6 rw6Var = (rw6) this.a;
        rw6.n(view, f, f2);
        rw6Var.m(false, false, f);
        rw6Var.invalidate();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final o5a s0() {
        return null;
    }

    @Override
    public final FrameLayout t() {
        return ((ytb) this.a).s1;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final z6c u() {
        return ((ytb) this.a).m1;
    }

    @Override
    public final String v0() {
        return null;
    }

    @Override
    public final hb4 w0() {
        return ((fs8) this.a).w0;
    }

    @Override
    public final void x(int i, int i2) {
        ((g65) this.a).t1.j(i + 1, i2 + 1);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y() {
        l24 l24Var = (l24) this.a;
        if (l24Var.M1 == l24Var.k1 && l24Var.w1 && "inapp".equals(cq7.w1(l24Var.a).r4.X0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void y0(long j) {
        yd4 yd4Var;
        jub jubVar = ((ytb) this.a).M1;
        if (jubVar != null) {
            a1d a1dVar = jubVar.e;
            if (a1dVar != null && ((yd4Var = a1dVar.d) == null || !yd4Var.c0())) {
                return;
            }
            jubVar.m(j);
        }
    }

    @Override
    public final boolean z(boolean z, float f, lga lgaVar) {
        return false;
    }

    @Override
    public final void J() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void C(String str) {
    }

    @Override
    public final void F0(int i) {
    }

    @Override
    public final void I(View view) {
    }

    @Override
    public final void O(View view) {
    }

    @Override
    public final void S(mu8 mu8Var) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void b(a2d a2dVar) {
    }

    @Override
    public final void c(long j) {
    }

    @Override
    public final void j0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override
    public final void v(float f, float f2) {
    }

    public ci3(Object obj) {
        this.a = obj;
    }

    public ci3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        ma7.C(bundle);
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
