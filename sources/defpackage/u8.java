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
        vh7 vh7Var;
        x51 b0;
        n4b n4bVar;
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
                    ((bu) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((gu) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                y40 y40Var = (y40) obj;
                if (i == -1) {
                    y40Var.dismiss();
                    return;
                } else {
                    y40Var.F0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((z6a) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((o90) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                ge0 ge0Var = (ge0) obj;
                if (i == -1) {
                    if (ge0Var.getParentActivity() != null) {
                        if (ge0Var.n) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ge0Var.getParentActivity());
                            String M0 = qo6.M0(2131746843, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.X = M0;
                            dfVar.V = qo6.M0(2131751328, null);
                            alertDialog$Builder.j(qo6.M0(2131747145, null), new rd0(ge0Var, (byte) 1));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            ge0Var.showDialog(dfVar);
                            dfVar.i();
                            return;
                        }
                        ge0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ge0Var.u0();
                    return;
                } else {
                    return;
                }
            case 7:
                vf0 vf0Var = (vf0) obj;
                if (i == -1) {
                    if (vf0Var.onBackPressed(true)) {
                        vf0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    vf0Var.k0();
                    return;
                } else {
                    return;
                }
            case 8:
                zo0 zo0Var = (zo0) obj;
                if (i == -1) {
                    if (zo0.l0(zo0Var).M()) {
                        zo0Var.n0();
                        return;
                    } else {
                        zo0Var.finishFragment();
                        return;
                    }
                } else if (i == 2131296496) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet2 = new HashSet();
                    Iterator it = zo0Var.x.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = zo0Var.e.a;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                vh7Var = (vh7) obj2;
                                if (vh7Var == null || vh7Var.i1() != intValue) {
                                }
                            } else {
                                vh7Var = null;
                            }
                        }
                        gb gbVar = zo0Var.f;
                        if (gbVar != null && vh7Var == null) {
                            ArrayList arrayList3 = gbVar.a;
                            int size2 = arrayList3.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size2) {
                                    Object obj3 = arrayList3.get(i3);
                                    i3++;
                                    vh7 vh7Var2 = (vh7) obj3;
                                    if (vh7Var2 != null && vh7Var2.i1() == intValue) {
                                        vh7Var = vh7Var2;
                                    }
                                }
                            }
                        }
                        if (vh7Var != null) {
                            arrayList.add(vh7Var);
                            hashSet2.add(Integer.valueOf(vh7Var.i1()));
                            hashSet.add(ib.a(vh7Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, zo0Var.getResourceProvider(), zo0Var.getParentActivity());
                    String G = qo6.G(hashSet2.size(), "DeleteOptionsTitle", new Object[0]);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = G;
                    if (hashSet2.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    dfVar2.X = qo6.N0(str);
                    alertDialog$Builder2.j(qo6.M0(2131751521, null), new n(zo0Var, hashSet2, (byte) 18));
                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder2.c(-1);
                    alertDialog$Builder2.o();
                    return;
                } else if (i == 2131296500) {
                    zo0Var.p0();
                    return;
                } else {
                    return;
                }
            case 9:
                if (i == -1) {
                    ((pr0) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                ((iu0) obj).o0(i);
                return;
            case 11:
                if (i == -1) {
                    ((rv0) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((e11) obj).dismiss();
                    return;
                }
                return;
            case 13:
                a71 a71Var = (a71) obj;
                if (i == -1) {
                    if (a71Var.onBackPressed(true)) {
                        a71Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    a71Var.s0();
                    return;
                } else {
                    return;
                }
            case 14:
                if (i == -1) {
                    ((a91) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                x91 x91Var = (x91) obj;
                if (i == -1) {
                    if (x91.h0(x91Var).M()) {
                        ba1 ba1Var = x91Var.h0;
                        if (ba1Var != null) {
                            ba1Var.d();
                        }
                        i91 i91Var = x91Var.Q;
                        if (i91Var != null) {
                            i91Var.f(false);
                            x91Var.Q.e();
                            return;
                        }
                        return;
                    }
                    x91Var.finishFragment();
                    return;
                } else if (i == 1) {
                    x91Var.q0();
                    return;
                } else if (i == 3) {
                    x91Var.p0(false);
                    return;
                } else if (i == 4) {
                    x91Var.p0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                ib1 ib1Var = (ib1) obj;
                if (i == -1) {
                    if (ib1Var.T == 0 && ib1Var.U == 0 && !ib1Var.K) {
                        ib1Var.finishFragment();
                        return;
                    }
                    ib1Var.K = false;
                    ib1Var.T = 0;
                    ib1Var.U = 0;
                    ib1Var.K0();
                    ib1Var.B0();
                    return;
                }
                return;
            case 17:
                gc1 gc1Var = (gc1) obj;
                if (i == -1) {
                    n4bVar = ((e) gc1Var).simpleActionBar;
                    if (n4bVar.M()) {
                        gc1Var.m0(true);
                        return;
                    } else {
                        gc1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    gc1Var.v0(false);
                    return;
                } else if (i == 3) {
                    gc1Var.v0(true);
                    return;
                } else if (i == 4) {
                    gc1Var.t0(false);
                    if (gc1Var.s) {
                        b0 = x51.Y();
                    } else {
                        b0 = x51.b0(gc1Var);
                    }
                    q51 J = b0.J(2131623990, an.X2(qo6.M0(2131749101, null)), qo6.M0(2131743334, null), 5000, true, new lu0(this, (byte) 18));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 18:
                if (i == -1) {
                    ((jd1) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                ih1 ih1Var = (ih1) obj;
                if (i == -1) {
                    ih1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    ih1Var.h0();
                    return;
                } else {
                    return;
                }
            case 20:
                uh1 uh1Var = (uh1) obj;
                if (i == -1) {
                    uh1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    uh1Var.t0();
                    uh1Var.s0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((ui1) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                uk1 uk1Var = (uk1) obj;
                if (i == -1) {
                    if (uk1Var.b >= uk1Var.h1() && uk1Var.c1()) {
                        uk1Var.k1();
                        return;
                    } else {
                        uk1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) uk1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    uk1Var.P.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    uk1Var.P.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    uk1Var.P.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ek1 ek1Var = new ek1(uk1Var, uk1Var.getParentActivity(), canvas, (uk1Var.P.getMeasuredWidth() / 2.0f) + f, (uk1Var.P.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    uk1Var.q0 = ek1Var;
                    ek1Var.setOnTouchListener(new s8((byte) 23));
                    uk1Var.r0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    uk1Var.s0 = ofFloat;
                    ofFloat.addUpdateListener(new fk1(uk1Var, (byte) 0));
                    uk1Var.s0.addListener(new k01(uk1Var, (byte) 8));
                    uk1Var.s0.setDuration(400L);
                    uk1Var.s0.setInterpolator(tz3.e);
                    uk1Var.s0.start();
                    frameLayout.addView(uk1Var.q0, new ViewGroup.LayoutParams(-1, -1));
                    an.h3(new zj1(uk1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 23:
                fl1 fl1Var = (fl1) obj;
                if (i == -1) {
                    if (fl1Var.v0) {
                        fl1Var.r0();
                        return;
                    } else {
                        fl1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    fl1Var.p0();
                    return;
                } else {
                    return;
                }
            case 24:
                nc2 nc2Var = (nc2) obj;
                if (i == -1 && !nc2Var.l0(true)) {
                    nc2Var.finishFragment();
                    return;
                }
                return;
            case 25:
                cd2 cd2Var = (cd2) obj;
                if (i == -1) {
                    if (cd2Var.k0(true)) {
                        cd2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    cd2Var.w0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((le2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((ih2) obj).finishFragment();
                    return;
                }
                return;
            default:
                uh2 uh2Var = (uh2) obj;
                if (i == -1) {
                    if (uh2Var.k0(true)) {
                        uh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    uh2Var.w0(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
