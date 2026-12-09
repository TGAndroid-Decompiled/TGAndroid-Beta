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
        pa7 pa7Var;
        m41 b0;
        xta xtaVar;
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
                q30 q30Var = (q30) obj;
                if (i == -1) {
                    q30Var.dismiss();
                    return;
                } else {
                    q30Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((ix9) obj).finishFragment();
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
                le0 le0Var = (le0) obj;
                if (i == -1) {
                    if (le0Var.onBackPressed(true)) {
                        le0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    le0Var.c0();
                    return;
                } else {
                    return;
                }
            case 7:
                ln0 ln0Var = (ln0) obj;
                HashSet hashSet = ln0Var.y;
                if (i == -1) {
                    if (ln0.d0(ln0Var).C()) {
                        ln0.e0(ln0Var).B();
                        hashSet.clear();
                        bm.e0(ln0Var.a, new jn0((byte) 0));
                        return;
                    }
                    ln0Var.finishFragment();
                    return;
                } else if (i == 2131296496) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = ln0Var.e.a;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                pa7Var = (pa7) obj2;
                                if (pa7Var == null || pa7Var.f1() != intValue) {
                                }
                            } else {
                                pa7Var = null;
                            }
                        }
                        gb gbVar = ln0Var.f;
                        if (gbVar != null && pa7Var == null) {
                            ArrayList arrayList3 = gbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    pa7 pa7Var2 = (pa7) obj3;
                                    if (pa7Var2 != null && pa7Var2.f1() == intValue) {
                                        pa7Var = pa7Var2;
                                    }
                                }
                            }
                        }
                        if (pa7Var != null) {
                            arrayList.add(pa7Var);
                            hashSet3.add(Integer.valueOf(pa7Var.f1()));
                            hashSet2.add(ib.a(pa7Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ln0Var.getResourceProvider(), ln0Var.getParentActivity());
                    String G = kh6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    deVar.U = kh6.N0(str);
                    alertDialog$Builder.j(kh6.M0(2131751556, null), new o(ln0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    return;
                } else if (i == 2131296500) {
                    ln0Var.h0();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((dq0) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                ((zs0) obj).g0(i);
                return;
            case 10:
                if (i == -1) {
                    ((ju0) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((wz0) obj).dismiss();
                    return;
                }
                return;
            case 12:
                p51 p51Var = (p51) obj;
                if (i == -1) {
                    if (p51Var.onBackPressed(true)) {
                        p51Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    p51Var.k0();
                    return;
                } else {
                    return;
                }
            case 13:
                if (i == -1) {
                    ((m71) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                i81 i81Var = (i81) obj;
                if (i == -1) {
                    if (i81.Z(i81Var).M()) {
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
                    i81Var.i0();
                    return;
                } else if (i == 3) {
                    i81Var.h0(false);
                    return;
                } else if (i == 4) {
                    i81Var.h0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                v91 v91Var = (v91) obj;
                if (i == -1) {
                    if (v91Var.Q == 0 && v91Var.R == 0 && !v91Var.H) {
                        v91Var.finishFragment();
                        return;
                    }
                    v91Var.H = false;
                    v91Var.Q = 0;
                    v91Var.R = 0;
                    v91Var.C0();
                    v91Var.t0();
                    return;
                }
                return;
            case 16:
                ta1 ta1Var = (ta1) obj;
                if (i == -1) {
                    xtaVar = ((e) ta1Var).simpleActionBar;
                    if (xtaVar.M()) {
                        ta1Var.e0(true);
                        return;
                    } else {
                        ta1Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    ta1Var.n0(false);
                    return;
                } else if (i == 3) {
                    ta1Var.n0(true);
                    return;
                } else if (i == 4) {
                    ta1Var.l0(false);
                    if (ta1Var.s) {
                        b0 = m41.Y();
                    } else {
                        b0 = m41.b0(ta1Var);
                    }
                    e41 J = b0.J(2131623990, bm.V2(kh6.M0(2131749197, null)), kh6.M0(2131743473, null), 5000, true, new ct0(this, (byte) 18));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((wb1) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                tf1 tf1Var = (tf1) obj;
                if (i == -1) {
                    tf1Var.finishFragment();
                    return;
                } else if (i == 1 && tf1Var.a.getText().length() != 0) {
                    tf1Var.Z();
                    tf1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 19:
                gg1 gg1Var = (gg1) obj;
                if (i == -1) {
                    gg1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    gg1Var.l0();
                    gg1Var.k0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((hh1) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                hj1 hj1Var = (hj1) obj;
                if (i == -1) {
                    if (hj1Var.b >= hj1Var.Z0() && hj1Var.U0()) {
                        hj1Var.c1();
                        return;
                    } else {
                        hj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) hj1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    hj1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    hj1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    hj1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ri1 ri1Var = new ri1(hj1Var, hj1Var.getParentActivity(), canvas, (hj1Var.M.getMeasuredWidth() / 2.0f) + f, (hj1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    hj1Var.n0 = ri1Var;
                    ri1Var.setOnTouchListener(new r8((byte) 25));
                    hj1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hj1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new si1(hj1Var, (byte) 0));
                    hj1Var.p0.addListener(new l91(hj1Var, (byte) 6));
                    hj1Var.p0.setDuration(400L);
                    hj1Var.p0.setInterpolator(pv3.e);
                    hj1Var.p0.start();
                    frameLayout.addView(hj1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    bm.f3(new mi1(hj1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 22:
                rj1 rj1Var = (rj1) obj;
                long j = rj1Var.k0;
                ij1 ij1Var = rj1Var.x0;
                if (i == -1) {
                    if (rj1Var.t0) {
                        rj1Var.k0();
                        return;
                    } else {
                        rj1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    int i6 = rj1Var.j0;
                    if (i6 == 0) {
                        if (rj1Var.getParentActivity() != null) {
                            if (rj1Var.t0) {
                                rj1Var.k0();
                                return;
                            } else if (rj1Var.d.a.length() == 0) {
                                Vibrator vibrator = (Vibrator) rj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                bm.C3(rj1Var.d);
                                return;
                            } else {
                                rj1Var.t0 = true;
                                bm.g3(ij1Var, 200L);
                                if (!rj1Var.x.g()) {
                                    i3 = ((e) rj1Var).currentAccount;
                                    rj1Var.u0 = Integer.valueOf(xi7.s1(i3).S(rj1Var.d.getText().toString(), new ArrayList(), rj1Var.y.getText().toString(), 2, false, null, null, -1, rj1Var));
                                    return;
                                }
                                rj1Var.s0 = true;
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 1) {
                        if (!rj1Var.c0) {
                            if (rj1Var.y.length() == 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rj1Var.getParentActivity());
                                String M0 = kh6.M0(2131752279, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M0;
                                deVar2.U = kh6.M0(2131752280, null);
                                alertDialog$Builder2.j(kh6.M0(2131751999, null), null);
                                rj1Var.showDialog(deVar2);
                                return;
                            } else if (!rj1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) rj1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                bm.C3(rj1Var.W);
                                return;
                            } else {
                                bm.g3(ij1Var, 200L);
                                i2 = ((e) rj1Var).currentAccount;
                                xi7 s1 = xi7.s1(i2);
                                long j2 = rj1Var.k0;
                                String str2 = rj1Var.Z;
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
                                                rj1 rj1Var2 = (rj1) t8Var.b;
                                                rj1Var2.m0(false);
                                                zkc zkcVar = rj1Var2.v0;
                                                if (zkcVar != null) {
                                                    zkcVar.a(rj1Var2, Long.valueOf(rj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                rj1 rj1Var3 = (rj1) t8Var.b;
                                                rj1Var3.m0(false);
                                                zkc zkcVar2 = rj1Var3.v0;
                                                if (zkcVar2 != null) {
                                                    zkcVar2.a(rj1Var3, Long.valueOf(rj1Var3.k0));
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
                                                rj1 rj1Var2 = (rj1) t8Var.b;
                                                rj1Var2.m0(false);
                                                zkc zkcVar = rj1Var2.v0;
                                                if (zkcVar != null) {
                                                    zkcVar.a(rj1Var2, Long.valueOf(rj1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                rj1 rj1Var3 = (rj1) t8Var.b;
                                                rj1Var3.m0(false);
                                                zkc zkcVar2 = rj1Var3.v0;
                                                if (zkcVar2 != null) {
                                                    zkcVar2.a(rj1Var3, Long.valueOf(rj1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = s1.h1(j2);
                                tL_channels_updateUsername.username = str2;
                                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new xf7(s1, j2, str2, runnable, rj1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            zkc zkcVar = rj1Var.v0;
                            if (zkcVar != null) {
                                zkcVar.a(rj1Var, Long.valueOf(j));
                            }
                        }
                        if (rj1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            rj1Var.presentFragment(new ei5(bundle), true);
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
                qa2 qa2Var = (qa2) obj;
                if (i == -1 && !qa2Var.d0(true)) {
                    qa2Var.finishFragment();
                    return;
                }
                return;
            case 24:
                eb2 eb2Var = (eb2) obj;
                if (i == -1) {
                    if (eb2Var.c0(true)) {
                        eb2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    eb2Var.o0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((mc2) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((df2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                pf2 pf2Var = (pf2) obj;
                if (i == -1) {
                    if (pf2Var.c0(true)) {
                        pf2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    pf2Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                ai2 ai2Var = (ai2) obj;
                if (i == -1) {
                    if (ai2Var.h0(true)) {
                        ai2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ai2Var.y0();
                    return;
                } else {
                    return;
                }
            default:
                ki2 ki2Var = (ki2) obj;
                if (i == -1) {
                    if (ki2Var.onBackPressed(true)) {
                        ki2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ki2Var.f0();
                    return;
                } else {
                    return;
                }
        }
    }
}
