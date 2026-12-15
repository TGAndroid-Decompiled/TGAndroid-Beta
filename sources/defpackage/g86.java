package defpackage;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class g86 implements Runnable {
    public final byte a;
    public final Object b;

    public g86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        nza nzaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h86) obj).a.B0.setVisibility(8);
                return;
            case 1:
                s86 s86Var = (s86) obj;
                LaunchActivity launchActivity = s86Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    s86Var.requestLayout();
                    return;
                }
                return;
            case 2:
                cb6 cb6Var = ((ua6) obj).c;
                cb6Var.n1.presentFragment(tbb.f0(cb6Var.Z0(), true));
                return;
            case 3:
                tc6 tc6Var = (tc6) obj;
                k99 k99Var = tc6Var.d;
                if (k99Var != null) {
                    tc6Var.j0(k99Var.getCurrentLink());
                    return;
                }
                return;
            case 4:
                of6 of6Var = (of6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = of6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    nf6 nf6Var = (nf6) obj2;
                    if (nf6Var.b && uptimeMillis - nf6Var.c > 5000) {
                        arrayList.remove(nf6Var);
                        of6Var.removeView(nf6Var);
                    }
                }
                g86 g86Var = of6Var.h;
                of6Var.removeCallbacks(g86Var);
                if (!arrayList.isEmpty()) {
                    of6Var.postDelayed(g86Var, 500L);
                    return;
                }
                return;
            case 5:
                ig6 ig6Var = (ig6) obj;
                ArrayList arrayList3 = ig6Var.s;
                g86 g86Var2 = ig6Var.F;
                if (g86Var2 != null) {
                    bm.r(g86Var2);
                    ig6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(ig6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    hg6 hg6Var = (hg6) arrayList3.get(size2);
                    ArrayList arrayList4 = hg6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            gg6 gg6Var = (gg6) obj3;
                            long j = gg6Var.g;
                            if (j <= 0 || currentTime - gg6Var.d > om5.b(hg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new uf6(ig6Var, (byte) 0));
                ig6Var.n.O(true);
                ig6Var.t(true);
                ig6Var.l();
                return;
            case 6:
                hn8 hn8Var = ((tg6) obj).e.a;
                if (hn8Var != null) {
                    hn8Var.e();
                    return;
                }
                return;
            case 7:
                ((SurfaceTexture) obj).release();
                return;
            case 8:
                if (!((ii6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ii6.D0().Y0();
                    return;
                }
                return;
            case 9:
                try {
                    eg9 currentListView = ((oj6) ((mj6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((dm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 11:
                gm6 gm6Var = (gm6) obj;
                hb9 hb9Var = gm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = gm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    gm6Var.E.O1(editTextBoldCursor2);
                    hb9Var.getAnimatedDrawable().J(0, false, false);
                    hb9Var.d();
                    return;
                }
                return;
            case 12:
                ((hb9) obj).d();
                return;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                nm6 nm6Var = (nm6) ((xz3) obj).b;
                double d = nm6Var.R;
                nn6 nn6Var = nm6Var.w;
                nm6Var.R = currentTimeMillis;
                int i5 = (int) (nm6Var.Q - (currentTimeMillis - d));
                nm6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    nn6Var.setTextSize(1, 13.0f);
                    int i9 = nm6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            nn6Var.setText(ii6.a0(null, null, 2131744930, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    nn6Var.setText(ii6.a0(null, null, 2131752604, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                nm6Var.q();
                int i10 = nm6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    nn6Var.setTextSize(1, 15.0f);
                    int i11 = nm6Var.F;
                    if (i11 == 4) {
                        nn6Var.setText(ii6.M0(2131745817, null));
                    } else if (i11 == 15) {
                        nn6Var.setText(ii6.M0(2131751406, null));
                    } else if (i11 != 11 && i11 != 3) {
                        nn6Var.setText(bm.H2(ii6.M0(2131745818, null), true, 0.0f, 0.0f));
                    } else {
                        nn6Var.setText(ii6.M0(2131745816, null));
                    }
                    int i12 = eyb.J9;
                    gzb.X(nn6Var, i12, null);
                    nn6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                pn6 pn6Var = ((on6) obj).b;
                double d2 = currentTimeMillis2 - pn6Var.e0;
                pn6Var.e0 = currentTimeMillis2;
                int i13 = (int) (pn6Var.c0 - d2);
                pn6Var.c0 = i13;
                if (i13 <= 1000) {
                    pn6.n(pn6Var);
                    pn6Var.w.setVisibility(8);
                    nn6 nn6Var2 = pn6Var.y;
                    if (nn6Var2 != null) {
                        nn6Var2.setVisibility(0);
                    }
                    pn6Var.s();
                    return;
                }
                return;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                pn6 pn6Var2 = ((on6) obj).b;
                double d3 = pn6Var2.d0;
                nn6 nn6Var3 = pn6Var2.w;
                pn6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (pn6Var2.b0 - (currentTimeMillis3 - d3));
                pn6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = pn6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (pn6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            nn6Var3.setText(ii6.a0("ResendSmsAvailableIn", null, 2131745758, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            nn6Var3.setText(ii6.a0("SmsAvailableIn", null, 2131744931, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    nn6Var3.setText(ii6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                pn6Var2.t();
                int i19 = pn6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        nn6Var3.setText(ii6.M0(2131745817, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        nn6Var3.setText(ii6.M0(2131745815, "RequestSmsButton"));
                    } else {
                        nn6Var3.setText(ii6.M0(2131745816, null));
                    }
                    int i20 = eyb.J9;
                    gzb.X(nn6Var3, i20, null);
                    nn6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 16:
                ((hb5) obj).run();
                return;
            case 17:
                ((bq6) obj).q();
                return;
            case 18:
                dr6 dr6Var = (dr6) obj;
                dr6Var.k = false;
                dr6Var.e();
                return;
            case 19:
                as6 as6Var = (as6) obj;
                if (as6Var.d) {
                    as6Var.e = true;
                    as6Var.r = false;
                    as6Var.f = 0.0f;
                    as6Var.h = SystemClock.uptimeMillis();
                    as6Var.invalidate();
                    return;
                }
                return;
            case 20:
                ((ru6) obj).d();
                return;
            case 21:
                su6 su6Var = (su6) obj;
                if (!su6Var.a) {
                    su6Var.a = true;
                    su6Var.b = null;
                    su6Var.c = null;
                    wc5 wc5Var = su6Var.d;
                    su6Var.d = null;
                    if (wc5Var != null) {
                        wc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                zu6 zu6Var = (zu6) obj;
                try {
                    ex3 ex3Var = new ex3();
                    ex3Var.b = zu6Var;
                    Thread thread = new Thread(ex3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 23:
                ((c41) obj).f();
                return;
            case 24:
                pf7 pf7Var = (pf7) obj;
                if (pf7Var != null) {
                    pf7Var.a(null);
                    return;
                }
                return;
            case 25:
                sv7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 26:
                ((m07) obj).n = -1;
                return;
            case 27:
                j77 j77Var = (j77) obj;
                j77Var.f();
                j77Var.e(true);
                return;
            case 28:
                final h87 h87Var = (h87) obj;
                boolean z2 = h87Var.K;
                boolean z3 = !z2;
                g38 g38Var = h87Var.e;
                g87 g87Var = h87Var.b;
                if (g87Var != null && g38Var != null) {
                    if (h87Var.N && (nzaVar = h87Var.M) != null && nzaVar.f && !z2) {
                        h87Var.Q = 0;
                        return;
                    }
                    boolean g = h87Var.g();
                    if (!z2) {
                        f = (-h87Var.s) - bm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = g87Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - g38Var.h) + h87Var.s;
                        if (computeVerticalScrollRange <= 0 && h87Var.f.K() > 0 && (i = h87Var.Q) < 3) {
                            h87Var.Q = i + 1;
                            h87Var.o(true);
                            return;
                        }
                    }
                    h87Var.Q = 0;
                    float f3 = h87Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += g87Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    nza nzaVar2 = h87Var.M;
                    if (nzaVar2 != null) {
                        nzaVar2.d();
                    }
                    h87Var.N = z3;
                    final float translationY = g87Var.getTranslationY();
                    final float f5 = h87Var.O;
                    if (!z2) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        h87Var.M = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (h87Var.P && !z2) {
                            h87Var.P = false;
                            g87Var.setLayoutManager(h87Var.getNeededLayoutManager());
                            h87Var.K = true;
                            h87Var.o(true);
                        }
                    } else {
                        nza nzaVar3 = new nza(new vo4(translationY));
                        oza ozaVar = new oza(f4);
                        ozaVar.a(1.0f);
                        ozaVar.b(550.0f);
                        nzaVar3.m = ozaVar;
                        h87Var.M = nzaVar3;
                        final float f6 = f2;
                        nzaVar3.b(new rv3() {
                            @Override
                            public final void a(nza nzaVar4, float f7, float f8) {
                                h87 h87Var2 = h87.this;
                                h87Var2.b.setTranslationY(f7);
                                h87Var2.i();
                                float f9 = translationY;
                                h87Var2.O = bm.U1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z2) {
                            h87Var.M.a(new s46(h87Var, z3, (byte) 2));
                        }
                        h87Var.M.a(new Object());
                        h87Var.M.h();
                    }
                    if (num != null && h87Var.getVisibility() != num.intValue()) {
                        h87Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                h87Var.Q = 0;
                return;
            default:
                ((ca7) obj).setVisibility(8);
                return;
        }
    }
}
