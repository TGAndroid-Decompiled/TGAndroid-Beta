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
        s87 s87Var;
        b41 b0;
        ara araVar;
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
                    ((os) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((ts) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                f30 f30Var = (f30) obj;
                if (i == -1) {
                    f30Var.dismiss();
                    return;
                } else {
                    f30Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((tu9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((t70) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                ae0 ae0Var = (ae0) obj;
                if (i == -1) {
                    if (ae0Var.onBackPressed(true)) {
                        ae0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ae0Var.c0();
                    return;
                } else {
                    return;
                }
            case 7:
                an0 an0Var = (an0) obj;
                HashSet hashSet = an0Var.y;
                if (i == -1) {
                    if (an0.d0(an0Var).B()) {
                        an0.e0(an0Var).A();
                        hashSet.clear();
                        ol.e0(an0Var.a, new ym0((byte) 0));
                        return;
                    }
                    an0Var.finishFragment();
                    return;
                } else if (i == 2131296496) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = an0Var.e.a;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                s87Var = (s87) obj2;
                                if (s87Var == null || s87Var.e1() != intValue) {
                                }
                            } else {
                                s87Var = null;
                            }
                        }
                        db dbVar = an0Var.f;
                        if (dbVar != null && s87Var == null) {
                            ArrayList arrayList3 = dbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    s87 s87Var2 = (s87) obj3;
                                    if (s87Var2 != null && s87Var2.e1() == intValue) {
                                        s87Var = s87Var2;
                                    }
                                }
                            }
                        }
                        if (s87Var != null) {
                            arrayList.add(s87Var);
                            hashSet3.add(Integer.valueOf(s87Var.e1()));
                            hashSet2.add(fb.a(s87Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, an0Var.getResourceProvider(), an0Var.getParentActivity());
                    String G = of6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    pdVar.U = of6.N0(str);
                    alertDialog$Builder.j(of6.M0(2131751555, null), new o(an0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    return;
                } else if (i == 2131296500) {
                    an0Var.h0();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((sp0) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                ((os0) obj).g0(i);
                return;
            case 10:
                if (i == -1) {
                    ((yt0) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((lz0) obj).dismiss();
                    return;
                }
                return;
            case 12:
                e51 e51Var = (e51) obj;
                if (i == -1) {
                    if (e51Var.onBackPressed(true)) {
                        e51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    e51Var.k0();
                    return;
                } else {
                    return;
                }
            case 13:
                if (i == -1) {
                    ((b71) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                x71 x71Var = (x71) obj;
                if (i == -1) {
                    if (x71.Z(x71Var).N()) {
                        b81 b81Var = x71Var.e0;
                        if (b81Var != null) {
                            b81Var.d();
                        }
                        j71 j71Var = x71Var.N;
                        if (j71Var != null) {
                            j71Var.f(false);
                            x71Var.N.e();
                            return;
                        }
                        return;
                    }
                    x71Var.finishFragment();
                    return;
                } else if (i == 1) {
                    x71Var.i0();
                    return;
                } else if (i == 3) {
                    x71Var.h0(false);
                    return;
                } else if (i == 4) {
                    x71Var.h0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                j91 j91Var = (j91) obj;
                if (i == -1) {
                    if (j91Var.Q == 0 && j91Var.R == 0 && !j91Var.H) {
                        j91Var.finishFragment();
                        return;
                    }
                    j91Var.H = false;
                    j91Var.Q = 0;
                    j91Var.R = 0;
                    j91Var.C0();
                    j91Var.t0();
                    return;
                }
                return;
            case 16:
                ia1 ia1Var = (ia1) obj;
                if (i == -1) {
                    araVar = ((e) ia1Var).simpleActionBar;
                    if (araVar.N()) {
                        ia1Var.e0(true);
                        return;
                    } else {
                        ia1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    ia1Var.n0(false);
                    return;
                } else if (i == 3) {
                    ia1Var.n0(true);
                    return;
                } else if (i == 4) {
                    ia1Var.l0(false);
                    if (ia1Var.s) {
                        b0 = b41.Y();
                    } else {
                        b0 = b41.b0(ia1Var);
                    }
                    t31 J = b0.J(2131623990, ol.T2(of6.M0(2131749205, null)), of6.M0(2131743526, null), 5000, true, new ss0(this, (byte) 16));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((lb1) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                jf1 jf1Var = (jf1) obj;
                if (i == -1) {
                    jf1Var.finishFragment();
                    return;
                } else if (i == 1 && jf1Var.a.getText().length() != 0) {
                    jf1Var.Z();
                    jf1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 19:
                wf1 wf1Var = (wf1) obj;
                if (i == -1) {
                    wf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    wf1Var.l0();
                    wf1Var.k0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((xg1) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                xi1 xi1Var = (xi1) obj;
                if (i == -1) {
                    if (xi1Var.b >= xi1Var.Z0() && xi1Var.U0()) {
                        xi1Var.c1();
                        return;
                    } else {
                        xi1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) xi1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    xi1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    xi1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    xi1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    hi1 hi1Var = new hi1(xi1Var, xi1Var.getParentActivity(), canvas, (xi1Var.M.getMeasuredWidth() / 2.0f) + f, (xi1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    xi1Var.n0 = hi1Var;
                    hi1Var.setOnTouchListener(new p8((byte) 25));
                    xi1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    xi1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new ii1(xi1Var, (byte) 0));
                    xi1Var.p0.addListener(new z81(xi1Var, (byte) 6));
                    xi1Var.p0.setDuration(400L);
                    xi1Var.p0.setInterpolator(fv3.e);
                    xi1Var.p0.start();
                    frameLayout.addView(xi1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    ol.d3(new ci1(xi1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 22:
                hj1 hj1Var = (hj1) obj;
                long j = hj1Var.k0;
                yi1 yi1Var = hj1Var.x0;
                if (i == -1) {
                    if (hj1Var.t0) {
                        hj1Var.k0();
                        return;
                    } else {
                        hj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    int i6 = hj1Var.j0;
                    if (i6 == 0) {
                        if (hj1Var.getParentActivity() != null) {
                            if (hj1Var.t0) {
                                hj1Var.k0();
                                return;
                            } else if (hj1Var.d.a.length() == 0) {
                                Vibrator vibrator = (Vibrator) hj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                ol.A3(hj1Var.d);
                                return;
                            } else {
                                hj1Var.t0 = true;
                                ol.e3(yi1Var, 200L);
                                if (!hj1Var.x.g()) {
                                    i3 = ((e) hj1Var).currentAccount;
                                    hj1Var.u0 = Integer.valueOf(yg7.s1(i3).S(hj1Var.d.getText().toString(), new ArrayList(), hj1Var.y.getText().toString(), 2, false, null, null, -1, hj1Var));
                                    return;
                                }
                                hj1Var.s0 = true;
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 1) {
                        if (!hj1Var.c0) {
                            if (hj1Var.y.length() == 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(hj1Var.getParentActivity());
                                String M0 = of6.M0(2131752278, null);
                                pd pdVar2 = alertDialog$Builder2.a;
                                pdVar2.S = M0;
                                pdVar2.U = of6.M0(2131752279, null);
                                alertDialog$Builder2.j(of6.M0(2131751998, null), null);
                                hj1Var.showDialog(pdVar2);
                                return;
                            } else if (!hj1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) hj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                ol.A3(hj1Var.W);
                                return;
                            } else {
                                ol.e3(yi1Var, 200L);
                                i2 = ((e) hj1Var).currentAccount;
                                yg7 s1 = yg7.s1(i2);
                                long j2 = hj1Var.k0;
                                String str2 = hj1Var.Z;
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
                                                hj1 hj1Var2 = (hj1) r8Var.b;
                                                hj1Var2.m0(false);
                                                iic iicVar = hj1Var2.v0;
                                                if (iicVar != null) {
                                                    iicVar.a(hj1Var2, Long.valueOf(hj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                hj1 hj1Var3 = (hj1) r8Var.b;
                                                hj1Var3.m0(false);
                                                iic iicVar2 = hj1Var3.v0;
                                                if (iicVar2 != null) {
                                                    iicVar2.a(hj1Var3, Long.valueOf(hj1Var3.k0));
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
                                                hj1 hj1Var2 = (hj1) r8Var.b;
                                                hj1Var2.m0(false);
                                                iic iicVar = hj1Var2.v0;
                                                if (iicVar != null) {
                                                    iicVar.a(hj1Var2, Long.valueOf(hj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                hj1 hj1Var3 = (hj1) r8Var.b;
                                                hj1Var3.m0(false);
                                                iic iicVar2 = hj1Var3.v0;
                                                if (iicVar2 != null) {
                                                    iicVar2.a(hj1Var3, Long.valueOf(hj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = s1.h1(j2);
                                tL_channels_updateUsername.username = str2;
                                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new xd7(s1, j2, str2, runnable, hj1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            iic iicVar = hj1Var.v0;
                            if (iicVar != null) {
                                iicVar.a(hj1Var, Long.valueOf(j));
                            }
                        }
                        if (hj1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            hj1Var.presentFragment(new lg5(bundle), true);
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
                ha2 ha2Var = (ha2) obj;
                if (i == -1 && !ha2Var.d0(true)) {
                    ha2Var.finishFragment();
                    return;
                }
                return;
            case 24:
                ua2 ua2Var = (ua2) obj;
                if (i == -1) {
                    if (ua2Var.c0(true)) {
                        ua2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ua2Var.o0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((cc2) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((ue2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                gf2 gf2Var = (gf2) obj;
                if (i == -1) {
                    if (gf2Var.c0(true)) {
                        gf2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    gf2Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                rh2 rh2Var = (rh2) obj;
                if (i == -1) {
                    if (rh2Var.h0(true)) {
                        rh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    rh2Var.y0();
                    return;
                } else {
                    return;
                }
            default:
                bi2 bi2Var = (bi2) obj;
                if (i == -1) {
                    if (bi2Var.onBackPressed(true)) {
                        bi2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    bi2Var.f0();
                    return;
                } else {
                    return;
                }
        }
    }
}
