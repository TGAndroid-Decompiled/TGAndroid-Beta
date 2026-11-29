package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ci4 implements cma, iz8, r9, nl5, tga, ea8, oz7, m1a, jk2, fjc, hu3, pz2, ox8, e54, lg8, h53, rb8, shc, y21, gvb, o7, jp5 {
    public static ci4 c;
    public static ci4 d;
    public final byte a;
    public Object b;

    public ci4(String str, Charset charset) {
        int i;
        int i2;
        this.a = (byte) 18;
        gu3 gu3Var = new gu3(str, charset);
        CharsetEncoder[] charsetEncoderArr = gu3Var.a;
        int i3 = 0;
        int i4 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i3 < ((int[]) this.b).length) {
                char charAt = str.charAt(i3);
                int[] iArr = (int[]) this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i3] = charAt;
                i3++;
            }
            return;
        }
        int length = str.length();
        ii7[][] ii7VarArr = (ii7[][]) Array.newInstance(ii7.class, length + 1, charsetEncoderArr.length);
        F(str, gu3Var, ii7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                ii7 ii7Var = ii7VarArr[i5][i6];
                if (ii7Var != null && i5 < length) {
                    F(str, gu3Var, ii7VarArr, i5, ii7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                ii7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            ii7 ii7Var2 = ii7VarArr[length][i9];
            if (ii7Var2 != null && (i2 = ii7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            ii7 ii7Var3 = ii7VarArr[length][i4];
            while (ii7Var3 != null) {
                ii7 ii7Var4 = ii7Var3.c;
                int i10 = ii7Var3.b;
                char c2 = ii7Var3.a;
                if (c2 == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (ii7Var4 == null) {
                    i = 0;
                } else {
                    i = ii7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(jl1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                ii7Var3 = ii7Var4;
            }
            int size = arrayList.size();
            int[] iArr2 = new int[size];
            while (i3 < size) {
                iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
                i3++;
            }
            this.b = iArr2;
            return;
        }
        okb.g(te4.y("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void F(String str, gu3 gu3Var, ii7[][] ii7VarArr, int i, ii7 ii7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = gu3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = gu3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                ii7 ii7Var2 = new ii7(charAt, gu3Var, i2, ii7Var);
                ii7[] ii7VarArr2 = ii7VarArr[i + 1];
                ii7 ii7Var3 = ii7VarArr2[i2];
                if (ii7Var3 == null || ii7Var3.d > ii7Var2.d) {
                    ii7VarArr2[i2] = ii7Var2;
                }
            }
            i2++;
        }
    }

    public static ci4 K(boolean z) {
        if (z) {
            ci4 ci4Var = d;
            if (ci4Var == null) {
                Point point = hm.q;
                ci4 ci4Var2 = new ci4("pip_round_", point.x, point.y);
                d = ci4Var2;
                return ci4Var2;
            }
            return ci4Var;
        }
        ci4 ci4Var3 = c;
        if (ci4Var3 == null) {
            Point point2 = hm.q;
            ci4 ci4Var4 = new ci4("pip_floating_", point2.x, point2.y);
            c = ci4Var4;
            return ci4Var4;
        }
        return ci4Var3;
    }

    @Override
    public final void A(float f) {
        re8 re8Var = (re8) this.b;
        j98.e(re8Var.F1).k(String.valueOf(v11.a.indexOf(re8Var.M0.getCurrentBrush())), f);
        ijb ijbVar = re8Var.A1;
        ijbVar.c = f;
        re8Var.u0(ijbVar, null);
    }

    @Override
    public final boolean B() {
        if (hm.C3()) {
            ((db5) this.b).d1().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void B0(float f, int i) {
        ArrayList arrayList;
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar != null && (arrayList = zabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zab) ap8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void C(long j, boolean z) {
        ap8 ap8Var = (ap8) this.b;
        if (!z) {
            ap8Var.m(j);
            return;
        }
        mic micVar = ap8Var.e;
        if (micVar != null) {
            micVar.p0(j, true);
        } else if (ap8Var.i()) {
            ap8Var.F.m(j, true);
        } else {
            mic micVar2 = ap8Var.E;
            if (micVar2 != null) {
                micVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void D(z21 z21Var, j21 j21Var, k21 k21Var, gx gxVar) {
        ((hg8) this.b).g(false, j21Var, k21Var, gxVar);
    }

    @Override
    public final void D1(View view, float f, float f2) {
        hl6 hl6Var = (hl6) this.b;
        hl6.n(view, f, f2);
        hl6Var.m(false, false, f);
        hl6Var.invalidate();
    }

    @Override
    public final void E(mz2 mz2Var) {
        xn7 xn7Var = (xn7) this.b;
        xn7Var.x1 = true;
        String str = mz2Var.c;
        xn7Var.H1.setText(str);
        xn7Var.H0(str, mz2Var);
        xn7Var.x1 = false;
        hm.d3(new c97(this, (byte) 9), 300L);
        xn7Var.J1.requestFocus();
        wn7 wn7Var = xn7Var.J1;
        wn7Var.setSelection(wn7Var.length());
    }

    @Override
    public final void E1(float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.E = f;
        zabVar.j = true;
        ap8Var.w(true);
    }

    @Override
    public final void F0(boolean z) {
        ((ta8) this.b).c.setAspectLock(z);
    }

    @Override
    public final m54 H() {
        return ((wdb) this.b).z0;
    }

    @Override
    public final void H0(float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.P = f;
        ap8Var.b();
    }

    public final void J(int r23, int r24, defpackage.kc3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci4.J(int, int, kc3):void");
    }

    @Override
    public final void L() {
        RectF rectF = ProfileActivity.e7;
        ex9.d(new tl8((ProfileActivity) this.b, (byte) 3));
    }

    public final lq6 M(ou4 ou4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        gv4 gv4Var = (gv4) sparseArray.get(ou4Var.a);
        if (gv4Var == null) {
            int i = ou4Var.b;
            int i2 = ou4Var.a;
            long j = ou4Var.d;
            String str = ou4Var.e;
            gv4Var = new gv4(ou4Var, new lq6(i, i2, ou4Var.f, ou4Var.g, ou4Var.h, ou4Var.i, j, ou4Var.j, str, ou4Var.c));
            sparseArray.put(i2, gv4Var);
        }
        return gv4Var.b;
    }

    public final void N(int i, long j) {
        un6 un6Var = (un6) this.b;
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
                                                                        un6Var.h(i);
                                                                        un6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    un6Var.h(i);
                                                                    un6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                un6Var.h(i);
                                                                un6Var.B.f = 3;
                                                                return;
                                                            }
                                                            un6Var.h(i);
                                                            un6Var.B.f = 1;
                                                            return;
                                                        }
                                                        un6Var.h(i);
                                                        un6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        qn6 k = un6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        un6Var.X = un6Var.p(j);
                                                        return;
                                                    case 159:
                                                        un6Var.h(i);
                                                        un6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        un6Var.h(i);
                                                        un6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!un6Var.C) {
                                                            un6Var.g(i);
                                                            un6Var.H = un6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        un6Var.h(i);
                                                        un6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        un6Var.h(i);
                                                        un6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        un6Var.T = un6Var.p(j);
                                                        return;
                                                    case 238:
                                                        un6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!un6Var.C) {
                                                            un6Var.g(i);
                                                            un6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        un6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        un6Var.h(i);
                                                        un6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw q08.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw q08.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw q08.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw q08.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw q08.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        un6Var.E = j + un6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        un6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        un6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                un6Var.B.z = 1;
                                                                return;
                                                            }
                                                            un6Var.B.z = 2;
                                                            return;
                                                        }
                                                        un6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        un6Var.h(i);
                                                        un6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        un6Var.h(i);
                                                        un6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        un6Var.h(i);
                                                        un6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        un6Var.h(i);
                                                        tn6 tn6Var = un6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        tn6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        un6Var.h(i);
                                                        un6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        un6Var.h(i);
                                                        un6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        un6Var.h(i);
                                                        un6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        un6Var.h(i);
                                                        un6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        un6Var.h(i);
                                                        un6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        un6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        un6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        un6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                un6Var.B.u = 2;
                                                                return;
                                                            }
                                                            un6Var.B.u = 1;
                                                            return;
                                                        }
                                                        un6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        un6Var.h(i);
                                                        un6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        un6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                un6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        un6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                un6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                un6Var.h(i);
                                                                int g = in2.g((int) j);
                                                                if (g != -1) {
                                                                    un6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                un6Var.h(i);
                                                                int f = in2.f((int) j);
                                                                if (f != -1) {
                                                                    un6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                un6Var.h(i);
                                                                un6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                un6Var.h(i);
                                                                un6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            un6Var.h(i);
                                            un6Var.B.e = j;
                                            return;
                                        }
                                        un6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw q08.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw q08.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!un6Var.C) {
                                un6Var.g(i);
                                if (un6Var.J == -1) {
                                    un6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!un6Var.C) {
                            un6Var.g(i);
                            if (un6Var.K == -1) {
                                un6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    un6Var.k(i).c = j;
                    return;
                }
                un6Var.k(i).b = j;
                return;
            }
            un6Var.k(i).e = j;
            return;
        }
        un6Var.h(i);
        tn6 tn6Var2 = un6Var.B;
        if (j == 1) {
            z = true;
        }
        tn6Var2.b0 = z;
    }

    public final ou4 O(lq6 lq6Var) {
        gv4 gv4Var = (gv4) ((SparseArray) this.b).get(lq6Var.C);
        if (gv4Var != null && gv4Var.b == lq6Var) {
            return gv4Var.a;
        }
        return null;
    }

    @Override
    public final void O1(float f, int i) {
        ArrayList arrayList;
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar != null && (arrayList = zabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zab) ap8Var.d.T.get(i)).W = f;
        }
    }

    public final void P(gj6 gj6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        qj6 qj6Var = (qj6) this.b;
        boolean z5 = true;
        qj6Var.O = true;
        rj6 rj6Var = qj6Var.h0;
        rj6Var.K = false;
        rj6Var.B1(0, false);
        if (hm.L1()) {
            if (rj6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (rj6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && rj6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && rj6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            oj6 oj6Var = qj6Var.a;
            if (oj6Var != null && "888".equals(oj6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (rj6Var.w) {
                rj6Var.r.clear();
                if (!z) {
                    rj6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    rj6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    rj6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    rj6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!rj6Var.r.isEmpty()) {
                    SharedPreferences f1 = ye7.f1();
                    if (!f1.getBoolean("firstlogin", true) && !rj6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !rj6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            rj6Var.getParentActivity().requestPermissions((String[]) rj6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    }
                    f1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                    alertDialog$Builder.j(nd6.M0(2131751704, "Continue"), null);
                    int i2 = 2131623958;
                    ie ieVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        ieVar.U = nd6.M0(2131754235, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        ieVar.U = nd6.M0(2131754236, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        ieVar.U = nd6.M0(2131754234, "AllowReadCallLog");
                    }
                    int i3 = brb.L5;
                    alertDialog$Builder.l(i2, 46, brb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    rj6Var.h = rj6Var.showDialog(ieVar);
                    qj6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        pj6 pj6Var = new pj6((byte) 0, this, gj6Var);
        int i4 = gj6.G;
        gj6Var.h.f(z5, z5);
        hm.d3(pj6Var, 400L);
    }

    @Override
    public final void P1(float f) {
        zab zabVar = ((ap8) this.b).d;
        if (zabVar == null) {
            return;
        }
        zabVar.a0 = f;
        zabVar.j = true;
    }

    public final void Q(xx6 xx6Var, cx6 cx6Var, ArrayList arrayList) {
        t15 t15Var = (t15) this.b;
        if (xx6Var == t15Var.y && cx6Var != null) {
            fy6 fy6Var = t15Var.x.a;
            String d2 = cx6Var.d();
            gy6 gy6Var = new gy6(fy6Var, d2, t15Var.b(fy6Var, d2), false);
            gy6Var.i(cx6Var);
            if (t15Var.d != gy6Var) {
                t15Var.h(t15Var, gy6Var, t15Var.y, 3, t15Var.x, arrayList);
                t15Var.x = null;
                t15Var.y = null;
            }
        } else if (xx6Var == t15Var.e) {
            if (cx6Var != null) {
                t15Var.n(t15Var.d, cx6Var);
            }
            t15Var.d.n(arrayList);
        }
    }

    @Override
    public final TextureView R() {
        return null;
    }

    public final void S(String str, Bitmap bitmap) {
        qt qtVar = MediaMetadataCompat.d;
        if (qtVar.containsKey(str) && ((Integer) qtVar.get(str)).intValue() != 2) {
            no5.i(te4.y("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void S0(boolean z) {
        sa8 sa8Var = ((ta8) this.b).a;
        if (sa8Var != null) {
            ((dd8) sa8Var).b(z);
        }
    }

    @Override
    public final void S1() {
        ((ap8) this.b).p(null);
    }

    public final void T(long j) {
        qt qtVar = MediaMetadataCompat.d;
        if (qtVar.containsKey("android.media.metadata.DURATION") && ((Integer) qtVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            no5.i("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void U(String str, String str2) {
        qt qtVar = MediaMetadataCompat.d;
        if (qtVar.containsKey(str) && ((Integer) qtVar.get(str)).intValue() != 1) {
            no5.i(te4.y("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final void V() {
        ap8 ap8Var = (ap8) this.b;
        ap8Var.s(null, null, true);
        seb sebVar = ((heb) ap8Var).D0;
        heb hebVar = sebVar.Y0;
        if (hebVar != null) {
            hebVar.s(null, null, true);
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            wdbVar.n0();
        }
        ieb iebVar = sebVar.d1;
        if (iebVar != null) {
            iebVar.setHasRoundVideo(false);
        }
        zab zabVar = sebVar.L1;
        if (zabVar != null) {
            File file = zabVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                zabVar = sebVar.L1;
                zabVar.o0 = null;
            }
            if (zabVar.p0 != null) {
                try {
                    new File(sebVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                sebVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final boolean V0(float f, float f2) {
        hl6 hl6Var = (hl6) this.b;
        View view = null;
        hl6Var.P = null;
        int childCount = hl6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = hl6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !hl6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    public final void W(long j, int i, long j2) {
        un6 un6Var = (un6) this.b;
        un6Var.q0.getClass();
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
                                                if (i == 183 && !un6Var.C) {
                                                    un6Var.g(i);
                                                    un6Var.I = -1;
                                                    un6Var.J = -1L;
                                                    un6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            un6Var.A = obj;
                                            return;
                                        } else if (un6Var.P != -1 && !un6Var.S) {
                                            un6Var.Q = true;
                                            return;
                                        } else {
                                            un6Var.m();
                                            return;
                                        }
                                    } else if (!un6Var.C) {
                                        un6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = un6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw q08.a("Multiple Segment elements not supported", null);
                                }
                                un6Var.u = j;
                                un6Var.t = j2;
                                return;
                            }
                            un6Var.h(i);
                            un6Var.B.j = true;
                            return;
                        }
                        un6Var.D = -1;
                        un6Var.E = -1L;
                        return;
                    } else if (!un6Var.C) {
                        un6Var.g(i);
                        un6Var.H = -9223372036854775807L;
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
                un6Var.B = obj2;
                obj2.a = un6Var.y;
                return;
            }
            un6Var.f0 = false;
            un6Var.g0 = 0L;
            return;
        }
        un6Var.k(i).h = null;
        un6Var.k(i).i = null;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        hl6 hl6Var = (hl6) this.b;
        hl6.n(view, f, f2);
        hm.r(hl6Var.I);
        hl6.k(hl6Var);
        hl6Var.m(true, false, f);
        hl6Var.invalidate();
        hl6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void X(boolean z, float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar != null) {
            zabVar.Z = f;
            zabVar.j = true;
            mic micVar = ap8Var.e;
            if (micVar != null && micVar.U() != -9223372036854775807L) {
                ap8Var.m(f * ((float) ap8Var.e.U()));
            }
        }
    }

    public final void Y(int i, String str) {
        un6 un6Var = (un6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            un6Var.h(i);
                            un6Var.B.c0 = str;
                            return;
                        }
                        un6Var.h(i);
                        un6Var.B.b = str;
                        return;
                    }
                    un6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw q08.a("DocType " + str + " not supported", null);
                } else {
                    un6Var.y = str.equals("webm");
                    return;
                }
            }
            un6Var.h(i);
            un6Var.B.c = str;
            return;
        }
        un6Var.k(i).h = str;
    }

    @Override
    public final void Y0() {
        sa8 sa8Var = ((ta8) this.b).a;
        if (sa8Var != null) {
            PhotoViewer photoViewer = ((dd8) sa8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final boolean Y1() {
        return true;
    }

    public final void Z(nv4 nv4Var, fv4 fv4Var) {
        boolean z;
        ou4 ou4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            gv4 gv4Var = (gv4) ((SparseArray) this.b).valueAt(size);
            ou4 ou4Var2 = gv4Var.a;
            ou4 b = nv4Var.b(ou4Var2.a, ou4Var2.c);
            if (b == null) {
                b = nv4Var.b(gv4Var.a.a, !ou4Var.c);
            }
            if (b == null) {
                if (!fv4Var.a(gv4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (b != gv4Var.a) {
                lq6 lq6Var = gv4Var.b;
                if (TextUtils.equals(lq6Var.I, b.e) && lq6Var.H == b.j && lq6Var.D == b.d) {
                    z = false;
                } else {
                    z = true;
                }
                lq6Var.B = b.b;
                lq6Var.D = b.d;
                lq6Var.I = b.e;
                lq6Var.J = b.f;
                lq6Var.E = b.g;
                lq6Var.F = b.h;
                lq6Var.G = b.i;
                lq6Var.H = b.j;
                if (z) {
                    synchronized (lq6Var) {
                        lq6Var.V = false;
                        lq6Var.W = false;
                        lq6Var.m = 0L;
                        lq6Var.P = 0L;
                        lq6Var.b = b.c;
                    }
                }
                gv4Var.a = b;
            } else {
                continue;
            }
        }
    }

    @Override
    public final void Z1(float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.t0 = f;
        zabVar.j = true;
        ap8Var.y(true);
    }

    @Override
    public final void b() {
        ac8 ac8Var = (ac8) this.b;
        ac8Var.a.c0();
        ac8Var.b.c0();
    }

    @Override
    public final void b0(s67 s67Var) {
        ((cfb) ((x88) this.b).G1).f(false);
    }

    @Override
    public final void b2(int i, long j) {
        ArrayList arrayList;
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar != null && (arrayList = zabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zab) ap8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void c(Object obj) {
        int i;
        Map map = (Map) obj;
        mr4 mr4Var = (mr4) this.b;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((Boolean) arrayList.get(i2)).booleanValue()) {
                i = 0;
            } else {
                i = -1;
            }
            iArr[i2] = i;
        }
        ir4 ir4Var = (ir4) mr4Var.F.pollFirst();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = ir4Var.a;
        if (mr4Var.c.o(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final void c1(long j) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.r0 = j;
        zabVar.j = true;
        ap8Var.y(true);
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (!i(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                et3.g(String.valueOf(i));
                return (char) 0;
            }
            no5.i(te4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        et3.g(String.valueOf(i));
        return (char) 0;
    }

    @Override
    public final void d() {
        wdb wdbVar = (wdb) this.b;
        wdbVar.C0(null, true);
        if (wdbVar.C0) {
            seb sebVar = wdbVar.u2;
            sebVar.d1.f.d();
            sebVar.l0(-1, false, true);
            wdbVar.C0 = false;
        }
        wdbVar.N0(false);
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void e1(boolean z) {
        hs9 hs9Var;
        seb sebVar = ((heb) ((ap8) this.b)).D0;
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            hs9 hs9Var2 = null;
            if (!z) {
                if (wdbVar.getSelectedEntity() instanceof hs9) {
                    sebVar.w1.C0(null, true);
                }
            } else if (!(wdbVar.getSelectedEntity() instanceof hs9)) {
                hz7 hz7Var = sebVar.w1.H0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < hz7Var.getChildCount()) {
                        View childAt = hz7Var.getChildAt(i2);
                        if (childAt instanceof hs9) {
                            hs9Var = (hs9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        hs9Var = null;
                        break;
                    }
                }
                if (hs9Var != null) {
                    wdb wdbVar2 = sebVar.w1;
                    hz7 hz7Var2 = wdbVar2.H0;
                    while (true) {
                        if (i >= hz7Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = hz7Var2.getChildAt(i);
                        if (childAt2 instanceof hs9) {
                            hs9Var2 = (hs9) childAt2;
                            break;
                        }
                        i++;
                    }
                    wdbVar2.C0(hs9Var2, true);
                }
            }
        }
    }

    @Override
    public final void f(int i) {
        rm2 rm2Var = ((ap8) this.b).F;
        if (rm2Var != null) {
            ArrayList arrayList = rm2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qm2 qm2Var = (qm2) obj;
                if (qm2Var.a == i) {
                    qm2Var.b.e(true, 1.0f);
                    rm2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void g(View view, float f, float f2) {
        hl6 hl6Var = (hl6) this.b;
        hl6.n(view, f, f2);
        hl6Var.m(false, true, f);
        hm.d3(hl6Var.I, 450L);
        View view2 = hl6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        hl6Var.P = null;
        hl6Var.invalidate();
        hl6Var.R.a(false, true);
    }

    @Override
    public final void g2(long j) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.D = j;
        zabVar.j = true;
        ap8Var.w(true);
    }

    @Override
    public final float get() {
        re8 re8Var = (re8) this.b;
        v11 currentBrush = re8Var.M0.getCurrentBrush();
        int i = re8Var.F1;
        if (currentBrush == null) {
            return j98.e(i).i;
        }
        return j98.e(i).f(String.valueOf(v11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final int h(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (i(i)) {
                return iArr[i] - 256;
            }
            no5.i(te4.n(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        et3.g(String.valueOf(i));
        return 0;
    }

    @Override
    public final boolean i(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 > 255 && i2 <= 999) {
                    return true;
                }
                return false;
            }
        }
        et3.g(String.valueOf(i));
        return false;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final void j() {
        ((sr7) this.b).a();
    }

    @Override
    public final void k(String str) {
        ((ac8) this.b).m0(str);
    }

    @Override
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override
    public final void m(ArrayList arrayList) {
        ((up5) this.b).e(arrayList, false);
    }

    @Override
    public final void m0(float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.s0 = f;
        zabVar.j = true;
        ap8Var.y(true);
    }

    @Override
    public final void n(s67 s67Var) {
        ((cfb) ((x88) this.b).G1).f(true);
    }

    @Override
    public final void o(boolean z, float f) {
        String a0;
        ma6 ma6Var = (ma6) this.b;
        oa6 oa6Var = ma6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != ga6.c()) {
            ga6.g = owe.b(round, 0, 100);
            ga6.k();
            ga6.d(false);
            oa6Var.d0();
            ArrayList arrayList = oa6Var.s;
            if (arrayList.isEmpty()) {
                oa6Var.c0();
            } else if (arrayList.size() >= 2) {
                if (ga6.c() <= 0) {
                    a0 = nd6.M0(2131748593, null);
                } else if (ga6.c() >= 100) {
                    a0 = nd6.M0(2131748592, null);
                } else {
                    a0 = nd6.a0(null, null, 2131748594, String.format("%d%%", Integer.valueOf(ga6.c())));
                }
                arrayList.set(1, new ia6(2, 0, 0, 0, a0));
                oa6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ma6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void onFirstFrameRendered() {
        ap6 ap6Var = (ap6) this.b;
        Surface surface = ap6Var.v1;
        if (surface != null) {
            ap6Var.c1.q(surface);
            ap6Var.y1 = true;
        }
    }

    @Override
    public final void p(z21 z21Var, j21 j21Var, vs0 vs0Var, z52 z52Var) {
        ((hg8) this.b).g(true, j21Var, vs0Var, z52Var);
    }

    @Override
    public final void p1(float f, int i) {
        ArrayList arrayList;
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar != null && (arrayList = zabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zab) ap8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void q() {
        ap6 ap6Var = (ap6) this.b;
        if (ap6Var.v1 != null) {
            ap6Var.Y0(0, 1);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        hl6 hl6Var = (hl6) this.b;
        hl6.n(view, f, f2);
        hl6Var.m(false, true, f);
        hm.d3(hl6Var.I, 450L);
        hl6Var.P = null;
        hl6Var.invalidate();
        hl6Var.R.a(false, true);
    }

    @Override
    public final void s(float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.u0 = f;
        zabVar.j = true;
        ap8Var.b();
    }

    @Override
    public final void s1(float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.F = f;
        zabVar.j = true;
        ap8Var.w(true);
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= ((int[]) this.b).length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!i(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    no5.i(te4.n(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        et3.g(String.valueOf(i));
        return null;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        pv8 pv8Var = ((sv8) this.b).h.H0;
        if (pv8Var != null) {
            pv8Var.d();
        }
    }

    @Override
    public final void t0() {
        sa8 sa8Var = ((ta8) this.b).a;
        if (sa8Var != null) {
            ((dd8) sa8Var).a.f0.invalidate();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (i(i)) {
                        sb.append("ECI(");
                        sb.append(h(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((up5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void v() {
        z74 z74Var = ((ap6) this.b).Y;
        if (z74Var != null) {
            z74Var.a();
        }
    }

    @Override
    public final void v0(boolean z) {
        ap8 ap8Var = (ap8) this.b;
        if (ap8Var.i()) {
            ap8Var.F.getClass();
        }
        ap8Var.x(-4, z);
    }

    @Override
    public final void y(float f) {
        ap8 ap8Var = (ap8) this.b;
        zab zabVar = ap8Var.d;
        if (zabVar == null) {
            return;
        }
        zabVar.G = f;
        zabVar.j = true;
        ap8Var.b();
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void a(ijc ijcVar) {
    }

    @Override
    public final void e(bs7 bs7Var) {
    }

    @Override
    public final Object mo4get() {
        oj4 oj4Var = (oj4) ((a54) this.b).b;
        oj4Var.getClass();
        oca ocaVar = oca.a;
        return oca.a(oj4Var);
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    public ci4(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                return;
            case 16:
                this.b = new Bundle();
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public ci4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ci4(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 16;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        oz6.C(bundle);
    }

    public ci4(String str, int i, int i2) {
        this.a = (byte) 2;
        this.b = a.b.getSharedPreferences(b10.h(i, i2, str, "_"), 0);
    }
}
