package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.p;
public final class tm4 implements e59, t9, ip5, cma, pf8, a58, q6a, al2, woc, kv3, q03, ri9, ch8, y2a, gz7, boc, vkb, mpc {
    public static tm4 c;
    public static tm4 d;
    public final byte a;
    public Object b;

    public tm4(String str, Charset charset) {
        int i;
        int i2;
        this.a = (byte) 17;
        jv3 jv3Var = new jv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = jv3Var.a;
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
        hm7[][] hm7VarArr = (hm7[][]) Array.newInstance(hm7.class, length + 1, charsetEncoderArr.length);
        J(str, jv3Var, hm7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                hm7 hm7Var = hm7VarArr[i5][i6];
                if (hm7Var != null && i5 < length) {
                    J(str, jv3Var, hm7VarArr, i5, hm7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                hm7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            hm7 hm7Var2 = hm7VarArr[length][i9];
            if (hm7Var2 != null && (i2 = hm7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            hm7 hm7Var3 = hm7VarArr[length][i4];
            while (hm7Var3 != null) {
                hm7 hm7Var4 = hm7Var3.c;
                int i10 = hm7Var3.b;
                char c2 = hm7Var3.a;
                if (c2 == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (hm7Var4 == null) {
                    i = 0;
                } else {
                    i = hm7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(vl1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                hm7Var3 = hm7Var4;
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
        bqb.d(bh4.y("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void J(String str, jv3 jv3Var, hm7[][] hm7VarArr, int i, hm7 hm7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = jv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = jv3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                hm7 hm7Var2 = new hm7(charAt, jv3Var, i2, hm7Var);
                hm7[] hm7VarArr2 = hm7VarArr[i + 1];
                hm7 hm7Var3 = hm7VarArr2[i2];
                if (hm7Var3 == null || hm7Var3.d > hm7Var2.d) {
                    hm7VarArr2[i2] = hm7Var2;
                }
            }
            i2++;
        }
    }

    public static tm4 P(boolean z) {
        if (z) {
            tm4 tm4Var = d;
            if (tm4Var == null) {
                Point point = bm.q;
                tm4 tm4Var2 = new tm4("pip_round_", point.x, point.y);
                d = tm4Var2;
                return tm4Var2;
            }
            return tm4Var;
        }
        tm4 tm4Var3 = c;
        if (tm4Var3 == null) {
            Point point2 = bm.q;
            tm4 tm4Var4 = new tm4("pip_floating_", point2.x, point2.y);
            c = tm4Var4;
            return tm4Var4;
        }
        return tm4Var3;
    }

    @Override
    public final int A(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (C(i)) {
                return iArr[i] - 256;
            }
            jh6.j(bh4.n(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        hu3.g(String.valueOf(i));
        return 0;
    }

    @Override
    public final int B() {
        tf9 tf9Var = (tf9) this.b;
        return tf9Var.m - tf9Var.D();
    }

    @Override
    public final boolean C(int i) {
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
        hu3.g(String.valueOf(i));
        return false;
    }

    @Override
    public final void D() {
        xs6 xs6Var = (xs6) this.b;
        if (xs6Var.v1 != null) {
            xs6Var.Y0(0, 1);
        }
    }

    @Override
    public final void E() {
        f94 f94Var = ((xs6) this.b).Y;
        if (f94Var != null) {
            f94Var.a();
        }
    }

    @Override
    public final void E1(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        fp6Var.m(false, false, f);
        fp6Var.invalidate();
    }

    @Override
    public final boolean F() {
        if (bm.F3()) {
            ((xe5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void G(n03 n03Var) {
        sr7 sr7Var = (sr7) this.b;
        sr7Var.t1 = true;
        String str = n03Var.c;
        sr7Var.D1.setText(str);
        sr7Var.B0(str, n03Var);
        sr7Var.t1 = false;
        bm.g3(new o97(this, (byte) 13), 300L);
        sr7Var.F1.requestFocus();
        rr7 rr7Var = sr7Var.F1;
        rr7Var.setSelection(rr7Var.length());
    }

    @Override
    public final View I(int i) {
        return ((tf9) this.b).q(i);
    }

    public final void K(int r23, int r24, defpackage.md3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm4.K(int, int, md3):void");
    }

    public final y55 L() {
        h56 h56Var = (h56) this.b;
        o5f.j("no included points", !Double.isNaN(h56Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(h56Var.b, h56Var.d), new LatLng(h56Var.c, h56Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final int M(View view) {
        return tf9.x(view) + ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((mt5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void O() {
        qi9 qi9Var = ((si9) this.b).d;
        if (qi9Var != null) {
            pi9 pi9Var = qi9Var.s;
            if (pi9Var != null) {
                qi9Var.cancelRunnable(pi9Var);
                qi9Var.s = null;
            }
            pi9 pi9Var2 = new pi9(qi9Var, (byte) 2);
            qi9Var.s = pi9Var2;
            qi9Var.postRunnable(pi9Var2, 1L);
        }
    }

    @Override
    public final void Q(float f) {
        ek8 ek8Var = (ek8) this.b;
        ue8.e(ek8Var.p1).k(String.valueOf(e21.a.indexOf(ek8Var.w0.getCurrentBrush())), f);
        vob vobVar = ek8Var.k1;
        vobVar.c = f;
        ek8Var.o0(vobVar, null);
    }

    @Override
    public final void R() {
        kjb kjbVar = (kjb) this.b;
        kjbVar.d0.a.h();
        kjbVar.D0.setViewHidden(false);
    }

    public final hu6 S(xw4 xw4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        qx4 qx4Var = (qx4) sparseArray.get(xw4Var.a);
        if (qx4Var == null) {
            int i = xw4Var.b;
            int i2 = xw4Var.a;
            long j = xw4Var.d;
            String str = xw4Var.e;
            qx4Var = new qx4(xw4Var, new hu6(i, i2, xw4Var.f, xw4Var.g, xw4Var.h, xw4Var.i, j, xw4Var.j, str, xw4Var.c));
            sparseArray.put(i2, qx4Var);
        }
        return qx4Var.b;
    }

    public final tm4 T(np5 np5Var) {
        h56 h56Var = (h56) this.b;
        LatLng latLng = new LatLng(np5Var.a, np5Var.b);
        h56Var.getClass();
        double d2 = h56Var.b;
        double d3 = latLng.a;
        h56Var.b = Math.min(d2, d3);
        h56Var.c = Math.max(h56Var.c, d3);
        boolean isNaN = Double.isNaN(h56Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            h56Var.d = d4;
            h56Var.e = d4;
            return this;
        }
        double d5 = h56Var.d;
        double d6 = h56Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                h56Var.d = d4;
                return this;
            }
            h56Var.e = d4;
        }
        return this;
    }

    @Override
    public final boolean U(int i, View view) {
        return false;
    }

    @Override
    public final boolean U0(float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        View view = null;
        fp6Var.P = null;
        int childCount = fp6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = fp6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !fp6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    public final void V(int i, long j) {
        sr6 sr6Var = (sr6) this.b;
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
                                                                        sr6Var.h(i);
                                                                        sr6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    sr6Var.h(i);
                                                                    sr6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                sr6Var.h(i);
                                                                sr6Var.B.f = 3;
                                                                return;
                                                            }
                                                            sr6Var.h(i);
                                                            sr6Var.B.f = 1;
                                                            return;
                                                        }
                                                        sr6Var.h(i);
                                                        sr6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        or6 k = sr6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        sr6Var.X = sr6Var.p(j);
                                                        return;
                                                    case 159:
                                                        sr6Var.h(i);
                                                        sr6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        sr6Var.h(i);
                                                        sr6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!sr6Var.C) {
                                                            sr6Var.g(i);
                                                            sr6Var.H = sr6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        sr6Var.h(i);
                                                        sr6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        sr6Var.h(i);
                                                        sr6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        sr6Var.T = sr6Var.p(j);
                                                        return;
                                                    case 238:
                                                        sr6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!sr6Var.C) {
                                                            sr6Var.g(i);
                                                            sr6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        sr6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        sr6Var.h(i);
                                                        sr6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw c68.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw c68.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw c68.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw c68.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw c68.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        sr6Var.E = j + sr6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        sr6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        sr6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                sr6Var.B.z = 1;
                                                                return;
                                                            }
                                                            sr6Var.B.z = 2;
                                                            return;
                                                        }
                                                        sr6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        sr6Var.h(i);
                                                        sr6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        sr6Var.h(i);
                                                        sr6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        sr6Var.h(i);
                                                        sr6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        sr6Var.h(i);
                                                        rr6 rr6Var = sr6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        rr6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        sr6Var.h(i);
                                                        sr6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        sr6Var.h(i);
                                                        sr6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        sr6Var.h(i);
                                                        sr6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        sr6Var.h(i);
                                                        sr6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        sr6Var.h(i);
                                                        sr6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        sr6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        sr6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        sr6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                sr6Var.B.u = 2;
                                                                return;
                                                            }
                                                            sr6Var.B.u = 1;
                                                            return;
                                                        }
                                                        sr6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        sr6Var.h(i);
                                                        sr6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        sr6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                sr6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        sr6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                sr6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                sr6Var.h(i);
                                                                int g = bo2.g((int) j);
                                                                if (g != -1) {
                                                                    sr6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                sr6Var.h(i);
                                                                int f = bo2.f((int) j);
                                                                if (f != -1) {
                                                                    sr6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                sr6Var.h(i);
                                                                sr6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                sr6Var.h(i);
                                                                sr6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            sr6Var.h(i);
                                            sr6Var.B.e = j;
                                            return;
                                        }
                                        sr6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw c68.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw c68.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!sr6Var.C) {
                                sr6Var.g(i);
                                if (sr6Var.J == -1) {
                                    sr6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!sr6Var.C) {
                            sr6Var.g(i);
                            if (sr6Var.K == -1) {
                                sr6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    sr6Var.k(i).c = j;
                    return;
                }
                sr6Var.k(i).b = j;
                return;
            }
            sr6Var.k(i).e = j;
            return;
        }
        sr6Var.h(i);
        rr6 rr6Var2 = sr6Var.B;
        if (j == 1) {
            z = true;
        }
        rr6Var2.b0 = z;
    }

    @Override
    public final boolean V0(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        bm.r(fp6Var.I);
        fp6.k(fp6Var);
        fp6Var.m(true, false, f);
        fp6Var.invalidate();
        fp6Var.R.a(true, true);
        return true;
    }

    public final xw4 W(hu6 hu6Var) {
        qx4 qx4Var = (qx4) ((SparseArray) this.b).get(hu6Var.C);
        if (qx4Var != null && qx4Var.b == hu6Var) {
            return qx4Var.a;
        }
        return null;
    }

    @Override
    public final void X() {
        kjb kjbVar = (kjb) this.b;
        if (kjbVar.j0 != null) {
            kjbVar.x0(null, true);
        }
        kjbVar.D0.setViewHidden(true);
    }

    public final void Y(bn6 bn6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        mn6 mn6Var = (mn6) this.b;
        boolean z5 = true;
        mn6Var.O = true;
        nn6 nn6Var = mn6Var.h0;
        nn6Var.K = false;
        nn6Var.B1(0, false);
        if (bm.O1()) {
            if (nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (nn6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            kn6 kn6Var = mn6Var.a;
            if (kn6Var != null && "888".equals(kn6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (nn6Var.w) {
                nn6Var.r.clear();
                if (!z) {
                    nn6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    nn6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    nn6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    nn6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!nn6Var.r.isEmpty()) {
                    SharedPreferences e1 = xi7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            nn6Var.getParentActivity().requestPermissions((String[]) nn6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                    alertDialog$Builder.j(kh6.M0(2131751729, "Continue"), null);
                    int i2 = 2131623958;
                    de deVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        deVar.U = kh6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        deVar.U = kh6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624068;
                    } else {
                        deVar.U = kh6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = nwb.L5;
                    alertDialog$Builder.l(i2, 46, nwb.x0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    nn6Var.h = nn6Var.showDialog(deVar);
                    mn6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        ln6 ln6Var = new ln6((byte) 0, this, bn6Var);
        int i4 = bn6.G;
        bn6Var.h.f(z5, z5);
        bm.g3(ln6Var, 400L);
    }

    public final void Z(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            dk.t0(exc.getMessage(), pVar);
        } else {
            dk.t0(kh6.M0(2131747070, null), pVar);
        }
    }

    @Override
    public final boolean Z1() {
        return true;
    }

    @Override
    public final void a(float f) {
        mh8 mh8Var = (mh8) this.b;
        lh8[] lh8VarArr = mh8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || lh8VarArr[1].getVisibility() == 0) {
            if (mh8Var.w) {
                lh8 lh8Var = lh8VarArr[0];
                lh8Var.setTranslationX((-f) * lh8Var.getMeasuredWidth());
                lh8VarArr[1].setTranslationX(lh8VarArr[0].getMeasuredWidth() - (f * lh8VarArr[0].getMeasuredWidth()));
            } else {
                lh8 lh8Var2 = lh8VarArr[0];
                lh8Var2.setTranslationX(lh8Var2.getMeasuredWidth() * f);
                lh8VarArr[1].setTranslationX((f * lh8VarArr[0].getMeasuredWidth()) - lh8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                lh8 lh8Var3 = lh8VarArr[0];
                lh8VarArr[0] = lh8VarArr[1];
                lh8VarArr[1] = lh8Var3;
                lh8Var3.setVisibility(8);
            }
        }
    }

    public final void a0(ig9 ig9Var, t89 t89Var, t89 t89Var2) {
        int i;
        int i2;
        boolean z;
        ig9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(ig9Var);
        recyclerView.h(ig9Var);
        ig9Var.q(false);
        oua ouaVar = (oua) recyclerView.d0;
        ouaVar.getClass();
        int i4 = t89Var.b;
        int i5 = t89Var.c;
        View view = ig9Var.a;
        if (t89Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = t89Var2.b;
            i = t89Var2.c;
            i2 = i6;
        }
        if (!ig9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = ouaVar.r(ig9Var, t89Var, i4, i5, i2, i);
        } else {
            int i7 = ig9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            ig9Var.i = (ig9Var.h - i8) + (i8 * 1000);
            ouaVar.s(ig9Var, t89Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final void b0(long j, int i, long j2) {
        sr6 sr6Var = (sr6) this.b;
        sr6Var.q0.getClass();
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
                                                if (i == 183 && !sr6Var.C) {
                                                    sr6Var.g(i);
                                                    sr6Var.I = -1;
                                                    sr6Var.J = -1L;
                                                    sr6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            sr6Var.A = obj;
                                            return;
                                        } else if (sr6Var.P != -1 && !sr6Var.S) {
                                            sr6Var.Q = true;
                                            return;
                                        } else {
                                            sr6Var.m();
                                            return;
                                        }
                                    } else if (!sr6Var.C) {
                                        sr6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = sr6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw c68.a("Multiple Segment elements not supported", null);
                                }
                                sr6Var.u = j;
                                sr6Var.t = j2;
                                return;
                            }
                            sr6Var.h(i);
                            sr6Var.B.j = true;
                            return;
                        }
                        sr6Var.D = -1;
                        sr6Var.E = -1L;
                        return;
                    } else if (!sr6Var.C) {
                        sr6Var.g(i);
                        sr6Var.H = -9223372036854775807L;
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
                sr6Var.B = obj2;
                obj2.a = sr6Var.y;
                return;
            }
            sr6Var.f0 = false;
            sr6Var.g0 = 0L;
            return;
        }
        sr6Var.k(i).h = null;
        sr6Var.k(i).i = null;
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        mh8 mh8Var = (mh8) this.b;
        lh8[] lh8VarArr = mh8Var.n;
        if (lh8VarArr[0].e == i) {
            return;
        }
        if (i == mh8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        mh8Var.e = z2;
        lh8 lh8Var = lh8VarArr[1];
        lh8Var.e = i;
        lh8Var.setVisibility(0);
        mh8Var.o0(true);
        mh8Var.w = z;
        t7 t7Var = mh8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(kh6.M0(2131745425, null));
        } else {
            t7Var.setSearchFieldHint(kh6.M0(2131745428, null));
        }
    }

    public final void c0(int i, String str) {
        sr6 sr6Var = (sr6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            sr6Var.h(i);
                            sr6Var.B.c0 = str;
                            return;
                        }
                        sr6Var.h(i);
                        sr6Var.B.b = str;
                        return;
                    }
                    sr6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw c68.a("DocType " + str + " not supported", null);
                } else {
                    sr6Var.y = str.equals("webm");
                    return;
                }
            }
            sr6Var.h(i);
            sr6Var.B.c = str;
            return;
        }
        sr6Var.k(i).h = str;
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (!C(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                hu3.g(String.valueOf(i));
                return (char) 0;
            }
            jh6.j(bh4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        hu3.g(String.valueOf(i));
        return (char) 0;
    }

    public final void d0(xx4 xx4Var, px4 px4Var) {
        boolean z;
        xw4 xw4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            qx4 qx4Var = (qx4) ((SparseArray) this.b).valueAt(size);
            xw4 xw4Var2 = qx4Var.a;
            xw4 c2 = xx4Var.c(xw4Var2.a, xw4Var2.c);
            if (c2 == null) {
                c2 = xx4Var.c(qx4Var.a.a, !xw4Var.c);
            }
            if (c2 == null) {
                if (!px4Var.d(qx4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != qx4Var.a) {
                hu6 hu6Var = qx4Var.b;
                if (TextUtils.equals(hu6Var.I, c2.e) && hu6Var.H == c2.j && hu6Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                hu6Var.B = c2.b;
                hu6Var.D = c2.d;
                hu6Var.I = c2.e;
                hu6Var.J = c2.f;
                hu6Var.E = c2.g;
                hu6Var.F = c2.h;
                hu6Var.G = c2.i;
                hu6Var.H = c2.j;
                if (z) {
                    synchronized (hu6Var) {
                        hu6Var.V = false;
                        hu6Var.W = false;
                        hu6Var.m = 0L;
                        hu6Var.P = 0L;
                        hu6Var.b = c2.c;
                    }
                }
                qx4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final int f(View view) {
        return tf9.w(view) - ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        kq8 kq8Var = (kq8) this.b;
        yv5 g = sbdVar.a.g(519);
        kq8Var.r = g;
        kq8Var.d.setPadding(g.a, g.b, g.c, g.d);
        kq8Var.c.requestLayout();
        return sbd.b;
    }

    @Override
    public final void g() {
        qf8 qf8Var = (qf8) this.b;
        int size = qf8Var.b.size();
        wb wbVar = qf8Var.T;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            qf8Var.T.setPivotY(0.0f);
            qf8Var.b0(false);
            return;
        }
        wbVar.invalidate();
        qf8Var.b0(true);
    }

    public final void g0(ig9 ig9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        tf9 tf9Var = recyclerView.y;
        View view = ig9Var.a;
        mj2 mj2Var = recyclerView.b;
        j37 j37Var = tf9Var.a;
        wl8 wl8Var = (wl8) j37Var.b;
        int indexOfChild = ((RecyclerView) wl8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((xi2) j37Var.c).z(indexOfChild)) {
                j37Var.C0(view);
            }
            wl8Var.R(indexOfChild);
        }
        mj2Var.h(view);
    }

    @Override
    public final float get() {
        ek8 ek8Var = (ek8) this.b;
        e21 currentBrush = ek8Var.w0.getCurrentBrush();
        int i = ek8Var.p1;
        if (currentBrush == null) {
            return ue8.e(i).i;
        }
        return ue8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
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
    public final void i(ArrayList arrayList) {
        ((mt5) this.b).e(arrayList, false);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        fp6Var.m(false, true, f);
        bm.g3(fp6Var.I, 450L);
        View view2 = fp6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        fp6Var.P = null;
        fp6Var.invalidate();
        fp6Var.R.a(false, true);
    }

    @Override
    public final void k(Editable editable) {
        qf8 qf8Var = (qf8) this.b;
        xw3 xw3Var = qf8Var.P;
        qf8Var.a = editable;
        xw3Var.setText(editable);
    }

    @Override
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        he6 he6Var = (he6) this.b;
        je6 je6Var = he6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != be6.c()) {
            be6.g = r2f.b(round, 0, 100);
            be6.k();
            be6.d(false);
            je6Var.d0();
            ArrayList arrayList = je6Var.s;
            if (arrayList.isEmpty()) {
                je6Var.c0();
            } else if (arrayList.size() >= 2) {
                if (be6.c() <= 0) {
                    a0 = kh6.M0(2131748606, null);
                } else if (be6.c() >= 100) {
                    a0 = kh6.M0(2131748605, null);
                } else {
                    a0 = kh6.a0(null, null, 2131748607, String.format("%d%%", Integer.valueOf(be6.c())));
                }
                arrayList.set(1, new de6(2, 0, 0, 0, a0));
                je6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    he6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final boolean o(long j, int i, int i2, int i3, wkb wkbVar) {
        ImageReceiver imageReceiver;
        t39 t39Var;
        t39 t39Var2;
        t39 t39Var3;
        t39 t39Var4;
        wkbVar.b = null;
        wkbVar.c = null;
        py8 py8Var = (py8) this.b;
        my8 my8Var = py8Var.h;
        ArrayList arrayList = py8Var.x;
        if (py8Var.O < 0.2f) {
            wkbVar.b = my8Var.getImageReceiver();
            wkbVar.c = null;
            wkbVar.a = my8Var;
            wkbVar.h = 0.0f;
            wkbVar.i = bm.q.y;
            wkbVar.g = (View) py8Var.getParent();
            wkbVar.d = py8Var.E;
            wkbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                t39 t39Var5 = (t39) arrayList.get(i4);
                if (t39Var5.e >= 1.0f && t39Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        t39Var3 = (t39) arrayList.get(i5);
                    } else {
                        t39Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        t39Var4 = (t39) arrayList.get(i6);
                    } else {
                        t39Var4 = null;
                    }
                    t39 d2 = ProfileStoriesView.d(t39Var3, t39Var4, t39Var5);
                    imageReceiver = t39Var5.b;
                    t39Var2 = d2;
                    t39Var = t39Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                t39Var = null;
                t39Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        wkbVar.c = imageReceiver;
        wkbVar.b = null;
        wkbVar.a = py8Var;
        wkbVar.h = 0.0f;
        wkbVar.i = bm.q.y;
        wkbVar.g = (View) py8Var.getParent();
        if (t39Var != null && t39Var2 != null) {
            wkbVar.f = new rh(this, new RectF(t39Var.m), t39Var, new RectF(t39Var2.m), t39Var2);
            return true;
        }
        wkbVar.f = null;
        return true;
    }

    @Override
    public final void onFirstFrameRendered() {
        xs6 xs6Var = (xs6) this.b;
        Surface surface = xs6Var.v1;
        if (surface != null) {
            xs6Var.c1.u(surface);
            xs6Var.y1 = true;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        pu8 pu8Var = (pu8) this.b;
        doc docVar = pu8Var.y;
        if (docVar == null) {
            return;
        }
        boolean c0 = docVar.c0();
        ou8 ou8Var = pu8Var.N;
        if (c0) {
            bm.f3(ou8Var);
        } else {
            bm.r(ou8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        nx9 nx9Var = ((pu8) this.b).x;
        if (nx9Var != null) {
            float f2 = i / i2;
            if (Math.abs(nx9Var.A0 - f2) >= 1.0E-4f) {
                nx9Var.A0 = f2;
                nx9Var.requestLayout();
            }
        }
    }

    @Override
    public final void p(long j, int i, rd8 rd8Var) {
        int i2 = ProfileStoriesView.t0;
        ((py8) this.b).f(true, false);
        rd8Var.run();
    }

    @Override
    public final void q(Object obj) {
        int i;
        Map map = (Map) obj;
        ut4 ut4Var = (ut4) this.b;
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
        qt4 qt4Var = (qt4) ut4Var.F.pollFirst();
        if (qt4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = qt4Var.a;
        if (ut4Var.c.x(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        fp6 fp6Var = (fp6) this.b;
        fp6.n(view, f, f2);
        fp6Var.m(false, true, f);
        bm.g3(fp6Var.I, 450L);
        fp6Var.P = null;
        fp6Var.invalidate();
        fp6Var.R.a(false, true);
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= ((int[]) this.b).length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!C(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    jh6.j(bh4.n(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        hu3.g(String.valueOf(i));
        return null;
    }

    @Override
    public final void t() {
        wb wbVar = ((kjb) this.b).p0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 17:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (C(i)) {
                        sb.append("ECI(");
                        sb.append(A(i));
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
    public final void u() {
        kjb kjbVar = (kjb) this.b;
        if (kjbVar.C0) {
            kjbVar.C0 = false;
            return;
        }
        kjbVar.K0.b(1);
        kjbVar.s((e21) e21.a.get(0));
    }

    @Override
    public final int x() {
        return ((tf9) this.b).C();
    }

    @Override
    public final boolean y() {
        boolean z;
        kjb kjbVar = (kjb) this.b;
        if (kjbVar.j0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kjbVar.x0(null, true);
        }
        return z;
    }

    @Override
    public final void z(int i, boolean z, boolean z2) {
        qf8 qf8Var = (qf8) this.b;
        qf8Var.removeSelfFromStack();
        if (!z) {
            qf8Var.a0(qf8Var.b, qf8Var.c, z2, i);
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void b(zoc zocVar) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void H(float f, float f2) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void onError(doc docVar, Exception exc) {
    }

    @Override
    public final Object mo9get() {
        sl4 sl4Var = (sl4) ((bw5) this.b).a;
        sl4Var.getClass();
        vha vhaVar = vha.a;
        return vha.a(sl4Var);
    }

    public tm4(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public tm4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tm4(String str, int i, int i2) {
        this.a = (byte) 1;
        this.b = a.b.getSharedPreferences(k10.h(i, i2, str, "_"), 0);
    }
}
