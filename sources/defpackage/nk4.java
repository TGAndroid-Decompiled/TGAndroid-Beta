package defpackage;

import android.content.ClipDescription;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class nk4 implements pk4, psa, s9, p5a, vd1, j05, vc6, wgf, id2, pef, g03, lk9, fi9, jj8, hgf, exf, an0 {
    public final Object a;

    public nk4(byte b) {
        switch (b) {
            case 26:
                this.a = new Paint();
                return;
            case 27:
                this.a = new HashMap();
                return;
            default:
                this.a = new SparseArray();
                return;
        }
    }

    @Override
    public final void A0(ygf ygfVar) {
        dv6 dv6Var = (dv6) this.a;
        dv6Var.Q0 = dv6Var.e(ygfVar, ygfVar.a, false, 7001);
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override
    public final boolean B(int i) {
        if (((kj8) this.a).P.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void B0() {
        ((cr7) this.a).b();
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    public final void C1() {
        HashMap hashMap = (HashMap) this.a;
        for (Map.Entry entry : hashMap.entrySet()) {
            nm.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    @Override
    public final void D() {
        ub ubVar = ((wkb) this.a).t0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final void E0() {
        ja4 ja4Var = ((dv6) this.a).b0;
        if (ja4Var != null) {
            ja4Var.a();
        }
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final long F0() {
        return ((jm8) this.a).getCaptionsTrimStart();
    }

    public final android.view.ViewGroup F1(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk4.F1(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void G() {
        wkb wkbVar = (wkb) this.a;
        if (wkbVar.G0) {
            wkbVar.G0 = false;
            return;
        }
        wkbVar.O0.b(1);
        wkbVar.s((o21) o21.a.get(0));
    }

    @Override
    public final be1 I() {
        o56 o56Var = ((jm8) this.a).D0;
        for (int i = 0; i < o56Var.getChildCount(); i++) {
            if (o56Var.getChildAt(i) instanceof be1) {
                return (be1) o56Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void I0() {
        ((cr7) this.a).e.execute(new yv6(this, (byte) 19));
    }

    public final bw6 I1(py4 py4Var) {
        SparseArray sparseArray = (SparseArray) this.a;
        hz4 hz4Var = (hz4) sparseArray.get(py4Var.a);
        if (hz4Var == null) {
            int i = py4Var.b;
            int i2 = py4Var.a;
            long j = py4Var.d;
            String str = py4Var.e;
            hz4Var = new hz4(py4Var, new bw6(i, i2, py4Var.f, py4Var.g, py4Var.h, py4Var.i, j, py4Var.j, str, py4Var.c));
            sparseArray.put(i2, hz4Var);
        }
        return hz4Var.b;
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final void J0(be1 be1Var) {
        ((jm8) this.a).U(be1Var);
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a == 2 && wc7Var.g0.d.w != characterStyle && pd2Var.getMessageObject() != null && (characterStyle instanceof URLSpan)) {
            URLSpan uRLSpan = (URLSpan) characterStyle;
            String url = uRLSpan.getURL();
            cd7 cd7Var = wc7Var.g0;
            hc7 hc7Var = cd7Var.d;
            hc7Var.w = uRLSpan;
            hc7Var.v = null;
            yv1 yv1Var = cd7Var.c;
            if (yv1Var != null && url != null) {
                yv1Var.Fb(url, true);
            }
            wc7Var.h(pd2Var);
        }
    }

    @Override
    public final boolean K0(int i) {
        Object obj;
        kj8 kj8Var = (kj8) this.a;
        rv6 rv6Var = kj8Var.N;
        if (rv6Var != null) {
            obj = Integer.valueOf(((bw6) rv6Var.e.get(i)).C);
        } else {
            obj = ((fw6) kj8Var.f.get(i)).B;
        }
        return kj8Var.b.containsKey(obj);
    }

    @Override
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void L0(long j) {
        fa4 fa4Var;
        PhotoViewer photoViewer = ((jm8) this.a).Y1;
        yff yffVar = photoViewer.J2;
        if (yffVar != null && (fa4Var = yffVar.d) != null && fa4Var.c0()) {
            photoViewer.J2.o0(j);
        }
    }

    public final ClipDescription L1() {
        return ((ax5) this.a).getDescription();
    }

    @Override
    public final ByteBuffer M() {
        dw6 dw6Var = (dw6) this.a;
        dw6Var.p.c();
        return (ByteBuffer) dw6Var.p.f;
    }

    @Override
    public final void M0(o74 o74Var) {
        ((jm8) this.a).m0(o74Var);
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void N0() {
        wkb wkbVar = (wkb) this.a;
        if (wkbVar.n0 != null) {
            wkbVar.x0(null, true);
        }
        wkbVar.H0.setViewHidden(true);
    }

    @Override
    public final int N1() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return yle.q1(profileActivity.t2(), nn0Var.a(nn0Var.b));
    }

    @Override
    public final int O0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return so2.f(profileActivity.t2(), 352321535, nn0Var.a(nn0Var.d));
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final go8 R1() {
        return null;
    }

    @Override
    public final boolean T() {
        boolean z;
        wkb wkbVar = (wkb) this.a;
        if (wkbVar.n0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            wkbVar.x0(null, true);
        }
        return z;
    }

    @Override
    public final boolean T1(long j) {
        return false;
    }

    @Override
    public final long U() {
        return ((jm8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    public final void U1(int i, long j) {
        xt6 xt6Var = (xt6) this.a;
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
                                                                        xt6Var.h(i);
                                                                        xt6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    xt6Var.h(i);
                                                                    xt6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                xt6Var.h(i);
                                                                xt6Var.B.f = 3;
                                                                return;
                                                            }
                                                            xt6Var.h(i);
                                                            xt6Var.B.f = 1;
                                                            return;
                                                        }
                                                        xt6Var.h(i);
                                                        xt6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        tt6 k = xt6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        xt6Var.X = xt6Var.p(j);
                                                        return;
                                                    case 159:
                                                        xt6Var.h(i);
                                                        xt6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        xt6Var.h(i);
                                                        xt6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!xt6Var.C) {
                                                            xt6Var.g(i);
                                                            xt6Var.H = xt6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        xt6Var.h(i);
                                                        xt6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        xt6Var.h(i);
                                                        xt6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        xt6Var.T = xt6Var.p(j);
                                                        return;
                                                    case 238:
                                                        xt6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!xt6Var.C) {
                                                            xt6Var.g(i);
                                                            xt6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        xt6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        xt6Var.h(i);
                                                        xt6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw u88.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw u88.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw u88.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw u88.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw u88.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        xt6Var.E = j + xt6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        xt6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        xt6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                xt6Var.B.z = 1;
                                                                return;
                                                            }
                                                            xt6Var.B.z = 2;
                                                            return;
                                                        }
                                                        xt6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        xt6Var.h(i);
                                                        xt6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        xt6Var.h(i);
                                                        xt6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        xt6Var.h(i);
                                                        xt6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        xt6Var.h(i);
                                                        wt6 wt6Var = xt6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        wt6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        xt6Var.h(i);
                                                        xt6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        xt6Var.h(i);
                                                        xt6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        xt6Var.h(i);
                                                        xt6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        xt6Var.h(i);
                                                        xt6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        xt6Var.h(i);
                                                        xt6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        xt6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        xt6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        xt6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                xt6Var.B.u = 2;
                                                                return;
                                                            }
                                                            xt6Var.B.u = 1;
                                                            return;
                                                        }
                                                        xt6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        xt6Var.h(i);
                                                        xt6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        xt6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                xt6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        xt6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                xt6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                xt6Var.h(i);
                                                                int j2 = xn2.j((int) j);
                                                                if (j2 != -1) {
                                                                    xt6Var.B.B = j2;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                xt6Var.h(i);
                                                                int i6 = xn2.i((int) j);
                                                                if (i6 != -1) {
                                                                    xt6Var.B.A = i6;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                xt6Var.h(i);
                                                                xt6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                xt6Var.h(i);
                                                                xt6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            xt6Var.h(i);
                                            xt6Var.B.e = j;
                                            return;
                                        }
                                        xt6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw u88.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw u88.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!xt6Var.C) {
                                xt6Var.g(i);
                                if (xt6Var.J == -1) {
                                    xt6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!xt6Var.C) {
                            xt6Var.g(i);
                            if (xt6Var.K == -1) {
                                xt6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    xt6Var.k(i).c = j;
                    return;
                }
                xt6Var.k(i).b = j;
                return;
            }
            xt6Var.k(i).e = j;
            return;
        }
        xt6Var.h(i);
        wt6 wt6Var2 = xt6Var.B;
        if (j == 1) {
            z = true;
        }
        wt6Var2.b0 = z;
    }

    @Override
    public final void V(o2c o2cVar, TLObject tLObject) {
        sr6 sr6Var = (sr6) this.a;
        ArrayList arrayList = sr6Var.m0;
        if (tLObject instanceof led) {
            o2c o2cVar2 = ((led) tLObject).invite;
            sr6Var.n0(o2cVar2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((o2c) arrayList.get(i)).link.equals(o2cVar.link)) {
                    if (o2cVar2.revoked) {
                        mr6 t0 = sr6Var.t0();
                        arrayList.remove(i);
                        sr6Var.n0.add(0, o2cVar2);
                        sr6Var.v0(t0);
                        return;
                    }
                    arrayList.set(i, o2cVar2);
                    sr6Var.w0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final sp6 X0() {
        return null;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a == 2) {
            hc7 hc7Var = wc7Var.g0.d;
            if (!hc7Var.n) {
                return hc7Var.w;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        Paint paint = (Paint) this.a;
        paint.setColor(rwfVar.j);
        paint.setAlpha(rwfVar.a);
        canvas.drawRect(rwfVar.b, paint);
    }

    @Override
    public final boolean Z0() {
        return false;
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override
    public final void a(o2c o2cVar) {
        ((sr6) this.a).r0(o2cVar);
    }

    @Override
    public final boolean a0() {
        return c();
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final py4 a2(bw6 bw6Var) {
        hz4 hz4Var = (hz4) ((SparseArray) this.a).get(bw6Var.C);
        if (hz4Var != null && hz4Var.b == bw6Var) {
            return hz4Var.a;
        }
        return null;
    }

    @Override
    public final void b() {
        sj8 sj8Var = (sj8) this.a;
        sj8Var.a.k0();
        sj8Var.b.k0();
    }

    @Override
    public final boolean c() {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a == 2) {
            hc7 hc7Var = wc7Var.g0.d;
            if (!hc7Var.n && !hc7Var.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final byte c2() {
        int read = ((c71) this.a).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void d(hef hefVar) {
        cr7 cr7Var = (cr7) this.a;
        cr7Var.e.execute(new fk7(cr7Var, hefVar, (byte) 17));
    }

    @Override
    public final void f(int i, int i2) {
        ((cr7) this.a).e.execute(new mu(this, i, i2, (byte) 12));
    }

    @Override
    public final void f0() {
        yr1 yr1Var = (yr1) this.a;
        View view = yr1Var.a;
        if (view != null) {
            view.setPressed(false);
            yr1Var.a.setSelected(false);
        }
        View view2 = yr1Var.n;
        if (view2 != null && !yr1Var.d) {
            view2.callOnClick();
            yr1Var.d = true;
        }
    }

    @Override
    public final void g(float f) {
        pm8 pm8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        if (photoViewer.J2 == null && ((pm8Var = photoViewer.j0) == null || !pm8Var.y)) {
            return;
        }
        if (!photoViewer.P8 && photoViewer.f8.getVisibility() == 0) {
            f = ((photoViewer.g8.getRightProgress() - photoViewer.g8.getLeftProgress()) * f) + photoViewer.g8.getLeftProgress();
        }
        long A0 = photoViewer.A0();
        if (A0 == -9223372036854775807L) {
            photoViewer.d3 = f;
        } else {
            photoViewer.D1((int) (f * ((float) A0)));
        }
        photoViewer.m2(false);
        photoViewer.x3 = false;
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final float getBlurAngle() {
        return ((dw6) this.a).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((dw6) this.a).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((dw6) this.a).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((dw6) this.a).q;
    }

    @Override
    public final int getBlurType() {
        return ((dw6) this.a).n;
    }

    @Override
    public final float getContrastValue() {
        return h50.B(((dw6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((dw6) this.a).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((dw6) this.a).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((dw6) this.a).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((dw6) this.a).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return h50.A(((dw6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((dw6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return h50.A(((dw6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return h50.B(((dw6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((dw6) this.a).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((dw6) this.a).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((dw6) this.a).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((dw6) this.a).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((dw6) this.a).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((dw6) this.a).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((dw6) this.a).e / 100.0f;
    }

    @Override
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((cr7) this.a).t = true;
        }
        cr7 cr7Var = (cr7) this.a;
        cr7Var.s = j;
        cr7Var.e.execute(new ar2(this, j, z, (byte) 1));
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean h1() {
        return !((dw6) this.a).p.r();
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override
    public final void i(float f) {
        bm8 bm8Var;
        bm8 bm8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        pm8 pm8Var = photoViewer.j0;
        if (pm8Var != null && pm8Var.y && (bm8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - igf.S;
            bm8Var2.R = pm8Var;
            if (bm8Var2.d0 != 0) {
                bm8Var2.d0 = 0L;
                bm8Var2.j0 = null;
                bm8Var2.i0 = null;
                bm8Var2.h0 = null;
                bm8Var2.b(-1);
            }
            if (i != 0) {
                bm8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (bm8Var2.n != i2) {
                    bm8Var2.n = i2;
                }
            }
            String h0 = nm.h0((int) ((pm8Var.getVideoDuration() * f) / 1000), false, false);
            bm8Var2.H = h0;
            bm8Var2.I = (int) Math.ceil(bm8Var2.J.measureText(h0));
            bm8Var2.invalidate();
            if (bm8Var2.f != null) {
                Utilities.e.a(bm8Var2.f);
            }
            double videoDuration = (f * pm8Var.getVideoDuration()) / 1000.0d;
            bm8Var2.S = videoDuration;
            String b = pm8Var.b((int) videoDuration);
            if (b != null) {
                bm8Var2.U.c0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (bm8Var = photoViewer.v3) != null) {
            bm8Var.e(photoViewer.V4, f, photoViewer.t3.h - igf.S);
        }
        ((PhotoViewer) this.a).m2(true);
        ((PhotoViewer) this.a).T2();
    }

    @Override
    public final FrameLayout i0() {
        return (jm8) this.a;
    }

    @Override
    public final void i1(TLObject tLObject) {
        if (tLObject instanceof o2c) {
            nm.i3(new dn6(this, tLObject, (byte) 13), 200L);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    public final int j2() {
        return ((c2() & 255) << 24) | ((c2() & 255) << 16) | ((c2() & 255) << 8) | (c2() & 255);
    }

    @Override
    public final void k(float f) {
        ((cr7) this.a).e.execute(new su(this, f, (byte) 3));
    }

    @Override
    public final int k0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return so2.f(profileActivity.t2(), 553648127, nn0Var.a(nn0Var.c));
    }

    @Override
    public final zje k2() {
        return ((wc7) ((vs) this.a).d).e;
    }

    @Override
    public final int l() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return yle.q1(profileActivity.t2(), nn0Var.a(nn0Var.e));
    }

    public final void l1(StringBuilder sb, Iterator it) {
        hx5 hx5Var = (hx5) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(hx5.b(entry.getKey()));
            sb.append("=");
            sb.append(hx5.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) hx5Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(hx5.b(entry2.getKey()));
                sb.append("=");
                sb.append(hx5.b(entry2.getValue()));
            }
        }
    }

    @Override
    public final void m(boolean z) {
        jm8 jm8Var = (jm8) this.a;
        PhotoViewer photoViewer = jm8Var.Y1;
        yff yffVar = photoViewer.J2;
        if (yffVar != null) {
            if (z) {
                if (yffVar.c0()) {
                    jm8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                }
            } else if (jm8Var.X1) {
                jm8Var.X1 = false;
                if (!photoViewer.K2 && !photoViewer.U0()) {
                    photoViewer.J2.g0();
                }
            }
        }
    }

    @Override
    public final void m0(View view, boolean z) {
        if (z == ((kj8) this.a).b0 && (view instanceof ei8)) {
            ei8 ei8Var = (ei8) view;
            ei8Var.y.h(ei8Var);
        }
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    public final int m2() {
        return ((c2() & Byte.MAX_VALUE) << 21) | ((c2() & Byte.MAX_VALUE) << 14) | ((c2() & Byte.MAX_VALUE) << 7) | (c2() & Byte.MAX_VALUE);
    }

    @Override
    public final void n0(String str) {
        ((sj8) this.a).u0(str);
    }

    @Override
    public final boolean n1() {
        return false;
    }

    public final void n2(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((c71) this.a).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final FrameLayout o() {
        return ((jm8) this.a).Y1.i0;
    }

    @Override
    public final long o0() {
        return ((jm8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    public final void o2(long j, int i, long j2) {
        xt6 xt6Var = (xt6) this.a;
        xt6Var.q0.getClass();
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
                                                if (i == 183 && !xt6Var.C) {
                                                    xt6Var.g(i);
                                                    xt6Var.I = -1;
                                                    xt6Var.J = -1L;
                                                    xt6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            xt6Var.A = obj;
                                            return;
                                        } else if (xt6Var.P != -1 && !xt6Var.S) {
                                            xt6Var.Q = true;
                                            return;
                                        } else {
                                            xt6Var.m();
                                            return;
                                        }
                                    } else if (!xt6Var.C) {
                                        xt6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = xt6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw u88.a("Multiple Segment elements not supported", null);
                                }
                                xt6Var.u = j;
                                xt6Var.t = j2;
                                return;
                            }
                            xt6Var.h(i);
                            xt6Var.B.j = true;
                            return;
                        }
                        xt6Var.D = -1;
                        xt6Var.E = -1L;
                        return;
                    } else if (!xt6Var.C) {
                        xt6Var.g(i);
                        xt6Var.H = -9223372036854775807L;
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
                xt6Var.B = obj2;
                obj2.a = xt6Var.y;
                return;
            }
            xt6Var.f0 = false;
            xt6Var.g0 = 0L;
            return;
        }
        xt6Var.k(i).h = null;
        xt6Var.k(i).i = null;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        yr1 yr1Var = (yr1) this.a;
        View view = yr1Var.a;
        if (view != null) {
            view.setPressed(true);
            yr1Var.a.setSelected(true);
            yr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override
    public final void onFirstFrameRendered() {
        dv6 dv6Var = (dv6) this.a;
        Surface surface = dv6Var.y1;
        if (surface != null) {
            dv6Var.f1.M0(surface);
            dv6Var.B1 = true;
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        boolean z;
        yr1 yr1Var = (yr1) this.a;
        yv1 yv1Var = yr1Var.x;
        if (yr1Var.a != null) {
            yv1Var.p9 = ef0.b(yv1Var, yr1Var.w, yv1Var.q6, yv1Var.b(), yv1Var.Na);
            m8 m8Var = yv1Var.p9;
            if (m8Var != null) {
                yr1Var.b = m8Var;
                m8Var.setOnDismissListener(new y6(yr1Var, (byte) 3));
                yv1Var.E0.I0();
                yv1Var.G0.R = false;
                ImageView imageView = yr1Var.w;
                yv1Var.ac(imageView);
                if (imageView != yv1Var.C1) {
                    z = true;
                } else {
                    z = false;
                }
                yv1Var.F6(false, z, 0.3f);
                yv1Var.P7(false);
                pt1 pt1Var = yv1Var.S3;
                if (pt1Var != null) {
                    pt1Var.d(1, true);
                }
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ts1 ts1Var = yv1Var.e0;
                if (ts1Var != null && ts1Var.getEditField() != null) {
                    yv1Var.e0.getEditField().setAllowDrawCursor(false);
                }
            }
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        yr1 yr1Var = (yr1) this.a;
        if (!yr1Var.e && (view = yr1Var.a) != null) {
            view.callOnClick();
            yr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void p0() {
        dv6 dv6Var = (dv6) this.a;
        if (dv6Var.y1 != null) {
            dv6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        wc7 wc7Var = (wc7) ((vs) this.a).d;
        if (wc7Var.a == 2 && i == 1) {
            hc7 hc7Var = wc7Var.g0.d;
            if (!hc7Var.n) {
                d5d d5dVar = hc7Var.v;
                if (d5dVar == null || (d5dVar instanceof j5d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void p2(int i, String str) {
        xt6 xt6Var = (xt6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            xt6Var.h(i);
                            xt6Var.B.c0 = str;
                            return;
                        }
                        xt6Var.h(i);
                        xt6Var.B.b = str;
                        return;
                    }
                    xt6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw u88.a("DocType " + str + " not supported", null);
                } else {
                    xt6Var.y = str.equals("webm");
                    return;
                }
            }
            xt6Var.h(i);
            xt6Var.B.c = str;
            return;
        }
        xt6Var.k(i).h = str;
    }

    @Override
    public final void q(int i) {
        hk5 hk5Var = (hk5) this.a;
        ik5 ik5Var = hk5Var.x;
        if (i >= 0 && i == hk5Var.n && !hk5Var.h) {
            boolean z = true;
            int i2 = hk5Var.f - 1;
            if (ik5Var.s1.getVisibility() != 0) {
                z = false;
            }
            hk5Var.f();
            if (hk5Var.f > i2) {
                ik5Var.F0(i2);
            }
            if (!hk5Var.d.e() && ik5Var.m1.Z0()) {
                ik5Var.s1.e(false, z);
            }
        }
    }

    @Override
    public final void q0() {
        wkb wkbVar = (wkb) this.a;
        wkbVar.h0.a.Z();
        wkbVar.H0.setViewHidden(false);
    }

    @Override
    public final boolean q1(int i) {
        return true;
    }

    public final void q2(oz4 oz4Var, gz4 gz4Var) {
        boolean z;
        py4 py4Var;
        for (int size = ((SparseArray) this.a).size() - 1; size >= 0; size--) {
            hz4 hz4Var = (hz4) ((SparseArray) this.a).valueAt(size);
            py4 py4Var2 = hz4Var.a;
            py4 c = oz4Var.c(py4Var2.a, py4Var2.c);
            if (c == null) {
                c = oz4Var.c(hz4Var.a.a, !py4Var.c);
            }
            if (c == null) {
                if (!gz4Var.d(hz4Var.b)) {
                    ((SparseArray) this.a).removeAt(size);
                }
            } else if (c != hz4Var.a) {
                bw6 bw6Var = hz4Var.b;
                if (TextUtils.equals(bw6Var.I, c.e) && bw6Var.H == c.j && bw6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                bw6Var.B = c.b;
                bw6Var.D = c.d;
                bw6Var.I = c.e;
                bw6Var.J = c.f;
                bw6Var.E = c.g;
                bw6Var.F = c.h;
                bw6Var.G = c.i;
                bw6Var.H = c.j;
                if (z) {
                    synchronized (bw6Var) {
                        bw6Var.V = false;
                        bw6Var.W = false;
                        bw6Var.m = 0L;
                        bw6Var.P = 0L;
                        bw6Var.b = c.c;
                    }
                }
                hz4Var.a = c;
            } else {
                continue;
            }
        }
    }

    public final void r1(int r23, int r24, defpackage.td3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk4.r1(int, int, td3):void");
    }

    @Override
    public final void s(boolean z) {
        kj8 kj8Var = (kj8) this.a;
        kj8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            kj8.i0(kj8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        kj8Var.O.j1(true);
    }

    @Override
    public final sp6 t0() {
        return ((hk5) this.a).x.X1;
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final void v(Object obj) {
        int i;
        Map map = (Map) obj;
        cv4 cv4Var = (cv4) this.a;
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
        yu4 yu4Var = (yu4) cv4Var.F.pollFirst();
        if (yu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = yu4Var.a;
        if (cv4Var.c.n(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    public final void w1(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.a).remove(runnable);
        if (runnable2 != null) {
            nm.r(runnable2);
        }
    }

    @Override
    public final ule x() {
        return ((jm8) this.a).v1;
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final be1 y() {
        return ((jm8) this.a).W();
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z0(d03 d03Var) {
        qt7 qt7Var = (qt7) this.a;
        qt7Var.w1 = true;
        String str = d03Var.c;
        qt7Var.G1.setText(str);
        qt7Var.C0(str, d03Var);
        qt7Var.w1 = false;
        nm.i3(new yv6(this, (byte) 24), 300L);
        qt7Var.I1.requestFocus();
        pt7 pt7Var = qt7Var.I1;
        pt7Var.setSelection(pt7Var.length());
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final void C() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void H1(ArrayList arrayList) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e(ahf ahfVar) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void f1(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    public nk4(Object obj) {
        this.a = obj;
    }

    public nk4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new zw5(uri, clipDescription, uri2);
        } else {
            this.a = new cl2(uri, clipDescription, uri2, (byte) 21);
        }
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
