package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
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
        k97 k97Var;
        h41 b0;
        ata ataVar;
        int i2;
        int i3;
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
                    ((us) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((zs) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                l30 l30Var = (l30) obj;
                if (i == -1) {
                    l30Var.dismiss();
                    return;
                } else {
                    l30Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((mw9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((z70) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                ge0 ge0Var = (ge0) obj;
                if (i == -1) {
                    if (ge0Var.onBackPressed(true)) {
                        ge0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ge0Var.c0();
                    return;
                } else {
                    return;
                }
            case 7:
                gn0 gn0Var = (gn0) obj;
                HashSet hashSet = gn0Var.y;
                if (i == -1) {
                    if (gn0.d0(gn0Var).C()) {
                        gn0.e0(gn0Var).B();
                        hashSet.clear();
                        ul.e0(gn0Var.a, new en0((byte) 0));
                        return;
                    }
                    gn0Var.finishFragment();
                    return;
                } else if (i == 2131296496) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = gn0Var.e.a;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                k97Var = (k97) obj2;
                                if (k97Var == null || k97Var.f1() != intValue) {
                                }
                            } else {
                                k97Var = null;
                            }
                        }
                        fb fbVar = gn0Var.f;
                        if (fbVar != null && k97Var == null) {
                            ArrayList arrayList3 = fbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    k97 k97Var2 = (k97) obj3;
                                    if (k97Var2 != null && k97Var2.f1() == intValue) {
                                        k97Var = k97Var2;
                                    }
                                }
                            }
                        }
                        if (k97Var != null) {
                            arrayList.add(k97Var);
                            hashSet3.add(Integer.valueOf(k97Var.f1()));
                            hashSet2.add(hb.a(k97Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gn0Var.getResourceProvider(), gn0Var.getParentActivity());
                    String G = fg6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    wdVar.U = fg6.N0(str);
                    alertDialog$Builder.j(fg6.M0(2131751556, null), new o(gn0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    return;
                } else if (i == 2131296500) {
                    gn0Var.h0();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((yp0) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                ((us0) obj).g0(i);
                return;
            case 10:
                if (i == -1) {
                    ((eu0) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((rz0) obj).dismiss();
                    return;
                }
                return;
            case 12:
                k51 k51Var = (k51) obj;
                if (i == -1) {
                    if (k51Var.onBackPressed(true)) {
                        k51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    k51Var.k0();
                    return;
                } else {
                    return;
                }
            case 13:
                if (i == -1) {
                    ((h71) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                d81 d81Var = (d81) obj;
                if (i == -1) {
                    if (d81.Z(d81Var).M()) {
                        h81 h81Var = d81Var.e0;
                        if (h81Var != null) {
                            h81Var.d();
                        }
                        p71 p71Var = d81Var.N;
                        if (p71Var != null) {
                            p71Var.f(false);
                            d81Var.N.e();
                            return;
                        }
                        return;
                    }
                    d81Var.finishFragment();
                    return;
                } else if (i == 1) {
                    d81Var.i0();
                    return;
                } else if (i == 3) {
                    d81Var.h0(false);
                    return;
                } else if (i == 4) {
                    d81Var.h0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                p91 p91Var = (p91) obj;
                if (i == -1) {
                    if (p91Var.Q == 0 && p91Var.R == 0 && !p91Var.H) {
                        p91Var.finishFragment();
                        return;
                    }
                    p91Var.H = false;
                    p91Var.Q = 0;
                    p91Var.R = 0;
                    p91Var.C0();
                    p91Var.t0();
                    return;
                }
                return;
            case 16:
                oa1 oa1Var = (oa1) obj;
                if (i == -1) {
                    ataVar = ((e) oa1Var).simpleActionBar;
                    if (ataVar.M()) {
                        oa1Var.e0(true);
                        return;
                    } else {
                        oa1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    oa1Var.n0(false);
                    return;
                } else if (i == 3) {
                    oa1Var.n0(true);
                    return;
                } else if (i == 4) {
                    oa1Var.l0(false);
                    if (oa1Var.s) {
                        b0 = h41.Y();
                    } else {
                        b0 = h41.b0(oa1Var);
                    }
                    z31 J = b0.J(2131623990, ul.U2(fg6.M0(2131749206, null)), fg6.M0(2131743482, null), 5000, true, new ys0(this, (byte) 16));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((rb1) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                pf1 pf1Var = (pf1) obj;
                if (i == -1) {
                    pf1Var.finishFragment();
                    return;
                } else if (i == 1 && pf1Var.a.getText().length() != 0) {
                    pf1Var.Z();
                    pf1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 19:
                cg1 cg1Var = (cg1) obj;
                if (i == -1) {
                    cg1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    cg1Var.l0();
                    cg1Var.k0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((dh1) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                dj1 dj1Var = (dj1) obj;
                if (i == -1) {
                    if (dj1Var.b >= dj1Var.Z0() && dj1Var.U0()) {
                        dj1Var.c1();
                        return;
                    } else {
                        dj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) dj1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    dj1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    dj1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    dj1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ni1 ni1Var = new ni1(dj1Var, dj1Var.getParentActivity(), canvas, (dj1Var.M.getMeasuredWidth() / 2.0f) + f, (dj1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    dj1Var.n0 = ni1Var;
                    ni1Var.setOnTouchListener(new r8((byte) 25));
                    dj1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dj1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new oi1(dj1Var, (byte) 0));
                    dj1Var.p0.addListener(new f91(dj1Var, (byte) 6));
                    dj1Var.p0.setDuration(400L);
                    dj1Var.p0.setInterpolator(lv3.e);
                    dj1Var.p0.start();
                    frameLayout.addView(dj1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    ul.e3(new ii1(dj1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 22:
                nj1 nj1Var = (nj1) obj;
                long j = nj1Var.k0;
                ej1 ej1Var = nj1Var.x0;
                if (i == -1) {
                    if (nj1Var.t0) {
                        nj1Var.k0();
                        return;
                    } else {
                        nj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    int i6 = nj1Var.j0;
                    if (i6 == 0) {
                        if (nj1Var.getParentActivity() != null) {
                            if (nj1Var.t0) {
                                nj1Var.k0();
                                return;
                            } else if (nj1Var.d.a.length() == 0) {
                                Vibrator vibrator = (Vibrator) nj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ul.B3(nj1Var.d);
                                return;
                            } else {
                                nj1Var.t0 = true;
                                ul.f3(ej1Var, 200L);
                                if (!nj1Var.x.g()) {
                                    i3 = ((e) nj1Var).currentAccount;
                                    nj1Var.u0 = Integer.valueOf(qh7.s1(i3).S(nj1Var.d.getText().toString(), new ArrayList(), nj1Var.y.getText().toString(), 2, false, null, null, -1, nj1Var));
                                    return;
                                }
                                nj1Var.s0 = true;
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 1) {
                        if (!nj1Var.c0) {
                            if (nj1Var.y.length() == 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nj1Var.getParentActivity());
                                String M0 = fg6.M0(2131752279, null);
                                wd wdVar2 = alertDialog$Builder2.a;
                                wdVar2.S = M0;
                                wdVar2.U = fg6.M0(2131752280, null);
                                alertDialog$Builder2.j(fg6.M0(2131751999, null), null);
                                nj1Var.showDialog(wdVar2);
                                return;
                            } else if (!nj1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) nj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                ul.B3(nj1Var.W);
                                return;
                            } else {
                                ul.f3(ej1Var, 200L);
                                i2 = ((e) nj1Var).currentAccount;
                                qh7 s1 = qh7.s1(i2);
                                long j2 = nj1Var.k0;
                                String str2 = nj1Var.Z;
                                Runnable runnable = new Runnable(this) {
                                    public final t8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        t8 t8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                nj1 nj1Var2 = (nj1) t8Var.b;
                                                nj1Var2.m0(false);
                                                fkc fkcVar = nj1Var2.v0;
                                                if (fkcVar != null) {
                                                    fkcVar.a(nj1Var2, Long.valueOf(nj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                nj1 nj1Var3 = (nj1) t8Var.b;
                                                nj1Var3.m0(false);
                                                fkc fkcVar2 = nj1Var3.v0;
                                                if (fkcVar2 != null) {
                                                    fkcVar2.a(nj1Var3, Long.valueOf(nj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                Runnable runnable2 = new Runnable(this) {
                                    public final t8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        t8 t8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                nj1 nj1Var2 = (nj1) t8Var.b;
                                                nj1Var2.m0(false);
                                                fkc fkcVar = nj1Var2.v0;
                                                if (fkcVar != null) {
                                                    fkcVar.a(nj1Var2, Long.valueOf(nj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                nj1 nj1Var3 = (nj1) t8Var.b;
                                                nj1Var3.m0(false);
                                                fkc fkcVar2 = nj1Var3.v0;
                                                if (fkcVar2 != null) {
                                                    fkcVar2.a(nj1Var3, Long.valueOf(nj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = s1.h1(j2);
                                tL_channels_updateUsername.username = str2;
                                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new se7(s1, j2, str2, runnable, nj1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            fkc fkcVar = nj1Var.v0;
                            if (fkcVar != null) {
                                fkcVar.a(nj1Var, Long.valueOf(j));
                            }
                        }
                        if (nj1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            nj1Var.presentFragment(new ah5(bundle), true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 23:
                ma2 ma2Var = (ma2) obj;
                if (i == -1 && !ma2Var.d0(true)) {
                    ma2Var.finishFragment();
                    return;
                }
                return;
            case 24:
                za2 za2Var = (za2) obj;
                if (i == -1) {
                    if (za2Var.c0(true)) {
                        za2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    za2Var.o0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((hc2) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((ze2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                lf2 lf2Var = (lf2) obj;
                if (i == -1) {
                    if (lf2Var.c0(true)) {
                        lf2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    lf2Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                wh2 wh2Var = (wh2) obj;
                if (i == -1) {
                    if (wh2Var.h0(true)) {
                        wh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    wh2Var.y0();
                    return;
                } else {
                    return;
                }
            default:
                gi2 gi2Var = (gi2) obj;
                if (i == -1) {
                    if (gi2Var.onBackPressed(true)) {
                        gi2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    gi2Var.f0();
                    return;
                } else {
                    return;
                }
        }
    }
}
