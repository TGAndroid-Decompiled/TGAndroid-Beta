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
public final class r8 extends d6 {
    public final byte a;
    public final Object b;

    public r8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        String str;
        s67 s67Var;
        d41 b0;
        eoa eoaVar;
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((u8) obj).finishFragment();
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
                i30 i30Var = (i30) obj;
                if (i == -1) {
                    i30Var.dismiss();
                    return;
                } else {
                    i30Var.K0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((cs9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((w70) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                de0 de0Var = (de0) obj;
                if (i == -1) {
                    if (de0Var.onBackPressed(true)) {
                        de0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    de0Var.c0();
                    return;
                } else {
                    return;
                }
            case 7:
                dn0 dn0Var = (dn0) obj;
                HashSet hashSet = dn0Var.y;
                if (i == -1) {
                    if (dn0.d0(dn0Var).z()) {
                        dn0.e0(dn0Var).y();
                        hashSet.clear();
                        hm.d0(dn0Var.a, new bn0((byte) 0));
                        return;
                    }
                    dn0Var.finishFragment();
                    return;
                } else if (i == 2131296496) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = dn0Var.e.a;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                s67Var = (s67) obj2;
                                if (s67Var == null || s67Var.e1() != intValue) {
                                }
                            } else {
                                s67Var = null;
                            }
                        }
                        db dbVar = dn0Var.f;
                        if (dbVar != null && s67Var == null) {
                            ArrayList arrayList3 = dbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    s67 s67Var2 = (s67) obj3;
                                    if (s67Var2 != null && s67Var2.e1() == intValue) {
                                        s67Var = s67Var2;
                                    }
                                }
                            }
                        }
                        if (s67Var != null) {
                            arrayList.add(s67Var);
                            hashSet3.add(Integer.valueOf(s67Var.e1()));
                            hashSet2.add(fb.a(s67Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dn0Var.getResourceProvider(), dn0Var.getParentActivity());
                    String G = nd6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    ieVar.U = nd6.N0(str);
                    alertDialog$Builder.j(nd6.M0(2131751531, null), new o(dn0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    return;
                } else if (i == 2131296500) {
                    dn0Var.h0();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((vp0) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                ((rs0) obj).g0(i);
                return;
            case 10:
                if (i == -1) {
                    ((au0) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((nz0) obj).dismiss();
                    return;
                }
                return;
            case 12:
                g51 g51Var = (g51) obj;
                if (i == -1) {
                    if (g51Var.onBackPressed(true)) {
                        g51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    g51Var.k0();
                    return;
                } else {
                    return;
                }
            case 13:
                if (i == -1) {
                    ((d71) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                z71 z71Var = (z71) obj;
                if (i == -1) {
                    if (z71.Z(z71Var).z()) {
                        d81 d81Var = z71Var.e0;
                        if (d81Var != null) {
                            d81Var.d();
                        }
                        l71 l71Var = z71Var.N;
                        if (l71Var != null) {
                            l71Var.f(false);
                            z71Var.N.e();
                            return;
                        }
                        return;
                    }
                    z71Var.finishFragment();
                    return;
                } else if (i == 1) {
                    z71Var.i0();
                    return;
                } else if (i == 3) {
                    z71Var.h0(false);
                    return;
                } else if (i == 4) {
                    z71Var.h0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                m91 m91Var = (m91) obj;
                if (i == -1) {
                    if (m91Var.Q == 0 && m91Var.R == 0 && !m91Var.H) {
                        m91Var.finishFragment();
                        return;
                    }
                    m91Var.H = false;
                    m91Var.Q = 0;
                    m91Var.R = 0;
                    m91Var.C0();
                    m91Var.t0();
                    return;
                }
                return;
            case 16:
                ka1 ka1Var = (ka1) obj;
                if (i == -1) {
                    eoaVar = ((e) ka1Var).simpleActionBar;
                    if (eoaVar.z()) {
                        ka1Var.e0(true);
                        return;
                    } else {
                        ka1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    ka1Var.n0(false);
                    return;
                } else if (i == 3) {
                    ka1Var.n0(true);
                    return;
                } else if (i == 4) {
                    ka1Var.l0(false);
                    if (ka1Var.s) {
                        b0 = d41.Y();
                    } else {
                        b0 = d41.b0(ka1Var);
                    }
                    v31 J = b0.J(2131623990, hm.S2(nd6.M0(2131749181, null)), nd6.M0(2131743508, null), 5000, true, new vs0(this, (byte) 16));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((nb1) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                if1 if1Var = (if1) obj;
                if (i == -1) {
                    if1Var.finishFragment();
                    return;
                } else if (i == 1 && if1Var.a.getText().length() != 0) {
                    if1Var.Z();
                    if1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 19:
                vf1 vf1Var = (vf1) obj;
                if (i == -1) {
                    vf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    vf1Var.l0();
                    vf1Var.k0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((wg1) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                wi1 wi1Var = (wi1) obj;
                if (i == -1) {
                    if (wi1Var.b >= wi1Var.Z0() && wi1Var.U0()) {
                        wi1Var.c1();
                        return;
                    } else {
                        wi1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) wi1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    wi1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    wi1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    wi1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    gi1 gi1Var = new gi1(wi1Var, wi1Var.getParentActivity(), canvas, (wi1Var.M.getMeasuredWidth() / 2.0f) + f, (wi1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    wi1Var.n0 = gi1Var;
                    gi1Var.setOnTouchListener(new p8((byte) 25));
                    wi1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    wi1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new hi1(wi1Var, (byte) 0));
                    wi1Var.p0.addListener(new c91(wi1Var, (byte) 6));
                    wi1Var.p0.setDuration(400L);
                    wi1Var.p0.setInterpolator(mu3.e);
                    wi1Var.p0.start();
                    frameLayout.addView(wi1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    hm.c3(new bi1(wi1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 22:
                gj1 gj1Var = (gj1) obj;
                long j = gj1Var.k0;
                xi1 xi1Var = gj1Var.x0;
                if (i == -1) {
                    if (gj1Var.t0) {
                        gj1Var.k0();
                        return;
                    } else {
                        gj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    int i6 = gj1Var.j0;
                    if (i6 == 0) {
                        if (gj1Var.getParentActivity() != null) {
                            if (gj1Var.t0) {
                                gj1Var.k0();
                                return;
                            } else if (gj1Var.d.a.length() == 0) {
                                Vibrator vibrator = (Vibrator) gj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                hm.z3(gj1Var.d);
                                return;
                            } else {
                                gj1Var.t0 = true;
                                hm.d3(xi1Var, 200L);
                                if (!gj1Var.x.g()) {
                                    i3 = ((e) gj1Var).currentAccount;
                                    gj1Var.u0 = Integer.valueOf(ye7.t1(i3).S(gj1Var.d.getText().toString(), new ArrayList(), gj1Var.y.getText().toString(), 2, false, null, null, -1, gj1Var));
                                    return;
                                }
                                gj1Var.s0 = true;
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 1) {
                        if (!gj1Var.c0) {
                            if (gj1Var.y.length() == 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gj1Var.getParentActivity());
                                String M0 = nd6.M0(2131752254, null);
                                ie ieVar2 = alertDialog$Builder2.a;
                                ieVar2.S = M0;
                                ieVar2.U = nd6.M0(2131752255, null);
                                alertDialog$Builder2.j(nd6.M0(2131751974, null), null);
                                gj1Var.showDialog(ieVar2);
                                return;
                            } else if (!gj1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) gj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                hm.z3(gj1Var.W);
                                return;
                            } else {
                                hm.d3(xi1Var, 200L);
                                i2 = ((e) gj1Var).currentAccount;
                                ye7 t1 = ye7.t1(i2);
                                long j2 = gj1Var.k0;
                                String str2 = gj1Var.Z;
                                Runnable runnable = new Runnable(this) {
                                    public final r8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        r8 r8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                gj1 gj1Var2 = (gj1) r8Var.b;
                                                gj1Var2.m0(false);
                                                kfc kfcVar = gj1Var2.v0;
                                                if (kfcVar != null) {
                                                    kfcVar.a(gj1Var2, Long.valueOf(gj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                gj1 gj1Var3 = (gj1) r8Var.b;
                                                gj1Var3.m0(false);
                                                kfc kfcVar2 = gj1Var3.v0;
                                                if (kfcVar2 != null) {
                                                    kfcVar2.a(gj1Var3, Long.valueOf(gj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                Runnable runnable2 = new Runnable(this) {
                                    public final r8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        r8 r8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                gj1 gj1Var2 = (gj1) r8Var.b;
                                                gj1Var2.m0(false);
                                                kfc kfcVar = gj1Var2.v0;
                                                if (kfcVar != null) {
                                                    kfcVar.a(gj1Var2, Long.valueOf(gj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                gj1 gj1Var3 = (gj1) r8Var.b;
                                                gj1Var3.m0(false);
                                                kfc kfcVar2 = gj1Var3.v0;
                                                if (kfcVar2 != null) {
                                                    kfcVar2.a(gj1Var3, Long.valueOf(gj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = t1.i1(j2);
                                tL_channels_updateUsername.username = str2;
                                t1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new zb7(t1, j2, str2, runnable, gj1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            kfc kfcVar = gj1Var.v0;
                            if (kfcVar != null) {
                                kfcVar.a(gj1Var, Long.valueOf(j));
                            }
                        }
                        if (gj1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            gj1Var.presentFragment(new le5(bundle), true);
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
                o22 o22Var = (o22) obj;
                g22 g22Var = o22Var.v2;
                if (i == -1) {
                    if (!g22Var.k()) {
                        o22Var.dismiss();
                        return;
                    }
                    return;
                }
                g22Var.w(i);
                return;
            case 24:
                w92 w92Var = (w92) obj;
                if (i == -1 && !w92Var.d0(true)) {
                    w92Var.finishFragment();
                    return;
                }
                return;
            case 25:
                ja2 ja2Var = (ja2) obj;
                if (i == -1) {
                    if (ja2Var.c0(true)) {
                        ja2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ja2Var.o0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((rb2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((ke2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                we2 we2Var = (we2) obj;
                if (i == -1) {
                    if (we2Var.c0(true)) {
                        we2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    we2Var.o0(true);
                    return;
                } else {
                    return;
                }
            default:
                hh2 hh2Var = (hh2) obj;
                if (i == -1) {
                    if (hh2Var.h0(true)) {
                        hh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    hh2Var.y0();
                    return;
                } else {
                    return;
                }
        }
    }
}
