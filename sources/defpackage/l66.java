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
import org.telegram.ui.LaunchActivity;
public final class l66 implements Runnable {
    public final byte a;
    public final Object b;

    public l66(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        final float f2;
        fya fyaVar;
        byte b = this.a;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u11) obj).b();
                return;
            case 1:
                ((l76) obj).a.B0.setVisibility(8);
                return;
            case 2:
                w76 w76Var = (w76) obj;
                LaunchActivity launchActivity = w76Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    w76Var.requestLayout();
                    return;
                }
                return;
            case 3:
                fa6 fa6Var = ((x96) obj).c;
                fa6Var.n1.presentFragment(hab.e0(fa6Var.Z0(), true));
                return;
            case 4:
                vb6 vb6Var = (vb6) obj;
                o89 o89Var = vb6Var.d;
                if (o89Var != null) {
                    vb6Var.i0(o89Var.getCurrentLink());
                    return;
                }
                return;
            case 5:
                DictationAsr.x0((vo3) ((xo3) obj).b, false, new Object());
                return;
            case 6:
                re6 re6Var = (re6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = re6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    qe6 qe6Var = (qe6) obj2;
                    if (qe6Var.b && uptimeMillis - qe6Var.c > 5000) {
                        arrayList.remove(qe6Var);
                        re6Var.removeView(qe6Var);
                    }
                }
                l66 l66Var = re6Var.h;
                re6Var.removeCallbacks(l66Var);
                if (!arrayList.isEmpty()) {
                    re6Var.postDelayed(l66Var, 500L);
                    return;
                }
                return;
            case 7:
                kf6 kf6Var = (kf6) obj;
                ArrayList arrayList3 = kf6Var.s;
                l66 l66Var2 = kf6Var.F;
                if (l66Var2 != null) {
                    bm.r(l66Var2);
                    kf6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(kf6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    jf6 jf6Var = (jf6) arrayList3.get(size2);
                    ArrayList arrayList4 = jf6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            if6 if6Var = (if6) obj3;
                            long j = if6Var.g;
                            if (j <= 0 || currentTime - if6Var.d > rl5.b(jf6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new we6(kf6Var, (byte) 0));
                kf6Var.n.O(true);
                kf6Var.t(true);
                kf6Var.l();
                return;
            case 8:
                nm8 nm8Var = ((vf6) obj).e.a;
                if (nm8Var != null) {
                    nm8Var.e();
                    return;
                }
                return;
            case 9:
                ((SurfaceTexture) obj).release();
                return;
            case 10:
                if (!((kh6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    kh6.D0().Y0();
                    return;
                }
                return;
            case 11:
                try {
                    hf9 currentListView = ((qi6) ((oi6) obj).W).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 12:
                EditTextBoldCursor[] editTextBoldCursorArr = ((fl6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 13:
                il6 il6Var = (il6) obj;
                la9 la9Var = il6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = il6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    il6Var.E.N1(editTextBoldCursor2);
                    la9Var.getAnimatedDrawable().J(0, false, false);
                    la9Var.d();
                    return;
                }
                return;
            case 14:
                ((la9) obj).d();
                return;
            case 15:
                double currentTimeMillis = System.currentTimeMillis();
                pl6 pl6Var = (pl6) ((iz3) obj).b;
                double d = pl6Var.R;
                pm6 pm6Var = pl6Var.w;
                pl6Var.R = currentTimeMillis;
                int i5 = (int) (pl6Var.Q - (currentTimeMillis - d));
                pl6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    pm6Var.setTextSize(1, 13.0f);
                    int i9 = pl6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            pm6Var.setText(kh6.a0(null, null, 2131744960, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    pm6Var.setText(kh6.a0(null, null, 2131752603, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                pl6Var.q();
                int i10 = pl6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    pm6Var.setTextSize(1, 15.0f);
                    int i11 = pl6Var.F;
                    if (i11 == 4) {
                        pm6Var.setText(kh6.M0(2131745841, null));
                    } else if (i11 == 15) {
                        pm6Var.setText(kh6.M0(2131751405, null));
                    } else if (i11 != 11 && i11 != 3) {
                        pm6Var.setText(bm.H2(kh6.M0(2131745842, null), true, 0.0f, 0.0f));
                    } else {
                        pm6Var.setText(kh6.M0(2131745840, null));
                    }
                    int i12 = nwb.P9;
                    lxb.X(pm6Var, i12, null);
                    pm6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 16:
                double currentTimeMillis2 = System.currentTimeMillis();
                rm6 rm6Var = ((qm6) obj).b;
                double d2 = currentTimeMillis2 - rm6Var.e0;
                rm6Var.e0 = currentTimeMillis2;
                int i13 = (int) (rm6Var.c0 - d2);
                rm6Var.c0 = i13;
                if (i13 <= 1000) {
                    rm6.n(rm6Var);
                    rm6Var.w.setVisibility(8);
                    pm6 pm6Var2 = rm6Var.y;
                    if (pm6Var2 != null) {
                        pm6Var2.setVisibility(0);
                    }
                    rm6Var.s();
                    return;
                }
                return;
            case 17:
                double currentTimeMillis3 = System.currentTimeMillis();
                rm6 rm6Var2 = ((qm6) obj).b;
                double d3 = rm6Var2.d0;
                pm6 pm6Var3 = rm6Var2.w;
                rm6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (rm6Var2.b0 - (currentTimeMillis3 - d3));
                rm6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = rm6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (rm6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            pm6Var3.setText(kh6.a0("ResendSmsAvailableIn", null, 2131745782, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            pm6Var3.setText(kh6.a0("SmsAvailableIn", null, 2131744961, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    pm6Var3.setText(kh6.a0("CallAvailableIn", null, 2131752604, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                rm6Var2.t();
                int i19 = rm6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        pm6Var3.setText(kh6.M0(2131745841, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        pm6Var3.setText(kh6.M0(2131745839, "RequestSmsButton"));
                    } else {
                        pm6Var3.setText(kh6.M0(2131745840, null));
                    }
                    int i20 = nwb.P9;
                    lxb.X(pm6Var3, i20, null);
                    pm6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 18:
                ((tb5) obj).run();
                return;
            case 19:
                ((fp6) obj).q();
                return;
            case 20:
                hq6 hq6Var = (hq6) obj;
                hq6Var.k = false;
                hq6Var.e();
                return;
            case 21:
                er6 er6Var = (er6) obj;
                if (er6Var.d) {
                    er6Var.e = true;
                    er6Var.r = false;
                    er6Var.f = 0.0f;
                    er6Var.h = SystemClock.uptimeMillis();
                    er6Var.invalidate();
                    return;
                }
                return;
            case 22:
                ((fu6) obj).d();
                return;
            case 23:
                mu6 mu6Var = (mu6) obj;
                try {
                    qw3 qw3Var = new qw3();
                    qw3Var.b = mu6Var;
                    Thread thread = new Thread(qw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 24:
                ((c41) obj).f();
                return;
            case 25:
                af7 af7Var = (af7) obj;
                if (af7Var != null) {
                    af7Var.a(null);
                    return;
                }
                return;
            case 26:
                dv7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 27:
                ((zz6) obj).n = -1;
                return;
            case 28:
                w67 w67Var = (w67) obj;
                w67Var.f();
                w67Var.e(true);
                return;
            default:
                final u77 u77Var = (u77) obj;
                boolean z2 = u77Var.K;
                boolean z3 = !z2;
                l28 l28Var = u77Var.e;
                t77 t77Var = u77Var.b;
                if (t77Var != null && l28Var != null) {
                    if (u77Var.N && (fyaVar = u77Var.M) != null && fyaVar.f && !z2) {
                        u77Var.Q = 0;
                        return;
                    }
                    boolean g = u77Var.g();
                    if (!z2) {
                        f = (-u77Var.s) - bm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = t77Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - l28Var.h) + u77Var.s;
                        if (computeVerticalScrollRange <= 0 && u77Var.f.K() > 0 && (i = u77Var.Q) < 3) {
                            u77Var.Q = i + 1;
                            u77Var.o(true);
                            return;
                        }
                    }
                    u77Var.Q = 0;
                    float f3 = u77Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += t77Var.computeVerticalScrollOffset();
                    }
                    fya fyaVar2 = u77Var.M;
                    if (fyaVar2 != null) {
                        fyaVar2.d();
                    }
                    u77Var.N = z3;
                    final float translationY = t77Var.getTranslationY();
                    final float f4 = u77Var.O;
                    if (!z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    if (translationY == max) {
                        u77Var.M = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (u77Var.P && !z2) {
                            u77Var.P = false;
                            t77Var.setLayoutManager(u77Var.getNeededLayoutManager());
                            u77Var.K = true;
                            u77Var.o(true);
                        }
                    } else {
                        fya fyaVar3 = new fya(new fo4(translationY));
                        gya gyaVar = new gya(max);
                        gyaVar.a(1.0f);
                        gyaVar.b(550.0f);
                        fyaVar3.m = gyaVar;
                        u77Var.M = fyaVar3;
                        final float f5 = max;
                        fyaVar3.b(new cv3() {
                            @Override
                            public final void a(fya fyaVar4, float f6, float f7) {
                                u77 u77Var2 = u77.this;
                                u77Var2.b.setTranslationY(f6);
                                u77Var2.i();
                                float f8 = translationY;
                                u77Var2.O = bm.U1(f4, f2, (f6 - f8) / (f5 - f8));
                            }
                        });
                        if (!z2) {
                            u77Var.M.a(new v36(u77Var, z3, (byte) 2));
                        }
                        u77Var.M.a(new Object());
                        u77Var.M.h();
                    }
                    if (num != null && u77Var.getVisibility() != num.intValue()) {
                        u77Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                u77Var.Q = 0;
                return;
        }
    }
}
