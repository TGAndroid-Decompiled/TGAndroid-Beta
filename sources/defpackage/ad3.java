package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;
public final class ad3 implements qx7, t39, bj4, vq4, t9, eo5, gla, ke8, u39, s38, w5a, wk2, coc, gv3, l03, oh9, xf8, d2a {
    public final byte a;
    public Object b;

    public ad3(String str, Charset charset) {
        int i;
        int i2;
        this.a = (byte) 24;
        fv3 fv3Var = new fv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = fv3Var.a;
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
        bl7[][] bl7VarArr = (bl7[][]) Array.newInstance(bl7.class, length + 1, charsetEncoderArr.length);
        G(str, fv3Var, bl7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                bl7 bl7Var = bl7VarArr[i5][i6];
                if (bl7Var != null && i5 < length) {
                    G(str, fv3Var, bl7VarArr, i5, bl7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                bl7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            bl7 bl7Var2 = bl7VarArr[length][i9];
            if (bl7Var2 != null && (i2 = bl7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            bl7 bl7Var3 = bl7VarArr[length][i4];
            while (bl7Var3 != null) {
                bl7 bl7Var4 = bl7Var3.c;
                int i10 = bl7Var3.b;
                char c = bl7Var3.a;
                if (c == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (bl7Var4 == null) {
                    i = 0;
                } else {
                    i = bl7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(ql1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                bl7Var3 = bl7Var4;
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
        fpb.c(xg4.y("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void G(String str, fv3 fv3Var, bl7[][] bl7VarArr, int i, bl7 bl7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = fv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = fv3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                bl7 bl7Var2 = new bl7(charAt, fv3Var, i2, bl7Var);
                bl7[] bl7VarArr2 = bl7VarArr[i + 1];
                bl7 bl7Var3 = bl7VarArr2[i2];
                if (bl7Var3 == null || bl7Var3.d > bl7Var2.d) {
                    bl7VarArr2[i2] = bl7Var2;
                }
            }
            i2++;
        }
    }

    @Override
    public final boolean A() {
        if (ul.E3()) {
            ((td5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void B() {
        b94 b94Var = ((sr6) this.b).Y;
        if (b94Var != null) {
            b94Var.a();
        }
    }

    @Override
    public final void C(i03 i03Var) {
        kq7 kq7Var = (kq7) this.b;
        kq7Var.t1 = true;
        String str = i03Var.c;
        kq7Var.D1.setText(str);
        kq7Var.B0(str, i03Var);
        kq7Var.t1 = false;
        ul.f3(new ub7(this, (byte) 9), 300L);
        kq7Var.F1.requestFocus();
        jq7 jq7Var = kq7Var.F1;
        jq7Var.setSelection(jq7Var.length());
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final boolean E() {
        return !((et6) this.b).p.r();
    }

    @Override
    public final void F() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((is5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void H(int r23, int r24, defpackage.hd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad3.H(int, int, hd3):void");
    }

    @Override
    public final void J() {
        oib oibVar = (oib) this.b;
        oibVar.d0.a.j();
        oibVar.D0.setViewHidden(false);
    }

    @Override
    public final void K() {
        oib oibVar = (oib) this.b;
        if (oibVar.j0 != null) {
            oibVar.x0(null, true);
        }
        oibVar.D0.setViewHidden(true);
    }

    public final u45 L() {
        b46 b46Var = (b46) this.b;
        r4f.j("no included points", !Double.isNaN(b46Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(b46Var.b, b46Var.d), new LatLng(b46Var.c, b46Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    public final StringBuilder M() {
        y1 y1Var = (y1) this.b;
        if (y1Var instanceof o48) {
            StringBuilder sb = ((o48) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    public final ad3 N(jo5 jo5Var) {
        b46 b46Var = (b46) this.b;
        LatLng latLng = new LatLng(jo5Var.a, jo5Var.b);
        b46Var.getClass();
        double d = b46Var.b;
        double d2 = latLng.a;
        b46Var.b = Math.min(d, d2);
        b46Var.c = Math.max(b46Var.c, d2);
        boolean isNaN = Double.isNaN(b46Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            b46Var.d = d3;
            b46Var.e = d3;
            return this;
        }
        double d4 = b46Var.d;
        double d5 = b46Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                b46Var.d = d3;
                return this;
            }
            b46Var.e = d3;
        }
        return this;
    }

    @Override
    public final void O(float f) {
        zi8 zi8Var = (zi8) this.b;
        pd8.e(zi8Var.p1).k(String.valueOf(z11.a.indexOf(zi8Var.w0.getCurrentBrush())), f);
        znb znbVar = zi8Var.k1;
        znbVar.c = f;
        zi8Var.o0(znbVar, null);
    }

    public final void P(int i, long j) {
        lq6 lq6Var = (lq6) this.b;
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
                                                                        lq6Var.h(i);
                                                                        lq6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    lq6Var.h(i);
                                                                    lq6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                lq6Var.h(i);
                                                                lq6Var.B.f = 3;
                                                                return;
                                                            }
                                                            lq6Var.h(i);
                                                            lq6Var.B.f = 1;
                                                            return;
                                                        }
                                                        lq6Var.h(i);
                                                        lq6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        hq6 k = lq6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        lq6Var.X = lq6Var.p(j);
                                                        return;
                                                    case 159:
                                                        lq6Var.h(i);
                                                        lq6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        lq6Var.h(i);
                                                        lq6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!lq6Var.C) {
                                                            lq6Var.g(i);
                                                            lq6Var.H = lq6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        lq6Var.h(i);
                                                        lq6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        lq6Var.h(i);
                                                        lq6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        lq6Var.T = lq6Var.p(j);
                                                        return;
                                                    case 238:
                                                        lq6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!lq6Var.C) {
                                                            lq6Var.g(i);
                                                            lq6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        lq6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        lq6Var.h(i);
                                                        lq6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw u48.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw u48.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw u48.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw u48.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw u48.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        lq6Var.E = j + lq6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        lq6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        lq6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                lq6Var.B.z = 1;
                                                                return;
                                                            }
                                                            lq6Var.B.z = 2;
                                                            return;
                                                        }
                                                        lq6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        lq6Var.h(i);
                                                        lq6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        lq6Var.h(i);
                                                        lq6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        lq6Var.h(i);
                                                        lq6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        lq6Var.h(i);
                                                        kq6 kq6Var = lq6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        kq6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        lq6Var.h(i);
                                                        lq6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        lq6Var.h(i);
                                                        lq6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        lq6Var.h(i);
                                                        lq6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        lq6Var.h(i);
                                                        lq6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        lq6Var.h(i);
                                                        lq6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        lq6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        lq6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        lq6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                lq6Var.B.u = 2;
                                                                return;
                                                            }
                                                            lq6Var.B.u = 1;
                                                            return;
                                                        }
                                                        lq6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        lq6Var.h(i);
                                                        lq6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        lq6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                lq6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        lq6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                lq6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                lq6Var.h(i);
                                                                int g = wn2.g((int) j);
                                                                if (g != -1) {
                                                                    lq6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                lq6Var.h(i);
                                                                int f = wn2.f((int) j);
                                                                if (f != -1) {
                                                                    lq6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                lq6Var.h(i);
                                                                lq6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                lq6Var.h(i);
                                                                lq6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            lq6Var.h(i);
                                            lq6Var.B.e = j;
                                            return;
                                        }
                                        lq6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw u48.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw u48.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!lq6Var.C) {
                                lq6Var.g(i);
                                if (lq6Var.J == -1) {
                                    lq6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!lq6Var.C) {
                            lq6Var.g(i);
                            if (lq6Var.K == -1) {
                                lq6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    lq6Var.k(i).c = j;
                    return;
                }
                lq6Var.k(i).b = j;
                return;
            }
            lq6Var.k(i).e = j;
            return;
        }
        lq6Var.h(i);
        kq6 kq6Var2 = lq6Var.B;
        if (j == 1) {
            z = true;
        }
        kq6Var2.b0 = z;
    }

    public final void Q(wl6 wl6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        hm6 hm6Var = (hm6) this.b;
        boolean z5 = true;
        hm6Var.O = true;
        im6 im6Var = hm6Var.h0;
        im6Var.K = false;
        im6Var.B1(0, false);
        if (ul.N1()) {
            if (im6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (im6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && im6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && im6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            em6 em6Var = hm6Var.a;
            if (em6Var != null && "888".equals(em6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (im6Var.w) {
                im6Var.r.clear();
                if (!z) {
                    im6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    im6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    im6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    im6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!im6Var.r.isEmpty()) {
                    SharedPreferences e1 = qh7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !im6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !im6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            im6Var.getParentActivity().requestPermissions((String[]) im6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
                    alertDialog$Builder.j(fg6.M0(2131751729, "Continue"), null);
                    int i2 = 2131623958;
                    wd wdVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        wdVar.U = fg6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        wdVar.U = fg6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624068;
                    } else {
                        wdVar.U = fg6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = svb.L5;
                    alertDialog$Builder.l(i2, 46, svb.x0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    im6Var.h = im6Var.showDialog(wdVar);
                    hm6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        gm6 gm6Var = new gm6((byte) 0, this, wl6Var);
        int i4 = wl6.G;
        wl6Var.h.f(z5, z5);
        ul.f3(gm6Var, 400L);
    }

    @Override
    public final boolean Q0(float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        View view = null;
        yn6Var.P = null;
        int childCount = yn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = yn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !yn6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    public final void R(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            xj.t0(exc.getMessage(), pVar);
        } else {
            xj.t0(fg6.M0(2131747079, null), pVar);
        }
    }

    public final void S(long j, int i, long j2) {
        lq6 lq6Var = (lq6) this.b;
        lq6Var.q0.getClass();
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
                                                if (i == 183 && !lq6Var.C) {
                                                    lq6Var.g(i);
                                                    lq6Var.I = -1;
                                                    lq6Var.J = -1L;
                                                    lq6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            lq6Var.A = obj;
                                            return;
                                        } else if (lq6Var.P != -1 && !lq6Var.S) {
                                            lq6Var.Q = true;
                                            return;
                                        } else {
                                            lq6Var.m();
                                            return;
                                        }
                                    } else if (!lq6Var.C) {
                                        lq6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = lq6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw u48.a("Multiple Segment elements not supported", null);
                                }
                                lq6Var.u = j;
                                lq6Var.t = j2;
                                return;
                            }
                            lq6Var.h(i);
                            lq6Var.B.j = true;
                            return;
                        }
                        lq6Var.D = -1;
                        lq6Var.E = -1L;
                        return;
                    } else if (!lq6Var.C) {
                        lq6Var.g(i);
                        lq6Var.H = -9223372036854775807L;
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
                lq6Var.B = obj2;
                obj2.a = lq6Var.y;
                return;
            }
            lq6Var.f0 = false;
            lq6Var.g0 = 0L;
            return;
        }
        lq6Var.k(i).h = null;
        lq6Var.k(i).i = null;
    }

    public final void T(int i, String str) {
        lq6 lq6Var = (lq6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            lq6Var.h(i);
                            lq6Var.B.c0 = str;
                            return;
                        }
                        lq6Var.h(i);
                        lq6Var.B.b = str;
                        return;
                    }
                    lq6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw u48.a("DocType " + str + " not supported", null);
                } else {
                    lq6Var.y = str.equals("webm");
                    return;
                }
            }
            lq6Var.h(i);
            lq6Var.B.c = str;
            return;
        }
        lq6Var.k(i).h = str;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        ul.r(yn6Var.I);
        yn6.k(yn6Var);
        yn6Var.m(true, false, f);
        yn6Var.invalidate();
        yn6Var.R.a(true, true);
        return true;
    }

    @Override
    public final boolean U(int i, View view) {
        return false;
    }

    @Override
    public final void W(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad3.W(java.lang.Object):void");
    }

    @Override
    public final boolean X1() {
        return true;
    }

    @Override
    public final void a(float f) {
        hg8 hg8Var = (hg8) this.b;
        gg8[] gg8VarArr = hg8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || gg8VarArr[1].getVisibility() == 0) {
            if (hg8Var.w) {
                gg8 gg8Var = gg8VarArr[0];
                gg8Var.setTranslationX((-f) * gg8Var.getMeasuredWidth());
                gg8VarArr[1].setTranslationX(gg8VarArr[0].getMeasuredWidth() - (f * gg8VarArr[0].getMeasuredWidth()));
            } else {
                gg8 gg8Var2 = gg8VarArr[0];
                gg8Var2.setTranslationX(gg8Var2.getMeasuredWidth() * f);
                gg8VarArr[1].setTranslationX((f * gg8VarArr[0].getMeasuredWidth()) - gg8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                gg8 gg8Var3 = gg8VarArr[0];
                gg8VarArr[0] = gg8VarArr[1];
                gg8VarArr[1] = gg8Var3;
                gg8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        hg8 hg8Var = (hg8) this.b;
        gg8[] gg8VarArr = hg8Var.n;
        if (gg8VarArr[0].e == i) {
            return;
        }
        if (i == hg8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        hg8Var.e = z2;
        gg8 gg8Var = gg8VarArr[1];
        gg8Var.e = i;
        gg8Var.setVisibility(0);
        hg8Var.o0(true);
        hg8Var.w = z;
        t7 t7Var = hg8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(fg6.M0(2131745434, null));
        } else {
            t7Var.setSearchFieldHint(fg6.M0(2131745437, null));
        }
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (!y(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                du3.g(String.valueOf(i));
                return (char) 0;
            }
            eg6.i(xg4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        du3.g(String.valueOf(i));
        return (char) 0;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final int f(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (y(i)) {
                return iArr[i] - 256;
            }
            eg6.i(xg4.n(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        du3.g(String.valueOf(i));
        return 0;
    }

    @Override
    public final void g() {
        le8 le8Var = (le8) this.b;
        int size = le8Var.b.size();
        vb vbVar = le8Var.T;
        if (size == 0) {
            vbVar.setPivotX(0.0f);
            le8Var.T.setPivotY(0.0f);
            le8Var.b0(false);
            return;
        }
        vbVar.invalidate();
        le8Var.b0(true);
    }

    @Override
    public final float get() {
        zi8 zi8Var = (zi8) this.b;
        z11 currentBrush = zi8Var.w0.getCurrentBrush();
        int i = zi8Var.p1;
        if (currentBrush == null) {
            return pd8.e(i).i;
        }
        return pd8.e(i).f(String.valueOf(z11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((et6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((et6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((et6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((et6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((et6) this.b).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final float getContrastValue() {
        return f10.B(((et6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((et6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((et6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((et6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((et6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return f10.z(((et6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final float getSaturationValue() {
        float f = ((et6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return f10.z(((et6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return f10.B(((et6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((et6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((et6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((et6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((et6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((et6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((et6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((et6) this.b).e / 100.0f;
    }

    @Override
    public final void h(ArrayList arrayList) {
        ((is5) this.b).e(arrayList, false);
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final void i(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        yn6Var.m(false, true, f);
        ul.f3(yn6Var.I, 450L);
        View view2 = yn6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        yn6Var.P = null;
        yn6Var.invalidate();
        yn6Var.R.a(false, true);
    }

    @Override
    public final void j(Object obj) {
        s9 s9Var = (s9) obj;
        pt4 pt4Var = (pt4) this.b;
        lt4 lt4Var = (lt4) pt4Var.F.pollLast();
        if (lt4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = lt4Var.a;
        int i = lt4Var.b;
        ks4 n = pt4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, s9Var.a, s9Var.b);
    }

    @Override
    public final void k(Editable editable) {
        le8 le8Var = (le8) this.b;
        tw3 tw3Var = le8Var.P;
        le8Var.a = editable;
        tw3Var.setText(editable);
    }

    @Override
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        cd6 cd6Var = (cd6) this.b;
        ed6 ed6Var = cd6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != wc6.c()) {
            wc6.g = t1f.b(round, 0, 100);
            wc6.k();
            wc6.d(false);
            ed6Var.d0();
            ArrayList arrayList = ed6Var.s;
            if (arrayList.isEmpty()) {
                ed6Var.c0();
            } else if (arrayList.size() >= 2) {
                if (wc6.c() <= 0) {
                    a0 = fg6.M0(2131748615, null);
                } else if (wc6.c() >= 100) {
                    a0 = fg6.M0(2131748614, null);
                } else {
                    a0 = fg6.a0(null, null, 2131748616, String.format("%d%%", Integer.valueOf(wc6.c())));
                }
                arrayList.set(1, new yc6(2, 0, 0, 0, a0));
                ed6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    cd6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void onFirstFrameRendered() {
        sr6 sr6Var = (sr6) this.b;
        Surface surface = sr6Var.v1;
        if (surface != null) {
            sr6Var.c1.t(surface);
            sr6Var.y1 = true;
        }
    }

    @Override
    public final void p() {
        vb vbVar = ((oib) this.b).p0;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        le8 le8Var = (le8) this.b;
        le8Var.removeSelfFromStack();
        if (!z) {
            le8Var.a0(le8Var.b, le8Var.c, z2, i);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        yn6Var.m(false, true, f);
        ul.f3(yn6Var.I, 450L);
        yn6Var.P = null;
        yn6Var.invalidate();
        yn6Var.R.a(false, true);
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= ((int[]) this.b).length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!y(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    eg6.i(xg4.n(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        du3.g(String.valueOf(i));
        return null;
    }

    @Override
    public final void t() {
        oib oibVar = (oib) this.b;
        if (oibVar.C0) {
            oibVar.C0 = false;
            return;
        }
        oibVar.K0.b(1);
        oibVar.s((z11) z11.a.get(0));
    }

    public final String toString() {
        switch (this.a) {
            case 24:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (y(i)) {
                        sb.append("ECI(");
                        sb.append(f(i));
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
    public final ByteBuffer u() {
        et6 et6Var = (et6) this.b;
        et6Var.p.c();
        return (ByteBuffer) et6Var.p.f;
    }

    @Override
    public final boolean v() {
        boolean z;
        oib oibVar = (oib) this.b;
        if (oibVar.j0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            oibVar.x0(null, true);
        }
        return z;
    }

    @Override
    public final void w() {
        sr6 sr6Var = (sr6) this.b;
        if (sr6Var.v1 != null) {
            sr6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean y(int i) {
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
        du3.g(String.valueOf(i));
        return false;
    }

    @Override
    public final Cursor z(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override
    public final void z1(View view, float f, float f2) {
        yn6 yn6Var = (yn6) this.b;
        yn6.n(view, f, f2);
        yn6Var.m(false, false, f);
        yn6Var.invalidate();
    }

    @Override
    public final void d() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void b(foc focVar) {
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final Object mo0get() {
        switch (this.a) {
            case 4:
                return new d74((v39) ((u9) this.b).a);
            default:
                return this.b;
        }
    }

    public ad3(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    public ad3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ad3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 10;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public ad3(EditText editText) {
        this.a = (byte) 3;
        this.b = new e27(editText, (byte) 23);
    }

    public ad3(Context context, Uri uri) {
        this.a = (byte) 8;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }
}
