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
public final class mk4 implements ok4, wqa, s9, u3a, ud1, i05, rc6, adf, hd2, taf, e03, ti9, ng9, rh8, kcf, jtf, an0 {
    public final Object a;

    public mk4(byte b) {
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
    public final void A0() {
        ia4 ia4Var = ((wt6) this.a).b0;
        if (ia4Var != null) {
            ia4Var.a();
        }
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override
    public final boolean B(int i) {
        if (((sh8) this.a).P.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void B0(b03 b03Var) {
        ls7 ls7Var = (ls7) this.a;
        ls7Var.w1 = true;
        String str = b03Var.c;
        ls7Var.G1.setText(str);
        ls7Var.C0(str, b03Var);
        ls7Var.w1 = false;
        nm.i3(new av6(this, (byte) 22), 300L);
        ls7Var.I1.requestFocus();
        ks7 ks7Var = ls7Var.I1;
        ks7Var.setSelection(ks7Var.length());
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    public final android.view.ViewGroup C1(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk4.C1(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void D() {
        ub ubVar = ((bjb) this.a).t0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final long E0() {
        return ((rk8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final void F0(ae1 ae1Var) {
        ((rk8) this.a).U(ae1Var);
    }

    @Override
    public final void G() {
        bjb bjbVar = (bjb) this.a;
        if (bjbVar.G0) {
            bjbVar.G0 = false;
            return;
        }
        bjbVar.O0.b(1);
        bjbVar.s((n21) n21.a.get(0));
    }

    public final uu6 H1(oy4 oy4Var) {
        SparseArray sparseArray = (SparseArray) this.a;
        gz4 gz4Var = (gz4) sparseArray.get(oy4Var.a);
        if (gz4Var == null) {
            int i = oy4Var.b;
            int i2 = oy4Var.a;
            long j = oy4Var.d;
            String str = oy4Var.e;
            gz4Var = new gz4(oy4Var, new uu6(i, i2, oy4Var.f, oy4Var.g, oy4Var.h, oy4Var.i, j, oy4Var.j, str, oy4Var.c));
            sparseArray.put(i2, gz4Var);
        }
        return gz4Var.b;
    }

    @Override
    public final ae1 I() {
        n56 n56Var = ((rk8) this.a).D0;
        for (int i = 0; i < n56Var.getChildCount(); i++) {
            if (n56Var.getChildAt(i) instanceof ae1) {
                return (ae1) n56Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void I0() {
        ((xp7) this.a).e.execute(new av6(this, (byte) 17));
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean J0(int i) {
        Object obj;
        sh8 sh8Var = (sh8) this.a;
        lu6 lu6Var = sh8Var.N;
        if (lu6Var != null) {
            obj = Integer.valueOf(((uu6) lu6Var.e.get(i)).C);
        } else {
            obj = ((yu6) sh8Var.f.get(i)).B;
        }
        return sh8Var.b.containsKey(obj);
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a == 2 && qb7Var.g0.d.w != characterStyle && od2Var.getMessageObject() != null && (characterStyle instanceof URLSpan)) {
            URLSpan uRLSpan = (URLSpan) characterStyle;
            String url = uRLSpan.getURL();
            wb7 wb7Var = qb7Var.g0;
            bb7 bb7Var = wb7Var.d;
            bb7Var.w = uRLSpan;
            bb7Var.v = null;
            yv1 yv1Var = wb7Var.c;
            if (yv1Var != null && url != null) {
                yv1Var.Fb(url, true);
            }
            qb7Var.h(od2Var);
        }
    }

    @Override
    public final void K0(long j) {
        ea4 ea4Var;
        PhotoViewer photoViewer = ((rk8) this.a).Y1;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null && (ea4Var = ccfVar.d) != null && ea4Var.c0()) {
            photoViewer.J2.o0(j);
        }
    }

    public final ClipDescription K1() {
        return ((yw5) this.a).getDescription();
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override
    public final ByteBuffer M() {
        wu6 wu6Var = (wu6) this.a;
        wu6Var.p.c();
        return (ByteBuffer) wu6Var.p.f;
    }

    @Override
    public final void M0(n74 n74Var) {
        ((rk8) this.a).m0(n74Var);
    }

    @Override
    public final int M1() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return aje.q1(profileActivity.t2(), nn0Var.a(nn0Var.b));
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void N0() {
        bjb bjbVar = (bjb) this.a;
        if (bjbVar.n0 != null) {
            bjbVar.x0(null, true);
        }
        bjbVar.H0.setViewHidden(true);
    }

    @Override
    public final int O0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return ro2.f(profileActivity.t2(), 352321535, nn0Var.a(nn0Var.d));
    }

    @Override
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final om8 Q1() {
        return null;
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
    public final long S() {
        return ((rk8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean S1(long j) {
        return false;
    }

    public final void T1(int i, long j) {
        qs6 qs6Var = (qs6) this.a;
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
                                                            throw c78.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw c78.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw c78.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw c78.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw c78.a("AESSettingsCipherMode " + j + " not supported", null);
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
                                                                int j2 = wn2.j((int) j);
                                                                if (j2 != -1) {
                                                                    qs6Var.B.B = j2;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                qs6Var.h(i);
                                                                int i6 = wn2.i((int) j);
                                                                if (i6 != -1) {
                                                                    qs6Var.B.A = i6;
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
                                        throw c78.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw c78.a("ContentEncodingOrder " + j + " not supported", null);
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

    @Override
    public final boolean U() {
        boolean z;
        bjb bjbVar = (bjb) this.a;
        if (bjbVar.n0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            bjbVar.x0(null, true);
        }
        return z;
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final FrameLayout V() {
        return (rk8) this.a;
    }

    @Override
    public final void W() {
        wr1 wr1Var = (wr1) this.a;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(false);
            wr1Var.a.setSelected(false);
        }
        View view2 = wr1Var.n;
        if (view2 != null && !wr1Var.d) {
            view2.callOnClick();
            wr1Var.d = true;
        }
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override
    public final boolean X0() {
        return false;
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a == 2) {
            bb7 bb7Var = qb7Var.g0.d;
            if (!bb7Var.n) {
                return bb7Var.w;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean Z0() {
        return !((wu6) this.a).p.r();
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override
    public final void a(xzb xzbVar) {
        ((xq6) this.a).r0(xzbVar);
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        Paint paint = (Paint) this.a;
        paint.setColor(xsfVar.j);
        paint.setAlpha(xsfVar.a);
        canvas.drawRect(xsfVar.b, paint);
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final oy4 a2(uu6 uu6Var) {
        gz4 gz4Var = (gz4) ((SparseArray) this.a).get(uu6Var.C);
        if (gz4Var != null && gz4Var.b == uu6Var) {
            return gz4Var.a;
        }
        return null;
    }

    @Override
    public final void b() {
        ai8 ai8Var = (ai8) this.a;
        ai8Var.a.k0();
        ai8Var.b.k0();
    }

    @Override
    public final boolean b0() {
        return c();
    }

    @Override
    public final boolean c() {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a == 2) {
            bb7 bb7Var = qb7Var.g0.d;
            if (!bb7Var.n && !bb7Var.i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final byte c2() {
        int read = ((b71) this.a).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void d(laf lafVar) {
        xp7 xp7Var = (xp7) this.a;
        xp7Var.e.execute(new yj7(xp7Var, lafVar, (byte) 14));
    }

    @Override
    public final void f(int i, int i2) {
        ((xp7) this.a).e.execute(new mu(this, i, i2, (byte) 12));
    }

    @Override
    public final void g(float f) {
        xk8 xk8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        if (photoViewer.J2 == null && ((xk8Var = photoViewer.j0) == null || !xk8Var.y)) {
            return;
        }
        if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
            f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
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
    public final long g0() {
        return ((rk8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final float getBlurAngle() {
        return ((wu6) this.a).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((wu6) this.a).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((wu6) this.a).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((wu6) this.a).q;
    }

    @Override
    public final int getBlurType() {
        return ((wu6) this.a).n;
    }

    @Override
    public final float getContrastValue() {
        return h50.B(((wu6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((wu6) this.a).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((wu6) this.a).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((wu6) this.a).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((wu6) this.a).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return h50.A(((wu6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((wu6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return h50.A(((wu6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return h50.B(((wu6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((wu6) this.a).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((wu6) this.a).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((wu6) this.a).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((wu6) this.a).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((wu6) this.a).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((wu6) this.a).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((wu6) this.a).e / 100.0f;
    }

    @Override
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((xp7) this.a).t = true;
        }
        xp7 xp7Var = (xp7) this.a;
        xp7Var.s = j;
        xp7Var.e.execute(new zq2(this, j, z, (byte) 1));
    }

    @Override
    public final void h1(TLObject tLObject) {
        if (tLObject instanceof xzb) {
            nm.i3(new vm6(this, tLObject, (byte) 11), 200L);
        }
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final void i(float f) {
        jk8 jk8Var;
        jk8 jk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.a;
        xk8 xk8Var = photoViewer.j0;
        if (xk8Var != null && xk8Var.y && (jk8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - lcf.S;
            jk8Var2.R = xk8Var;
            if (jk8Var2.d0 != 0) {
                jk8Var2.d0 = 0L;
                jk8Var2.j0 = null;
                jk8Var2.i0 = null;
                jk8Var2.h0 = null;
                jk8Var2.b(-1);
            }
            if (i != 0) {
                jk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (jk8Var2.n != i2) {
                    jk8Var2.n = i2;
                }
            }
            String h0 = nm.h0((int) ((xk8Var.getVideoDuration() * f) / 1000), false, false);
            jk8Var2.H = h0;
            jk8Var2.I = (int) Math.ceil(jk8Var2.J.measureText(h0));
            jk8Var2.invalidate();
            if (jk8Var2.f != null) {
                Utilities.e.a(jk8Var2.f);
            }
            double videoDuration = (f * xk8Var.getVideoDuration()) / 1000.0d;
            jk8Var2.S = videoDuration;
            String b = xk8Var.b((int) videoDuration);
            if (b != null) {
                jk8Var2.U.c0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (jk8Var = photoViewer.v3) != null) {
            jk8Var.e(photoViewer.V4, f, photoViewer.t3.h - lcf.S);
        }
        ((PhotoViewer) this.a).m2(true);
        ((PhotoViewer) this.a).S2();
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    public final void i1(StringBuilder sb, Iterator it) {
        gx5 gx5Var = (gx5) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(gx5.b(entry.getKey()));
            sb.append("=");
            sb.append(gx5.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) gx5Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(gx5.b(entry2.getKey()));
                sb.append("=");
                sb.append(gx5.b(entry2.getValue()));
            }
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final void j0(String str) {
        ((ai8) this.a).u0(str);
    }

    public final int j2() {
        return ((c2() & 255) << 24) | ((c2() & 255) << 16) | ((c2() & 255) << 8) | (c2() & 255);
    }

    @Override
    public final void k(float f) {
        ((xp7) this.a).e.execute(new su(this, f, (byte) 3));
    }

    @Override
    public final dhe k2() {
        return ((qb7) ((vs) this.a).d).e;
    }

    @Override
    public final int l() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return aje.q1(profileActivity.t2(), nn0Var.a(nn0Var.e));
    }

    @Override
    public final int l0() {
        ProfileActivity profileActivity = (ProfileActivity) this.a;
        nn0 nn0Var = profileActivity.X5;
        return ro2.f(profileActivity.t2(), 553648127, nn0Var.a(nn0Var.c));
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final void m(boolean z) {
        rk8 rk8Var = (rk8) this.a;
        PhotoViewer photoViewer = rk8Var.Y1;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar != null) {
            if (z) {
                if (ccfVar.c0()) {
                    rk8Var.X1 = true;
                    photoViewer.n();
                    photoViewer.J2.f0();
                }
            } else if (rk8Var.X1) {
                rk8Var.X1 = false;
                if (!photoViewer.K2 && !photoViewer.U0()) {
                    photoViewer.J2.g0();
                }
            }
        }
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    public final int m2() {
        return ((c2() & Byte.MAX_VALUE) << 21) | ((c2() & Byte.MAX_VALUE) << 14) | ((c2() & Byte.MAX_VALUE) << 7) | (c2() & Byte.MAX_VALUE);
    }

    @Override
    public final void n0(xzb xzbVar, TLObject tLObject) {
        xq6 xq6Var = (xq6) this.a;
        ArrayList arrayList = xq6Var.m0;
        if (tLObject instanceof rbd) {
            xzb xzbVar2 = ((rbd) tLObject).invite;
            xq6Var.n0(xzbVar2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((xzb) arrayList.get(i)).link.equals(xzbVar.link)) {
                    if (xzbVar2.revoked) {
                        rq6 t0 = xq6Var.t0();
                        arrayList.remove(i);
                        xq6Var.n0.add(0, xzbVar2);
                        xq6Var.v0(t0);
                        return;
                    }
                    arrayList.set(i, xzbVar2);
                    xq6Var.w0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final boolean n1() {
        return false;
    }

    public final void n2(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((b71) this.a).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final FrameLayout o() {
        return ((rk8) this.a).Y1.i0;
    }

    @Override
    public final void o0() {
        ((xp7) this.a).b();
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    public final void o2(long j, int i, long j2) {
        qs6 qs6Var = (qs6) this.a;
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
                                    throw c78.a("Multiple Segment elements not supported", null);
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
    public final boolean onDown(MotionEvent motionEvent) {
        wr1 wr1Var = (wr1) this.a;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(true);
            wr1Var.a.setSelected(true);
            wr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override
    public final void onFirstFrameRendered() {
        wt6 wt6Var = (wt6) this.a;
        Surface surface = wt6Var.y1;
        if (surface != null) {
            wt6Var.f1.M0(surface);
            wt6Var.B1 = true;
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        boolean z;
        wr1 wr1Var = (wr1) this.a;
        yv1 yv1Var = wr1Var.x;
        if (wr1Var.a != null) {
            yv1Var.p9 = ef0.b(yv1Var, wr1Var.w, yv1Var.q6, yv1Var.b(), yv1Var.Na);
            m8 m8Var = yv1Var.p9;
            if (m8Var != null) {
                wr1Var.b = m8Var;
                m8Var.setOnDismissListener(new y6(wr1Var, (byte) 3));
                yv1Var.E0.I0();
                yv1Var.G0.R = false;
                ImageView imageView = wr1Var.w;
                yv1Var.ac(imageView);
                if (imageView != yv1Var.C1) {
                    z = true;
                } else {
                    z = false;
                }
                yv1Var.F6(false, z, 0.3f);
                yv1Var.P7(false);
                nt1 nt1Var = yv1Var.S3;
                if (nt1Var != null) {
                    nt1Var.d(1, true);
                }
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null && rs1Var.getEditField() != null) {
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
        wr1 wr1Var = (wr1) this.a;
        if (!wr1Var.e && (view = wr1Var.a) != null) {
            view.callOnClick();
            wr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void p0() {
        wt6 wt6Var = (wt6) this.a;
        if (wt6Var.y1 != null) {
            wt6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        qb7 qb7Var = (qb7) ((vs) this.a).d;
        if (qb7Var.a == 2 && i == 1) {
            bb7 bb7Var = qb7Var.g0.d;
            if (!bb7Var.n) {
                j2d j2dVar = bb7Var.v;
                if (j2dVar == null || (j2dVar instanceof p2d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void p2(int i, String str) {
        qs6 qs6Var = (qs6) this.a;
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
                    throw c78.a("DocType " + str + " not supported", null);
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

    @Override
    public final void q(int i) {
        fk5 fk5Var = (fk5) this.a;
        gk5 gk5Var = fk5Var.x;
        if (i >= 0 && i == fk5Var.n && !fk5Var.h) {
            boolean z = true;
            int i2 = fk5Var.f - 1;
            if (gk5Var.s1.getVisibility() != 0) {
                z = false;
            }
            fk5Var.f();
            if (fk5Var.f > i2) {
                gk5Var.F0(i2);
            }
            if (!fk5Var.d.e() && gk5Var.m1.Z0()) {
                gk5Var.s1.e(false, z);
            }
        }
    }

    @Override
    public final void q0(View view, boolean z) {
        if (z == ((sh8) this.a).b0 && (view instanceof lg8)) {
            lg8 lg8Var = (lg8) view;
            lg8Var.y.h(lg8Var);
        }
    }

    public final void q1(int r23, int r24, defpackage.sd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk4.q1(int, int, sd3):void");
    }

    public final void q2(nz4 nz4Var, fz4 fz4Var) {
        boolean z;
        oy4 oy4Var;
        for (int size = ((SparseArray) this.a).size() - 1; size >= 0; size--) {
            gz4 gz4Var = (gz4) ((SparseArray) this.a).valueAt(size);
            oy4 oy4Var2 = gz4Var.a;
            oy4 c = nz4Var.c(oy4Var2.a, oy4Var2.c);
            if (c == null) {
                c = nz4Var.c(gz4Var.a.a, !oy4Var.c);
            }
            if (c == null) {
                if (!fz4Var.b(gz4Var.b)) {
                    ((SparseArray) this.a).removeAt(size);
                }
            } else if (c != gz4Var.a) {
                uu6 uu6Var = gz4Var.b;
                if (TextUtils.equals(uu6Var.I, c.e) && uu6Var.H == c.j && uu6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                uu6Var.B = c.b;
                uu6Var.D = c.d;
                uu6Var.I = c.e;
                uu6Var.J = c.f;
                uu6Var.E = c.g;
                uu6Var.F = c.h;
                uu6Var.G = c.i;
                uu6Var.H = c.j;
                if (z) {
                    synchronized (uu6Var) {
                        uu6Var.V = false;
                        uu6Var.W = false;
                        uu6Var.m = 0L;
                        uu6Var.P = 0L;
                        uu6Var.b = c.c;
                    }
                }
                gz4Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override
    public final xo6 r0() {
        return ((fk5) this.a).x.X1;
    }

    public final void r1(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.a).remove(runnable);
        if (runnable2 != null) {
            nm.r(runnable2);
        }
    }

    @Override
    public final void s(boolean z) {
        sh8 sh8Var = (sh8) this.a;
        sh8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            sh8.i0(sh8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        sh8Var.O.j1(true);
    }

    @Override
    public final void u0(cdf cdfVar) {
        wt6 wt6Var = (wt6) this.a;
        wt6Var.Q0 = wt6Var.e(cdfVar, cdfVar.a, false, 7001);
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final void v(Object obj) {
        int i;
        Map map = (Map) obj;
        bv4 bv4Var = (bv4) this.a;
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
        xu4 xu4Var = (xu4) bv4Var.F.pollFirst();
        if (xu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = xu4Var.a;
        if (bv4Var.c.n(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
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

    public final void w1() {
        HashMap hashMap = (HashMap) this.a;
        for (Map.Entry entry : hashMap.entrySet()) {
            nm.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    @Override
    public final wie x() {
        return ((rk8) this.a).v1;
    }

    @Override
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override
    public final ae1 y() {
        return ((rk8) this.a).W();
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z0() {
        bjb bjbVar = (bjb) this.a;
        bjbVar.h0.a.W();
        bjbVar.H0.setViewHidden(false);
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final void C() {
    }

    @Override
    public final void I1() {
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
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e(edf edfVar) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void f1(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
    }

    @Override
    public final void p(od2 od2Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    public mk4(Object obj) {
        this.a = obj;
    }

    public mk4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new xw5(uri, clipDescription, uri2);
        } else {
            this.a = new bl2(uri, clipDescription, uri2, (byte) 21);
        }
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void x1(od2 od2Var, int i) {
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
