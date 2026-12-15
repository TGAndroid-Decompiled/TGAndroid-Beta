package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;
public final class pd3 implements zp3, psa, v59, u9, cq5, fna, ig8, w59, q58, o7a, ml2, fqc, a13, kj9, uh8, v3a, sz7 {
    public static pd3 c;
    public static pd3 d;
    public final byte a;
    public Object b;

    public pd3(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new HashMap();
                return;
            case 9:
                this.b = new SparseArray();
                return;
            case 12:
                return;
            default:
                this.b = new ro6();
                return;
        }
    }

    public static pd3 z(boolean z) {
        if (z) {
            pd3 pd3Var = d;
            if (pd3Var == null) {
                Point point = bm.q;
                pd3 pd3Var2 = new pd3("pip_round_", point.x, point.y);
                d = pd3Var2;
                return pd3Var2;
            }
            return pd3Var;
        }
        pd3 pd3Var3 = c;
        if (pd3Var3 == null) {
            Point point2 = bm.q;
            pd3 pd3Var4 = new pd3("pip_floating_", point2.x, point2.y);
            c = pd3Var4;
            return pd3Var4;
        }
        return pd3Var3;
    }

    public final qu6 B(ix4 ix4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        cy4 cy4Var = (cy4) sparseArray.get(ix4Var.a);
        if (cy4Var == null) {
            int i = ix4Var.b;
            int i2 = ix4Var.a;
            long j = ix4Var.d;
            String str = ix4Var.e;
            cy4Var = new cy4(ix4Var, new qu6(i, i2, ix4Var.f, ix4Var.g, ix4Var.h, ix4Var.i, j, ix4Var.j, str, ix4Var.c));
            sparseArray.put(i2, cy4Var);
        }
        return cy4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((ro6) this.b).f(j);
    }

    public final pd3 D(hq5 hq5Var) {
        a66 a66Var = (a66) this.b;
        LatLng latLng = new LatLng(hq5Var.a, hq5Var.b);
        a66Var.getClass();
        double d2 = a66Var.b;
        double d3 = latLng.a;
        a66Var.b = Math.min(d2, d3);
        a66Var.c = Math.max(a66Var.c, d3);
        boolean isNaN = Double.isNaN(a66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            a66Var.d = d4;
            a66Var.e = d4;
            return this;
        }
        double d5 = a66Var.d;
        double d6 = a66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                a66Var.d = d4;
                return this;
            }
            a66Var.e = d4;
        }
        return this;
    }

    @Override
    public final boolean E() {
        boolean z;
        rkb rkbVar = (rkb) this.b;
        if (rkbVar.k0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            rkbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        ls6 ls6Var = (ls6) this.b;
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
                                                                        ls6Var.h(i);
                                                                        ls6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    ls6Var.h(i);
                                                                    ls6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                ls6Var.h(i);
                                                                ls6Var.B.f = 3;
                                                                return;
                                                            }
                                                            ls6Var.h(i);
                                                            ls6Var.B.f = 1;
                                                            return;
                                                        }
                                                        ls6Var.h(i);
                                                        ls6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        hs6 k = ls6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        ls6Var.X = ls6Var.p(j);
                                                        return;
                                                    case 159:
                                                        ls6Var.h(i);
                                                        ls6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        ls6Var.h(i);
                                                        ls6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!ls6Var.C) {
                                                            ls6Var.g(i);
                                                            ls6Var.H = ls6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        ls6Var.h(i);
                                                        ls6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        ls6Var.h(i);
                                                        ls6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        ls6Var.T = ls6Var.p(j);
                                                        return;
                                                    case 238:
                                                        ls6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!ls6Var.C) {
                                                            ls6Var.g(i);
                                                            ls6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        ls6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        ls6Var.h(i);
                                                        ls6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw s68.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw s68.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw s68.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw s68.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw s68.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        ls6Var.E = j + ls6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        ls6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        ls6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ls6Var.B.z = 1;
                                                                return;
                                                            }
                                                            ls6Var.B.z = 2;
                                                            return;
                                                        }
                                                        ls6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        ls6Var.h(i);
                                                        ls6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        ls6Var.h(i);
                                                        ls6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        ls6Var.h(i);
                                                        ls6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        ls6Var.h(i);
                                                        ks6 ks6Var = ls6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        ks6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        ls6Var.h(i);
                                                        ls6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        ls6Var.h(i);
                                                        ls6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        ls6Var.h(i);
                                                        ls6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        ls6Var.h(i);
                                                        ls6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        ls6Var.h(i);
                                                        ls6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        ls6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        ls6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        ls6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ls6Var.B.u = 2;
                                                                return;
                                                            }
                                                            ls6Var.B.u = 1;
                                                            return;
                                                        }
                                                        ls6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        ls6Var.h(i);
                                                        ls6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        ls6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                ls6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        ls6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ls6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                ls6Var.h(i);
                                                                int g = no2.g((int) j);
                                                                if (g != -1) {
                                                                    ls6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                ls6Var.h(i);
                                                                int f = no2.f((int) j);
                                                                if (f != -1) {
                                                                    ls6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                ls6Var.h(i);
                                                                ls6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                ls6Var.h(i);
                                                                ls6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            ls6Var.h(i);
                                            ls6Var.B.e = j;
                                            return;
                                        }
                                        ls6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw s68.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw s68.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!ls6Var.C) {
                                ls6Var.g(i);
                                if (ls6Var.J == -1) {
                                    ls6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!ls6Var.C) {
                            ls6Var.g(i);
                            if (ls6Var.K == -1) {
                                ls6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    ls6Var.k(i).c = j;
                    return;
                }
                ls6Var.k(i).b = j;
                return;
            }
            ls6Var.k(i).e = j;
            return;
        }
        ls6Var.h(i);
        ks6 ks6Var2 = ls6Var.B;
        if (j == 1) {
            z = true;
        }
        ks6Var2.b0 = z;
    }

    public final ix4 G(qu6 qu6Var) {
        cy4 cy4Var = (cy4) ((SparseArray) this.b).get(qu6Var.C);
        if (cy4Var != null && cy4Var.b == qu6Var) {
            return cy4Var.a;
        }
        return null;
    }

    public final void H(xn6 xn6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ho6 ho6Var = (ho6) this.b;
        boolean z5 = true;
        ho6Var.O = true;
        io6 io6Var = ho6Var.h0;
        io6Var.K = false;
        io6Var.C1(0, false);
        if (bm.O1()) {
            if (io6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (io6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && io6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && io6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            fo6 fo6Var = ho6Var.a;
            if (fo6Var != null && "888".equals(fo6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (io6Var.w) {
                io6Var.r.clear();
                if (!z) {
                    io6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    io6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    io6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    io6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!io6Var.r.isEmpty()) {
                    SharedPreferences e1 = ij7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !io6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !io6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            io6Var.getParentActivity().requestPermissions((String[]) io6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
                    alertDialog$Builder.j(fi6.M0(2131751730, "Continue"), null);
                    int i2 = 2131623958;
                    de deVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        deVar.U = fi6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        deVar.U = fi6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624068;
                    } else {
                        deVar.U = fi6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = vxb.F5;
                    alertDialog$Builder.l(i2, 46, vxb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    io6Var.h = io6Var.showDialog(deVar);
                    ho6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        go6 go6Var = new go6((byte) 0, this, xn6Var);
        int i4 = xn6.G;
        xn6Var.h.b.a(z5, z5);
        bm.g3(go6Var, 400L);
    }

    public final void I(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            dk.t0(exc.getMessage(), pVar);
        } else {
            dk.t0(fi6.M0(2131747046, null), pVar);
        }
    }

    public final float J(int i, int i2, int i3, int i4) {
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
        pd3 pd3Var;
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
                    pd3Var = this;
                } else {
                    z2 = false;
                    pd3Var = this;
                    i13 = abs;
                }
                if (z2 == ((bl0) pd3Var.b).b(i11, i12)) {
                    if (i20 == 2) {
                        return b4f.b(i18, i19, i5, i6);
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
            return b4f.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float K(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        bl0 bl0Var = (bl0) this.b;
        float J = J(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = bl0Var.a;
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
            int i10 = bl0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (J(i, i2, (int) (((i5 - i) * f2) + i), i6) + J) - 1.0f;
    }

    @Override
    public final boolean K0(float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        View view = null;
        yp6Var.P = null;
        int childCount = yp6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = yp6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !yp6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void K1(float f) {
        vk8 vk8Var = (vk8) this.b;
        nf8.e(vk8Var.q1).k(String.valueOf(e21.a.indexOf(vk8Var.x0.getCurrentBrush())), f);
        cqb cqbVar = vk8Var.l1;
        cqbVar.c = f;
        vk8Var.o0(cqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        ls6 ls6Var = (ls6) this.b;
        ls6Var.q0.getClass();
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
                                                if (i == 183 && !ls6Var.C) {
                                                    ls6Var.g(i);
                                                    ls6Var.I = -1;
                                                    ls6Var.J = -1L;
                                                    ls6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            ls6Var.A = obj;
                                            return;
                                        } else if (ls6Var.P != -1 && !ls6Var.S) {
                                            ls6Var.Q = true;
                                            return;
                                        } else {
                                            ls6Var.m();
                                            return;
                                        }
                                    } else if (!ls6Var.C) {
                                        ls6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = ls6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw s68.a("Multiple Segment elements not supported", null);
                                }
                                ls6Var.u = j;
                                ls6Var.t = j2;
                                return;
                            }
                            ls6Var.h(i);
                            ls6Var.B.j = true;
                            return;
                        }
                        ls6Var.D = -1;
                        ls6Var.E = -1L;
                        return;
                    } else if (!ls6Var.C) {
                        ls6Var.g(i);
                        ls6Var.H = -9223372036854775807L;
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
                ls6Var.B = obj2;
                obj2.a = ls6Var.y;
                return;
            }
            ls6Var.f0 = false;
            ls6Var.g0 = 0L;
            return;
        }
        ls6Var.k(i).h = null;
        ls6Var.k(i).i = null;
    }

    @Override
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((gu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        ls6 ls6Var = (ls6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            ls6Var.h(i);
                            ls6Var.B.c0 = str;
                            return;
                        }
                        ls6Var.h(i);
                        ls6Var.B.b = str;
                        return;
                    }
                    ls6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw s68.a("DocType " + str + " not supported", null);
                } else {
                    ls6Var.y = str.equals("webm");
                    return;
                }
            }
            ls6Var.h(i);
            ls6Var.B.c = str;
            return;
        }
        ls6Var.k(i).h = str;
    }

    public final void P(jy4 jy4Var, by4 by4Var) {
        boolean z;
        ix4 ix4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            cy4 cy4Var = (cy4) ((SparseArray) this.b).valueAt(size);
            ix4 ix4Var2 = cy4Var.a;
            ix4 c2 = jy4Var.c(ix4Var2.a, ix4Var2.c);
            if (c2 == null) {
                c2 = jy4Var.c(cy4Var.a.a, !ix4Var.c);
            }
            if (c2 == null) {
                if (!by4Var.d(cy4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != cy4Var.a) {
                qu6 qu6Var = cy4Var.b;
                if (TextUtils.equals(qu6Var.I, c2.e) && qu6Var.H == c2.j && qu6Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                qu6Var.B = c2.b;
                qu6Var.D = c2.d;
                qu6Var.I = c2.e;
                qu6Var.J = c2.f;
                qu6Var.E = c2.g;
                qu6Var.F = c2.h;
                qu6Var.G = c2.i;
                qu6Var.H = c2.j;
                if (z) {
                    synchronized (qu6Var) {
                        qu6Var.V = false;
                        qu6Var.W = false;
                        qu6Var.m = 0L;
                        qu6Var.P = 0L;
                        qu6Var.b = c2.c;
                    }
                }
                cy4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        bm.r(yp6Var.I);
        yp6.k(yp6Var);
        yp6Var.m(true, false, f);
        yp6Var.invalidate();
        yp6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void Y() {
        rkb rkbVar = (rkb) this.b;
        rkbVar.e0.a.i();
        rkbVar.E0.setViewHidden(false);
    }

    @Override
    public final void a(float f) {
        ei8 ei8Var = (ei8) this.b;
        di8[] di8VarArr = ei8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || di8VarArr[1].getVisibility() == 0) {
            if (ei8Var.w) {
                di8 di8Var = di8VarArr[0];
                di8Var.setTranslationX((-f) * di8Var.getMeasuredWidth());
                di8VarArr[1].setTranslationX(di8VarArr[0].getMeasuredWidth() - (f * di8VarArr[0].getMeasuredWidth()));
            } else {
                di8 di8Var2 = di8VarArr[0];
                di8Var2.setTranslationX(di8Var2.getMeasuredWidth() * f);
                di8VarArr[1].setTranslationX((f * di8VarArr[0].getMeasuredWidth()) - di8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                di8 di8Var3 = di8VarArr[0];
                di8VarArr[0] = di8VarArr[1];
                di8VarArr[1] = di8Var3;
                di8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        ei8 ei8Var = (ei8) this.b;
        di8[] di8VarArr = ei8Var.n;
        if (di8VarArr[0].e == i) {
            return;
        }
        if (i == ei8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ei8Var.e = z2;
        di8 di8Var = di8VarArr[1];
        di8Var.e = i;
        di8Var.setVisibility(0);
        ei8Var.p0(true);
        ei8Var.w = z;
        t7 t7Var = ei8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(fi6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(fi6.M0(2131745404, null));
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f(ArrayList arrayList) {
        ((gu5) this.b).e(arrayList, false);
    }

    @Override
    public final void g(Object obj) {
        int i;
        Map map = (Map) obj;
        fu4 fu4Var = (fu4) this.b;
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
        bu4 bu4Var = (bu4) fu4Var.F.pollFirst();
        if (bu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = bu4Var.a;
        if (fu4Var.c.y(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final float get() {
        vk8 vk8Var = (vk8) this.b;
        e21 currentBrush = vk8Var.x0.getCurrentBrush();
        int i = vk8Var.q1;
        if (currentBrush == null) {
            return nf8.e(i).i;
        }
        return nf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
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
        jg8 jg8Var = (jg8) this.b;
        int size = jg8Var.b.size();
        wb wbVar = jg8Var.T;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            jg8Var.T.setPivotY(0.0f);
            jg8Var.c0(false);
            return;
        }
        wbVar.invalidate();
        jg8Var.c0(true);
    }

    @Override
    public final void h0() {
        rkb rkbVar = (rkb) this.b;
        if (rkbVar.k0 != null) {
            rkbVar.x0(null, true);
        }
        rkbVar.E0.setViewHidden(true);
    }

    @Override
    public final void i(Editable editable) {
        jg8 jg8Var = (jg8) this.b;
        jx3 jx3Var = jg8Var.P;
        jg8Var.a = editable;
        jx3Var.setText(editable);
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final void k(boolean z, float f) {
        String a0;
        cf6 cf6Var = (cf6) this.b;
        ef6 ef6Var = cf6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != we6.c()) {
            we6.g = c4f.b(round, 0, 100);
            we6.k();
            we6.d(false);
            ef6Var.e0();
            ArrayList arrayList = ef6Var.s;
            if (arrayList.isEmpty()) {
                ef6Var.d0();
            } else if (arrayList.size() >= 2) {
                if (we6.c() <= 0) {
                    a0 = fi6.M0(2131748589, null);
                } else if (we6.c() >= 100) {
                    a0 = fi6.M0(2131748588, null);
                } else {
                    a0 = fi6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(we6.c())));
                }
                arrayList.set(1, new ye6(2, 0, 0, 0, a0));
                ef6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    cf6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
        jg8 jg8Var = (jg8) this.b;
        jg8Var.removeSelfFromStack();
        if (!z) {
            jg8Var.b0(jg8Var.b, jg8Var.c, z2, i);
        }
    }

    @Override
    public final void m(x03 x03Var) {
        bs7 bs7Var = (bs7) this.b;
        bs7Var.t1 = true;
        String str = x03Var.c;
        bs7Var.D1.setText(str);
        bs7Var.B0(str, x03Var);
        bs7Var.t1 = false;
        bm.g3(new z97(this, (byte) 12), 300L);
        bs7Var.F1.requestFocus();
        as7 as7Var = bs7Var.F1;
        as7Var.setSelection(as7Var.length());
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        yp6Var.m(false, true, f);
        bm.g3(yp6Var.I, 450L);
        View view2 = yp6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        yp6Var.P = null;
        yp6Var.invalidate();
        yp6Var.R.a(false, true);
    }

    @Override
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override
    public final void onFirstFrameRendered() {
        rt6 rt6Var = (rt6) this.b;
        Surface surface = rt6Var.v1;
        if (surface != null) {
            rt6Var.c1.p(surface);
            rt6Var.y1 = true;
        }
    }

    public final void p(int r23, int r24, defpackage.yd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd3.p(int, int, yd3):void");
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final void q() {
        rt6 rt6Var = (rt6) this.b;
        if (rt6Var.v1 != null) {
            rt6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean q0() {
        if (bm.F3()) {
            ((sf5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    public final o65 r() {
        a66 a66Var = (a66) this.b;
        z6f.j("no included points", !Double.isNaN(a66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(a66Var.b, a66Var.d), new LatLng(a66Var.c, a66Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        ar8 ar8Var = (ar8) this.b;
        sw5 g = eddVar.a.g(519);
        ar8Var.r = g;
        ar8Var.d.setPadding(g.a, g.b, g.c, g.d);
        ar8Var.c.requestLayout();
        return edd.b;
    }

    @Override
    public final void t() {
        s94 s94Var = ((rt6) this.b).Y;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override
    public final void u() {
        wb wbVar = ((rkb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void v(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        yp6Var.m(false, true, f);
        bm.g3(yp6Var.I, 450L);
        yp6Var.P = null;
        yp6Var.invalidate();
        yp6Var.R.a(false, true);
    }

    @Override
    public final void v1(View view, float f, float f2) {
        yp6 yp6Var = (yp6) this.b;
        yp6.n(view, f, f2);
        yp6Var.m(false, false, f);
        yp6Var.invalidate();
    }

    @Override
    public final void w() {
        rkb rkbVar = (rkb) this.b;
        if (rkbVar.D0) {
            rkbVar.D0 = false;
            return;
        }
        rkbVar.L0.b(1);
        rkbVar.s((e21) e21.a.get(0));
    }

    public final float x(rl4 rl4Var, rl4 rl4Var2) {
        int i = (int) rl4Var.b;
        int i2 = (int) rl4Var2.b;
        float K = K((int) rl4Var.a, i, (int) rl4Var2.a, i2);
        float K2 = K((int) rl4Var2.a, i2, (int) rl4Var.a, i);
        if (Float.isNaN(K)) {
            return K2 / 7.0f;
        }
        if (Float.isNaN(K2)) {
            return K / 7.0f;
        }
        return (K + K2) / 14.0f;
    }

    public final fk y(float f, float f2, int i, int i2) {
        int i3;
        fk b;
        fk b2;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        bl0 bl0Var = (bl0) this.b;
        int min = Math.min(bl0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(bl0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                bl0 bl0Var2 = (bl0) this.b;
                gk gkVar = new gk(bl0Var2, max, max2, min, min2, f);
                int i5 = gkVar.e;
                int i6 = gkVar.c;
                int i7 = i5 + i6;
                int i8 = gkVar.f;
                int i9 = (i8 / 2) + gkVar.d;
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
                    while (i12 < i7 && !bl0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (bl0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (gkVar.a(iArr) && (b2 = gkVar.b(i11, i12, iArr)) != null) {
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
                    if (gkVar.a(iArr) && (b = gkVar.b(i11, i7, iArr)) != null) {
                        return b;
                    }
                }
                ArrayList arrayList = gkVar.b;
                if (!arrayList.isEmpty()) {
                    return (fk) arrayList.get(0);
                }
                throw xu7.a();
            }
            throw xu7.a();
        }
        throw xu7.a();
    }

    @Override
    public final void A() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void b(iqc iqcVar) {
    }

    @Override
    public final void M(float f, float f2) {
    }

    @Override
    public final void o(float f, float f2) {
    }

    public pd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public pd3(String str, int i, int i2) {
        this.a = (byte) 7;
        this.b = a.b.getSharedPreferences(o40.i(i, i2, str, "_"), 0);
    }

    @Override
    public final Object mo21get() {
        switch (this.a) {
            case 6:
                gm4 gm4Var = (gm4) ((vw5) this.b).a;
                gm4Var.getClass();
                xia xiaVar = xia.a;
                return xia.a(gm4Var);
            default:
                return this.b;
        }
    }
}
