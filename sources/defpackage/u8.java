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
public final class u8 extends e6 {
    public final byte a;
    public final Object b;

    public u8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        String str;
        z77 z77Var;
        j41 b0;
        poa poaVar;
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
                    ((pt) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((tt) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                e40 e40Var = (e40) obj;
                if (i == -1) {
                    e40Var.dismiss();
                    return;
                } else {
                    e40Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((lt9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((t80) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                ld0 ld0Var = (ld0) obj;
                if (i == -1) {
                    if (ld0Var.getParentActivity() != null) {
                        if (ld0Var.n) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ld0Var.getParentActivity());
                            String M0 = rf6.M0(2131746810, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.X = M0;
                            bfVar.V = rf6.M0(2131751328, null);
                            alertDialog$Builder.j(rf6.M0(2131747112, null), new wc0(ld0Var, (byte) 1));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            ld0Var.showDialog(bfVar);
                            bfVar.i();
                            return;
                        }
                        ld0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ld0Var.t0();
                    return;
                } else {
                    return;
                }
            case 7:
                xe0 xe0Var = (xe0) obj;
                if (i == -1) {
                    if (xe0Var.onBackPressed(true)) {
                        xe0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    xe0Var.j0();
                    return;
                } else {
                    return;
                }
            case 8:
                xn0 xn0Var = (xn0) obj;
                if (i == -1) {
                    if (xn0.k0(xn0Var).M()) {
                        xn0Var.m0();
                        return;
                    } else {
                        xn0Var.finishFragment();
                        return;
                    }
                } else if (i == 2131296496) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet2 = new HashSet();
                    Iterator it = xn0Var.x.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = xn0Var.e.a;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                z77Var = (z77) obj2;
                                if (z77Var == null || z77Var.j1() != intValue) {
                                }
                            } else {
                                z77Var = null;
                            }
                        }
                        gb gbVar = xn0Var.f;
                        if (gbVar != null && z77Var == null) {
                            ArrayList arrayList3 = gbVar.a;
                            int size2 = arrayList3.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    Object obj3 = arrayList3.get(i3);
                                    i3++;
                                    z77 z77Var2 = (z77) obj3;
                                    if (z77Var2 != null && z77Var2.j1() == intValue) {
                                        z77Var = z77Var2;
                                    }
                                }
                            }
                        }
                        if (z77Var != null) {
                            arrayList.add(z77Var);
                            hashSet2.add(Integer.valueOf(z77Var.j1()));
                            hashSet.add(ib.a(z77Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, xn0Var.getResourceProvider(), xn0Var.getParentActivity());
                    String G = rf6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = G;
                    if (hashSet2.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    bfVar2.X = rf6.N0(str);
                    alertDialog$Builder2.j(rf6.M0(2131751521, null), new n(xn0Var, hashSet2, (byte) 18));
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder2.c(-1);
                    alertDialog$Builder2.o();
                    return;
                } else if (i == 2131296500) {
                    xn0Var.o0();
                    return;
                } else {
                    return;
                }
            case 9:
                if (i == -1) {
                    ((jq0) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                ((zs0) obj).n0(i);
                return;
            case 11:
                if (i == -1) {
                    ((gu0) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((sz0) obj).dismiss();
                    return;
                }
                return;
            case 13:
                m51 m51Var = (m51) obj;
                if (i == -1) {
                    if (m51Var.onBackPressed(true)) {
                        m51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    m51Var.r0();
                    return;
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((k71) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                h81 h81Var = (h81) obj;
                if (i == -1) {
                    if (h81.e0(h81Var).M()) {
                        l81 l81Var = h81Var.h0;
                        if (l81Var != null) {
                            l81Var.d();
                        }
                        s71 s71Var = h81Var.Q;
                        if (s71Var != null) {
                            s71Var.f(false);
                            h81Var.Q.e();
                            return;
                        }
                        return;
                    }
                    h81Var.finishFragment();
                    return;
                } else if (i == 1) {
                    h81Var.p0();
                    return;
                } else if (i == 3) {
                    h81Var.o0(false);
                    return;
                } else if (i == 4) {
                    h81Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                q91 q91Var = (q91) obj;
                if (i == -1) {
                    if (q91Var.T == 0 && q91Var.U == 0 && !q91Var.K) {
                        q91Var.finishFragment();
                        return;
                    }
                    q91Var.K = false;
                    q91Var.T = 0;
                    q91Var.U = 0;
                    q91Var.K0();
                    q91Var.A0();
                    return;
                }
                return;
            case 17:
                la1 la1Var = (la1) obj;
                if (i == -1) {
                    poaVar = ((e) la1Var).simpleActionBar;
                    if (poaVar.M()) {
                        la1Var.l0(true);
                        return;
                    } else {
                        la1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    la1Var.u0(false);
                    return;
                } else if (i == 3) {
                    la1Var.u0(true);
                    return;
                } else if (i == 4) {
                    la1Var.s0(false);
                    if (la1Var.s) {
                        b0 = j41.Y();
                    } else {
                        b0 = j41.b0(la1Var);
                    }
                    c41 J = b0.J(2131623990, pm.X2(rf6.M0(2131749101, null)), rf6.M0(2131743298, null), 5000, true, new ct0(this, (byte) 18));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((nb1) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                lf1 lf1Var = (lf1) obj;
                if (i == -1) {
                    lf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    lf1Var.e0();
                    return;
                } else {
                    return;
                }
            case 20:
                yf1 yf1Var = (yf1) obj;
                if (i == -1) {
                    yf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    yf1Var.s0();
                    yf1Var.r0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((vg1) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                ti1 ti1Var = (ti1) obj;
                if (i == -1) {
                    if (ti1Var.b >= ti1Var.h1() && ti1Var.c1()) {
                        ti1Var.k1();
                        return;
                    } else {
                        ti1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) ti1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    ti1Var.P.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    ti1Var.P.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    ti1Var.P.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ei1 ei1Var = new ei1(ti1Var, ti1Var.getParentActivity(), canvas, (ti1Var.P.getMeasuredWidth() / 2.0f) + f, (ti1Var.P.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    ti1Var.q0 = ei1Var;
                    ei1Var.setOnTouchListener(new s8((byte) 23));
                    ti1Var.r0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ti1Var.s0 = ofFloat;
                    ofFloat.addUpdateListener(new fi1(ti1Var, (byte) 0));
                    ti1Var.s0.addListener(new hz0(ti1Var, (byte) 7));
                    ti1Var.s0.setDuration(400L);
                    ti1Var.s0.setInterpolator(dv3.e);
                    ti1Var.s0.start();
                    frameLayout.addView(ti1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                    pm.h3(new yh1(ti1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 23:
                ej1 ej1Var = (ej1) obj;
                if (i == -1) {
                    if (ej1Var.v0) {
                        ej1Var.q0();
                        return;
                    } else {
                        ej1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    ej1Var.o0();
                    return;
                } else {
                    return;
                }
            case 24:
                f92 f92Var = (f92) obj;
                if (i == -1 && !f92Var.k0(true)) {
                    f92Var.finishFragment();
                    return;
                }
                return;
            case 25:
                u92 u92Var = (u92) obj;
                if (i == -1) {
                    if (u92Var.j0(true)) {
                        u92Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    u92Var.v0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((wa2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((qd2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                ce2 ce2Var = (ce2) obj;
                if (i == -1) {
                    if (ce2Var.j0(true)) {
                        ce2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ce2Var.v0(true);
                    return;
                } else {
                    return;
                }
            default:
                ig2 ig2Var = (ig2) obj;
                if (i == -1) {
                    if (ig2Var.o0(true)) {
                        ig2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ig2Var.F0();
                    return;
                } else {
                    return;
                }
        }
    }
}
