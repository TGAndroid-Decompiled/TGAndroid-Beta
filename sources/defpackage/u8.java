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
        ug7 ug7Var;
        d51 b0;
        z2b z2bVar;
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
                    ((ct) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((ht) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                z30 z30Var = (z30) obj;
                if (i == -1) {
                    z30Var.dismiss();
                    return;
                } else {
                    z30Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((s5a) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((q80) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                id0 id0Var = (id0) obj;
                if (i == -1) {
                    if (id0Var.getParentActivity() != null) {
                        if (id0Var.n) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(id0Var.getParentActivity());
                            String M0 = on6.M0(2131746884, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.X = M0;
                            eeVar.V = on6.M0(2131751364, null);
                            alertDialog$Builder.j(on6.M0(2131747186, null), new tc0(id0Var, (byte) 1));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            id0Var.showDialog(eeVar);
                            eeVar.i();
                            return;
                        }
                        id0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    id0Var.t0();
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
                do0 do0Var = (do0) obj;
                if (i == -1) {
                    if (do0.k0(do0Var).K()) {
                        do0Var.m0();
                        return;
                    } else {
                        do0Var.finishFragment();
                        return;
                    }
                } else if (i == 2131296496) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet2 = new HashSet();
                    Iterator it = do0Var.x.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = do0Var.e.a;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                ug7Var = (ug7) obj2;
                                if (ug7Var == null || ug7Var.f1() != intValue) {
                                }
                            } else {
                                ug7Var = null;
                            }
                        }
                        gb gbVar = do0Var.f;
                        if (gbVar != null && ug7Var == null) {
                            ArrayList arrayList3 = gbVar.a;
                            int size2 = arrayList3.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    Object obj3 = arrayList3.get(i3);
                                    i3++;
                                    ug7 ug7Var2 = (ug7) obj3;
                                    if (ug7Var2 != null && ug7Var2.f1() == intValue) {
                                        ug7Var = ug7Var2;
                                    }
                                }
                            }
                        }
                        if (ug7Var != null) {
                            arrayList.add(ug7Var);
                            hashSet2.add(Integer.valueOf(ug7Var.f1()));
                            hashSet.add(ib.a(ug7Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, do0Var.getResourceProvider(), do0Var.getParentActivity());
                    String G = on6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = G;
                    if (hashSet2.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    eeVar2.X = on6.N0(str);
                    alertDialog$Builder2.j(on6.M0(2131751557, null), new n(do0Var, hashSet2, (byte) 18));
                    alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder2.c(-1);
                    alertDialog$Builder2.o();
                    return;
                } else if (i == 2131296500) {
                    do0Var.o0();
                    return;
                } else {
                    return;
                }
            case 9:
                if (i == -1) {
                    ((uq0) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                ((nt0) obj).n0(i);
                return;
            case 11:
                if (i == -1) {
                    ((xu0) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((k01) obj).dismiss();
                    return;
                }
                return;
            case 13:
                g61 g61Var = (g61) obj;
                if (i == -1) {
                    if (g61Var.onBackPressed(true)) {
                        g61Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    g61Var.r0();
                    return;
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((g81) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                c91 c91Var = (c91) obj;
                if (i == -1) {
                    if (c91.g0(c91Var).K()) {
                        g91 g91Var = c91Var.h0;
                        if (g91Var != null) {
                            g91Var.d();
                        }
                        o81 o81Var = c91Var.Q;
                        if (o81Var != null) {
                            o81Var.f(false);
                            c91Var.Q.e();
                            return;
                        }
                        return;
                    }
                    c91Var.finishFragment();
                    return;
                } else if (i == 1) {
                    c91Var.p0();
                    return;
                } else if (i == 3) {
                    c91Var.o0(false);
                    return;
                } else if (i == 4) {
                    c91Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                pa1 pa1Var = (pa1) obj;
                if (i == -1) {
                    if (pa1Var.T == 0 && pa1Var.U == 0 && !pa1Var.K) {
                        pa1Var.finishFragment();
                        return;
                    }
                    pa1Var.K = false;
                    pa1Var.T = 0;
                    pa1Var.U = 0;
                    pa1Var.K0();
                    pa1Var.B0();
                    return;
                }
                return;
            case 17:
                nb1 nb1Var = (nb1) obj;
                if (i == -1) {
                    z2bVar = ((e) nb1Var).simpleActionBar;
                    if (z2bVar.K()) {
                        nb1Var.l0(true);
                        return;
                    } else {
                        nb1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    nb1Var.u0(false);
                    return;
                } else if (i == 3) {
                    nb1Var.u0(true);
                    return;
                } else if (i == 4) {
                    nb1Var.s0(false);
                    if (nb1Var.s) {
                        b0 = d51.Y();
                    } else {
                        b0 = d51.b0(nb1Var);
                    }
                    w41 J = b0.J(2131623990, cm.V2(on6.M0(2131749144, null)), on6.M0(2131743407, null), 5000, true, new rt0(this, (byte) 16));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((qc1) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                pg1 pg1Var = (pg1) obj;
                if (i == -1) {
                    pg1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    pg1Var.g0();
                    return;
                } else {
                    return;
                }
            case 20:
                ch1 ch1Var = (ch1) obj;
                if (i == -1) {
                    ch1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    ch1Var.s0();
                    ch1Var.r0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((ci1) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                ck1 ck1Var = (ck1) obj;
                if (i == -1) {
                    if (ck1Var.b >= ck1Var.h1() && ck1Var.c1()) {
                        ck1Var.k1();
                        return;
                    } else {
                        ck1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) ck1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    ck1Var.P.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    ck1Var.P.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    ck1Var.P.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    mj1 mj1Var = new mj1(ck1Var, ck1Var.getParentActivity(), canvas, (ck1Var.P.getMeasuredWidth() / 2.0f) + f, (ck1Var.P.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    ck1Var.q0 = mj1Var;
                    mj1Var.setOnTouchListener(new s8((byte) 23));
                    ck1Var.r0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ck1Var.s0 = ofFloat;
                    ofFloat.addUpdateListener(new nj1(ck1Var, (byte) 0));
                    ck1Var.s0.addListener(new fa1(ck1Var, (byte) 6));
                    ck1Var.s0.setDuration(400L);
                    ck1Var.s0.setInterpolator(ry3.e);
                    ck1Var.s0.start();
                    frameLayout.addView(ck1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                    cm.f3(new hj1(ck1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 23:
                mk1 mk1Var = (mk1) obj;
                if (i == -1) {
                    if (mk1Var.v0) {
                        mk1Var.q0();
                        return;
                    } else {
                        mk1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    mk1Var.o0();
                    return;
                } else {
                    return;
                }
            case 24:
                ub2 ub2Var = (ub2) obj;
                if (i == -1 && !ub2Var.k0(true)) {
                    ub2Var.finishFragment();
                    return;
                }
                return;
            case 25:
                ic2 ic2Var = (ic2) obj;
                if (i == -1) {
                    if (ic2Var.j0(true)) {
                        ic2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ic2Var.v0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((sd2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((ng2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                ah2 ah2Var = (ah2) obj;
                if (i == -1) {
                    if (ah2Var.j0(true)) {
                        ah2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ah2Var.v0(true);
                    return;
                } else {
                    return;
                }
            default:
                mj2 mj2Var = (mj2) obj;
                if (i == -1) {
                    if (mj2Var.o0(true)) {
                        mj2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    mj2Var.G0();
                    return;
                } else {
                    return;
                }
        }
    }
}
