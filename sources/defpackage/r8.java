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
        u87 u87Var;
        c41 b0;
        bra braVar;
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
                    ((uu9) obj).finishFragment();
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
                    if (bn0.d0(bn0Var).B()) {
                        bn0.e0(bn0Var).A();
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
                                u87Var = (u87) obj2;
                                if (u87Var == null || u87Var.f1() != intValue) {
                                }
                            } else {
                                u87Var = null;
                            }
                        }
                        db dbVar = bn0Var.f;
                        if (dbVar != null && u87Var == null) {
                            ArrayList arrayList3 = dbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    u87 u87Var2 = (u87) obj3;
                                    if (u87Var2 != null && u87Var2.f1() == intValue) {
                                        u87Var = u87Var2;
                                    }
                                }
                            }
                        }
                        if (u87Var != null) {
                            arrayList.add(u87Var);
                            hashSet3.add(Integer.valueOf(u87Var.f1()));
                            hashSet2.add(fb.a(u87Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bn0Var.getResourceProvider(), bn0Var.getParentActivity());
                    String G = qf6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    qdVar.U = qf6.N0(str);
                    alertDialog$Builder.j(qf6.M0(2131751555, null), new o(bn0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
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
                    braVar = ((e) ja1Var).simpleActionBar;
                    if (braVar.M()) {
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
                    u31 J = b0.J(2131623990, pl.U2(qf6.M0(2131749205, null)), qf6.M0(2131743523, null), 5000, true, new ts0(this, (byte) 16));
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
                kf1 kf1Var = (kf1) obj;
                if (i == -1) {
                    kf1Var.finishFragment();
                    return;
                } else if (i == 1 && kf1Var.a.getText().length() != 0) {
                    kf1Var.Z();
                    kf1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 19:
                xf1 xf1Var = (xf1) obj;
                if (i == -1) {
                    xf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    xf1Var.l0();
                    xf1Var.k0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((yg1) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                yi1 yi1Var = (yi1) obj;
                if (i == -1) {
                    if (yi1Var.b >= yi1Var.Z0() && yi1Var.U0()) {
                        yi1Var.c1();
                        return;
                    } else {
                        yi1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) yi1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    yi1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    yi1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    yi1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ii1 ii1Var = new ii1(yi1Var, yi1Var.getParentActivity(), canvas, (yi1Var.M.getMeasuredWidth() / 2.0f) + f, (yi1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    yi1Var.n0 = ii1Var;
                    ii1Var.setOnTouchListener(new p8((byte) 25));
                    yi1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    yi1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new ji1(yi1Var, (byte) 0));
                    yi1Var.p0.addListener(new a91(yi1Var, (byte) 6));
                    yi1Var.p0.setDuration(400L);
                    yi1Var.p0.setInterpolator(gv3.e);
                    yi1Var.p0.start();
                    frameLayout.addView(yi1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    pl.e3(new di1(yi1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 22:
                ij1 ij1Var = (ij1) obj;
                long j = ij1Var.k0;
                zi1 zi1Var = ij1Var.x0;
                if (i == -1) {
                    if (ij1Var.t0) {
                        ij1Var.k0();
                        return;
                    } else {
                        ij1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    int i6 = ij1Var.j0;
                    if (i6 == 0) {
                        if (ij1Var.getParentActivity() != null) {
                            if (ij1Var.t0) {
                                ij1Var.k0();
                                return;
                            } else if (ij1Var.d.a.length() == 0) {
                                Vibrator vibrator = (Vibrator) ij1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                pl.B3(ij1Var.d);
                                return;
                            } else {
                                ij1Var.t0 = true;
                                pl.f3(zi1Var, 200L);
                                if (!ij1Var.x.g()) {
                                    i3 = ((e) ij1Var).currentAccount;
                                    ij1Var.u0 = Integer.valueOf(ah7.s1(i3).S(ij1Var.d.getText().toString(), new ArrayList(), ij1Var.y.getText().toString(), 2, false, null, null, -1, ij1Var));
                                    return;
                                }
                                ij1Var.s0 = true;
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 1) {
                        if (!ij1Var.c0) {
                            if (ij1Var.y.length() == 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ij1Var.getParentActivity());
                                String M0 = qf6.M0(2131752278, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.S = M0;
                                qdVar2.U = qf6.M0(2131752279, null);
                                alertDialog$Builder2.j(qf6.M0(2131751998, null), null);
                                ij1Var.showDialog(qdVar2);
                                return;
                            } else if (!ij1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) ij1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                pl.B3(ij1Var.W);
                                return;
                            } else {
                                pl.f3(zi1Var, 200L);
                                i2 = ((e) ij1Var).currentAccount;
                                ah7 s1 = ah7.s1(i2);
                                long j2 = ij1Var.k0;
                                String str2 = ij1Var.Z;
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
                                                ij1 ij1Var2 = (ij1) r8Var.b;
                                                ij1Var2.m0(false);
                                                jic jicVar = ij1Var2.v0;
                                                if (jicVar != null) {
                                                    jicVar.a(ij1Var2, Long.valueOf(ij1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                ij1 ij1Var3 = (ij1) r8Var.b;
                                                ij1Var3.m0(false);
                                                jic jicVar2 = ij1Var3.v0;
                                                if (jicVar2 != null) {
                                                    jicVar2.a(ij1Var3, Long.valueOf(ij1Var3.k0));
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
                                                ij1 ij1Var2 = (ij1) r8Var.b;
                                                ij1Var2.m0(false);
                                                jic jicVar = ij1Var2.v0;
                                                if (jicVar != null) {
                                                    jicVar.a(ij1Var2, Long.valueOf(ij1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                ij1 ij1Var3 = (ij1) r8Var.b;
                                                ij1Var3.m0(false);
                                                jic jicVar2 = ij1Var3.v0;
                                                if (jicVar2 != null) {
                                                    jicVar2.a(ij1Var3, Long.valueOf(ij1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = s1.h1(j2);
                                tL_channels_updateUsername.username = str2;
                                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new yd7(s1, j2, str2, runnable, ij1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            jic jicVar = ij1Var.v0;
                            if (jicVar != null) {
                                jicVar.a(ij1Var, Long.valueOf(j));
                            }
                        }
                        if (ij1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            ij1Var.presentFragment(new ng5(bundle), true);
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
                ia2 ia2Var = (ia2) obj;
                if (i == -1 && !ia2Var.d0(true)) {
                    ia2Var.finishFragment();
                    return;
                }
                return;
            case 24:
                va2 va2Var = (va2) obj;
                if (i == -1) {
                    if (va2Var.c0(true)) {
                        va2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    va2Var.o0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((dc2) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((ve2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                hf2 hf2Var = (hf2) obj;
                if (i == -1) {
                    if (hf2Var.c0(true)) {
                        hf2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    hf2Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                sh2 sh2Var = (sh2) obj;
                if (i == -1) {
                    if (sh2Var.h0(true)) {
                        sh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    sh2Var.y0();
                    return;
                } else {
                    return;
                }
            default:
                ci2 ci2Var = (ci2) obj;
                if (i == -1) {
                    if (ci2Var.onBackPressed(true)) {
                        ci2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ci2Var.f0();
                    return;
                } else {
                    return;
                }
        }
    }
}
