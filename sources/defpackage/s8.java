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
public final class s8 extends c6 {
    public final byte a;
    public final Object b;

    public s8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        String str;
        xa7 xa7Var;
        u41 b0;
        mta mtaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((v8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((nt) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((st) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                j40 j40Var = (j40) obj;
                if (i == -1) {
                    j40Var.dismiss();
                    return;
                } else {
                    j40Var.F0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((px9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((y80) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                qd0 qd0Var = (qd0) obj;
                if (i == -1) {
                    if (qd0Var.getParentActivity() != null) {
                        if (qd0Var.n) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qd0Var.getParentActivity());
                            String M0 = ki6.M0(2131746843, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.X = M0;
                            zeVar.V = ki6.M0(2131751328, null);
                            alertDialog$Builder.j(ki6.M0(2131747145, null), new bd0(qd0Var, (byte) 1));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            qd0Var.showDialog(zeVar);
                            zeVar.i();
                            return;
                        }
                        qd0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    qd0Var.u0();
                    return;
                } else {
                    return;
                }
            case 7:
                cf0 cf0Var = (cf0) obj;
                if (i == -1) {
                    if (cf0Var.onBackPressed(true)) {
                        cf0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    cf0Var.k0();
                    return;
                } else {
                    return;
                }
            case 8:
                do0 do0Var = (do0) obj;
                if (i == -1) {
                    if (do0.l0(do0Var).N()) {
                        do0Var.n0();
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
                                xa7Var = (xa7) obj2;
                                if (xa7Var == null || xa7Var.j1() != intValue) {
                                }
                            } else {
                                xa7Var = null;
                            }
                        }
                        eb ebVar = do0Var.f;
                        if (ebVar != null && xa7Var == null) {
                            ArrayList arrayList3 = ebVar.a;
                            int size2 = arrayList3.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    Object obj3 = arrayList3.get(i3);
                                    i3++;
                                    xa7 xa7Var2 = (xa7) obj3;
                                    if (xa7Var2 != null && xa7Var2.j1() == intValue) {
                                        xa7Var = xa7Var2;
                                    }
                                }
                            }
                        }
                        if (xa7Var != null) {
                            arrayList.add(xa7Var);
                            hashSet2.add(Integer.valueOf(xa7Var.j1()));
                            hashSet.add(gb.a(xa7Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, do0Var.getResourceProvider(), do0Var.getParentActivity());
                    String G = ki6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = G;
                    if (hashSet2.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    zeVar2.X = ki6.N0(str);
                    alertDialog$Builder2.j(ki6.M0(2131751521, null), new n(do0Var, hashSet2, (byte) 18));
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder2.c(-1);
                    alertDialog$Builder2.o();
                    return;
                } else if (i == 2131296500) {
                    do0Var.p0();
                    return;
                } else {
                    return;
                }
            case 9:
                if (i == -1) {
                    ((rq0) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                ((kt0) obj).o0(i);
                return;
            case 11:
                if (i == -1) {
                    ((ru0) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((d01) obj).dismiss();
                    return;
                }
                return;
            case 13:
                x51 x51Var = (x51) obj;
                if (i == -1) {
                    if (x51Var.onBackPressed(true)) {
                        x51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    x51Var.s0();
                    return;
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((v71) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                s81 s81Var = (s81) obj;
                if (i == -1) {
                    if (s81.h0(s81Var).N()) {
                        w81 w81Var = s81Var.h0;
                        if (w81Var != null) {
                            w81Var.d();
                        }
                        d81 d81Var = s81Var.Q;
                        if (d81Var != null) {
                            d81Var.f(false);
                            s81Var.Q.e();
                            return;
                        }
                        return;
                    }
                    s81Var.finishFragment();
                    return;
                } else if (i == 1) {
                    s81Var.q0();
                    return;
                } else if (i == 3) {
                    s81Var.p0(false);
                    return;
                } else if (i == 4) {
                    s81Var.p0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                da1 da1Var = (da1) obj;
                if (i == -1) {
                    if (da1Var.T == 0 && da1Var.U == 0 && !da1Var.K) {
                        da1Var.finishFragment();
                        return;
                    }
                    da1Var.K = false;
                    da1Var.T = 0;
                    da1Var.U = 0;
                    da1Var.K0();
                    da1Var.B0();
                    return;
                }
                return;
            case 17:
                za1 za1Var = (za1) obj;
                if (i == -1) {
                    mtaVar = ((e) za1Var).simpleActionBar;
                    if (mtaVar.N()) {
                        za1Var.m0(true);
                        return;
                    } else {
                        za1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    za1Var.v0(false);
                    return;
                } else if (i == 3) {
                    za1Var.v0(true);
                    return;
                } else if (i == 4) {
                    za1Var.t0(false);
                    if (za1Var.s) {
                        b0 = u41.Y();
                    } else {
                        b0 = u41.b0(za1Var);
                    }
                    n41 J = b0.J(2131623990, nm.X2(ki6.M0(2131749101, null)), ki6.M0(2131743334, null), 5000, true, new nt0(this, (byte) 18));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((bc1) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                zf1 zf1Var = (zf1) obj;
                if (i == -1) {
                    zf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    zf1Var.h0();
                    return;
                } else {
                    return;
                }
            case 20:
                mg1 mg1Var = (mg1) obj;
                if (i == -1) {
                    mg1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    mg1Var.t0();
                    mg1Var.s0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((jh1) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                jj1 jj1Var = (jj1) obj;
                if (i == -1) {
                    if (jj1Var.b >= jj1Var.h1() && jj1Var.c1()) {
                        jj1Var.k1();
                        return;
                    } else {
                        jj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) jj1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    jj1Var.P.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    jj1Var.P.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    jj1Var.P.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ti1 ti1Var = new ti1(jj1Var, jj1Var.getParentActivity(), canvas, (jj1Var.P.getMeasuredWidth() / 2.0f) + f, (jj1Var.P.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    jj1Var.q0 = ti1Var;
                    ti1Var.setOnTouchListener(new q8((byte) 23));
                    jj1Var.r0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jj1Var.s0 = ofFloat;
                    ofFloat.addUpdateListener(new ui1(jj1Var, (byte) 0));
                    jj1Var.s0.addListener(new sz0(jj1Var, (byte) 7));
                    jj1Var.s0.setDuration(400L);
                    jj1Var.s0.setInterpolator(sw3.e);
                    jj1Var.s0.start();
                    frameLayout.addView(jj1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                    nm.h3(new ni1(jj1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 23:
                uj1 uj1Var = (uj1) obj;
                if (i == -1) {
                    if (uj1Var.v0) {
                        uj1Var.r0();
                        return;
                    } else {
                        uj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    uj1Var.p0();
                    return;
                } else {
                    return;
                }
            case 24:
                la2 la2Var = (la2) obj;
                if (i == -1 && !la2Var.l0(true)) {
                    la2Var.finishFragment();
                    return;
                }
                return;
            case 25:
                ab2 ab2Var = (ab2) obj;
                if (i == -1) {
                    if (ab2Var.k0(true)) {
                        ab2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ab2Var.w0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((dc2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((ze2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                lf2 lf2Var = (lf2) obj;
                if (i == -1) {
                    if (lf2Var.k0(true)) {
                        lf2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    lf2Var.w0(true);
                    return;
                } else {
                    return;
                }
            default:
                uh2 uh2Var = (uh2) obj;
                if (i == -1) {
                    if (uh2Var.p0(true)) {
                        uh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    uh2Var.G0();
                    return;
                } else {
                    return;
                }
        }
    }
}
