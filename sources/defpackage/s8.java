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
public final class s8 extends d6 {
    public final byte a;
    public final Object b;

    public s8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        String str;
        e97 e97Var;
        c41 b0;
        nsa nsaVar;
        int i2;
        int i3;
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
                    ((ps) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((us) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                g30 g30Var = (g30) obj;
                if (i == -1) {
                    g30Var.dismiss();
                    return;
                } else {
                    g30Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((bw9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((u70) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                be0 be0Var = (be0) obj;
                if (i == -1) {
                    if (be0Var.onBackPressed(true)) {
                        be0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    be0Var.c0();
                    return;
                } else {
                    return;
                }
            case 7:
                bn0 bn0Var = (bn0) obj;
                HashSet hashSet = bn0Var.y;
                if (i == -1) {
                    if (bn0.d0(bn0Var).C()) {
                        bn0.e0(bn0Var).B();
                        hashSet.clear();
                        pl.e0(bn0Var.a, new zm0((byte) 0));
                        return;
                    }
                    bn0Var.finishFragment();
                    return;
                } else if (i == 2131296496) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = bn0Var.e.a;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                e97Var = (e97) obj2;
                                if (e97Var == null || e97Var.f1() != intValue) {
                                }
                            } else {
                                e97Var = null;
                            }
                        }
                        db dbVar = bn0Var.f;
                        if (dbVar != null && e97Var == null) {
                            ArrayList arrayList3 = dbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    e97 e97Var2 = (e97) obj3;
                                    if (e97Var2 != null && e97Var2.f1() == intValue) {
                                        e97Var = e97Var2;
                                    }
                                }
                            }
                        }
                        if (e97Var != null) {
                            arrayList.add(e97Var);
                            hashSet3.add(Integer.valueOf(e97Var.f1()));
                            hashSet2.add(fb.a(e97Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bn0Var.getResourceProvider(), bn0Var.getParentActivity());
                    String G = ag6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    qdVar.U = ag6.N0(str);
                    alertDialog$Builder.j(ag6.M0(2131751555, null), new o(bn0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    return;
                } else if (i == 2131296500) {
                    bn0Var.h0();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((tp0) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                ((ps0) obj).g0(i);
                return;
            case 10:
                if (i == -1) {
                    ((zt0) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((mz0) obj).dismiss();
                    return;
                }
                return;
            case 12:
                f51 f51Var = (f51) obj;
                if (i == -1) {
                    if (f51Var.onBackPressed(true)) {
                        f51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    f51Var.k0();
                    return;
                } else {
                    return;
                }
            case 13:
                if (i == -1) {
                    ((c71) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                y71 y71Var = (y71) obj;
                if (i == -1) {
                    if (y71.Z(y71Var).M()) {
                        c81 c81Var = y71Var.e0;
                        if (c81Var != null) {
                            c81Var.d();
                        }
                        k71 k71Var = y71Var.N;
                        if (k71Var != null) {
                            k71Var.f(false);
                            y71Var.N.e();
                            return;
                        }
                        return;
                    }
                    y71Var.finishFragment();
                    return;
                } else if (i == 1) {
                    y71Var.i0();
                    return;
                } else if (i == 3) {
                    y71Var.h0(false);
                    return;
                } else if (i == 4) {
                    y71Var.h0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                k91 k91Var = (k91) obj;
                if (i == -1) {
                    if (k91Var.Q == 0 && k91Var.R == 0 && !k91Var.H) {
                        k91Var.finishFragment();
                        return;
                    }
                    k91Var.H = false;
                    k91Var.Q = 0;
                    k91Var.R = 0;
                    k91Var.C0();
                    k91Var.t0();
                    return;
                }
                return;
            case 16:
                ja1 ja1Var = (ja1) obj;
                if (i == -1) {
                    nsaVar = ((e) ja1Var).simpleActionBar;
                    if (nsaVar.M()) {
                        ja1Var.e0(true);
                        return;
                    } else {
                        ja1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    ja1Var.n0(false);
                    return;
                } else if (i == 3) {
                    ja1Var.n0(true);
                    return;
                } else if (i == 4) {
                    ja1Var.l0(false);
                    if (ja1Var.s) {
                        b0 = c41.Y();
                    } else {
                        b0 = c41.b0(ja1Var);
                    }
                    u31 J = b0.J(2131623990, pl.U2(ag6.M0(2131749205, null)), ag6.M0(2131743481, null), 5000, true, new ts0(this, (byte) 16));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((mb1) obj).finishFragment();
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
                    hi1 hi1Var = new hi1(xi1Var, xi1Var.getParentActivity(), canvas, (xi1Var.M.getMeasuredWidth() / 2.0f) + f, (xi1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    xi1Var.n0 = hi1Var;
                    hi1Var.setOnTouchListener(new q8((byte) 25));
                    xi1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    xi1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new ii1(xi1Var, (byte) 0));
                    xi1Var.p0.addListener(new a91(xi1Var, (byte) 6));
                    xi1Var.p0.setDuration(400L);
                    xi1Var.p0.setInterpolator(hv3.e);
                    xi1Var.p0.start();
                    frameLayout.addView(xi1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    pl.e3(new ci1(xi1Var, (byte) 1));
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
                                pl.B3(hj1Var.d);
                                return;
                            } else {
                                hj1Var.t0 = true;
                                pl.f3(yi1Var, 200L);
                                if (!hj1Var.x.g()) {
                                    i3 = ((e) hj1Var).currentAccount;
                                    hj1Var.u0 = Integer.valueOf(kh7.s1(i3).S(hj1Var.d.getText().toString(), new ArrayList(), hj1Var.y.getText().toString(), 2, false, null, null, -1, hj1Var));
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
                                String M0 = ag6.M0(2131752278, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.S = M0;
                                qdVar2.U = ag6.M0(2131752279, null);
                                alertDialog$Builder2.j(ag6.M0(2131751998, null), null);
                                hj1Var.showDialog(qdVar2);
                                return;
                            } else if (!hj1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) hj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                pl.B3(hj1Var.W);
                                return;
                            } else {
                                pl.f3(yi1Var, 200L);
                                i2 = ((e) hj1Var).currentAccount;
                                kh7 s1 = kh7.s1(i2);
                                long j2 = hj1Var.k0;
                                String str2 = hj1Var.Z;
                                Runnable runnable = new Runnable(this) {
                                    public final s8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        s8 s8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                hj1 hj1Var2 = (hj1) s8Var.b;
                                                hj1Var2.m0(false);
                                                yjc yjcVar = hj1Var2.v0;
                                                if (yjcVar != null) {
                                                    yjcVar.a(hj1Var2, Long.valueOf(hj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                hj1 hj1Var3 = (hj1) s8Var.b;
                                                hj1Var3.m0(false);
                                                yjc yjcVar2 = hj1Var3.v0;
                                                if (yjcVar2 != null) {
                                                    yjcVar2.a(hj1Var3, Long.valueOf(hj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                Runnable runnable2 = new Runnable(this) {
                                    public final s8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        s8 s8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                hj1 hj1Var2 = (hj1) s8Var.b;
                                                hj1Var2.m0(false);
                                                yjc yjcVar = hj1Var2.v0;
                                                if (yjcVar != null) {
                                                    yjcVar.a(hj1Var2, Long.valueOf(hj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                hj1 hj1Var3 = (hj1) s8Var.b;
                                                hj1Var3.m0(false);
                                                yjc yjcVar2 = hj1Var3.v0;
                                                if (yjcVar2 != null) {
                                                    yjcVar2.a(hj1Var3, Long.valueOf(hj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = s1.h1(j2);
                                tL_channels_updateUsername.username = str2;
                                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new ie7(s1, j2, str2, runnable, hj1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            yjc yjcVar = hj1Var.v0;
                            if (yjcVar != null) {
                                yjcVar.a(hj1Var, Long.valueOf(j));
                            }
                        }
                        if (hj1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            hj1Var.presentFragment(new ug5(bundle), true);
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
