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
        bb7 bb7Var;
        m41 b0;
        cva cvaVar;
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
                    ((bt) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((gt) obj).finishFragment();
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
                    ((jy9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((f80) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                xc0 xc0Var = (xc0) obj;
                if (i == -1) {
                    if (xc0Var.getParentActivity() != null) {
                        if (xc0Var.n) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xc0Var.getParentActivity());
                            String M0 = ii6.M0(2131746920, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = M0;
                            deVar.S = ii6.M0(2131751364, null);
                            alertDialog$Builder.j(ii6.M0(2131747222, null), new ic0(xc0Var, (byte) 1));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            xc0Var.showDialog(deVar);
                            deVar.i();
                            return;
                        }
                        xc0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    xc0Var.n0();
                    return;
                } else {
                    return;
                }
            case 7:
                me0 me0Var = (me0) obj;
                if (i == -1) {
                    if (me0Var.onBackPressed(true)) {
                        me0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    me0Var.d0();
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
                                bb7Var = (bb7) obj2;
                                if (bb7Var == null || bb7Var.f1() != intValue) {
                                }
                            } else {
                                bb7Var = null;
                            }
                        }
                        gb gbVar = mn0Var.f;
                        if (gbVar != null && bb7Var == null) {
                            ArrayList arrayList3 = gbVar.a;
                            int size2 = arrayList3.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    Object obj3 = arrayList3.get(i3);
                                    i3++;
                                    bb7 bb7Var2 = (bb7) obj3;
                                    if (bb7Var2 != null && bb7Var2.f1() == intValue) {
                                        bb7Var = bb7Var2;
                                    }
                                }
                            }
                        }
                        if (bb7Var != null) {
                            arrayList.add(bb7Var);
                            hashSet2.add(Integer.valueOf(bb7Var.f1()));
                            hashSet.add(ib.a(bb7Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, mn0Var.getResourceProvider(), mn0Var.getParentActivity());
                    String G = ii6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = G;
                    if (hashSet2.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    deVar2.U = ii6.N0(str);
                    alertDialog$Builder2.j(ii6.M0(2131751557, null), new o(mn0Var, hashSet2, (byte) 18));
                    alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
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
                    ((p71) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                l81 l81Var = (l81) obj;
                if (i == -1) {
                    if (l81.a0(l81Var).M()) {
                        p81 p81Var = l81Var.e0;
                        if (p81Var != null) {
                            p81Var.d();
                        }
                        x71 x71Var = l81Var.N;
                        if (x71Var != null) {
                            x71Var.f(false);
                            l81Var.N.e();
                            return;
                        }
                        return;
                    }
                    l81Var.finishFragment();
                    return;
                } else if (i == 1) {
                    l81Var.j0();
                    return;
                } else if (i == 3) {
                    l81Var.i0(false);
                    return;
                } else if (i == 4) {
                    l81Var.i0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                y91 y91Var = (y91) obj;
                if (i == -1) {
                    if (y91Var.Q == 0 && y91Var.R == 0 && !y91Var.H) {
                        y91Var.finishFragment();
                        return;
                    }
                    y91Var.H = false;
                    y91Var.Q = 0;
                    y91Var.R = 0;
                    y91Var.D0();
                    y91Var.u0();
                    return;
                }
                return;
            case 17:
                wa1 wa1Var = (wa1) obj;
                if (i == -1) {
                    cvaVar = ((e) wa1Var).simpleActionBar;
                    if (cvaVar.M()) {
                        wa1Var.f0(true);
                        return;
                    } else {
                        wa1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    wa1Var.o0(false);
                    return;
                } else if (i == 3) {
                    wa1Var.o0(true);
                    return;
                } else if (i == 4) {
                    wa1Var.m0(false);
                    if (wa1Var.s) {
                        b0 = m41.Y();
                    } else {
                        b0 = m41.b0(wa1Var);
                    }
                    e41 J = b0.J(2131623990, bm.V2(ii6.M0(2131749180, null)), ii6.M0(2131743443, null), 5000, true, new ct0(this, (byte) 17));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((zb1) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                vf1 vf1Var = (vf1) obj;
                if (i == -1) {
                    vf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    vf1Var.a0();
                    return;
                } else {
                    return;
                }
            case 20:
                ig1 ig1Var = (ig1) obj;
                if (i == -1) {
                    ig1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    ig1Var.m0();
                    ig1Var.l0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((ih1) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                ij1 ij1Var = (ij1) obj;
                if (i == -1) {
                    if (ij1Var.b >= ij1Var.a1() && ij1Var.V0()) {
                        ij1Var.d1();
                        return;
                    } else {
                        ij1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) ij1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    ij1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    ij1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    ij1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    si1 si1Var = new si1(ij1Var, ij1Var.getParentActivity(), canvas, (ij1Var.M.getMeasuredWidth() / 2.0f) + f, (ij1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    ij1Var.n0 = si1Var;
                    si1Var.setOnTouchListener(new s8((byte) 23));
                    ij1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ij1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new ti1(ij1Var, (byte) 0));
                    ij1Var.p0.addListener(new o91(ij1Var, (byte) 6));
                    ij1Var.p0.setDuration(400L);
                    ij1Var.p0.setInterpolator(ew3.e);
                    ij1Var.p0.start();
                    frameLayout.addView(ij1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    bm.f3(new ni1(ij1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 23:
                sj1 sj1Var = (sj1) obj;
                if (i == -1) {
                    if (sj1Var.s0) {
                        sj1Var.k0();
                        return;
                    } else {
                        sj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    sj1Var.i0();
                    return;
                } else {
                    return;
                }
            case 24:
                ra2 ra2Var = (ra2) obj;
                if (i == -1 && !ra2Var.e0(true)) {
                    ra2Var.finishFragment();
                    return;
                }
                return;
            case 25:
                fb2 fb2Var = (fb2) obj;
                if (i == -1) {
                    if (fb2Var.d0(true)) {
                        fb2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    fb2Var.p0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((pc2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((lf2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                xf2 xf2Var = (xf2) obj;
                if (i == -1) {
                    if (xf2Var.d0(true)) {
                        xf2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    xf2Var.p0(true);
                    return;
                } else {
                    return;
                }
            default:
                ji2 ji2Var = (ji2) obj;
                if (i == -1) {
                    if (ji2Var.i0(true)) {
                        ji2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ji2Var.z0();
                    return;
                } else {
                    return;
                }
        }
    }
}
