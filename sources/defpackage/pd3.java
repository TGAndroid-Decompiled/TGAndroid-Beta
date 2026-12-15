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
public final class pd3 implements bq3, ssa, y59, u9, eq5, ina, lg8, z59, t58, r7a, ml2, nqc, a13, nj9, xh8, y3a, vz7 {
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
                this.b = new to6();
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

    public final tu6 B(kx4 kx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        ey4 ey4Var = (ey4) sparseArray.get(kx4Var.a);
        if (ey4Var == null) {
            int i = kx4Var.b;
            int i2 = kx4Var.a;
            long j = kx4Var.d;
            String str = kx4Var.e;
            ey4Var = new ey4(kx4Var, new tu6(i, i2, kx4Var.f, kx4Var.g, kx4Var.h, kx4Var.i, j, kx4Var.j, str, kx4Var.c));
            sparseArray.put(i2, ey4Var);
        }
        return ey4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((to6) this.b).f(j);
    }

    public final pd3 D(jq5 jq5Var) {
        c66 c66Var = (c66) this.b;
        LatLng latLng = new LatLng(jq5Var.a, jq5Var.b);
        c66Var.getClass();
        double d2 = c66Var.b;
        double d3 = latLng.a;
        c66Var.b = Math.min(d2, d3);
        c66Var.c = Math.max(c66Var.c, d3);
        boolean isNaN = Double.isNaN(c66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            c66Var.d = d4;
            c66Var.e = d4;
            return this;
        }
        double d5 = c66Var.d;
        double d6 = c66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                c66Var.d = d4;
                return this;
            }
            c66Var.e = d4;
        }
        return this;
    }

    @Override
    public final boolean E() {
        boolean z;
        ykb ykbVar = (ykb) this.b;
        if (ykbVar.k0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ykbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        ns6 ns6Var = (ns6) this.b;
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
                                                                        ns6Var.h(i);
                                                                        ns6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    ns6Var.h(i);
                                                                    ns6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                ns6Var.h(i);
                                                                ns6Var.B.f = 3;
                                                                return;
                                                            }
                                                            ns6Var.h(i);
                                                            ns6Var.B.f = 1;
                                                            return;
                                                        }
                                                        ns6Var.h(i);
                                                        ns6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        js6 k = ns6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        ns6Var.X = ns6Var.p(j);
                                                        return;
                                                    case 159:
                                                        ns6Var.h(i);
                                                        ns6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        ns6Var.h(i);
                                                        ns6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!ns6Var.C) {
                                                            ns6Var.g(i);
                                                            ns6Var.H = ns6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        ns6Var.h(i);
                                                        ns6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        ns6Var.h(i);
                                                        ns6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        ns6Var.T = ns6Var.p(j);
                                                        return;
                                                    case 238:
                                                        ns6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!ns6Var.C) {
                                                            ns6Var.g(i);
                                                            ns6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        ns6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        ns6Var.h(i);
                                                        ns6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw v68.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw v68.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw v68.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw v68.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw v68.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        ns6Var.E = j + ns6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        ns6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        ns6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ns6Var.B.z = 1;
                                                                return;
                                                            }
                                                            ns6Var.B.z = 2;
                                                            return;
                                                        }
                                                        ns6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        ns6Var.h(i);
                                                        ns6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        ns6Var.h(i);
                                                        ns6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        ns6Var.h(i);
                                                        ns6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        ns6Var.h(i);
                                                        ms6 ms6Var = ns6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        ms6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        ns6Var.h(i);
                                                        ns6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        ns6Var.h(i);
                                                        ns6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        ns6Var.h(i);
                                                        ns6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        ns6Var.h(i);
                                                        ns6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        ns6Var.h(i);
                                                        ns6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        ns6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        ns6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        ns6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ns6Var.B.u = 2;
                                                                return;
                                                            }
                                                            ns6Var.B.u = 1;
                                                            return;
                                                        }
                                                        ns6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        ns6Var.h(i);
                                                        ns6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        ns6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                ns6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        ns6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ns6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                ns6Var.h(i);
                                                                int g = no2.g((int) j);
                                                                if (g != -1) {
                                                                    ns6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                ns6Var.h(i);
                                                                int f = no2.f((int) j);
                                                                if (f != -1) {
                                                                    ns6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                ns6Var.h(i);
                                                                ns6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                ns6Var.h(i);
                                                                ns6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            ns6Var.h(i);
                                            ns6Var.B.e = j;
                                            return;
                                        }
                                        ns6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw v68.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw v68.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!ns6Var.C) {
                                ns6Var.g(i);
                                if (ns6Var.J == -1) {
                                    ns6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!ns6Var.C) {
                            ns6Var.g(i);
                            if (ns6Var.K == -1) {
                                ns6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    ns6Var.k(i).c = j;
                    return;
                }
                ns6Var.k(i).b = j;
                return;
            }
            ns6Var.k(i).e = j;
            return;
        }
        ns6Var.h(i);
        ms6 ms6Var2 = ns6Var.B;
        if (j == 1) {
            z = true;
        }
        ms6Var2.b0 = z;
    }

    public final kx4 G(tu6 tu6Var) {
        ey4 ey4Var = (ey4) ((SparseArray) this.b).get(tu6Var.C);
        if (ey4Var != null && ey4Var.b == tu6Var) {
            return ey4Var.a;
        }
        return null;
    }

    public final void H(zn6 zn6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        jo6 jo6Var = (jo6) this.b;
        boolean z5 = true;
        jo6Var.O = true;
        ko6 ko6Var = jo6Var.h0;
        ko6Var.K = false;
        ko6Var.C1(0, false);
        if (bm.O1()) {
            if (ko6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ko6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && ko6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && ko6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            ho6 ho6Var = jo6Var.a;
            if (ho6Var != null && "888".equals(ho6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (ko6Var.w) {
                ko6Var.r.clear();
                if (!z) {
                    ko6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    ko6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    ko6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    ko6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ko6Var.r.isEmpty()) {
                    SharedPreferences e1 = lj7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !ko6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ko6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ko6Var.getParentActivity().requestPermissions((String[]) ko6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            bg4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                    alertDialog$Builder.j(hi6.M0(2131751730, "Continue"), null);
                    int i2 = 2131623958;
                    de deVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        deVar.U = hi6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        deVar.U = hi6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624068;
                    } else {
                        deVar.U = hi6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = cyb.F5;
                    alertDialog$Builder.l(i2, 46, cyb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ko6Var.h = ko6Var.showDialog(deVar);
                    jo6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        io6 io6Var = new io6((byte) 0, this, zn6Var);
        int i4 = zn6.G;
        zn6Var.h.b.a(z5, z5);
        bm.g3(io6Var, 400L);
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
            dk.t0(hi6.M0(2131747046, null), pVar);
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
                        return l4f.b(i18, i19, i5, i6);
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
            return l4f.b(i17, i8, i5, i6);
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
        aq6 aq6Var = (aq6) this.b;
        View view = null;
        aq6Var.P = null;
        int childCount = aq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = aq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !aq6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void K1(float f) {
        yk8 yk8Var = (yk8) this.b;
        qf8.e(yk8Var.q1).k(String.valueOf(e21.a.indexOf(yk8Var.x0.getCurrentBrush())), f);
        jqb jqbVar = yk8Var.l1;
        jqbVar.c = f;
        yk8Var.o0(jqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        ns6 ns6Var = (ns6) this.b;
        ns6Var.q0.getClass();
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
                                                if (i == 183 && !ns6Var.C) {
                                                    ns6Var.g(i);
                                                    ns6Var.I = -1;
                                                    ns6Var.J = -1L;
                                                    ns6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            ns6Var.A = obj;
                                            return;
                                        } else if (ns6Var.P != -1 && !ns6Var.S) {
                                            ns6Var.Q = true;
                                            return;
                                        } else {
                                            ns6Var.m();
                                            return;
                                        }
                                    } else if (!ns6Var.C) {
                                        ns6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = ns6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw v68.a("Multiple Segment elements not supported", null);
                                }
                                ns6Var.u = j;
                                ns6Var.t = j2;
                                return;
                            }
                            ns6Var.h(i);
                            ns6Var.B.j = true;
                            return;
                        }
                        ns6Var.D = -1;
                        ns6Var.E = -1L;
                        return;
                    } else if (!ns6Var.C) {
                        ns6Var.g(i);
                        ns6Var.H = -9223372036854775807L;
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
                ns6Var.B = obj2;
                obj2.a = ns6Var.y;
                return;
            }
            ns6Var.f0 = false;
            ns6Var.g0 = 0L;
            return;
        }
        ns6Var.k(i).h = null;
        ns6Var.k(i).i = null;
    }

    @Override
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((iu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        ns6 ns6Var = (ns6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            ns6Var.h(i);
                            ns6Var.B.c0 = str;
                            return;
                        }
                        ns6Var.h(i);
                        ns6Var.B.b = str;
                        return;
                    }
                    ns6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw v68.a("DocType " + str + " not supported", null);
                } else {
                    ns6Var.y = str.equals("webm");
                    return;
                }
            }
            ns6Var.h(i);
            ns6Var.B.c = str;
            return;
        }
        ns6Var.k(i).h = str;
    }

    public final void P(ly4 ly4Var, dy4 dy4Var) {
        boolean z;
        kx4 kx4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            ey4 ey4Var = (ey4) ((SparseArray) this.b).valueAt(size);
            kx4 kx4Var2 = ey4Var.a;
            kx4 c2 = ly4Var.c(kx4Var2.a, kx4Var2.c);
            if (c2 == null) {
                c2 = ly4Var.c(ey4Var.a.a, !kx4Var.c);
            }
            if (c2 == null) {
                if (!dy4Var.d(ey4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != ey4Var.a) {
                tu6 tu6Var = ey4Var.b;
                if (TextUtils.equals(tu6Var.I, c2.e) && tu6Var.H == c2.j && tu6Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                tu6Var.B = c2.b;
                tu6Var.D = c2.d;
                tu6Var.I = c2.e;
                tu6Var.J = c2.f;
                tu6Var.E = c2.g;
                tu6Var.F = c2.h;
                tu6Var.G = c2.i;
                tu6Var.H = c2.j;
                if (z) {
                    synchronized (tu6Var) {
                        tu6Var.V = false;
                        tu6Var.W = false;
                        tu6Var.m = 0L;
                        tu6Var.P = 0L;
                        tu6Var.b = c2.c;
                    }
                }
                ey4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        bm.r(aq6Var.I);
        aq6.k(aq6Var);
        aq6Var.m(true, false, f);
        aq6Var.invalidate();
        aq6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void Y() {
        ykb ykbVar = (ykb) this.b;
        ykbVar.e0.a.i();
        ykbVar.E0.setViewHidden(false);
    }

    @Override
    public final void a(float f) {
        hi8 hi8Var = (hi8) this.b;
        gi8[] gi8VarArr = hi8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || gi8VarArr[1].getVisibility() == 0) {
            if (hi8Var.w) {
                gi8 gi8Var = gi8VarArr[0];
                gi8Var.setTranslationX((-f) * gi8Var.getMeasuredWidth());
                gi8VarArr[1].setTranslationX(gi8VarArr[0].getMeasuredWidth() - (f * gi8VarArr[0].getMeasuredWidth()));
            } else {
                gi8 gi8Var2 = gi8VarArr[0];
                gi8Var2.setTranslationX(gi8Var2.getMeasuredWidth() * f);
                gi8VarArr[1].setTranslationX((f * gi8VarArr[0].getMeasuredWidth()) - gi8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                gi8 gi8Var3 = gi8VarArr[0];
                gi8VarArr[0] = gi8VarArr[1];
                gi8VarArr[1] = gi8Var3;
                gi8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        hi8 hi8Var = (hi8) this.b;
        gi8[] gi8VarArr = hi8Var.n;
        if (gi8VarArr[0].e == i) {
            return;
        }
        if (i == hi8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        hi8Var.e = z2;
        gi8 gi8Var = gi8VarArr[1];
        gi8Var.e = i;
        gi8Var.setVisibility(0);
        hi8Var.p0(true);
        hi8Var.w = z;
        t7 t7Var = hi8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(hi6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(hi6.M0(2131745404, null));
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f(ArrayList arrayList) {
        ((iu5) this.b).e(arrayList, false);
    }

    @Override
    public final void g(Object obj) {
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
        if (hu4Var.c.x(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final float get() {
        yk8 yk8Var = (yk8) this.b;
        e21 currentBrush = yk8Var.x0.getCurrentBrush();
        int i = yk8Var.q1;
        if (currentBrush == null) {
            return qf8.e(i).i;
        }
        return qf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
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
        mg8 mg8Var = (mg8) this.b;
        int size = mg8Var.b.size();
        wb wbVar = mg8Var.T;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            mg8Var.T.setPivotY(0.0f);
            mg8Var.c0(false);
            return;
        }
        wbVar.invalidate();
        mg8Var.c0(true);
    }

    @Override
    public final void h0() {
        ykb ykbVar = (ykb) this.b;
        if (ykbVar.k0 != null) {
            ykbVar.x0(null, true);
        }
        ykbVar.E0.setViewHidden(true);
    }

    @Override
    public final void i(Editable editable) {
        mg8 mg8Var = (mg8) this.b;
        lx3 lx3Var = mg8Var.P;
        mg8Var.a = editable;
        lx3Var.setText(editable);
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final void k(boolean z, float f) {
        String a0;
        ef6 ef6Var = (ef6) this.b;
        gf6 gf6Var = ef6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != ye6.c()) {
            ye6.g = m4f.b(round, 0, 100);
            ye6.k();
            ye6.d(false);
            gf6Var.e0();
            ArrayList arrayList = gf6Var.s;
            if (arrayList.isEmpty()) {
                gf6Var.d0();
            } else if (arrayList.size() >= 2) {
                if (ye6.c() <= 0) {
                    a0 = hi6.M0(2131748589, null);
                } else if (ye6.c() >= 100) {
                    a0 = hi6.M0(2131748588, null);
                } else {
                    a0 = hi6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(ye6.c())));
                }
                arrayList.set(1, new af6(2, 0, 0, 0, a0));
                gf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ef6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
        mg8 mg8Var = (mg8) this.b;
        mg8Var.removeSelfFromStack();
        if (!z) {
            mg8Var.b0(mg8Var.b, mg8Var.c, z2, i);
        }
    }

    @Override
    public final void m(x03 x03Var) {
        es7 es7Var = (es7) this.b;
        es7Var.t1 = true;
        String str = x03Var.c;
        es7Var.D1.setText(str);
        es7Var.B0(str, x03Var);
        es7Var.t1 = false;
        bm.g3(new ca7(this, (byte) 12), 300L);
        es7Var.F1.requestFocus();
        ds7 ds7Var = es7Var.F1;
        ds7Var.setSelection(ds7Var.length());
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        aq6Var.m(false, true, f);
        bm.g3(aq6Var.I, 450L);
        View view2 = aq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        aq6Var.P = null;
        aq6Var.invalidate();
        aq6Var.R.a(false, true);
    }

    @Override
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override
    public final void onFirstFrameRendered() {
        tt6 tt6Var = (tt6) this.b;
        Surface surface = tt6Var.v1;
        if (surface != null) {
            tt6Var.c1.w(surface);
            tt6Var.y1 = true;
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
        tt6 tt6Var = (tt6) this.b;
        if (tt6Var.v1 != null) {
            tt6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean q0() {
        if (bm.F3()) {
            ((uf5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    public final q65 r() {
        c66 c66Var = (c66) this.b;
        j7f.j("no included points", !Double.isNaN(c66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(c66Var.b, c66Var.d), new LatLng(c66Var.c, c66Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        dr8 dr8Var = (dr8) this.b;
        uw5 g = nddVar.a.g(519);
        dr8Var.r = g;
        dr8Var.d.setPadding(g.a, g.b, g.c, g.d);
        dr8Var.c.requestLayout();
        return ndd.b;
    }

    @Override
    public final void t() {
        u94 u94Var = ((tt6) this.b).Y;
        if (u94Var != null) {
            u94Var.a();
        }
    }

    @Override
    public final void u() {
        wb wbVar = ((ykb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void v(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        aq6Var.m(false, true, f);
        bm.g3(aq6Var.I, 450L);
        aq6Var.P = null;
        aq6Var.invalidate();
        aq6Var.R.a(false, true);
    }

    @Override
    public final void v1(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        aq6Var.m(false, false, f);
        aq6Var.invalidate();
    }

    @Override
    public final void w() {
        ykb ykbVar = (ykb) this.b;
        if (ykbVar.D0) {
            ykbVar.D0 = false;
            return;
        }
        ykbVar.L0.b(1);
        ykbVar.s((e21) e21.a.get(0));
    }

    public final float x(tl4 tl4Var, tl4 tl4Var2) {
        int i = (int) tl4Var.b;
        int i2 = (int) tl4Var2.b;
        float K = K((int) tl4Var.a, i, (int) tl4Var2.a, i2);
        float K2 = K((int) tl4Var2.a, i2, (int) tl4Var.a, i);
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
                throw av7.a();
            }
            throw av7.a();
        }
        throw av7.a();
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
    public final void b(qqc qqcVar) {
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
    public final Object mo22get() {
        switch (this.a) {
            case 6:
                im4 im4Var = (im4) ((xw5) this.b).a;
                im4Var.getClass();
                aja ajaVar = aja.a;
                return aja.a(im4Var);
            default:
                return this.b;
        }
    }
}
