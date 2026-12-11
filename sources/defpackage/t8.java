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
public final class t8 extends d6 {
    public final byte a;
    public final Object b;

    public t8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        String str;
        ca7 ca7Var;
        m41 b0;
        qta qtaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((w8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((at) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((ft) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                p30 p30Var = (p30) obj;
                if (i == -1) {
                    p30Var.dismiss();
                    return;
                } else {
                    p30Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((zw9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((e80) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                wc0 wc0Var = (wc0) obj;
                if (i == -1) {
                    if (wc0Var.getParentActivity() != null) {
                        if (wc0Var.n) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wc0Var.getParentActivity());
                            String M0 = jh6.M0(2131746936, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.U = M0;
                            ceVar.S = jh6.M0(2131751364, null);
                            alertDialog$Builder.j(jh6.M0(2131747238, null), new hc0(wc0Var, (byte) 1));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            wc0Var.showDialog(ceVar);
                            ceVar.i();
                            return;
                        }
                        wc0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    wc0Var.n0();
                    return;
                } else {
                    return;
                }
            case 7:
                le0 le0Var = (le0) obj;
                if (i == -1) {
                    if (le0Var.onBackPressed(true)) {
                        le0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    le0Var.d0();
                    return;
                } else {
                    return;
                }
            case 8:
                mn0 mn0Var = (mn0) obj;
                if (i == -1) {
                    if (mn0.e0(mn0Var).M()) {
                        mn0Var.g0();
                        return;
                    } else {
                        mn0Var.finishFragment();
                        return;
                    }
                } else if (i == 2131296496) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet2 = new HashSet();
                    Iterator it = mn0Var.x.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = mn0Var.e.a;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                ca7Var = (ca7) obj2;
                                if (ca7Var == null || ca7Var.f1() != intValue) {
                                }
                            } else {
                                ca7Var = null;
                            }
                        }
                        fb fbVar = mn0Var.f;
                        if (fbVar != null && ca7Var == null) {
                            ArrayList arrayList3 = fbVar.a;
                            int size2 = arrayList3.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    Object obj3 = arrayList3.get(i3);
                                    i3++;
                                    ca7 ca7Var2 = (ca7) obj3;
                                    if (ca7Var2 != null && ca7Var2.f1() == intValue) {
                                        ca7Var = ca7Var2;
                                    }
                                }
                            }
                        }
                        if (ca7Var != null) {
                            arrayList.add(ca7Var);
                            hashSet2.add(Integer.valueOf(ca7Var.f1()));
                            hashSet.add(hb.a(ca7Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, mn0Var.getResourceProvider(), mn0Var.getParentActivity());
                    String G = jh6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.S = G;
                    if (hashSet2.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    ceVar2.U = jh6.N0(str);
                    alertDialog$Builder2.j(jh6.M0(2131751557, null), new o(mn0Var, hashSet2, (byte) 18));
                    alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder2.c(-1);
                    alertDialog$Builder2.o();
                    return;
                } else if (i == 2131296500) {
                    mn0Var.i0();
                    return;
                } else {
                    return;
                }
            case 9:
                if (i == -1) {
                    ((eq0) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                ((zs0) obj).h0(i);
                return;
            case 11:
                if (i == -1) {
                    ((ju0) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((wz0) obj).dismiss();
                    return;
                }
                return;
            case 13:
                p51 p51Var = (p51) obj;
                if (i == -1) {
                    if (p51Var.onBackPressed(true)) {
                        p51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    p51Var.l0();
                    return;
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((m71) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                i81 i81Var = (i81) obj;
                if (i == -1) {
                    if (i81.a0(i81Var).M()) {
                        m81 m81Var = i81Var.e0;
                        if (m81Var != null) {
                            m81Var.d();
                        }
                        u71 u71Var = i81Var.N;
                        if (u71Var != null) {
                            u71Var.f(false);
                            i81Var.N.e();
                            return;
                        }
                        return;
                    }
                    i81Var.finishFragment();
                    return;
                } else if (i == 1) {
                    i81Var.j0();
                    return;
                } else if (i == 3) {
                    i81Var.i0(false);
                    return;
                } else if (i == 4) {
                    i81Var.i0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                v91 v91Var = (v91) obj;
                if (i == -1) {
                    if (v91Var.Q == 0 && v91Var.R == 0 && !v91Var.H) {
                        v91Var.finishFragment();
                        return;
                    }
                    v91Var.H = false;
                    v91Var.Q = 0;
                    v91Var.R = 0;
                    v91Var.D0();
                    v91Var.u0();
                    return;
                }
                return;
            case 17:
                ta1 ta1Var = (ta1) obj;
                if (i == -1) {
                    qtaVar = ((e) ta1Var).simpleActionBar;
                    if (qtaVar.M()) {
                        ta1Var.f0(true);
                        return;
                    } else {
                        ta1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    ta1Var.o0(false);
                    return;
                } else if (i == 3) {
                    ta1Var.o0(true);
                    return;
                } else if (i == 4) {
                    ta1Var.m0(false);
                    if (ta1Var.s) {
                        b0 = m41.Y();
                    } else {
                        b0 = m41.b0(ta1Var);
                    }
                    e41 J = b0.J(2131623990, am.V2(jh6.M0(2131749189, null)), jh6.M0(2131743459, null), 5000, true, new ct0(this, (byte) 17));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((wb1) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                rf1 rf1Var = (rf1) obj;
                if (i == -1) {
                    rf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    rf1Var.a0();
                    return;
                } else {
                    return;
                }
            case 20:
                eg1 eg1Var = (eg1) obj;
                if (i == -1) {
                    eg1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    eg1Var.m0();
                    eg1Var.l0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((fh1) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                fj1 fj1Var = (fj1) obj;
                if (i == -1) {
                    if (fj1Var.b >= fj1Var.a1() && fj1Var.V0()) {
                        fj1Var.d1();
                        return;
                    } else {
                        fj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) fj1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    fj1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    fj1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    fj1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    pi1 pi1Var = new pi1(fj1Var, fj1Var.getParentActivity(), canvas, (fj1Var.M.getMeasuredWidth() / 2.0f) + f, (fj1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    fj1Var.n0 = pi1Var;
                    pi1Var.setOnTouchListener(new r8((byte) 23));
                    fj1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fj1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new qi1(fj1Var, (byte) 0));
                    fj1Var.p0.addListener(new l91(fj1Var, (byte) 6));
                    fj1Var.p0.setDuration(400L);
                    fj1Var.p0.setInterpolator(nv3.e);
                    fj1Var.p0.start();
                    frameLayout.addView(fj1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    am.f3(new ki1(fj1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 23:
                pj1 pj1Var = (pj1) obj;
                if (i == -1) {
                    if (pj1Var.s0) {
                        pj1Var.k0();
                        return;
                    } else {
                        pj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    pj1Var.i0();
                    return;
                } else {
                    return;
                }
            case 24:
                oa2 oa2Var = (oa2) obj;
                if (i == -1 && !oa2Var.e0(true)) {
                    oa2Var.finishFragment();
                    return;
                }
                return;
            case 25:
                cb2 cb2Var = (cb2) obj;
                if (i == -1) {
                    if (cb2Var.d0(true)) {
                        cb2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    cb2Var.p0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((kc2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((cf2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                of2 of2Var = (of2) obj;
                if (i == -1) {
                    if (of2Var.d0(true)) {
                        of2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    of2Var.p0(true);
                    return;
                } else {
                    return;
                }
            default:
                zh2 zh2Var = (zh2) obj;
                if (i == -1) {
                    if (zh2Var.i0(true)) {
                        zh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    zh2Var.z0();
                    return;
                } else {
                    return;
                }
        }
    }
}
