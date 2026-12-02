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
public final class qc6 implements Runnable {
    public final byte a;
    public final Object b;

    public qc6(Object obj, byte b) {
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
                DictationAsr.s0((lo3) ((no3) obj).b, false, new Object());
                return;
            case 1:
                wc6 wc6Var = (wc6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = wc6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    vc6 vc6Var = (vc6) obj2;
                    if (vc6Var.b && uptimeMillis - vc6Var.c > 5000) {
                        arrayList.remove(vc6Var);
                        wc6Var.removeView(vc6Var);
                    }
                }
                qc6 qc6Var = wc6Var.h;
                wc6Var.removeCallbacks(qc6Var);
                if (!arrayList.isEmpty()) {
                    wc6Var.postDelayed(qc6Var, 500L);
                    return;
                }
                return;
            case 2:
                pd6 pd6Var = (pd6) obj;
                ArrayList arrayList3 = pd6Var.s;
                qc6 qc6Var2 = pd6Var.F;
                if (qc6Var2 != null) {
                    ol.r(qc6Var2);
                    pd6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(pd6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    od6 od6Var = (od6) arrayList3.get(size2);
                    ArrayList arrayList4 = od6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            nd6 nd6Var = (nd6) obj3;
                            long j = nd6Var.g;
                            if (j <= 0 || currentTime - nd6Var.d > yj5.b(od6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new b23(pd6Var, (byte) 29));
                pd6Var.n.O(true);
                pd6Var.t(true);
                pd6Var.l();
                return;
            case 3:
                sj8 sj8Var = ((ae6) obj).e.a;
                if (sj8Var != null) {
                    sj8Var.e();
                    return;
                }
                return;
            case 4:
                ((SurfaceTexture) obj).release();
                return;
            case 5:
                if (!((pf6) ((hk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    pf6.D0().Y0();
                    return;
                }
                return;
            case 6:
                try {
                    mc9 currentListView = ((vg6) ((tg6) obj).t0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 7:
                EditTextBoldCursor[] editTextBoldCursorArr = ((kj6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ol.F3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 8:
                nj6 nj6Var = (nj6) obj;
                o79 o79Var = nj6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = nj6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    nj6Var.E.M1(editTextBoldCursor2);
                    o79Var.getAnimatedDrawable().I(0, false, false);
                    o79Var.d();
                    return;
                }
                return;
            case 9:
                ((o79) obj).d();
                return;
            case 10:
                double currentTimeMillis = System.currentTimeMillis();
                uj6 uj6Var = (uj6) ((yy3) obj).b;
                double d = uj6Var.R;
                tk6 tk6Var = uj6Var.w;
                uj6Var.R = currentTimeMillis;
                int i5 = (int) (uj6Var.Q - (currentTimeMillis - d));
                uj6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    tk6Var.setTextSize(1, 13.0f);
                    int i9 = uj6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            tk6Var.setText(pf6.a0(null, null, 2131745011, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    tk6Var.setText(pf6.a0(null, null, 2131752602, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                uj6Var.q();
                int i10 = uj6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    tk6Var.setTextSize(1, 15.0f);
                    int i11 = uj6Var.F;
                    if (i11 == 4) {
                        tk6Var.setText(pf6.M0(2131745891, null));
                    } else if (i11 == 15) {
                        tk6Var.setText(pf6.M0(2131751404, null));
                    } else if (i11 != 11 && i11 != 3) {
                        tk6Var.setText(ol.F2(pf6.M0(2131745892, null), true, 0.0f, 0.0f));
                    } else {
                        tk6Var.setText(pf6.M0(2131745890, null));
                    }
                    int i12 = xtb.P9;
                    vub.X(tk6Var, i12, null);
                    tk6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 11:
                double currentTimeMillis2 = System.currentTimeMillis();
                vk6 vk6Var = ((uk6) obj).b;
                double d2 = currentTimeMillis2 - vk6Var.e0;
                vk6Var.e0 = currentTimeMillis2;
                int i13 = (int) (vk6Var.c0 - d2);
                vk6Var.c0 = i13;
                if (i13 <= 1000) {
                    vk6.n(vk6Var);
                    vk6Var.w.setVisibility(8);
                    tk6 tk6Var2 = vk6Var.y;
                    if (tk6Var2 != null) {
                        tk6Var2.setVisibility(0);
                    }
                    vk6Var.s();
                    return;
                }
                return;
            case 12:
                double currentTimeMillis3 = System.currentTimeMillis();
                vk6 vk6Var2 = ((uk6) obj).b;
                double d3 = vk6Var2.d0;
                tk6 tk6Var3 = vk6Var2.w;
                vk6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (vk6Var2.b0 - (currentTimeMillis3 - d3));
                vk6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = vk6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (vk6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            tk6Var3.setText(pf6.a0("ResendSmsAvailableIn", null, 2131745833, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            tk6Var3.setText(pf6.a0("SmsAvailableIn", null, 2131745012, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    tk6Var3.setText(pf6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                vk6Var2.t();
                int i19 = vk6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        tk6Var3.setText(pf6.M0(2131745891, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        tk6Var3.setText(pf6.M0(2131745889, "RequestSmsButton"));
                    } else {
                        tk6Var3.setText(pf6.M0(2131745890, null));
                    }
                    int i20 = xtb.P9;
                    vub.X(tk6Var3, i20, null);
                    tk6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 13:
                ((z95) obj).run();
                return;
            case 14:
                ((hn6) obj).q();
                return;
            case 15:
                jo6 jo6Var = (jo6) obj;
                jo6Var.k = false;
                jo6Var.e();
                return;
            case 16:
                gp6 gp6Var = (gp6) obj;
                if (gp6Var.d) {
                    gp6Var.e = true;
                    gp6Var.r = false;
                    gp6Var.f = 0.0f;
                    gp6Var.h = SystemClock.uptimeMillis();
                    gp6Var.invalidate();
                    return;
                }
                return;
            case 17:
                ((js6) obj).d();
                return;
            case 18:
                qs6 qs6Var = (qs6) obj;
                try {
                    fw3 fw3Var = new fw3();
                    fw3Var.b = qs6Var;
                    Thread thread = new Thread(fw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 19:
                ((r31) obj).f();
                return;
            case 20:
                fd7 fd7Var = (fd7) obj;
                if (fd7Var != null) {
                    fd7Var.a(null);
                    return;
                }
                return;
            case 21:
                es7.e().k(296, 0, (TLRPC.Document) obj, 7);
                return;
            case 22:
                ((dy6) obj).n = -1;
                return;
            case 23:
                b57 b57Var = (b57) obj;
                b57Var.f();
                b57Var.e(true);
                return;
            case 24:
                final z57 z57Var = (z57) obj;
                boolean z = z57Var.K;
                boolean z2 = !z;
                sz7 sz7Var = z57Var.e;
                y57 y57Var = z57Var.b;
                if (y57Var != null && sz7Var != null) {
                    if (z57Var.N && (nvaVar = z57Var.M) != null && nvaVar.f && !z) {
                        z57Var.Q = 0;
                        return;
                    }
                    boolean g = z57Var.g();
                    if (!z) {
                        f = (-z57Var.s) - ol.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = y57Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - sz7Var.h) + z57Var.s;
                        if (computeVerticalScrollRange <= 0 && z57Var.f.K() > 0 && (i = z57Var.Q) < 3) {
                            z57Var.Q = i + 1;
                            z57Var.o(true);
                            return;
                        }
                    }
                    z57Var.Q = 0;
                    float f3 = z57Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += y57Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    nva nvaVar2 = z57Var.M;
                    if (nvaVar2 != null) {
                        nvaVar2.d();
                    }
                    z57Var.N = z2;
                    final float translationY = y57Var.getTranslationY();
                    final float f5 = z57Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        z57Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (z57Var.P && !z) {
                            z57Var.P = false;
                            y57Var.setLayoutManager(z57Var.getNeededLayoutManager());
                            z57Var.K = true;
                            z57Var.o(true);
                        }
                    } else {
                        nva nvaVar3 = new nva(new pn4(translationY));
                        ova ovaVar = new ova(f4);
                        ovaVar.a(1.0f);
                        ovaVar.b(550.0f);
                        nvaVar3.m = ovaVar;
                        z57Var.M = nvaVar3;
                        final float f6 = f2;
                        nvaVar3.b(new su3() {
                            @Override
                            public final void a(nva nvaVar4, float f7, float f8) {
                                z57 z57Var2 = z57.this;
                                z57Var2.b.setTranslationY(f7);
                                z57Var2.i();
                                float f9 = translationY;
                                z57Var2.O = ol.S1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            z57Var.M.a(new b26(z57Var, z2, (byte) 2));
                        }
                        z57Var.M.a(new Object());
                        z57Var.M.h();
                    }
                    if (num != null && z57Var.getVisibility() != num.intValue()) {
                        z57Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                z57Var.Q = 0;
                return;
            case 25:
                ((u77) obj).setVisibility(8);
                return;
            case 26:
                t18 t18Var = (t18) obj;
                t18Var.z0 = true;
                t18Var.s();
                return;
            case 27:
                ((p97) ((a87) obj).T).n.f();
                return;
            case 28:
                ((x97) obj).a();
                return;
            default:
                ol.F3(((db7) obj).l1);
                return;
        }
    }
}
