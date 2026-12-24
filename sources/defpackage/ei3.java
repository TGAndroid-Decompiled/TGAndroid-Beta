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
public final class ei3 implements wt3, iv8, lo9, s0d, bl6, ew5, y1d, bb4, cha, sn2, h3d, jf1, od1, zwa {
    public Object a;

    public ei3(byte b) {
        switch (b) {
            case 8:
                this.a = new z05(5, 1.0f, false, (byte) 0);
                return;
            case 14:
                this.a = new ye8(10);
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
    public final pf1 A() {
        xub xubVar = (xub) this.a;
        xubVar.V1 = true;
        return xubVar.Y();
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
    public final void B0(jb4 jb4Var) {
        ((xub) this.a).v0(jb4Var);
    }

    @Override
    public final boolean C0() {
        return true;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void D0(int i, int i2) {
        ((j65) this.a).u1.q(i + 1, i2);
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
    public final pf1 F() {
        td8 td8Var = ((xub) this.a).v0;
        for (int i = 0; i < td8Var.getChildCount(); i++) {
            if (td8Var.getChildAt(i) instanceof pf1) {
                return (pf1) td8Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void G() {
        ((ft8) this.a).n0(null, true);
    }

    public final float G0(tq4 tq4Var, tq4 tq4Var2) {
        int i = (int) tq4Var.b;
        int i2 = (int) tq4Var2.b;
        float Y0 = Y0((int) tq4Var.a, i, (int) tq4Var2.a, i2);
        float Y02 = Y0((int) tq4Var2.a, i2, (int) tq4Var.a, i);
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
            w96 w96Var = (w96) this.a;
            ca6 ca6Var = new ca6(stringWriter, w96Var.a, w96Var.b, w96Var.c, w96Var.d);
            ca6Var.h(obj);
            ca6Var.j();
            ca6Var.b.flush();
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
                throw r28.a();
            }
            throw r28.a();
        }
        throw r28.a();
    }

    public final void J0(int i, long j) {
        wz6 wz6Var = (wz6) this.a;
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
                                                                        wz6Var.h(i);
                                                                        wz6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    wz6Var.h(i);
                                                                    wz6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                wz6Var.h(i);
                                                                wz6Var.B.f = 3;
                                                                return;
                                                            }
                                                            wz6Var.h(i);
                                                            wz6Var.B.f = 1;
                                                            return;
                                                        }
                                                        wz6Var.h(i);
                                                        wz6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        sz6 k = wz6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        wz6Var.X = wz6Var.p(j);
                                                        return;
                                                    case 159:
                                                        wz6Var.h(i);
                                                        wz6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        wz6Var.h(i);
                                                        wz6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!wz6Var.C) {
                                                            wz6Var.g(i);
                                                            wz6Var.H = wz6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        wz6Var.h(i);
                                                        wz6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        wz6Var.h(i);
                                                        wz6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        wz6Var.T = wz6Var.p(j);
                                                        return;
                                                    case 238:
                                                        wz6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!wz6Var.C) {
                                                            wz6Var.g(i);
                                                            wz6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        wz6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        wz6Var.h(i);
                                                        wz6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw bf8.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw bf8.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw bf8.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw bf8.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw bf8.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        wz6Var.E = j + wz6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        wz6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        wz6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                wz6Var.B.z = 1;
                                                                return;
                                                            }
                                                            wz6Var.B.z = 2;
                                                            return;
                                                        }
                                                        wz6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        wz6Var.h(i);
                                                        wz6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        wz6Var.h(i);
                                                        wz6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        wz6Var.h(i);
                                                        wz6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        wz6Var.h(i);
                                                        vz6 vz6Var = wz6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        vz6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        wz6Var.h(i);
                                                        wz6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        wz6Var.h(i);
                                                        wz6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        wz6Var.h(i);
                                                        wz6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        wz6Var.h(i);
                                                        wz6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        wz6Var.h(i);
                                                        wz6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        wz6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        wz6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        wz6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                wz6Var.B.u = 2;
                                                                return;
                                                            }
                                                            wz6Var.B.u = 1;
                                                            return;
                                                        }
                                                        wz6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        wz6Var.h(i);
                                                        wz6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        wz6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                wz6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        wz6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                wz6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                wz6Var.h(i);
                                                                int j2 = tq2.j((int) j);
                                                                if (j2 != -1) {
                                                                    wz6Var.B.B = j2;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                wz6Var.h(i);
                                                                int i6 = tq2.i((int) j);
                                                                if (i6 != -1) {
                                                                    wz6Var.B.A = i6;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                wz6Var.h(i);
                                                                wz6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                wz6Var.h(i);
                                                                wz6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            wz6Var.h(i);
                                            wz6Var.B.e = j;
                                            return;
                                        }
                                        wz6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw bf8.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw bf8.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!wz6Var.C) {
                                wz6Var.g(i);
                                if (wz6Var.J == -1) {
                                    wz6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!wz6Var.C) {
                            wz6Var.g(i);
                            if (wz6Var.K == -1) {
                                wz6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    wz6Var.k(i).c = j;
                    return;
                }
                wz6Var.k(i).b = j;
                return;
            }
            wz6Var.k(i).e = j;
            return;
        }
        wz6Var.h(i);
        vz6 vz6Var2 = wz6Var.B;
        if (j == 1) {
            z = true;
        }
        vz6Var2.b0 = z;
    }

