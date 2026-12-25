package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class u8 extends d6 {
    public final byte a;
    public final Object b;

    public u8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        String str;
        qh7 qh7Var;
        b61 b0;
        v3b v3bVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((x8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((du) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((iu) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                a50 a50Var = (a50) obj;
                if (i == -1) {
                    a50Var.dismiss();
                    return;
                } else {
                    a50Var.F0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((g6a) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((q90) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                ie0 ie0Var = (ie0) obj;
                if (i == -1) {
                    if (ie0Var.getParentActivity() != null) {
                        if (ie0Var.n) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ie0Var.getParentActivity());
                            String M0 = uo6.M0(2131746843, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.X = M0;
                            efVar.V = uo6.M0(2131751328, null);
                            alertDialog$Builder.j(uo6.M0(2131747145, null), new td0(ie0Var, (byte) 1));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            ie0Var.showDialog(efVar);
                            efVar.i();
                            return;
                        }
                        ie0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ie0Var.t0();
                    return;
                } else {
                    return;
                }
            case 7:
                xf0 xf0Var = (xf0) obj;
                if (i == -1) {
                    if (xf0Var.onBackPressed(true)) {
                        xf0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    xf0Var.j0();
                    return;
                } else {
                    return;
                }
            case 8:
                cp0 cp0Var = (cp0) obj;
                if (i == -1) {
                    if (cp0.k0(cp0Var).N()) {
                        cp0Var.m0();
                        return;
                    } else {
                        cp0Var.finishFragment();
                        return;
                    }
                } else if (i == 2131296496) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet2 = new HashSet();
                    Iterator it = cp0Var.x.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = cp0Var.e.a;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                qh7Var = (qh7) obj2;
                                if (qh7Var == null || qh7Var.i1() != intValue) {
                                }
                            } else {
                                qh7Var = null;
                            }
                        }
                        gb gbVar = cp0Var.f;
                        if (gbVar != null && qh7Var == null) {
                            ArrayList arrayList3 = gbVar.a;
                            int size2 = arrayList3.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    Object obj3 = arrayList3.get(i3);
                                    i3++;
                                    qh7 qh7Var2 = (qh7) obj3;
                                    if (qh7Var2 != null && qh7Var2.i1() == intValue) {
                                        qh7Var = qh7Var2;
                                    }
                                }
                            }
                        }
                        if (qh7Var != null) {
                            arrayList.add(qh7Var);
                            hashSet2.add(Integer.valueOf(qh7Var.i1()));
                            hashSet.add(ib.a(qh7Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, cp0Var.getResourceProvider(), cp0Var.getParentActivity());
                    String G = uo6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = G;
                    if (hashSet2.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    efVar2.X = uo6.N0(str);
                    alertDialog$Builder2.j(uo6.M0(2131751521, null), new n(cp0Var, hashSet2, (byte) 18));
                    alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder2.c(-1);
                    alertDialog$Builder2.o();
                    return;
                } else if (i == 2131296500) {
                    cp0Var.o0();
                    return;
                } else {
                    return;
                }
            case 9:
                if (i == -1) {
                    ((tr0) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                ((mu0) obj).n0(i);
                return;
            case 11:
                if (i == -1) {
                    ((vv0) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((j11) obj).dismiss();
                    return;
                }
                return;
            case 13:
                e71 e71Var = (e71) obj;
                if (i == -1) {
                    if (e71Var.onBackPressed(true)) {
                        e71Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    e71Var.r0();
                    return;
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((e91) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                ba1 ba1Var = (ba1) obj;
                if (i == -1) {
                    if (ba1.g0(ba1Var).N()) {
                        fa1 fa1Var = ba1Var.h0;
                        if (fa1Var != null) {
                            fa1Var.d();
                        }
                        m91 m91Var = ba1Var.Q;
                        if (m91Var != null) {
                            m91Var.f(false);
                            ba1Var.Q.e();
                            return;
                        }
                        return;
                    }
                    ba1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    ba1Var.p0();
                    return;
                } else if (i == 3) {
                    ba1Var.o0(false);
                    return;
                } else if (i == 4) {
                    ba1Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                mb1 mb1Var = (mb1) obj;
                if (i == -1) {
                    if (mb1Var.T == 0 && mb1Var.U == 0 && !mb1Var.K) {
                        mb1Var.finishFragment();
                        return;
                    }
                    mb1Var.K = false;
                    mb1Var.T = 0;
                    mb1Var.U = 0;
                    mb1Var.K0();
                    mb1Var.B0();
                    return;
                }
                return;
            case 17:
                kc1 kc1Var = (kc1) obj;
                if (i == -1) {
                    v3bVar = ((e) kc1Var).simpleActionBar;
                    if (v3bVar.N()) {
                        kc1Var.l0(true);
                        return;
                    } else {
                        kc1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    kc1Var.v0(false);
                    return;
                } else if (i == 3) {
                    kc1Var.v0(true);
                    return;
                } else if (i == 4) {
                    kc1Var.s0(false);
                    if (kc1Var.s) {
                        b0 = b61.Y();
                    } else {
                        b0 = b61.b0(kc1Var);
                    }
                    u51 J = b0.J(2131623990, cn.W2(uo6.M0(2131749101, null)), uo6.M0(2131743334, null), 5000, true, new pu0(this, (byte) 18));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((nd1) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                lh1 lh1Var = (lh1) obj;
                if (i == -1) {
                    lh1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    lh1Var.g0();
                    return;
                } else {
                    return;
                }
            case 20:
                yh1 yh1Var = (yh1) obj;
                if (i == -1) {
                    yh1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    yh1Var.s0();
                    yh1Var.r0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((yi1) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                yk1 yk1Var = (yk1) obj;
                if (i == -1) {
                    if (yk1Var.b >= yk1Var.h1() && yk1Var.c1()) {
                        yk1Var.k1();
                        return;
                    } else {
                        yk1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) yk1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    yk1Var.P.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    yk1Var.P.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    yk1Var.P.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ik1 ik1Var = new ik1(yk1Var, yk1Var.getParentActivity(), canvas, (yk1Var.P.getMeasuredWidth() / 2.0f) + f, (yk1Var.P.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    yk1Var.q0 = ik1Var;
                    ik1Var.setOnTouchListener(new s8((byte) 23));
                    yk1Var.r0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    yk1Var.s0 = ofFloat;
                    ofFloat.addUpdateListener(new jk1(yk1Var, (byte) 0));
                    yk1Var.s0.addListener(new p01(yk1Var, (byte) 8));
                    yk1Var.s0.setDuration(400L);
                    yk1Var.s0.setInterpolator(xz3.e);
                    yk1Var.s0.start();
                    frameLayout.addView(yk1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                    cn.g3(new dk1(yk1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 23:
                jl1 jl1Var = (jl1) obj;
                if (i == -1) {
                    if (jl1Var.v0) {
                        jl1Var.q0();
                        return;
                    } else {
                        jl1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    jl1Var.o0();
                    return;
                } else {
                    return;
                }
            case 24:
                tc2 tc2Var = (tc2) obj;
                if (i == -1 && !tc2Var.k0(true)) {
                    tc2Var.finishFragment();
                    return;
                }
                return;
            case 25:
                id2 id2Var = (id2) obj;
                if (i == -1) {
                    if (id2Var.j0(true)) {
                        id2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    id2Var.w0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((se2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((ph2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                bi2 bi2Var = (bi2) obj;
                if (i == -1) {
                    if (bi2Var.j0(true)) {
                        bi2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    bi2Var.w0(true);
                    return;
                } else {
                    return;
                }
            default:
                ok2 ok2Var = (ok2) obj;
                if (i == -1) {
                    if (ok2Var.o0(true)) {
                        ok2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ok2Var.G0();
                    return;
                } else {
                    return;
                }
        }
    }
}
