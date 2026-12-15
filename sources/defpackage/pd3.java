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
public final class pd3 implements bq3, tsa, z59, u9, fq5, jna, mg8, a69, u58, s7a, ml2, pqc, a13, oj9, yh8, z3a, wz7 {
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
                this.b = new uo6();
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

    public final uu6 B(lx4 lx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        fy4 fy4Var = (fy4) sparseArray.get(lx4Var.a);
        if (fy4Var == null) {
            int i = lx4Var.b;
            int i2 = lx4Var.a;
            long j = lx4Var.d;
            String str = lx4Var.e;
            fy4Var = new fy4(lx4Var, new uu6(i, i2, lx4Var.f, lx4Var.g, lx4Var.h, lx4Var.i, j, lx4Var.j, str, lx4Var.c));
            sparseArray.put(i2, fy4Var);
        }
        return fy4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((uo6) this.b).f(j);
    }

    public final pd3 D(kq5 kq5Var) {
        d66 d66Var = (d66) this.b;
        LatLng latLng = new LatLng(kq5Var.a, kq5Var.b);
        d66Var.getClass();
        double d2 = d66Var.b;
        double d3 = latLng.a;
        d66Var.b = Math.min(d2, d3);
        d66Var.c = Math.max(d66Var.c, d3);
        boolean isNaN = Double.isNaN(d66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            d66Var.d = d4;
            d66Var.e = d4;
            return this;
        }
        double d5 = d66Var.d;
        double d6 = d66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                d66Var.d = d4;
                return this;
            }
            d66Var.e = d4;
        }
        return this;
    }

    @Override
    public final boolean E() {
        boolean z;
        blb blbVar = (blb) this.b;
        if (blbVar.k0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            blbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        os6 os6Var = (os6) this.b;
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
                                                                        os6Var.h(i);
                                                                        os6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    os6Var.h(i);
                                                                    os6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                os6Var.h(i);
                                                                os6Var.B.f = 3;
                                                                return;
                                                            }
                                                            os6Var.h(i);
                                                            os6Var.B.f = 1;
                                                            return;
                                                        }
                                                        os6Var.h(i);
                                                        os6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        ks6 k = os6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        os6Var.X = os6Var.p(j);
                                                        return;
                                                    case 159:
                                                        os6Var.h(i);
                                                        os6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        os6Var.h(i);
                                                        os6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!os6Var.C) {
                                                            os6Var.g(i);
                                                            os6Var.H = os6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        os6Var.h(i);
                                                        os6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        os6Var.h(i);
                                                        os6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        os6Var.T = os6Var.p(j);
                                                        return;
                                                    case 238:
                                                        os6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!os6Var.C) {
                                                            os6Var.g(i);
                                                            os6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        os6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        os6Var.h(i);
                                                        os6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw w68.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw w68.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw w68.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw w68.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw w68.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        os6Var.E = j + os6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        os6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        os6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                os6Var.B.z = 1;
                                                                return;
                                                            }
                                                            os6Var.B.z = 2;
                                                            return;
                                                        }
                                                        os6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        os6Var.h(i);
                                                        os6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        os6Var.h(i);
                                                        os6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        os6Var.h(i);
                                                        os6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        os6Var.h(i);
                                                        ns6 ns6Var = os6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        ns6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        os6Var.h(i);
                                                        os6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        os6Var.h(i);
                                                        os6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        os6Var.h(i);
                                                        os6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        os6Var.h(i);
                                                        os6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        os6Var.h(i);
                                                        os6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        os6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        os6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        os6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                os6Var.B.u = 2;
                                                                return;
                                                            }
                                                            os6Var.B.u = 1;
                                                            return;
                                                        }
                                                        os6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        os6Var.h(i);
                                                        os6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        os6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                os6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        os6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                os6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                os6Var.h(i);
                                                                int g = no2.g((int) j);
                                                                if (g != -1) {
                                                                    os6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                os6Var.h(i);
                                                                int f = no2.f((int) j);
                                                                if (f != -1) {
                                                                    os6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                os6Var.h(i);
                                                                os6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                os6Var.h(i);
                                                                os6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            os6Var.h(i);
                                            os6Var.B.e = j;
                                            return;
                                        }
                                        os6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw w68.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw w68.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!os6Var.C) {
                                os6Var.g(i);
                                if (os6Var.J == -1) {
                                    os6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!os6Var.C) {
                            os6Var.g(i);
                            if (os6Var.K == -1) {
                                os6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    os6Var.k(i).c = j;
                    return;
                }
                os6Var.k(i).b = j;
                return;
            }
            os6Var.k(i).e = j;
            return;
        }
        os6Var.h(i);
        ns6 ns6Var2 = os6Var.B;
        if (j == 1) {
            z = true;
        }
        ns6Var2.b0 = z;
    }

    public final lx4 G(uu6 uu6Var) {
        fy4 fy4Var = (fy4) ((SparseArray) this.b).get(uu6Var.C);
        if (fy4Var != null && fy4Var.b == uu6Var) {
            return fy4Var.a;
        }
        return null;
    }

    public final void H(ao6 ao6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ko6 ko6Var = (ko6) this.b;
        boolean z5 = true;
        ko6Var.O = true;
        lo6 lo6Var = ko6Var.h0;
        lo6Var.K = false;
        lo6Var.C1(0, false);
        if (bm.O1()) {
            if (lo6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (lo6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && lo6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && lo6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            io6 io6Var = ko6Var.a;
            if (io6Var != null && "888".equals(io6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (lo6Var.w) {
                lo6Var.r.clear();
                if (!z) {
                    lo6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    lo6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    lo6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    lo6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!lo6Var.r.isEmpty()) {
                    SharedPreferences e1 = mj7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !lo6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !lo6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            lo6Var.getParentActivity().requestPermissions((String[]) lo6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                    alertDialog$Builder.j(ii6.M0(2131751730, "Continue"), null);
                    int i2 = 2131623958;
                    de deVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        deVar.U = ii6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        deVar.U = ii6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624068;
                    } else {
                        deVar.U = ii6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = eyb.F5;
                    alertDialog$Builder.l(i2, 46, eyb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    lo6Var.h = lo6Var.showDialog(deVar);
                    ko6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        jo6 jo6Var = new jo6((byte) 0, this, ao6Var);
        int i4 = ao6.G;
        ao6Var.h.b.a(z5, z5);
        bm.g3(jo6Var, 400L);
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
            dk.t0(ii6.M0(2131747046, null), pVar);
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
                        return n4f.b(i18, i19, i5, i6);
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
            return n4f.b(i17, i8, i5, i6);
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
        bq6 bq6Var = (bq6) this.b;
        View view = null;
        bq6Var.P = null;
        int childCount = bq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = bq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !bq6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void K1(float f) {
        zk8 zk8Var = (zk8) this.b;
        rf8.e(zk8Var.q1).k(String.valueOf(e21.a.indexOf(zk8Var.x0.getCurrentBrush())), f);
        nqb nqbVar = zk8Var.l1;
        nqbVar.c = f;
        zk8Var.o0(nqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        os6 os6Var = (os6) this.b;
        os6Var.q0.getClass();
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
                                                if (i == 183 && !os6Var.C) {
                                                    os6Var.g(i);
                                                    os6Var.I = -1;
                                                    os6Var.J = -1L;
                                                    os6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            os6Var.A = obj;
                                            return;
                                        } else if (os6Var.P != -1 && !os6Var.S) {
                                            os6Var.Q = true;
                                            return;
                                        } else {
                                            os6Var.m();
                                            return;
                                        }
                                    } else if (!os6Var.C) {
                                        os6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = os6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw w68.a("Multiple Segment elements not supported", null);
                                }
                                os6Var.u = j;
                                os6Var.t = j2;
                                return;
                            }
                            os6Var.h(i);
                            os6Var.B.j = true;
                            return;
                        }
                        os6Var.D = -1;
                        os6Var.E = -1L;
                        return;
                    } else if (!os6Var.C) {
                        os6Var.g(i);
                        os6Var.H = -9223372036854775807L;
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
                os6Var.B = obj2;
                obj2.a = os6Var.y;
                return;
            }
            os6Var.f0 = false;
            os6Var.g0 = 0L;
            return;
        }
        os6Var.k(i).h = null;
        os6Var.k(i).i = null;
    }

    @Override
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((ju5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        os6 os6Var = (os6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            os6Var.h(i);
                            os6Var.B.c0 = str;
                            return;
                        }
                        os6Var.h(i);
                        os6Var.B.b = str;
                        return;
                    }
                    os6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw w68.a("DocType " + str + " not supported", null);
                } else {
                    os6Var.y = str.equals("webm");
                    return;
                }
            }
            os6Var.h(i);
            os6Var.B.c = str;
            return;
        }
        os6Var.k(i).h = str;
    }

    public final void P(my4 my4Var, ey4 ey4Var) {
        boolean z;
        lx4 lx4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            fy4 fy4Var = (fy4) ((SparseArray) this.b).valueAt(size);
            lx4 lx4Var2 = fy4Var.a;
            lx4 c2 = my4Var.c(lx4Var2.a, lx4Var2.c);
            if (c2 == null) {
                c2 = my4Var.c(fy4Var.a.a, !lx4Var.c);
            }
            if (c2 == null) {
                if (!ey4Var.d(fy4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != fy4Var.a) {
                uu6 uu6Var = fy4Var.b;
                if (TextUtils.equals(uu6Var.I, c2.e) && uu6Var.H == c2.j && uu6Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                uu6Var.B = c2.b;
                uu6Var.D = c2.d;
                uu6Var.I = c2.e;
                uu6Var.J = c2.f;
                uu6Var.E = c2.g;
                uu6Var.F = c2.h;
                uu6Var.G = c2.i;
                uu6Var.H = c2.j;
                if (z) {
                    synchronized (uu6Var) {
                        uu6Var.V = false;
                        uu6Var.W = false;
                        uu6Var.m = 0L;
                        uu6Var.P = 0L;
                        uu6Var.b = c2.c;
                    }
                }
                fy4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bm.r(bq6Var.I);
        bq6.k(bq6Var);
        bq6Var.m(true, false, f);
        bq6Var.invalidate();
        bq6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void Y() {
        blb blbVar = (blb) this.b;
        blbVar.e0.a.i();
        blbVar.E0.setViewHidden(false);
    }

    @Override
    public final void a(float f) {
        ii8 ii8Var = (ii8) this.b;
        hi8[] hi8VarArr = ii8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || hi8VarArr[1].getVisibility() == 0) {
            if (ii8Var.w) {
                hi8 hi8Var = hi8VarArr[0];
                hi8Var.setTranslationX((-f) * hi8Var.getMeasuredWidth());
                hi8VarArr[1].setTranslationX(hi8VarArr[0].getMeasuredWidth() - (f * hi8VarArr[0].getMeasuredWidth()));
            } else {
                hi8 hi8Var2 = hi8VarArr[0];
                hi8Var2.setTranslationX(hi8Var2.getMeasuredWidth() * f);
                hi8VarArr[1].setTranslationX((f * hi8VarArr[0].getMeasuredWidth()) - hi8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                hi8 hi8Var3 = hi8VarArr[0];
                hi8VarArr[0] = hi8VarArr[1];
                hi8VarArr[1] = hi8Var3;
                hi8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        ii8 ii8Var = (ii8) this.b;
        hi8[] hi8VarArr = ii8Var.n;
        if (hi8VarArr[0].e == i) {
            return;
        }
        if (i == ii8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ii8Var.e = z2;
        hi8 hi8Var = hi8VarArr[1];
        hi8Var.e = i;
        hi8Var.setVisibility(0);
        ii8Var.p0(true);
        ii8Var.w = z;
        t7 t7Var = ii8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(ii6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(ii6.M0(2131745404, null));
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f(ArrayList arrayList) {
        ((ju5) this.b).e(arrayList, false);
    }

    @Override
    public final void g(Object obj) {
        int i;
        Map map = (Map) obj;
        iu4 iu4Var = (iu4) this.b;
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
        eu4 eu4Var = (eu4) iu4Var.F.pollFirst();
        if (eu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = eu4Var.a;
        if (iu4Var.c.x(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final float get() {
        zk8 zk8Var = (zk8) this.b;
        e21 currentBrush = zk8Var.x0.getCurrentBrush();
        int i = zk8Var.q1;
        if (currentBrush == null) {
            return rf8.e(i).i;
        }
        return rf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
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
        ng8 ng8Var = (ng8) this.b;
        int size = ng8Var.b.size();
        wb wbVar = ng8Var.T;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            ng8Var.T.setPivotY(0.0f);
            ng8Var.c0(false);
            return;
        }
        wbVar.invalidate();
        ng8Var.c0(true);
    }

    @Override
    public final void h0() {
        blb blbVar = (blb) this.b;
        if (blbVar.k0 != null) {
            blbVar.x0(null, true);
        }
        blbVar.E0.setViewHidden(true);
    }

    @Override
    public final void i(Editable editable) {
        ng8 ng8Var = (ng8) this.b;
        mx3 mx3Var = ng8Var.P;
        ng8Var.a = editable;
        mx3Var.setText(editable);
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final void k(boolean z, float f) {
        String a0;
        ff6 ff6Var = (ff6) this.b;
        hf6 hf6Var = ff6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != ze6.c()) {
            ze6.g = o4f.b(round, 0, 100);
            ze6.k();
            ze6.d(false);
            hf6Var.e0();
            ArrayList arrayList = hf6Var.s;
            if (arrayList.isEmpty()) {
                hf6Var.d0();
            } else if (arrayList.size() >= 2) {
                if (ze6.c() <= 0) {
                    a0 = ii6.M0(2131748589, null);
                } else if (ze6.c() >= 100) {
                    a0 = ii6.M0(2131748588, null);
                } else {
                    a0 = ii6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(ze6.c())));
                }
                arrayList.set(1, new bf6(2, 0, 0, 0, a0));
                hf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ff6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
        ng8 ng8Var = (ng8) this.b;
        ng8Var.removeSelfFromStack();
        if (!z) {
            ng8Var.b0(ng8Var.b, ng8Var.c, z2, i);
        }
    }

    @Override
    public final void m(x03 x03Var) {
        fs7 fs7Var = (fs7) this.b;
        fs7Var.t1 = true;
        String str = x03Var.c;
        fs7Var.D1.setText(str);
        fs7Var.B0(str, x03Var);
        fs7Var.t1 = false;
        bm.g3(new da7(this, (byte) 12), 300L);
        fs7Var.F1.requestFocus();
        es7 es7Var = fs7Var.F1;
        es7Var.setSelection(es7Var.length());
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bq6Var.m(false, true, f);
        bm.g3(bq6Var.I, 450L);
        View view2 = bq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        bq6Var.P = null;
        bq6Var.invalidate();
        bq6Var.R.a(false, true);
    }

    @Override
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override
    public final void onFirstFrameRendered() {
        ut6 ut6Var = (ut6) this.b;
        Surface surface = ut6Var.v1;
        if (surface != null) {
            ut6Var.c1.w(surface);
            ut6Var.y1 = true;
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
        ut6 ut6Var = (ut6) this.b;
        if (ut6Var.v1 != null) {
            ut6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean q0() {
        if (bm.F3()) {
            ((vf5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    public final r65 r() {
        d66 d66Var = (d66) this.b;
        l7f.j("no included points", !Double.isNaN(d66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(d66Var.b, d66Var.d), new LatLng(d66Var.c, d66Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        er8 er8Var = (er8) this.b;
        vw5 g = pddVar.a.g(519);
        er8Var.r = g;
        er8Var.d.setPadding(g.a, g.b, g.c, g.d);
        er8Var.c.requestLayout();
        return pdd.b;
    }

    @Override
    public final void t() {
        v94 v94Var = ((ut6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override
    public final void u() {
        wb wbVar = ((blb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void v(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bq6Var.m(false, true, f);
        bm.g3(bq6Var.I, 450L);
        bq6Var.P = null;
        bq6Var.invalidate();
        bq6Var.R.a(false, true);
    }

    @Override
    public final void v1(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bq6Var.m(false, false, f);
        bq6Var.invalidate();
    }

    @Override
    public final void w() {
        blb blbVar = (blb) this.b;
        if (blbVar.D0) {
            blbVar.D0 = false;
            return;
        }
        blbVar.L0.b(1);
        blbVar.s((e21) e21.a.get(0));
    }

    public final float x(ul4 ul4Var, ul4 ul4Var2) {
        int i = (int) ul4Var.b;
        int i2 = (int) ul4Var2.b;
        float K = K((int) ul4Var.a, i, (int) ul4Var2.a, i2);
        float K2 = K((int) ul4Var2.a, i2, (int) ul4Var.a, i);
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
                throw bv7.a();
            }
            throw bv7.a();
        }
        throw bv7.a();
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
    public final void b(sqc sqcVar) {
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
                jm4 jm4Var = (jm4) ((yw5) this.b).a;
                jm4Var.getClass();
                bja bjaVar = bja.a;
                return bja.a(jm4Var);
            default:
                return this.b;
        }
    }
}
