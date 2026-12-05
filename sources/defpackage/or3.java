package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class or3 implements k39, xi4, jx7, tq4, s9, yn5, vka, de8, l38, m5a, rk2, vnc, g03, dh9, qf8, s1a, ux7, zmc, nk8, e19, c69 {
    public Object a;

    public or3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = new GestureDetector(context, onGestureListener, null);
    }

    @Override
    public final boolean A() {
        boolean z;
        fib fibVar = (fib) this.a;
        if (fibVar.D0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            fibVar.E0(null, true);
        }
        return z;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        xo8 xo8Var = (xo8) this.a;
        nu5 g = tadVar.a.g(519);
        xo8Var.r = g;
        xo8Var.d.setPadding(g.a, g.b, g.c, g.d);
        xo8Var.c.requestLayout();
        return tad.b;
    }

    @Override
    public final void B() {
        mr6 mr6Var = (mr6) this.a;
        if (mr6Var.v1 != null) {
            mr6Var.Y0(0, 1);
        }
    }

    @Override
    public final void C() {
        x84 x84Var = ((mr6) this.a).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override
    public final void C0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or3.C0(java.lang.Object):void");
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final boolean E() {
        if (pl.E3()) {
            ((nd5) this.a).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void E1(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        sn6Var.m(false, false, f);
        sn6Var.invalidate();
    }

    @Override
    public final void F(d03 d03Var) {
        eq7 eq7Var = (eq7) this.a;
        eq7Var.t1 = true;
        String str = d03Var.c;
        eq7Var.D1.setText(str);
        eq7Var.B0(str, d03Var);
        eq7Var.t1 = false;
        pl.f3(new ob7(this, (byte) 9), 300L);
        eq7Var.F1.requestFocus();
        dq7 dq7Var = eq7Var.F1;
        dq7Var.setSelection(dq7Var.length());
    }

    @Override
    public final void G() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((bs5) this.a).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void H(d69 d69Var) {
        l69 l69Var = (l69) this.a;
        FrameLayout frameLayout = l69Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(d69Var);
        }
        if (l69Var.G == d69Var) {
            l69Var.G = null;
        }
        z69 z69Var = l69Var.d;
        if (z69Var != null) {
            z69Var.setScanHidden(false);
        }
    }

    @Override
    public final void J(e97 e97Var) {
        oz8 oz8Var = ((ProfileActivity) this.a).n0;
        if (oz8Var != null && oz8Var.a) {
            oz8Var.L.e(true, 0.0f);
            oz8Var.invalidate();
        }
    }

    @Override
    public final void K() {
        fib fibVar = (fib) this.a;
        fibVar.x0.a.k();
        fibVar.X0.setViewHidden(false);
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M() {
        return !((ys6) this.a).p.r();
    }

    @Override
    public final void N(float f) {
        ri8 ri8Var = (ri8) this.a;
        id8.e(ri8Var.J1).k(String.valueOf(u11.a.indexOf(ri8Var.Q0.getCurrentBrush())), f);
        rnb rnbVar = ri8Var.E1;
        rnbVar.c = f;
        ri8Var.w0(rnbVar, null);
    }

    public final void O(int r23, int r24, defpackage.bd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or3.O(int, int, bd3):void");
    }

    public final o45 P() {
        w36 w36Var = (w36) this.a;
        n4f.j("no included points", !Double.isNaN(w36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(w36Var.b, w36Var.d), new LatLng(w36Var.c, w36Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final void Q() {
        fib fibVar = (fib) this.a;
        if (fibVar.D0 != null) {
            fibVar.E0(null, true);
        }
        fibVar.X0.setViewHidden(true);
    }

    public final StringBuilder R() {
        y1 y1Var = (y1) this.a;
        if (y1Var instanceof i48) {
            StringBuilder sb = ((i48) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    public final or3 S(do5 do5Var) {
        w36 w36Var = (w36) this.a;
        LatLng latLng = new LatLng(do5Var.a, do5Var.b);
        w36Var.getClass();
        double d = w36Var.b;
        double d2 = latLng.a;
        w36Var.b = Math.min(d, d2);
        w36Var.c = Math.max(w36Var.c, d2);
        boolean isNaN = Double.isNaN(w36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            w36Var.d = d3;
            w36Var.e = d3;
            return this;
        }
        double d4 = w36Var.d;
        double d5 = w36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                w36Var.d = d3;
                return this;
            }
            w36Var.e = d3;
        }
        return this;
    }

    public final void T(int i, long j) {
        fq6 fq6Var = (fq6) this.a;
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
                                                                        fq6Var.h(i);
                                                                        fq6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    fq6Var.h(i);
                                                                    fq6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                fq6Var.h(i);
                                                                fq6Var.B.f = 3;
                                                                return;
                                                            }
                                                            fq6Var.h(i);
                                                            fq6Var.B.f = 1;
                                                            return;
                                                        }
                                                        fq6Var.h(i);
                                                        fq6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        bq6 k = fq6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        fq6Var.X = fq6Var.p(j);
                                                        return;
                                                    case 159:
                                                        fq6Var.h(i);
                                                        fq6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        fq6Var.h(i);
                                                        fq6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!fq6Var.C) {
                                                            fq6Var.g(i);
                                                            fq6Var.H = fq6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        fq6Var.h(i);
                                                        fq6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        fq6Var.h(i);
                                                        fq6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        fq6Var.T = fq6Var.p(j);
                                                        return;
                                                    case 238:
                                                        fq6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!fq6Var.C) {
                                                            fq6Var.g(i);
                                                            fq6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        fq6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        fq6Var.h(i);
                                                        fq6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw o48.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw o48.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw o48.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw o48.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw o48.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        fq6Var.E = j + fq6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        fq6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        fq6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                fq6Var.B.z = 1;
                                                                return;
                                                            }
                                                            fq6Var.B.z = 2;
                                                            return;
                                                        }
                                                        fq6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        fq6Var.h(i);
                                                        fq6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        fq6Var.h(i);
                                                        fq6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        fq6Var.h(i);
                                                        fq6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        fq6Var.h(i);
                                                        eq6 eq6Var = fq6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        eq6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        fq6Var.h(i);
                                                        fq6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        fq6Var.h(i);
                                                        fq6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        fq6Var.h(i);
                                                        fq6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        fq6Var.h(i);
                                                        fq6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        fq6Var.h(i);
                                                        fq6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        fq6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        fq6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        fq6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                fq6Var.B.u = 2;
                                                                return;
                                                            }
                                                            fq6Var.B.u = 1;
                                                            return;
                                                        }
                                                        fq6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        fq6Var.h(i);
                                                        fq6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        fq6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                fq6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        fq6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                fq6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                fq6Var.h(i);
                                                                int g = sn2.g((int) j);
                                                                if (g != -1) {
                                                                    fq6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                fq6Var.h(i);
                                                                int f = sn2.f((int) j);
                                                                if (f != -1) {
                                                                    fq6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                fq6Var.h(i);
                                                                fq6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                fq6Var.h(i);
                                                                fq6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            fq6Var.h(i);
                                            fq6Var.B.e = j;
                                            return;
                                        }
                                        fq6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw o48.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw o48.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!fq6Var.C) {
                                fq6Var.g(i);
                                if (fq6Var.J == -1) {
                                    fq6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!fq6Var.C) {
                            fq6Var.g(i);
                            if (fq6Var.K == -1) {
                                fq6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    fq6Var.k(i).c = j;
                    return;
                }
                fq6Var.k(i).b = j;
                return;
            }
            fq6Var.k(i).e = j;
            return;
        }
        fq6Var.h(i);
        eq6 eq6Var2 = fq6Var.B;
        if (j == 1) {
            z = true;
        }
        eq6Var2.b0 = z;
    }

    public final void U(rl6 rl6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        cm6 cm6Var = (cm6) this.a;
        boolean z5 = true;
        cm6Var.O = true;
        dm6 dm6Var = cm6Var.h0;
        dm6Var.K = false;
        dm6Var.B1(0, false);
        if (pl.N1()) {
            if (dm6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (dm6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && dm6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && dm6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            zl6 zl6Var = cm6Var.a;
            if (zl6Var != null && "888".equals(zl6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (dm6Var.w) {
                dm6Var.r.clear();
                if (!z) {
                    dm6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    dm6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    dm6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    dm6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!dm6Var.r.isEmpty()) {
                    SharedPreferences e1 = kh7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !dm6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !dm6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            dm6Var.getParentActivity().requestPermissions((String[]) dm6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                    alertDialog$Builder.j(ag6.M0(2131751728, "Continue"), null);
                    int i2 = 2131623958;
                    qd qdVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        qdVar.U = ag6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        qdVar.U = ag6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        qdVar.U = ag6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = lvb.L5;
                    alertDialog$Builder.l(i2, 46, lvb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    dm6Var.h = dm6Var.showDialog(qdVar);
                    cm6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        bm6 bm6Var = new bm6((byte) 0, this, rl6Var);
        int i4 = rl6.G;
        rl6Var.h.f(z5, z5);
        pl.f3(bm6Var, 400L);
    }

    public final void V(Exception exc) {
        p pVar = (p) this.a;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            rj.t0(exc.getMessage(), pVar);
        } else {
            rj.t0(ag6.M0(2131747078, null), pVar);
        }
    }

    public final void W(long j, int i, long j2) {
        fq6 fq6Var = (fq6) this.a;
        fq6Var.q0.getClass();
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
                                                if (i == 183 && !fq6Var.C) {
                                                    fq6Var.g(i);
                                                    fq6Var.I = -1;
                                                    fq6Var.J = -1L;
                                                    fq6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            fq6Var.A = obj;
                                            return;
                                        } else if (fq6Var.P != -1 && !fq6Var.S) {
                                            fq6Var.Q = true;
                                            return;
                                        } else {
                                            fq6Var.m();
                                            return;
                                        }
                                    } else if (!fq6Var.C) {
                                        fq6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = fq6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw o48.a("Multiple Segment elements not supported", null);
                                }
                                fq6Var.u = j;
                                fq6Var.t = j2;
                                return;
                            }
                            fq6Var.h(i);
                            fq6Var.B.j = true;
                            return;
                        }
                        fq6Var.D = -1;
                        fq6Var.E = -1L;
                        return;
                    } else if (!fq6Var.C) {
                        fq6Var.g(i);
                        fq6Var.H = -9223372036854775807L;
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
                fq6Var.B = obj2;
                obj2.a = fq6Var.y;
                return;
            }
            fq6Var.f0 = false;
            fq6Var.g0 = 0L;
            return;
        }
        fq6Var.k(i).h = null;
        fq6Var.k(i).i = null;
    }

    @Override
    public final boolean W0(float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        View view = null;
        sn6Var.P = null;
        int childCount = sn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = sn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !sn6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    public final void X(int i, String str) {
        fq6 fq6Var = (fq6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            fq6Var.h(i);
                            fq6Var.B.c0 = str;
                            return;
                        }
                        fq6Var.h(i);
                        fq6Var.B.b = str;
                        return;
                    }
                    fq6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw o48.a("DocType " + str + " not supported", null);
                } else {
                    fq6Var.y = str.equals("webm");
                    return;
                }
            }
            fq6Var.h(i);
            fq6Var.B.c = str;
            return;
        }
        fq6Var.k(i).h = str;
    }

    @Override
    public final boolean Y0(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        pl.r(sn6Var.I);
        sn6.k(sn6Var);
        sn6Var.m(true, false, f);
        sn6Var.invalidate();
        sn6Var.R.a(true, true);
        return true;
    }

    @Override
    public final boolean Z1() {
        return true;
    }

    @Override
    public final void a(float f) {
        ag8 ag8Var = (ag8) this.a;
        zf8[] zf8VarArr = ag8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || zf8VarArr[1].getVisibility() == 0) {
            if (ag8Var.w) {
                zf8 zf8Var = zf8VarArr[0];
                zf8Var.setTranslationX((-f) * zf8Var.getMeasuredWidth());
                zf8VarArr[1].setTranslationX(zf8VarArr[0].getMeasuredWidth() - (f * zf8VarArr[0].getMeasuredWidth()));
            } else {
                zf8 zf8Var2 = zf8VarArr[0];
                zf8Var2.setTranslationX(zf8Var2.getMeasuredWidth() * f);
                zf8VarArr[1].setTranslationX((f * zf8VarArr[0].getMeasuredWidth()) - zf8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                zf8 zf8Var3 = zf8VarArr[0];
                zf8VarArr[0] = zf8VarArr[1];
                zf8VarArr[1] = zf8Var3;
                zf8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        ag8 ag8Var = (ag8) this.a;
        zf8[] zf8VarArr = ag8Var.n;
        if (zf8VarArr[0].e == i) {
            return;
        }
        if (i == ag8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ag8Var.e = z2;
        zf8 zf8Var = zf8VarArr[1];
        zf8Var.e = i;
        zf8Var.setVisibility(0);
        ag8Var.o0(true);
        ag8Var.w = z;
        s7 s7Var = ag8Var.c;
        if (i == 0) {
            s7Var.setSearchFieldHint(ag6.M0(2131745433, null));
        } else {
            s7Var.setSearchFieldHint(ag6.M0(2131745436, null));
        }
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    @Override
    public final float get() {
        ri8 ri8Var = (ri8) this.a;
        u11 currentBrush = ri8Var.Q0.getCurrentBrush();
        int i = ri8Var.J1;
        if (currentBrush == null) {
            return id8.e(i).i;
        }
        return id8.e(i).f(String.valueOf(u11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((ys6) this.a).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((ys6) this.a).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((ys6) this.a).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((ys6) this.a).q;
    }

    @Override
    public final int getBlurType() {
        return ((ys6) this.a).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final float getContrastValue() {
        return a10.B(((ys6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((ys6) this.a).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((ys6) this.a).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((ys6) this.a).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((ys6) this.a).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return a10.z(((ys6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final float getSaturationValue() {
        float f = ((ys6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return a10.z(((ys6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return a10.B(((ys6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((ys6) this.a).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((ys6) this.a).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((ys6) this.a).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((ys6) this.a).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((ys6) this.a).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((ys6) this.a).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((ys6) this.a).e / 100.0f;
    }

    @Override
    public final void h() {
        ee8 ee8Var = (ee8) this.a;
        int size = ee8Var.b.size();
        tb tbVar = ee8Var.T;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            ee8Var.T.setPivotY(0.0f);
            ee8Var.b0(false);
            return;
        }
        tbVar.invalidate();
        ee8Var.b0(true);
    }

    @Override
    public final void i(ArrayList arrayList) {
        ((bs5) this.a).e(arrayList, false);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        sn6Var.m(false, true, f);
        pl.f3(sn6Var.I, 450L);
        View view2 = sn6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        sn6Var.P = null;
        sn6Var.invalidate();
        sn6Var.R.a(false, true);
    }

    @Override
    public final void k(Object obj) {
        r9 r9Var = (r9) obj;
        lt4 lt4Var = (lt4) this.a;
        ht4 ht4Var = (ht4) lt4Var.F.pollLast();
        if (ht4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ht4Var.a;
        int i = ht4Var.b;
        is4 q = lt4Var.c.q(str);
        if (q == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        q.x(i, r9Var.a, r9Var.b);
    }

    @Override
    public final void l(Editable editable) {
        ee8 ee8Var = (ee8) this.a;
        pw3 pw3Var = ee8Var.P;
        ee8Var.a = editable;
        pw3Var.setText(editable);
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        xc6 xc6Var = (xc6) this.a;
        zc6 zc6Var = xc6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != rc6.c()) {
            rc6.g = p1f.b(round, 0, 100);
            rc6.k();
            rc6.d(false);
            zc6Var.d0();
            ArrayList arrayList = zc6Var.s;
            if (arrayList.isEmpty()) {
                zc6Var.c0();
            } else if (arrayList.size() >= 2) {
                if (rc6.c() <= 0) {
                    a0 = ag6.M0(2131748614, null);
                } else if (rc6.c() >= 100) {
                    a0 = ag6.M0(2131748613, null);
                } else {
                    a0 = ag6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(rc6.c())));
                }
                arrayList.set(1, new tc6(2, 0, 0, 0, a0));
                zc6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    xc6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void onFirstFrameRendered() {
        mr6 mr6Var = (mr6) this.a;
        Surface surface = mr6Var.v1;
        if (surface != null) {
            mr6Var.c1.x(surface);
            mr6Var.y1 = true;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        dt8 dt8Var = (dt8) this.a;
        bnc bncVar = dt8Var.y;
        if (bncVar == null) {
            return;
        }
        boolean c0 = bncVar.c0();
        bt8 bt8Var = dt8Var.N;
        if (c0) {
            pl.e3(bt8Var);
        } else {
            pl.r(bt8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gw9 gw9Var = ((dt8) this.a).x;
        if (gw9Var != null) {
            float f2 = i / i2;
            if (Math.abs(gw9Var.A0 - f2) >= 1.0E-4f) {
                gw9Var.A0 = f2;
                gw9Var.requestLayout();
            }
        }
    }

    @Override
    public final void q(e97 e97Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        profileActivity.a.M0(true);
        wx8 wx8Var = profileActivity.O;
        if (wx8Var != null && wx8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().M0(true);
        }
        profileActivity.d1.setBackgroundColor(mo2.f(0.1f, profileActivity.Y1(profileActivity.Z4.f), lvb.v0(lvb.a7, profileActivity.A0)));
    }

    @Override
    public final void r(int i, boolean z, boolean z2) {
        ee8 ee8Var = (ee8) this.a;
        ee8Var.removeSelfFromStack();
        if (!z) {
            ee8Var.a0(ee8Var.b, ee8Var.c, z2, i);
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        sn6 sn6Var = (sn6) this.a;
        sn6.n(view, f, f2);
        sn6Var.m(false, true, f);
        pl.f3(sn6Var.I, 450L);
        sn6Var.P = null;
        sn6Var.invalidate();
        sn6Var.R.a(false, true);
    }

    @Override
    public final void t() {
        tb tbVar = ((fib) this.a).J0;
        if (tbVar != null) {
            tbVar.invalidate();
        }
    }

    @Override
    public final ByteBuffer u() {
        ys6 ys6Var = (ys6) this.a;
        ys6Var.p.c();
        return (ByteBuffer) ys6Var.p.f;
    }

    @Override
    public final void v() {
        fib fibVar = (fib) this.a;
        if (fibVar.W0) {
            fibVar.W0 = false;
            return;
        }
        fibVar.e1.b(1);
        fibVar.s((u11) u11.a.get(0));
    }

    @Override
    public final TextureView w() {
        return null;
    }

    @Override
    public final boolean x0(int i, View view) {
        return false;
    }

    @Override
    public final Cursor y(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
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
    public final void z(String str) {
        l69 l69Var = (l69) this.a;
        if (l69Var.getParentActivity() != null) {
            l11.u(l69Var.getParentActivity(), str);
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    public or3(Object obj) {
        this.a = obj;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void b(ync yncVar) {
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void onError(bnc bncVar, Exception exc) {
    }

    @Override
    public final Object mo4get() {
        return new z64((m39) ((ru5) this.a).a);
    }
}