    @Override
    public final long K() {
        ivb ivbVar = ((xub) this.a).M1;
        if (ivbVar != null) {
            return ivbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void K0(bw7 bw7Var) {
        wh8 wh8Var = (wh8) this.a;
        if (!TextUtils.isEmpty(bw7Var.b)) {
            wh8Var.c0[0].setText(bw7Var.b);
        }
        if (!TextUtils.isEmpty(bw7Var.d)) {
            wh8Var.c0[1].setText(bw7Var.d);
        }
        if (!TextUtils.isEmpty(bw7Var.c)) {
            wh8Var.c0[2].setText(bw7Var.c);
        }
        int i = bw7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    wh8Var.x = "female";
                    wh8Var.c0[4].setText(xo6.M0(2131747131, null));
                }
            } else {
                wh8Var.x = "male";
                wh8Var.c0[4].setText(xo6.M0(2131747070, null));
            }
        }
        if (!TextUtils.isEmpty(bw7Var.m)) {
            String str = bw7Var.m;
            wh8Var.s = str;
            String str2 = (String) wh8Var.c1.get(str);
            if (str2 != null) {
                wh8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(bw7Var.l)) {
            String str3 = bw7Var.l;
            wh8Var.w = str3;
            String str4 = (String) wh8Var.c1.get(str3);
            if (str4 != null) {
                wh8Var.c0[6].setText(str4);
            }
        }
        int i2 = bw7Var.k;
        if (i2 > 0 && bw7Var.j > 0 && bw7Var.i > 0) {
            wh8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(bw7Var.j), Integer.valueOf(bw7Var.i)));
        }
    }

    @Override
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    public final void L0() {
        ((gy4) this.a).d.R();
    }

    @Override
    public final void M(int i, int i2) {
        ((j65) this.a).u1.p(i + 1, i2);
    }

    public final void M0(su6 su6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        dv6 dv6Var = (dv6) this.a;
        boolean z5 = true;
        dv6Var.R = true;
        ev6 ev6Var = dv6Var.m0;
        ev6Var.N = false;
        ev6Var.R1(0, false);
        if (cn.P1()) {
            if (ev6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ev6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && ev6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && ev6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            bv6 bv6Var = dv6Var.a;
            if (bv6Var != null && "888".equals(bv6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (ev6Var.w) {
                ev6Var.r.clear();
                if (!z) {
                    ev6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    ev6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    ev6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    ev6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ev6Var.r.isEmpty()) {
                    SharedPreferences f1 = pq7.f1();
                    if (!f1.getBoolean("firstlogin", true) && !ev6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ev6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ev6Var.getParentActivity().requestPermissions((String[]) ev6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                    f1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
                    alertDialog$Builder.j(xo6.M0(2131751694, "Continue"), null);
                    int i2 = 2131623958;
                    ef efVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        efVar.X = xo6.M0(2131754227, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        efVar.X = xo6.M0(2131754228, "AllowReadCall");
                        i2 = 2131624083;
                    } else {
                        efVar.X = xo6.M0(2131754226, "AllowReadCallLog");
                    }
                    int i3 = l8c.F5;
                    alertDialog$Builder.l(i2, 46, l8c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ev6Var.h = ev6Var.showDialog(efVar);
                    dv6Var.R = true;
                    return;
                }
            }
            z5 = true;
        }
        cv6 cv6Var = new cv6((byte) 0, this, su6Var);
        int i4 = su6.J;
        su6Var.h.b.a(z5, z5);
        cn.h3(cv6Var, 400L);
    }

    @Override
    public final boolean N() {
        return false;
    }

    public final void N0(j97 j97Var, o87 o87Var, ArrayList arrayList) {
        vb5 vb5Var = (vb5) this.a;
        if (j97Var == vb5Var.y && o87Var != null) {
            s97 s97Var = vb5Var.x.a;
            String d = o87Var.d();
            t97 t97Var = new t97(s97Var, d, vb5Var.b(s97Var, d), false);
            t97Var.i(o87Var);
            if (vb5Var.d != t97Var) {
                vb5Var.h(vb5Var, t97Var, vb5Var.y, 3, vb5Var.x, arrayList);
                vb5Var.x = null;
                vb5Var.y = null;
            }
        } else if (j97Var == vb5Var.e) {
            if (o87Var != null) {
                vb5Var.n(vb5Var.d, o87Var);
            }
            vb5Var.d.n(arrayList);
        }
    }

    public final defpackage.qt7 P0(defpackage.xg3 r17, defpackage.fy5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei3.P0(xg3, fy5, int):qt7");
    }

    @Override
    public final View Q() {
        return ((n24) this.a).M1;
    }

    public final void Q0(String str, Bitmap bitmap) {
        ru ruVar = MediaMetadataCompat.d;
        if (ruVar.containsKey(str) && ((Integer) ruVar.get(str)).intValue() != 2) {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a Bitmap"));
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
            wo6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void S0(String str, String str2) {
        ru ruVar = MediaMetadataCompat.d;
        if (ruVar.containsKey(str) && ((Integer) ruVar.get(str)).intValue() != 1) {
            wo6.j(yz6.m("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final int T() {
        return 0;
    }

    public final void T0() {
        dw8 dw8Var = (dw8) this.a;
        dw8Var.getClass();
        try {
            y8e y8eVar = (y8e) dw8Var.b;
            Parcel R = y8eVar.R();
            int i = j9e.a;
            R.writeInt(0);
            y8eVar.V(R, 2);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void U0() {
        dw8 dw8Var = (dw8) this.a;
        dw8Var.getClass();
        try {
            y8e y8eVar = (y8e) dw8Var.b;
            Parcel R = y8eVar.R();
            int i = j9e.a;
            R.writeInt(0);
            y8eVar.V(R, 3);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override
    public final FrameLayout V() {
        return (xub) this.a;
    }

    public final void V0() {
        dw8 dw8Var = (dw8) this.a;
        dw8Var.getClass();
        try {
            y8e y8eVar = (y8e) dw8Var.b;
            Parcel R = y8eVar.R();
            int i = j9e.a;
            R.writeInt(0);
            y8eVar.V(R, 1);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override
    public final void W0(int i, int i2) {
        ((j65) this.a).u1.n(i + 1, i2, null);
    }

    @Override
    public final long X() {
        bsb bsbVar = ((xub) this.a).R1;
        if (bsbVar == null) {
            return 0L;
        }
        return bsbVar.a0 * ((float) bsbVar.h0);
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
        ei3 ei3Var;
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
                    ei3Var = this;
                } else {
                    z2 = false;
                    ei3Var = this;
                    i13 = abs;
                }
                if (z2 == ((mm0) ei3Var.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return phf.b(i18, i19, i5, i6);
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
            return phf.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final int Y() {
        return ((n24) this.a).N1;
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
        wz6 wz6Var = (wz6) this.a;
        wz6Var.q0.getClass();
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
                                                if (i == 183 && !wz6Var.C) {
                                                    wz6Var.g(i);
                                                    wz6Var.I = -1;
                                                    wz6Var.J = -1L;
                                                    wz6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            wz6Var.A = obj;
                                            return;
                                        } else if (wz6Var.P != -1 && !wz6Var.S) {
                                            wz6Var.Q = true;
                                            return;
                                        } else {
                                            wz6Var.m();
                                            return;
                                        }
                                    } else if (!wz6Var.C) {
                                        wz6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = wz6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw bf8.a("Multiple Segment elements not supported", null);
                                }
                                wz6Var.u = j;
                                wz6Var.t = j2;
                                return;
                            }
                            wz6Var.h(i);
                            wz6Var.B.j = true;
                            return;
                        }
                        wz6Var.D = -1;
                        wz6Var.E = -1L;
                        return;
                    } else if (!wz6Var.C) {
                        wz6Var.g(i);
                        wz6Var.H = -9223372036854775807L;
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
                wz6Var.B = obj2;
                obj2.a = wz6Var.y;
                return;
            }
            wz6Var.f0 = false;
            wz6Var.g0 = 0L;
            return;
        }
        wz6Var.k(i).h = null;
        wz6Var.k(i).i = null;
    }

    @Override
    public final void a() {
        kmd kmdVar = ((n24) this.a).l1;
        if (kmdVar != null && kmdVar.x) {
            kmdVar.a.f0();
            kmdVar.n();
            kmdVar.j0.d(true, true);
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void a1(int i, String str) {
        wz6 wz6Var = (wz6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            wz6Var.h(i);
                            wz6Var.B.c0 = str;
                            return;
                        }
                        wz6Var.h(i);
                        wz6Var.B.b = str;
                        return;
                    }
                    wz6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw bf8.a("DocType " + str + " not supported", null);
                } else {
                    wz6Var.y = str.equals("webm");
                    return;
                }
            }
            wz6Var.h(i);
            wz6Var.B.c = str;
            return;
        }
        wz6Var.k(i).h = str;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    public final void b1(av5 av5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((tmd) this.a).c) {
            }
            throw new ja8(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), av5Var);
        }
    }

    @Override
    public final ex8 c0() {
        return null;
    }

    public final void d(int r23, int r24, defpackage.xg3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei3.d(int, int, xg3):void");
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void e() {
        ((xp4) this.a).m0.finish();
    }

    @Override
    public final boolean e0(float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        View view = null;
        uw6Var.S = null;
        int childCount = uw6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = uw6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !uw6Var.T.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean mo4f(float f, float f2, int i, View view) {
        xp4 xp4Var = (xp4) this.a;
        if (view instanceof aya) {
            xp4Var.f(((aya) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof dya) {
            xp4Var.f(((dya) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof wxa) {
            xp4Var.f(((wxa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof t13) {
            xp4Var.f(((t13) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof cm3) {
                if (!xp4Var.s0.r()) {
                    cm3 cm3Var = (cm3) view;
                    if (cm3Var.W(f)) {
                        xp4Var.m0.K(cm3Var);
                        return true;
                    }
                }
                xp4Var.f(((cm3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void g0() {
        c17 c17Var = (c17) this.a;
        if (c17Var.y1 != null) {
            c17Var.Y0(0, 1);
        }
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
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        uw6Var.m(false, true, f);
        cn.h3(uw6Var.L, 450L);
        View view2 = uw6Var.S;
        if (view2 != null) {
            view2.performClick();
        }
        uw6Var.S = null;
        uw6Var.invalidate();
        uw6Var.U.a(false, true);
    }

    @Override
    public final void h0() {
        n24 n24Var = (n24) this.a;
        n24Var.L1 = null;
        n24Var.A0();
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        cn.r(uw6Var.L);
        uw6.k(uw6Var);
        uw6Var.m(true, false, f);
        uw6Var.invalidate();
        uw6Var.U.a(true, true);
        return true;
    }

    @Override
    public final void invalidate() {
        ((su4) this.a).p.invalidate();
    }

    @Override
    public final void j(float f) {
        ((xp4) this.a).m0.r(f);
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final long k0() {
        bsb bsbVar = ((xub) this.a).R1;
        if (bsbVar == null) {
            return 0L;
        }
        return bsbVar.Z * ((float) bsbVar.h0);
    }

    @Override
    public final void l0(j3d j3dVar) {
        c17 c17Var = (c17) this.a;
        c17Var.Q0 = c17Var.e(j3dVar, j3dVar.a, false, 7001);
    }

    @Override
    public final void m0() {
        ee4 ee4Var = ((c17) this.a).b0;
        if (ee4Var != null) {
            ee4Var.a();
        }
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        ul6 ul6Var = (ul6) this.a;
        wl6 wl6Var = ul6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != ol6.c()) {
            ol6.g = qhf.b(round, 0, 100);
            ol6.k();
            ol6.d(false);
            wl6Var.k0();
            ArrayList arrayList = wl6Var.s;
            if (arrayList.isEmpty()) {
                wl6Var.j0();
            } else if (arrayList.size() >= 2) {
                if (ol6.c() <= 0) {
                    a0 = xo6.M0(2131748507, null);
                } else if (ol6.c() >= 100) {
                    a0 = xo6.M0(2131748506, null);
                } else {
                    a0 = xo6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(ol6.c())));
                }
                arrayList.set(1, new ql6(2, 0, 0, 0, a0));
                wl6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ul6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void n0() {
        ((n24) this.a).B0();
    }

    @Override
    public final void o(boolean z) {
        ivb ivbVar = ((xub) this.a).M1;
        if (ivbVar != null) {
            ivbVar.x(-8713, z);
        }
    }

    @Override
    public final void o0(pf1 pf1Var) {
        ((xub) this.a).U(pf1Var);
    }

    @Override
    public final void onFirstFrameRendered() {
        c17 c17Var = (c17) this.a;
        Surface surface = c17Var.y1;
        if (surface != null) {
            c17Var.f1.D(surface);
            c17Var.B1 = true;
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final int p0() {
        return ((n24) this.a).O1;
    }

    @Override
    public final void q(View view, float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        uw6Var.m(false, true, f);
        cn.h3(uw6Var.L, 450L);
        uw6Var.S = null;
        uw6Var.invalidate();
        uw6Var.U.a(false, true);
    }

    @Override
    public final boolean q0() {
        ((jn8) this.a).C0();
        return true;
    }

    @Override
    public final void r0(View view, float f, float f2) {
        uw6 uw6Var = (uw6) this.a;
        uw6.n(view, f, f2);
        uw6Var.m(false, false, f);
        uw6Var.invalidate();
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final p6a s0() {
        return null;
    }

    @Override
    public final FrameLayout t() {
        return ((xub) this.a).s1;
    }

    @Override
    public final float t0() {
        return 0.0f;
    }

    @Override
    public final h8c u() {
        return ((xub) this.a).m1;
    }

    @Override
    public final jb4 v0() {
        return ((ft8) this.a).w0;
    }

    @Override
    public final String w0() {
        return null;
    }

    @Override
    public final void x(int i, int i2) {
        ((j65) this.a).u1.j(i + 1, i2 + 1);
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final boolean y() {
        n24 n24Var = (n24) this.a;
        if (n24Var.M1 == n24Var.k1 && n24Var.w1 && "inapp".equals(pq7.v1(n24Var.a).r4.X0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void y0(long j) {
        ae4 ae4Var;
        ivb ivbVar = ((xub) this.a).M1;
        if (ivbVar != null) {
            m2d m2dVar = ivbVar.e;
            if (m2dVar != null && ((ae4Var = m2dVar.d) == null || !ae4Var.c0())) {
                return;
            }
            ivbVar.m(j);
        }
    }

    @Override
    public final boolean z(boolean z, float f, lha lhaVar) {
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
    public final void S(mv8 mv8Var) {
    }

    @Override
    public final void Z(float f) {
    }

    @Override
    public final void b(l3d l3dVar) {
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

    public ei3(Object obj) {
        this.a = obj;
    }

    public ei3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        bb7.C(bundle);
    }

    @Override
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
