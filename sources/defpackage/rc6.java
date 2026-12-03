package defpackage;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
public final class rc6 implements Runnable {
    public final byte a;
    public final Object b;

    public rc6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        nva nvaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                DictationAsr.t0((mo3) ((oo3) obj).b, false, new Object());
                return;
            case 1:
                xc6 xc6Var = (xc6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = xc6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    wc6 wc6Var = (wc6) obj2;
                    if (wc6Var.b && uptimeMillis - wc6Var.c > 5000) {
                        arrayList.remove(wc6Var);
                        xc6Var.removeView(wc6Var);
                    }
                }
                rc6 rc6Var = xc6Var.h;
                xc6Var.removeCallbacks(rc6Var);
                if (!arrayList.isEmpty()) {
                    xc6Var.postDelayed(rc6Var, 500L);
                    return;
                }
                return;
            case 2:
                qd6 qd6Var = (qd6) obj;
                ArrayList arrayList3 = qd6Var.s;
                rc6 rc6Var2 = qd6Var.F;
                if (rc6Var2 != null) {
                    pl.r(rc6Var2);
                    qd6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(qd6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    pd6 pd6Var = (pd6) arrayList3.get(size2);
                    ArrayList arrayList4 = pd6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            od6 od6Var = (od6) obj3;
                            long j = od6Var.g;
                            if (j <= 0 || currentTime - od6Var.d > zj5.b(pd6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new c23(qd6Var, (byte) 29));
                qd6Var.n.O(true);
                qd6Var.t(true);
                qd6Var.l();
                return;
            case 3:
                sj8 sj8Var = ((be6) obj).e.a;
                if (sj8Var != null) {
                    sj8Var.e();
                    return;
                }
                return;
            case 4:
                ((SurfaceTexture) obj).release();
                return;
            case 5:
                if (!((qf6) ((ik) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    qf6.D0().Y0();
                    return;
                }
                return;
            case 6:
                try {
                    mc9 currentListView = ((wg6) ((ug6) obj).t0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 7:
                EditTextBoldCursor[] editTextBoldCursorArr = ((lj6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pl.G3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 8:
                oj6 oj6Var = (oj6) obj;
                o79 o79Var = oj6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = oj6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    oj6Var.E.M1(editTextBoldCursor2);
                    o79Var.getAnimatedDrawable().J(0, false, false);
                    o79Var.d();
                    return;
                }
                return;
            case 9:
                ((o79) obj).d();
                return;
            case 10:
                double currentTimeMillis = System.currentTimeMillis();
                vj6 vj6Var = (vj6) ((zy3) obj).b;
                double d = vj6Var.R;
                uk6 uk6Var = vj6Var.w;
                vj6Var.R = currentTimeMillis;
                int i5 = (int) (vj6Var.Q - (currentTimeMillis - d));
                vj6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    uk6Var.setTextSize(1, 13.0f);
                    int i9 = vj6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            uk6Var.setText(qf6.a0(null, null, 2131745008, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    uk6Var.setText(qf6.a0(null, null, 2131752602, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                vj6Var.q();
                int i10 = vj6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    uk6Var.setTextSize(1, 15.0f);
                    int i11 = vj6Var.F;
                    if (i11 == 4) {
                        uk6Var.setText(qf6.M0(2131745889, null));
                    } else if (i11 == 15) {
                        uk6Var.setText(qf6.M0(2131751404, null));
                    } else if (i11 != 11 && i11 != 3) {
                        uk6Var.setText(pl.G2(qf6.M0(2131745890, null), true, 0.0f, 0.0f));
                    } else {
                        uk6Var.setText(qf6.M0(2131745888, null));
                    }
                    int i12 = wtb.P9;
                    uub.X(uk6Var, i12, null);
                    uk6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 11:
                double currentTimeMillis2 = System.currentTimeMillis();
                wk6 wk6Var = ((vk6) obj).b;
                double d2 = currentTimeMillis2 - wk6Var.e0;
                wk6Var.e0 = currentTimeMillis2;
                int i13 = (int) (wk6Var.c0 - d2);
                wk6Var.c0 = i13;
                if (i13 <= 1000) {
                    wk6.n(wk6Var);
                    wk6Var.w.setVisibility(8);
                    uk6 uk6Var2 = wk6Var.y;
                    if (uk6Var2 != null) {
                        uk6Var2.setVisibility(0);
                    }
                    wk6Var.s();
                    return;
                }
                return;
            case 12:
                double currentTimeMillis3 = System.currentTimeMillis();
                wk6 wk6Var2 = ((vk6) obj).b;
                double d3 = wk6Var2.d0;
                uk6 uk6Var3 = wk6Var2.w;
                wk6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (wk6Var2.b0 - (currentTimeMillis3 - d3));
                wk6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = wk6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (wk6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            uk6Var3.setText(qf6.a0("ResendSmsAvailableIn", null, 2131745830, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            uk6Var3.setText(qf6.a0("SmsAvailableIn", null, 2131745009, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    uk6Var3.setText(qf6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                wk6Var2.t();
                int i19 = wk6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        uk6Var3.setText(qf6.M0(2131745889, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        uk6Var3.setText(qf6.M0(2131745887, "RequestSmsButton"));
                    } else {
                        uk6Var3.setText(qf6.M0(2131745888, null));
                    }
                    int i20 = wtb.P9;
                    uub.X(uk6Var3, i20, null);
                    uk6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 13:
                ((aa5) obj).run();
                return;
            case 14:
                ((in6) obj).q();
                return;
            case 15:
                ko6 ko6Var = (ko6) obj;
                ko6Var.k = false;
                ko6Var.e();
                return;
            case 16:
                hp6 hp6Var = (hp6) obj;
                if (hp6Var.d) {
                    hp6Var.e = true;
                    hp6Var.r = false;
                    hp6Var.f = 0.0f;
                    hp6Var.h = SystemClock.uptimeMillis();
                    hp6Var.invalidate();
                    return;
                }
                return;
            case 17:
                ((ks6) obj).d();
                return;
            case 18:
                rs6 rs6Var = (rs6) obj;
                try {
                    gw3 gw3Var = new gw3();
                    gw3Var.b = rs6Var;
                    Thread thread = new Thread(gw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 19:
                ((s31) obj).f();
                return;
            case 20:
                bd7 bd7Var = (bd7) obj;
                if (bd7Var != null) {
                    bd7Var.a(null);
                    return;
                }
                return;
            case 21:
                es7.e().k(296, 0, (TLRPC.Document) obj, 7);
                return;
            case 22:
                ((ey6) obj).n = -1;
                return;
            case 23:
                c57 c57Var = (c57) obj;
                c57Var.f();
                c57Var.e(true);
                return;
            case 24:
                final a67 a67Var = (a67) obj;
                boolean z = a67Var.K;
                boolean z2 = !z;
                sz7 sz7Var = a67Var.e;
                z57 z57Var = a67Var.b;
                if (z57Var != null && sz7Var != null) {
                    if (a67Var.N && (nvaVar = a67Var.M) != null && nvaVar.f && !z) {
                        a67Var.Q = 0;
                        return;
                    }
                    boolean g = a67Var.g();
                    if (!z) {
                        f = (-a67Var.s) - pl.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = z57Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - sz7Var.h) + a67Var.s;
                        if (computeVerticalScrollRange <= 0 && a67Var.f.K() > 0 && (i = a67Var.Q) < 3) {
                            a67Var.Q = i + 1;
                            a67Var.o(true);
                            return;
                        }
                    }
                    a67Var.Q = 0;
                    float f3 = a67Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += z57Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    nva nvaVar2 = a67Var.M;
                    if (nvaVar2 != null) {
                        nvaVar2.d();
                    }
                    a67Var.N = z2;
                    final float translationY = z57Var.getTranslationY();
                    final float f5 = a67Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        a67Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (a67Var.P && !z) {
                            a67Var.P = false;
                            z57Var.setLayoutManager(a67Var.getNeededLayoutManager());
                            a67Var.K = true;
                            a67Var.o(true);
                        }
                    } else {
                        nva nvaVar3 = new nva(new qn4(translationY));
                        ova ovaVar = new ova(f4);
                        ovaVar.a(1.0f);
                        ovaVar.b(550.0f);
                        nvaVar3.m = ovaVar;
                        a67Var.M = nvaVar3;
                        final float f6 = f2;
                        nvaVar3.b(new tu3() {
                            @Override
                            public final void a(nva nvaVar4, float f7, float f8) {
                                a67 a67Var2 = a67.this;
                                a67Var2.b.setTranslationY(f7);
                                a67Var2.i();
                                float f9 = translationY;
                                a67Var2.O = pl.T1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            a67Var.M.a(new c26(a67Var, z2, (byte) 2));
                        }
                        a67Var.M.a(new Object());
                        a67Var.M.h();
                    }
                    if (num != null && a67Var.getVisibility() != num.intValue()) {
                        a67Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                a67Var.Q = 0;
                return;
            case 25:
                ((v77) obj).setVisibility(8);
                return;
            case 26:
                t18 t18Var = (t18) obj;
                t18Var.z0 = true;
                t18Var.s();
                return;
            case 27:
                ((q97) ((b87) obj).T).n.f();
                return;
            case 28:
                ((y97) obj).a();
                return;
            default:
                pl.G3(((eb7) obj).l1);
                return;
        }
    }
}
