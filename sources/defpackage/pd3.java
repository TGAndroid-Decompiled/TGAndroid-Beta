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
public final class pd3 implements bq3, vsa, b69, u9, hq5, lna, og8, c69, w58, u7a, ml2, rqc, a13, qj9, ai8, b4a, yz7 {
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
                this.b = new wo6();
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

    public final wu6 B(nx4 nx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        hy4 hy4Var = (hy4) sparseArray.get(nx4Var.a);
        if (hy4Var == null) {
            int i = nx4Var.b;
            int i2 = nx4Var.a;
            long j = nx4Var.d;
            String str = nx4Var.e;
            hy4Var = new hy4(nx4Var, new wu6(i, i2, nx4Var.f, nx4Var.g, nx4Var.h, nx4Var.i, j, nx4Var.j, str, nx4Var.c));
            sparseArray.put(i2, hy4Var);
        }
        return hy4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((wo6) this.b).f(j);
    }

    public final pd3 D(mq5 mq5Var) {
        f66 f66Var = (f66) this.b;
        LatLng latLng = new LatLng(mq5Var.a, mq5Var.b);
        f66Var.getClass();
        double d2 = f66Var.b;
        double d3 = latLng.a;
        f66Var.b = Math.min(d2, d3);
        f66Var.c = Math.max(f66Var.c, d3);
        boolean isNaN = Double.isNaN(f66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            f66Var.d = d4;
            f66Var.e = d4;
            return this;
        }
        double d5 = f66Var.d;
        double d6 = f66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                f66Var.d = d4;
                return this;
            }
            f66Var.e = d4;
        }
        return this;
    }

    @Override
    public final boolean E() {
        boolean z;
        dlb dlbVar = (dlb) this.b;
        if (dlbVar.k0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            dlbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        qs6 qs6Var = (qs6) this.b;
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
                                                                        qs6Var.h(i);
                                                                        qs6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    qs6Var.h(i);
                                                                    qs6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                qs6Var.h(i);
                                                                qs6Var.B.f = 3;
                                                                return;
                                                            }
                                                            qs6Var.h(i);
                                                            qs6Var.B.f = 1;
                                                            return;
                                                        }
                                                        qs6Var.h(i);
                                                        qs6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        ms6 k = qs6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        qs6Var.X = qs6Var.p(j);
                                                        return;
                                                    case 159:
                                                        qs6Var.h(i);
                                                        qs6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        qs6Var.h(i);
                                                        qs6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!qs6Var.C) {
                                                            qs6Var.g(i);
                                                            qs6Var.H = qs6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        qs6Var.h(i);
                                                        qs6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        qs6Var.h(i);
                                                        qs6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        qs6Var.T = qs6Var.p(j);
                                                        return;
                                                    case 238:
                                                        qs6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!qs6Var.C) {
                                                            qs6Var.g(i);
                                                            qs6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        qs6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        qs6Var.h(i);
                                                        qs6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw y68.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw y68.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw y68.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw y68.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw y68.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        qs6Var.E = j + qs6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        qs6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        qs6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                qs6Var.B.z = 1;
                                                                return;
                                                            }
                                                            qs6Var.B.z = 2;
                                                            return;
                                                        }
                                                        qs6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        qs6Var.h(i);
                                                        qs6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        qs6Var.h(i);
                                                        qs6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        qs6Var.h(i);
                                                        qs6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        qs6Var.h(i);
                                                        ps6 ps6Var = qs6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        ps6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        qs6Var.h(i);
                                                        qs6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        qs6Var.h(i);
                                                        qs6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        qs6Var.h(i);
                                                        qs6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        qs6Var.h(i);
                                                        qs6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        qs6Var.h(i);
                                                        qs6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        qs6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        qs6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        qs6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                qs6Var.B.u = 2;
                                                                return;
                                                            }
                                                            qs6Var.B.u = 1;
                                                            return;
                                                        }
                                                        qs6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        qs6Var.h(i);
                                                        qs6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        qs6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                qs6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        qs6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                qs6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                qs6Var.h(i);
                                                                int g = no2.g((int) j);
                                                                if (g != -1) {
                                                                    qs6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                qs6Var.h(i);
                                                                int f = no2.f((int) j);
                                                                if (f != -1) {
                                                                    qs6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                qs6Var.h(i);
                                                                qs6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                qs6Var.h(i);
                                                                qs6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            qs6Var.h(i);
                                            qs6Var.B.e = j;
                                            return;
                                        }
                                        qs6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw y68.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw y68.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!qs6Var.C) {
                                qs6Var.g(i);
                                if (qs6Var.J == -1) {
                                    qs6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!qs6Var.C) {
                            qs6Var.g(i);
                            if (qs6Var.K == -1) {
                                qs6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    qs6Var.k(i).c = j;
                    return;
                }
                qs6Var.k(i).b = j;
                return;
            }
            qs6Var.k(i).e = j;
            return;
        }
        qs6Var.h(i);
        ps6 ps6Var2 = qs6Var.B;
        if (j == 1) {
            z = true;
        }
        ps6Var2.b0 = z;
    }

    public final nx4 G(wu6 wu6Var) {
        hy4 hy4Var = (hy4) ((SparseArray) this.b).get(wu6Var.C);
        if (hy4Var != null && hy4Var.b == wu6Var) {
            return hy4Var.a;
        }
        return null;
    }

    public final void H(co6 co6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        mo6 mo6Var = (mo6) this.b;
        boolean z5 = true;
        mo6Var.O = true;
        no6 no6Var = mo6Var.h0;
        no6Var.K = false;
        no6Var.C1(0, false);
        if (bm.O1()) {
            if (no6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (no6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && no6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && no6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            ko6 ko6Var = mo6Var.a;
            if (ko6Var != null && "888".equals(ko6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (no6Var.w) {
                no6Var.r.clear();
                if (!z) {
                    no6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    no6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    no6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    no6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!no6Var.r.isEmpty()) {
                    SharedPreferences e1 = oj7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !no6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !no6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            no6Var.getParentActivity().requestPermissions((String[]) no6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(no6Var.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131751730, "Continue"), null);
                    int i2 = 2131623958;
                    de deVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        deVar.U = ki6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        deVar.U = ki6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624068;
                    } else {
                        deVar.U = ki6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = gyb.F5;
                    alertDialog$Builder.l(i2, 46, gyb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    no6Var.h = no6Var.showDialog(deVar);
                    mo6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        lo6 lo6Var = new lo6((byte) 0, this, co6Var);
        int i4 = co6.G;
        co6Var.h.b.a(z5, z5);
        bm.g3(lo6Var, 400L);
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
            dk.t0(ki6.M0(2131747046, null), pVar);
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
                        return p4f.b(i18, i19, i5, i6);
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
            return p4f.b(i17, i8, i5, i6);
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
        dq6 dq6Var = (dq6) this.b;
        View view = null;
        dq6Var.P = null;
        int childCount = dq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = dq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !dq6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void K1(float f) {
        bl8 bl8Var = (bl8) this.b;
        tf8.e(bl8Var.q1).k(String.valueOf(e21.a.indexOf(bl8Var.x0.getCurrentBrush())), f);
        pqb pqbVar = bl8Var.l1;
        pqbVar.c = f;
        bl8Var.o0(pqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        qs6 qs6Var = (qs6) this.b;
        qs6Var.q0.getClass();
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
                                                if (i == 183 && !qs6Var.C) {
                                                    qs6Var.g(i);
                                                    qs6Var.I = -1;
                                                    qs6Var.J = -1L;
                                                    qs6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            qs6Var.A = obj;
                                            return;
                                        } else if (qs6Var.P != -1 && !qs6Var.S) {
                                            qs6Var.Q = true;
                                            return;
                                        } else {
                                            qs6Var.m();
                                            return;
                                        }
                                    } else if (!qs6Var.C) {
                                        qs6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = qs6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw y68.a("Multiple Segment elements not supported", null);
                                }
                                qs6Var.u = j;
                                qs6Var.t = j2;
                                return;
                            }
                            qs6Var.h(i);
                            qs6Var.B.j = true;
                            return;
                        }
                        qs6Var.D = -1;
                        qs6Var.E = -1L;
                        return;
                    } else if (!qs6Var.C) {
                        qs6Var.g(i);
                        qs6Var.H = -9223372036854775807L;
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
                qs6Var.B = obj2;
                obj2.a = qs6Var.y;
                return;
            }
            qs6Var.f0 = false;
            qs6Var.g0 = 0L;
            return;
        }
        qs6Var.k(i).h = null;
        qs6Var.k(i).i = null;
    }

    @Override
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((lu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        qs6 qs6Var = (qs6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            qs6Var.h(i);
                            qs6Var.B.c0 = str;
                            return;
                        }
                        qs6Var.h(i);
                        qs6Var.B.b = str;
                        return;
                    }
                    qs6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw y68.a("DocType " + str + " not supported", null);
                } else {
                    qs6Var.y = str.equals("webm");
                    return;
                }
            }
            qs6Var.h(i);
            qs6Var.B.c = str;
            return;
        }
        qs6Var.k(i).h = str;
    }

    public final void P(oy4 oy4Var, gy4 gy4Var) {
        boolean z;
        nx4 nx4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            hy4 hy4Var = (hy4) ((SparseArray) this.b).valueAt(size);
            nx4 nx4Var2 = hy4Var.a;
            nx4 c2 = oy4Var.c(nx4Var2.a, nx4Var2.c);
            if (c2 == null) {
                c2 = oy4Var.c(hy4Var.a.a, !nx4Var.c);
            }
            if (c2 == null) {
                if (!gy4Var.d(hy4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != hy4Var.a) {
                wu6 wu6Var = hy4Var.b;
                if (TextUtils.equals(wu6Var.I, c2.e) && wu6Var.H == c2.j && wu6Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                wu6Var.B = c2.b;
                wu6Var.D = c2.d;
                wu6Var.I = c2.e;
                wu6Var.J = c2.f;
                wu6Var.E = c2.g;
                wu6Var.F = c2.h;
                wu6Var.G = c2.i;
                wu6Var.H = c2.j;
                if (z) {
                    synchronized (wu6Var) {
                        wu6Var.V = false;
                        wu6Var.W = false;
                        wu6Var.m = 0L;
                        wu6Var.P = 0L;
                        wu6Var.b = c2.c;
                    }
                }
                hy4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        bm.r(dq6Var.I);
        dq6.k(dq6Var);
        dq6Var.m(true, false, f);
        dq6Var.invalidate();
        dq6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void Y() {
        dlb dlbVar = (dlb) this.b;
        dlbVar.e0.a.i();
        dlbVar.E0.setViewHidden(false);
    }

    @Override
    public final void a(float f) {
        ki8 ki8Var = (ki8) this.b;
        ji8[] ji8VarArr = ki8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || ji8VarArr[1].getVisibility() == 0) {
            if (ki8Var.w) {
                ji8 ji8Var = ji8VarArr[0];
                ji8Var.setTranslationX((-f) * ji8Var.getMeasuredWidth());
                ji8VarArr[1].setTranslationX(ji8VarArr[0].getMeasuredWidth() - (f * ji8VarArr[0].getMeasuredWidth()));
            } else {
                ji8 ji8Var2 = ji8VarArr[0];
                ji8Var2.setTranslationX(ji8Var2.getMeasuredWidth() * f);
                ji8VarArr[1].setTranslationX((f * ji8VarArr[0].getMeasuredWidth()) - ji8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                ji8 ji8Var3 = ji8VarArr[0];
                ji8VarArr[0] = ji8VarArr[1];
                ji8VarArr[1] = ji8Var3;
                ji8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        ki8 ki8Var = (ki8) this.b;
        ji8[] ji8VarArr = ki8Var.n;
        if (ji8VarArr[0].e == i) {
            return;
        }
        if (i == ki8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ki8Var.e = z2;
        ji8 ji8Var = ji8VarArr[1];
        ji8Var.e = i;
        ji8Var.setVisibility(0);
        ki8Var.p0(true);
        ki8Var.w = z;
        t7 t7Var = ki8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(ki6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(ki6.M0(2131745404, null));
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f(ArrayList arrayList) {
        ((lu5) this.b).e(arrayList, false);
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
        bl8 bl8Var = (bl8) this.b;
        e21 currentBrush = bl8Var.x0.getCurrentBrush();
        int i = bl8Var.q1;
        if (currentBrush == null) {
            return tf8.e(i).i;
        }
        return tf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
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
        pg8 pg8Var = (pg8) this.b;
        int size = pg8Var.b.size();
        wb wbVar = pg8Var.T;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            pg8Var.T.setPivotY(0.0f);
            pg8Var.c0(false);
            return;
        }
        wbVar.invalidate();
        pg8Var.c0(true);
    }

    @Override
    public final void h0() {
        dlb dlbVar = (dlb) this.b;
        if (dlbVar.k0 != null) {
            dlbVar.x0(null, true);
        }
        dlbVar.E0.setViewHidden(true);
    }

    @Override
    public final void i(Editable editable) {
        pg8 pg8Var = (pg8) this.b;
        mx3 mx3Var = pg8Var.P;
        pg8Var.a = editable;
        mx3Var.setText(editable);
    }

    @Override
    public final boolean i0() {
        return false;
    }

    @Override
    public final void k(boolean z, float f) {
        String a0;
        hf6 hf6Var = (hf6) this.b;
        jf6 jf6Var = hf6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != bf6.c()) {
            bf6.g = q4f.b(round, 0, 100);
            bf6.k();
            bf6.d(false);
            jf6Var.e0();
            ArrayList arrayList = jf6Var.s;
            if (arrayList.isEmpty()) {
                jf6Var.d0();
            } else if (arrayList.size() >= 2) {
                if (bf6.c() <= 0) {
                    a0 = ki6.M0(2131748589, null);
                } else if (bf6.c() >= 100) {
                    a0 = ki6.M0(2131748588, null);
                } else {
                    a0 = ki6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(bf6.c())));
                }
                arrayList.set(1, new df6(2, 0, 0, 0, a0));
                jf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    hf6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
        pg8 pg8Var = (pg8) this.b;
        pg8Var.removeSelfFromStack();
        if (!z) {
            pg8Var.b0(pg8Var.b, pg8Var.c, z2, i);
        }
    }

    @Override
    public final void m(x03 x03Var) {
        hs7 hs7Var = (hs7) this.b;
        hs7Var.t1 = true;
        String str = x03Var.c;
        hs7Var.D1.setText(str);
        hs7Var.B0(str, x03Var);
        hs7Var.t1 = false;
        bm.g3(new da7(this, (byte) 13), 300L);
        hs7Var.F1.requestFocus();
        gs7 gs7Var = hs7Var.F1;
        gs7Var.setSelection(gs7Var.length());
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        dq6Var.m(false, true, f);
        bm.g3(dq6Var.I, 450L);
        View view2 = dq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        dq6Var.P = null;
        dq6Var.invalidate();
        dq6Var.R.a(false, true);
    }

    @Override
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override
    public final void onFirstFrameRendered() {
        wt6 wt6Var = (wt6) this.b;
        Surface surface = wt6Var.v1;
        if (surface != null) {
            wt6Var.c1.w(surface);
            wt6Var.y1 = true;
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
        wt6 wt6Var = (wt6) this.b;
        if (wt6Var.v1 != null) {
            wt6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean q0() {
        if (bm.F3()) {
            ((xf5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    public final t65 r() {
        f66 f66Var = (f66) this.b;
        n7f.j("no included points", !Double.isNaN(f66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(f66Var.b, f66Var.d), new LatLng(f66Var.c, f66Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        gr8 gr8Var = (gr8) this.b;
        xw5 g = rddVar.a.g(519);
        gr8Var.r = g;
        gr8Var.d.setPadding(g.a, g.b, g.c, g.d);
        gr8Var.c.requestLayout();
        return rdd.b;
    }

    @Override
    public final void t() {
        v94 v94Var = ((wt6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override
    public final void u() {
        wb wbVar = ((dlb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void v(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        dq6Var.m(false, true, f);
        bm.g3(dq6Var.I, 450L);
        dq6Var.P = null;
        dq6Var.invalidate();
        dq6Var.R.a(false, true);
    }

    @Override
    public final void v1(View view, float f, float f2) {
        dq6 dq6Var = (dq6) this.b;
        dq6.n(view, f, f2);
        dq6Var.m(false, false, f);
        dq6Var.invalidate();
    }

    @Override
    public final void w() {
        dlb dlbVar = (dlb) this.b;
        if (dlbVar.D0) {
            dlbVar.D0 = false;
            return;
        }
        dlbVar.L0.b(1);
        dlbVar.s((e21) e21.a.get(0));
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
                throw dv7.a();
            }
            throw dv7.a();
        }
        throw dv7.a();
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
    public final void b(uqc uqcVar) {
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
                jm4 jm4Var = (jm4) ((ax5) this.b).a;
                jm4Var.getClass();
                dja djaVar = dja.a;
                return dja.a(jm4Var);
            default:
                return this.b;
        }
    }
}
