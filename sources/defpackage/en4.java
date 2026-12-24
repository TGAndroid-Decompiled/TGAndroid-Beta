package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class en4 implements v79, u9, sq5, jpa, di8, n78, p9a, ml2, ytc, aw3, x03, ll9, pj8, v5a, l18, atc, no8, ku5 {
    public final byte a;
    public Object b;

    public en4(String str, Charset charset) {
        int i;
        int i2;
        this.a = (byte) 16;
        zv3 zv3Var = new zv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = zv3Var.a;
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
        zn7[][] zn7VarArr = (zn7[][]) Array.newInstance(zn7.class, length + 1, charsetEncoderArr.length);
        y(str, zv3Var, zn7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                zn7 zn7Var = zn7VarArr[i5][i6];
                if (zn7Var != null && i5 < length) {
                    y(str, zv3Var, zn7VarArr, i5, zn7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                zn7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            zn7 zn7Var2 = zn7VarArr[length][i9];
            if (zn7Var2 != null && (i2 = zn7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            zn7 zn7Var3 = zn7VarArr[length][i4];
            while (zn7Var3 != null) {
                zn7 zn7Var4 = zn7Var3.c;
                int i10 = zn7Var3.b;
                char c = zn7Var3.a;
                if (c == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (zn7Var4 == null) {
                    i = 0;
                } else {
                    i = zn7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(sl1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                zn7Var3 = zn7Var4;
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
        cub.b(ho4.x("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void y(String str, zv3 zv3Var, zn7[][] zn7VarArr, int i, zn7 zn7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = zv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = zv3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                zn7 zn7Var2 = new zn7(charAt, zv3Var, i2, zn7Var);
                zn7[] zn7VarArr2 = zn7VarArr[i + 1];
                zn7 zn7Var3 = zn7VarArr2[i2];
                if (zn7Var3 == null || zn7Var3.d > zn7Var2.d) {
                    zn7VarArr2[i2] = zn7Var2;
                }
            }
            i2++;
        }
    }

    @Override
    public final void B() {
        bnb bnbVar = (bnb) this.b;
        if (bnbVar.D0) {
            bnbVar.D0 = false;
            return;
        }
        bnbVar.L0.b(1);
        bnbVar.s((b21) b21.a.get(0));
    }

    public final void C(int r23, int r24, defpackage.sd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en4.C(int, int, sd3):void");
    }

    @Override
    public final TextureView D() {
        return null;
    }

    public final b75 E() {
        r66 r66Var = (r66) this.b;
        raf.j("no included points", !Double.isNaN(r66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(r66Var.b, r66Var.d), new LatLng(r66Var.c, r66Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    public final int F(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        iz4 iz4Var = (iz4) this.b;
        if (iArr.length != 0) {
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i5 = 1;
                while (i5 < length && iArr[i5] == 0) {
                    i5++;
                }
                if (i5 == length) {
                    iArr2 = new int[]{0};
                } else {
                    int i6 = length - i5;
                    int[] iArr4 = new int[i6];
                    System.arraycopy(iArr, i5, iArr4, 0, i6);
                    iArr2 = iArr4;
                }
            } else {
                iArr2 = iArr;
            }
            int[] iArr5 = new int[i];
            int i7 = 0;
            boolean z = true;
            while (i7 < i) {
                int i8 = iz4Var.a[(iz4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            iz4 iz4Var2 = iz4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = iz4Var.c(i8, i3) ^ iArr2[i10];
                        }
                    }
                    i4 = i3;
                }
                iArr5[(i - 1) - i7] = i4;
                if (i4 != 0) {
                    z = false;
                }
                i7++;
                z = z;
            }
            if (z) {
                return 0;
            }
            jz4 jz4Var = new jz4(iz4Var, iArr5);
            jz4 a = iz4Var.a(i, 1);
            jz4 jz4Var2 = iz4Var.c;
            if (a.d() >= jz4Var.d()) {
                a = jz4Var;
                jz4Var = a;
            }
            jz4 jz4Var3 = iz4Var.d;
            jz4 jz4Var4 = a;
            jz4 jz4Var5 = jz4Var;
            jz4 jz4Var6 = jz4Var4;
            jz4 jz4Var7 = jz4Var2;
            while ((jz4Var6.d() << 1) >= i) {
                if (!jz4Var6.e()) {
                    int b = iz4Var.b(jz4Var6.c(jz4Var6.d()));
                    jz4 jz4Var8 = jz4Var2;
                    while (jz4Var5.d() >= jz4Var6.d() && !jz4Var5.e()) {
                        int d = jz4Var5.d() - jz4Var6.d();
                        int c = iz4Var.c(jz4Var5.c(jz4Var5.d()), b);
                        jz4Var8 = jz4Var8.a(iz4Var.a(d, c));
                        jz4Var5 = jz4Var5.a(jz4Var6.h(d, c));
                    }
                    jz4 a2 = jz4Var8.g(jz4Var3).a(jz4Var7);
                    if (jz4Var5.d() < jz4Var6.d()) {
                        jz4 jz4Var9 = jz4Var5;
                        jz4Var5 = jz4Var6;
                        jz4Var6 = jz4Var9;
                        jz4Var7 = jz4Var3;
                        jz4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + jz4Var5 + ", rLast: " + jz4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = jz4Var3.c(0);
            if (c2 != 0) {
                int b2 = iz4Var.b(c2);
                jz4[] jz4VarArr = {jz4Var3.f(b2), jz4Var6.f(b2)};
                jz4 jz4Var10 = jz4VarArr[0];
                jz4 jz4Var11 = jz4VarArr[1];
                int d2 = jz4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{jz4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < iz4Var.e && i11 < d2; i12++) {
                        if (jz4Var10.b(i12) == 0) {
                            iArr6[i11] = iz4Var.b(i12);
                            i11++;
                        }
                    }
                    if (i11 == d2) {
                        iArr3 = iArr6;
                    } else {
                        throw new Exception("Error locator degree does not match number of roots");
                    }
                }
                int length3 = iArr3.length;
                int[] iArr7 = new int[length3];
                for (int i13 = 0; i13 < length3; i13++) {
                    int b3 = iz4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = iz4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = iz4Var.c(i14, i2);
                        }
                    }
                    int c4 = iz4Var.c(jz4Var11.b(b3), iz4Var.b(i14));
                    iArr7[i13] = c4;
                    if (iz4Var.g) {
                        iArr7[i13] = iz4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - iz4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        ze8.h();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        ze8.h();
        return 0;
    }

    public final void H(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
    }

    @Override
    public final boolean H0(int i, View view) {
        return false;
    }

    public final xv6 I(sx4 sx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        ly4 ly4Var = (ly4) sparseArray.get(sx4Var.a);
        if (ly4Var == null) {
            int i = sx4Var.b;
            int i2 = sx4Var.a;
            long j = sx4Var.d;
            String str = sx4Var.e;
            ly4Var = new ly4(sx4Var, new xv6(i, i2, sx4Var.f, sx4Var.g, sx4Var.h, sx4Var.i, j, sx4Var.j, str, sx4Var.c));
            sparseArray.put(i2, ly4Var);
        }
        return ly4Var.b;
    }

    public final en4 J(xq5 xq5Var) {
        r66 r66Var = (r66) this.b;
        LatLng latLng = new LatLng(xq5Var.a, xq5Var.b);
        r66Var.getClass();
        double d = r66Var.b;
        double d2 = latLng.a;
        r66Var.b = Math.min(d, d2);
        r66Var.c = Math.max(r66Var.c, d2);
        boolean isNaN = Double.isNaN(r66Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            r66Var.d = d3;
            r66Var.e = d3;
            return this;
        }
        double d4 = r66Var.d;
        double d5 = r66Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                r66Var.d = d3;
                return this;
            }
            r66Var.e = d3;
        }
        return this;
    }

    public final void K(int i, long j) {
        tt6 tt6Var = (tt6) this.b;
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
                                                                        tt6Var.h(i);
                                                                        tt6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    tt6Var.h(i);
                                                                    tt6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                tt6Var.h(i);
                                                                tt6Var.B.f = 3;
                                                                return;
                                                            }
                                                            tt6Var.h(i);
                                                            tt6Var.B.f = 1;
                                                            return;
                                                        }
                                                        tt6Var.h(i);
                                                        tt6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        pt6 k = tt6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        tt6Var.X = tt6Var.p(j);
                                                        return;
                                                    case 159:
                                                        tt6Var.h(i);
                                                        tt6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        tt6Var.h(i);
                                                        tt6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!tt6Var.C) {
                                                            tt6Var.g(i);
                                                            tt6Var.H = tt6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        tt6Var.h(i);
                                                        tt6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        tt6Var.h(i);
                                                        tt6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        tt6Var.T = tt6Var.p(j);
                                                        return;
                                                    case 238:
                                                        tt6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!tt6Var.C) {
                                                            tt6Var.g(i);
                                                            tt6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        tt6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        tt6Var.h(i);
                                                        tt6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw p88.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw p88.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw p88.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw p88.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw p88.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        tt6Var.E = j + tt6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        tt6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        tt6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                tt6Var.B.z = 1;
                                                                return;
                                                            }
                                                            tt6Var.B.z = 2;
                                                            return;
                                                        }
                                                        tt6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        tt6Var.h(i);
                                                        tt6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        tt6Var.h(i);
                                                        tt6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        tt6Var.h(i);
                                                        tt6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        tt6Var.h(i);
                                                        st6 st6Var = tt6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        st6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        tt6Var.h(i);
                                                        tt6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        tt6Var.h(i);
                                                        tt6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        tt6Var.h(i);
                                                        tt6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        tt6Var.h(i);
                                                        tt6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        tt6Var.h(i);
                                                        tt6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        tt6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        tt6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        tt6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                tt6Var.B.u = 2;
                                                                return;
                                                            }
                                                            tt6Var.B.u = 1;
                                                            return;
                                                        }
                                                        tt6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        tt6Var.h(i);
                                                        tt6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        tt6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                tt6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        tt6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                tt6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                tt6Var.h(i);
                                                                int g = lo2.g((int) j);
                                                                if (g != -1) {
                                                                    tt6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                tt6Var.h(i);
                                                                int f = lo2.f((int) j);
                                                                if (f != -1) {
                                                                    tt6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                tt6Var.h(i);
                                                                tt6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                tt6Var.h(i);
                                                                tt6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            tt6Var.h(i);
                                            tt6Var.B.e = j;
                                            return;
                                        }
                                        tt6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw p88.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw p88.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!tt6Var.C) {
                                tt6Var.g(i);
                                if (tt6Var.J == -1) {
                                    tt6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!tt6Var.C) {
                            tt6Var.g(i);
                            if (tt6Var.K == -1) {
                                tt6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    tt6Var.k(i).c = j;
                    return;
                }
                tt6Var.k(i).b = j;
                return;
            }
            tt6Var.k(i).e = j;
            return;
        }
        tt6Var.h(i);
        st6 st6Var2 = tt6Var.B;
        if (j == 1) {
            z = true;
        }
        st6Var2.b0 = z;
    }

    public final sx4 L(xv6 xv6Var) {
        ly4 ly4Var = (ly4) ((SparseArray) this.b).get(xv6Var.C);
        if (ly4Var != null && ly4Var.b == xv6Var) {
            return ly4Var.a;
        }
        return null;
    }

    @Override
    public final boolean N() {
        boolean z;
        bnb bnbVar = (bnb) this.b;
        if (bnbVar.k0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            bnbVar.x0(null, true);
        }
        return z;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        ws8 ws8Var = (ws8) this.b;
        hx5 g = bhdVar.a.g(519);
        ws8Var.r = g;
        ws8Var.d.setPadding(g.a, g.b, g.c, g.d);
        ws8Var.c.requestLayout();
        return bhd.b;
    }

    public final void O(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int V = recyclerView.e.V();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < V; i6++) {
            View U = recyclerView.e.U(i6);
            cj9 X = RecyclerView.X(U);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((oi9) U.getLayoutParams()).c = true;
            }
        }
        yj2 yj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            cj9 cj9Var = (cj9) arrayList2.get(size);
            if (cj9Var != null && (i3 = cj9Var.c) >= i && i3 < i5) {
                cj9Var.a(2);
                yj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    @Override
    public final void O1(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        tq6Var.m(false, false, f);
        tq6Var.invalidate();
    }

    public final void P(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int V = recyclerView.e.V();
        for (int i3 = 0; i3 < V; i3++) {
            cj9 X = RecyclerView.X(recyclerView.e.U(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            cj9 cj9Var = (cj9) arrayList.get(i4);
            if (cj9Var != null && cj9Var.c >= i) {
                cj9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void R(fc7 fc7Var) {
        p39 p39Var = ((ProfileActivity) this.b).n0;
        if (p39Var != null && p39Var.a) {
            p39Var.L.f(true, 0.0f);
            p39Var.invalidate();
        }
    }

    public final void S(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int V = recyclerView.e.V();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < V; i11++) {
            cj9 X = RecyclerView.X(recyclerView.e.U(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            cj9 cj9Var = (cj9) arrayList.get(i12);
            if (cj9Var != null && (i8 = cj9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    cj9Var.n(i2 - i, false);
                } else {
                    cj9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    public final void T(po6 po6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        bp6 bp6Var = (bp6) this.b;
        boolean z5 = true;
        bp6Var.O = true;
        cp6 cp6Var = bp6Var.j0;
        cp6Var.K = false;
        cp6Var.K1(0, false);
        if (bm.P1()) {
            if (cp6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (cp6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && cp6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && cp6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            zo6 zo6Var = bp6Var.a;
            if (zo6Var != null && "888".equals(zo6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (cp6Var.w) {
                cp6Var.r.clear();
                if (!z) {
                    cp6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    cp6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    cp6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    cp6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!cp6Var.r.isEmpty()) {
                    SharedPreferences e1 = pk7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !cp6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !cp6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            cp6Var.getParentActivity().requestPermissions((String[]) cp6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                    alertDialog$Builder.j(wi6.M0(2131751727, "Continue"), null);
                    int i2 = 2131623958;
                    de deVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        deVar.U = wi6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        deVar.U = wi6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624069;
                    } else {
                        deVar.U = wi6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = p0c.F5;
                    alertDialog$Builder.l(i2, 46, p0c.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    cp6Var.h = cp6Var.showDialog(deVar);
                    bp6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        ap6 ap6Var = new ap6((byte) 0, this, po6Var);
        int i4 = po6.G;
        po6Var.h.b.a(z5, z5);
        bm.h3(ap6Var, 400L);
    }

    public final void U(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            dk.t0(exc.getMessage(), pVar);
        } else {
            dk.t0(wi6.M0(2131746997, null), pVar);
        }
    }

    public final void V(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        wa9 wa9Var = ((sa9) this.b).e;
        if (wa9Var != null && wa9Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (wa9Var.c.d && i == 2) {
                b = 1;
            }
            wa9Var.d = b;
            SharedPreferences.Editor edit = wa9Var.f().edit();
            if (wa9Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = wa9Var.d;
            if (b2 == 0) {
                if (wa9Var.n != 0) {
                    ConnectionsManager.getInstance(wa9Var.a).cancelRequest(wa9Var.n, true);
                    wa9Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = wa9Var.c()) != null) {
                wa9Var.f = c;
                wa9Var.b.setFreeLink(wa9Var.d(c));
            }
            if (wa9Var.d != 1) {
                z2 = false;
            }
            wa9Var.n(false, z2);
        }
    }

    public final void W(long j, int i, long j2) {
        tt6 tt6Var = (tt6) this.b;
        tt6Var.q0.getClass();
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
                                                if (i == 183 && !tt6Var.C) {
                                                    tt6Var.g(i);
                                                    tt6Var.I = -1;
                                                    tt6Var.J = -1L;
                                                    tt6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            tt6Var.A = obj;
                                            return;
                                        } else if (tt6Var.P != -1 && !tt6Var.S) {
                                            tt6Var.Q = true;
                                            return;
                                        } else {
                                            tt6Var.m();
                                            return;
                                        }
                                    } else if (!tt6Var.C) {
                                        tt6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = tt6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw p88.a("Multiple Segment elements not supported", null);
                                }
                                tt6Var.u = j;
                                tt6Var.t = j2;
                                return;
                            }
                            tt6Var.h(i);
                            tt6Var.B.j = true;
                            return;
                        }
                        tt6Var.D = -1;
                        tt6Var.E = -1L;
                        return;
                    } else if (!tt6Var.C) {
                        tt6Var.g(i);
                        tt6Var.H = -9223372036854775807L;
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
                tt6Var.B = obj2;
                obj2.a = tt6Var.y;
                return;
            }
            tt6Var.f0 = false;
            tt6Var.g0 = 0L;
            return;
        }
        tt6Var.k(i).h = null;
        tt6Var.k(i).i = null;
    }

    public final void X(int i, String str) {
        tt6 tt6Var = (tt6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            tt6Var.h(i);
                            tt6Var.B.c0 = str;
                            return;
                        }
                        tt6Var.h(i);
                        tt6Var.B.b = str;
                        return;
                    }
                    tt6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw p88.a("DocType " + str + " not supported", null);
                } else {
                    tt6Var.y = str.equals("webm");
                    return;
                }
            }
            tt6Var.h(i);
            tt6Var.B.c = str;
            return;
        }
        tt6Var.k(i).h = str;
    }

    public final void Y(sy4 sy4Var, ky4 ky4Var) {
        boolean z;
        sx4 sx4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            ly4 ly4Var = (ly4) ((SparseArray) this.b).valueAt(size);
            sx4 sx4Var2 = ly4Var.a;
            sx4 c = sy4Var.c(sx4Var2.a, sx4Var2.c);
            if (c == null) {
                c = sy4Var.c(ly4Var.a.a, !sx4Var.c);
            }
            if (c == null) {
                if (!ky4Var.f(ly4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != ly4Var.a) {
                xv6 xv6Var = ly4Var.b;
                if (TextUtils.equals(xv6Var.I, c.e) && xv6Var.H == c.j && xv6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                xv6Var.B = c.b;
                xv6Var.D = c.d;
                xv6Var.I = c.e;
                xv6Var.J = c.f;
                xv6Var.E = c.g;
                xv6Var.F = c.h;
                xv6Var.G = c.i;
                xv6Var.H = c.j;
                if (z) {
                    synchronized (xv6Var) {
                        xv6Var.V = false;
                        xv6Var.W = false;
                        xv6Var.m = 0L;
                        xv6Var.P = 0L;
                        xv6Var.b = c.c;
                    }
                }
                ly4Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override
    public final void Y1(float f) {
        sm8 sm8Var = (sm8) this.b;
        hh8.e(sm8Var.r1).k(String.valueOf(b21.a.indexOf(sm8Var.x0.getCurrentBrush())), f);
        vsb vsbVar = sm8Var.m1;
        vsbVar.c = f;
        sm8Var.p0(vsbVar, null);
    }

    @Override
    public final void a(float f) {
        zj8 zj8Var = (zj8) this.b;
        yj8[] yj8VarArr = zj8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || yj8VarArr[1].getVisibility() == 0) {
            if (zj8Var.w) {
                yj8 yj8Var = yj8VarArr[0];
                yj8Var.setTranslationX((-f) * yj8Var.getMeasuredWidth());
                yj8VarArr[1].setTranslationX(yj8VarArr[0].getMeasuredWidth() - (f * yj8VarArr[0].getMeasuredWidth()));
            } else {
                yj8 yj8Var2 = yj8VarArr[0];
                yj8Var2.setTranslationX(yj8Var2.getMeasuredWidth() * f);
                yj8VarArr[1].setTranslationX((f * yj8VarArr[0].getMeasuredWidth()) - yj8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                yj8 yj8Var3 = yj8VarArr[0];
                yj8VarArr[0] = yj8VarArr[1];
                yj8VarArr[1] = yj8Var3;
                yj8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        zj8 zj8Var = (zj8) this.b;
        yj8[] yj8VarArr = zj8Var.n;
        if (yj8VarArr[0].e == i) {
            return;
        }
        if (i == zj8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        zj8Var.e = z2;
        yj8 yj8Var = yj8VarArr[1];
        yj8Var.e = i;
        yj8Var.setVisibility(0);
        zj8Var.p0(true);
        zj8Var.w = z;
        t7 t7Var = zj8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(wi6.M0(2131745351, null));
        } else {
            t7Var.setSearchFieldHint(wi6.M0(2131745354, null));
        }
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (!s(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                xu3.e(String.valueOf(i));
                return (char) 0;
            }
            vi6.i(ho4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        xu3.e(String.valueOf(i));
        return (char) 0;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final int f(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (s(i)) {
                return iArr[i] - 256;
            }
            vi6.i(ho4.n(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        xu3.e(String.valueOf(i));
        return 0;
    }

    @Override
    public final void f0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((vu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void g(fc7 fc7Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.P0(true);
        o09 o09Var = profileActivity.O;
        if (o09Var != null && o09Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().P0(true);
        }
        profileActivity.d1.setBackgroundColor(fp2.f(0.1f, profileActivity.d2(profileActivity.Z4.f), p0c.u0(p0c.U6, profileActivity.A0)));
    }

    @Override
    public final float get() {
        sm8 sm8Var = (sm8) this.b;
        b21 currentBrush = sm8Var.x0.getCurrentBrush();
        int i = sm8Var.r1;
        if (currentBrush == null) {
            return hh8.e(i).i;
        }
        return hh8.e(i).f(String.valueOf(b21.a.indexOf(currentBrush)), currentBrush.c());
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
    public final void h() {
        ei8 ei8Var = (ei8) this.b;
        int size = ei8Var.b.size();
        wb wbVar = ei8Var.T;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            ei8Var.T.setPivotY(0.0f);
            ei8Var.b0(false);
            return;
        }
        wbVar.invalidate();
        ei8Var.b0(true);
    }

    @Override
    public final boolean h1(float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        View view = null;
        tq6Var.P = null;
        int childCount = tq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = tq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !tq6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(Object obj) {
        int i;
        Map map = (Map) obj;
        hu4 hu4Var = (hu4) this.b;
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
        du4 du4Var = (du4) hu4Var.F.pollFirst();
        if (du4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = du4Var.a;
        if (hu4Var.c.v(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        ((vu5) this.b).e(arrayList, false);
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final void k(Editable editable) {
        ei8 ei8Var = (ei8) this.b;
        nx3 nx3Var = ei8Var.P;
        ei8Var.a = editable;
        nx3Var.setText(editable);
    }

    @Override
    public final boolean k1(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        bm.r(tq6Var.I);
        tq6.k(tq6Var);
        tq6Var.m(true, false, f);
        tq6Var.invalidate();
        tq6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void l(boolean z, float f) {
        String a0;
        tf6 tf6Var = (tf6) this.b;
        vf6 vf6Var = tf6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != nf6.c()) {
            nf6.g = t7f.b(round, 0, 100);
            nf6.k();
            nf6.d(false);
            vf6Var.d0();
            ArrayList arrayList = vf6Var.s;
            if (arrayList.isEmpty()) {
                vf6Var.c0();
            } else if (arrayList.size() >= 2) {
                if (nf6.c() <= 0) {
                    a0 = wi6.M0(2131748540, null);
                } else if (nf6.c() >= 100) {
                    a0 = wi6.M0(2131748539, null);
                } else {
                    a0 = wi6.a0(null, null, 2131748541, String.format("%d%%", Integer.valueOf(nf6.c())));
                }
                arrayList.set(1, new pf6(2, 0, 0, 0, a0));
                vf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    tf6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final void n(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        tq6Var.m(false, true, f);
        bm.h3(tq6Var.I, 450L);
        View view2 = tq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        tq6Var.P = null;
        tq6Var.invalidate();
        tq6Var.R.a(false, true);
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        u39 u39Var = ((x39) this.b).h.H0;
        if (u39Var != null) {
            u39Var.d();
        }
    }

    @Override
    public final boolean o2() {
        return true;
    }

    @Override
    public final void onFirstFrameRendered() {
        xu6 xu6Var = (xu6) this.b;
        Surface surface = xu6Var.v1;
        if (surface != null) {
            xu6Var.c1.x(surface);
            xu6Var.y1 = true;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        cx8 cx8Var = (cx8) this.b;
        ctc ctcVar = cx8Var.y;
        if (ctcVar == null) {
            return;
        }
        boolean c0 = ctcVar.c0();
        bx8 bx8Var = cx8Var.N;
        if (c0) {
            bm.g3(bx8Var);
        } else {
            bm.r(bx8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        k0a k0aVar = ((cx8) this.b).x;
        if (k0aVar != null) {
            float f2 = i / i2;
            if (Math.abs(k0aVar.A0 - f2) >= 1.0E-4f) {
                k0aVar.A0 = f2;
                k0aVar.requestLayout();
            }
        }
    }

    @Override
    public final void p0() {
        bnb bnbVar = (bnb) this.b;
        bnbVar.e0.a.l();
        bnbVar.E0.setViewHidden(false);
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        ei8 ei8Var = (ei8) this.b;
        ei8Var.removeSelfFromStack();
        if (!z) {
            ei8Var.a0(ei8Var.b, ei8Var.c, z2, i);
        }
    }

    @Override
    public final void r() {
        xu6 xu6Var = (xu6) this.b;
        if (xu6Var.v1 != null) {
            xu6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean s(int i) {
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
        xu3.e(String.valueOf(i));
        return false;
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= ((int[]) this.b).length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!s(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    vi6.i(ho4.n(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        xu3.e(String.valueOf(i));
        return null;
    }

    @Override
    public final void t(u03 u03Var) {
        jt7 jt7Var = (jt7) this.b;
        jt7Var.t1 = true;
        String str = u03Var.c;
        jt7Var.D1.setText(str);
        jt7Var.C0(str, u03Var);
        jt7Var.t1 = false;
        bm.h3(new hb7(this, (byte) 12), 300L);
        jt7Var.F1.requestFocus();
        it7 it7Var = jt7Var.F1;
        it7Var.setSelection(it7Var.length());
    }

    public final String toString() {
        switch (this.a) {
            case 16:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (s(i)) {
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
    public final void u(View view, float f, float f2) {
        tq6 tq6Var = (tq6) this.b;
        tq6.n(view, f, f2);
        tq6Var.m(false, true, f);
        bm.h3(tq6Var.I, 450L);
        tq6Var.P = null;
        tq6Var.invalidate();
        tq6Var.R.a(false, true);
    }

    @Override
    public final void v() {
        s94 s94Var = ((xu6) this.b).Y;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override
    public final void v0() {
        bnb bnbVar = (bnb) this.b;
        if (bnbVar.k0 != null) {
            bnbVar.x0(null, true);
        }
        bnbVar.E0.setViewHidden(true);
    }

    @Override
    public final boolean y0() {
        if (bm.G3()) {
            ((jg5) this.b).Y0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void z() {
        wb wbVar = ((bnb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void C0() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void b(buc bucVar) {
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
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void M(float f, float f2) {
    }

    @Override
    public final void onError(ctc ctcVar, Exception exc) {
    }

    @Override
    public final void p(float f, float f2) {
    }

    @Override
    public final Object mo8get() {
        dm4 dm4Var = (dm4) ((kx5) this.b).a;
        dm4Var.getClass();
        zka zkaVar = zka.a;
        return zka.a(dm4Var);
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    public en4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public en4(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public en4(wh8 wh8Var) {
        this.a = (byte) 27;
        this.b = (jyd) wh8Var.b;
    }
}
