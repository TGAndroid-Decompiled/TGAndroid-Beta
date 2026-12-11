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
public final class s76 implements Runnable {
    public final byte a;
    public final Object b;

    public s76(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        zxa zxaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                t76 t76Var = (t76) obj;
                LaunchActivity launchActivity = t76Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    t76Var.requestLayout();
                    return;
                }
                return;
            case 1:
                da6 da6Var = ((v96) obj).c;
                da6Var.n1.presentFragment(cab.f0(da6Var.Z0(), true));
                return;
            case 2:
                ub6 ub6Var = (ub6) obj;
                f89 f89Var = ub6Var.d;
                if (f89Var != null) {
                    ub6Var.j0(f89Var.getCurrentLink());
                    return;
                }
                return;
            case 3:
                DictationAsr.x0((uo3) ((wo3) obj).b, false, new Object());
                return;
            case 4:
                pe6 pe6Var = (pe6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = pe6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    oe6 oe6Var = (oe6) obj2;
                    if (oe6Var.b && uptimeMillis - oe6Var.c > 5000) {
                        arrayList.remove(oe6Var);
                        pe6Var.removeView(oe6Var);
                    }
                }
                s76 s76Var = pe6Var.h;
                pe6Var.removeCallbacks(s76Var);
                if (!arrayList.isEmpty()) {
                    pe6Var.postDelayed(s76Var, 500L);
                    return;
                }
                return;
            case 5:
                jf6 jf6Var = (jf6) obj;
                ArrayList arrayList3 = jf6Var.s;
                s76 s76Var2 = jf6Var.F;
                if (s76Var2 != null) {
                    am.r(s76Var2);
                    jf6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(jf6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    if6 if6Var = (if6) arrayList3.get(size2);
                    ArrayList arrayList4 = if6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            hf6 hf6Var = (hf6) obj3;
                            long j = hf6Var.g;
                            if (j <= 0 || currentTime - hf6Var.d > ql5.b(if6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new ve6(jf6Var, (byte) 0));
                jf6Var.n.O(true);
                jf6Var.t(true);
                jf6Var.l();
                return;
            case 6:
                dm8 dm8Var = ((uf6) obj).e.a;
                if (dm8Var != null) {
                    dm8Var.e();
                    return;
                }
                return;
            case 7:
                ((SurfaceTexture) obj).release();
                return;
            case 8:
                if (!((jh6) ((tk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    jh6.D0().Y0();
                    return;
                }
                return;
            case 9:
                try {
                    ye9 currentListView = ((pi6) ((ni6) obj).W).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((el6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    am.H3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 11:
                hl6 hl6Var = (hl6) obj;
                ca9 ca9Var = hl6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = hl6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    hl6Var.E.O1(editTextBoldCursor2);
                    ca9Var.getAnimatedDrawable().J(0, false, false);
                    ca9Var.d();
                    return;
                }
                return;
            case 12:
                ((ca9) obj).d();
                return;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                ol6 ol6Var = (ol6) ((gz3) obj).b;
                double d = ol6Var.R;
                om6 om6Var = ol6Var.w;
                ol6Var.R = currentTimeMillis;
                int i5 = (int) (ol6Var.Q - (currentTimeMillis - d));
                ol6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    om6Var.setTextSize(1, 13.0f);
                    int i9 = ol6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            om6Var.setText(jh6.a0(null, null, 2131744946, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    om6Var.setText(jh6.a0(null, null, 2131752604, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                ol6Var.q();
                int i10 = ol6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    om6Var.setTextSize(1, 15.0f);
                    int i11 = ol6Var.F;
                    if (i11 == 4) {
                        om6Var.setText(jh6.M0(2131745833, null));
                    } else if (i11 == 15) {
                        om6Var.setText(jh6.M0(2131751406, null));
                    } else if (i11 != 11 && i11 != 3) {
                        om6Var.setText(am.H2(jh6.M0(2131745834, null), true, 0.0f, 0.0f));
                    } else {
                        om6Var.setText(jh6.M0(2131745832, null));
                    }
                    int i12 = jwb.P9;
                    hxb.X(om6Var, i12, null);
                    om6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                qm6 qm6Var = ((pm6) obj).b;
                double d2 = currentTimeMillis2 - qm6Var.e0;
                qm6Var.e0 = currentTimeMillis2;
                int i13 = (int) (qm6Var.c0 - d2);
                qm6Var.c0 = i13;
                if (i13 <= 1000) {
                    qm6.n(qm6Var);
                    qm6Var.w.setVisibility(8);
                    om6 om6Var2 = qm6Var.y;
                    if (om6Var2 != null) {
                        om6Var2.setVisibility(0);
                    }
                    qm6Var.s();
                    return;
                }
                return;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                qm6 qm6Var2 = ((pm6) obj).b;
                double d3 = qm6Var2.d0;
                om6 om6Var3 = qm6Var2.w;
                qm6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (qm6Var2.b0 - (currentTimeMillis3 - d3));
                qm6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = qm6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (qm6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            om6Var3.setText(jh6.a0("ResendSmsAvailableIn", null, 2131745774, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            om6Var3.setText(jh6.a0("SmsAvailableIn", null, 2131744947, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    om6Var3.setText(jh6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                qm6Var2.t();
                int i19 = qm6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        om6Var3.setText(jh6.M0(2131745833, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        om6Var3.setText(jh6.M0(2131745831, "RequestSmsButton"));
                    } else {
                        om6Var3.setText(jh6.M0(2131745832, null));
                    }
                    int i20 = jwb.P9;
                    hxb.X(om6Var3, i20, null);
                    om6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 16:
                ((tb5) obj).run();
                return;
            case 17:
                ((ep6) obj).q();
                return;
            case 18:
                gq6 gq6Var = (gq6) obj;
                gq6Var.k = false;
                gq6Var.e();
                return;
            case 19:
                dr6 dr6Var = (dr6) obj;
                if (dr6Var.d) {
                    dr6Var.e = true;
                    dr6Var.r = false;
                    dr6Var.f = 0.0f;
                    dr6Var.h = SystemClock.uptimeMillis();
                    dr6Var.invalidate();
                    return;
                }
                return;
            case 20:
                ((tt6) obj).d();
                return;
            case 21:
                au6 au6Var = (au6) obj;
                try {
                    ow3 ow3Var = new ow3();
                    ow3Var.b = au6Var;
                    Thread thread = new Thread(ow3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 22:
                ((c41) obj).f();
                return;
            case 23:
                oe7 oe7Var = (oe7) obj;
                if (oe7Var != null) {
                    oe7Var.a(null);
                    return;
                }
                return;
            case 24:
                ru7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 25:
                ((nz6) obj).n = -1;
                return;
            case 26:
                k67 k67Var = (k67) obj;
                k67Var.f();
                k67Var.e(true);
                return;
            case 27:
                final i77 i77Var = (i77) obj;
                boolean z2 = i77Var.K;
                boolean z3 = !z2;
                a28 a28Var = i77Var.e;
                h77 h77Var = i77Var.b;
                if (h77Var != null && a28Var != null) {
                    if (i77Var.N && (zxaVar = i77Var.M) != null && zxaVar.f && !z2) {
                        i77Var.Q = 0;
                        return;
                    }
                    boolean g = i77Var.g();
                    if (!z2) {
                        f = (-i77Var.s) - am.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = h77Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - a28Var.h) + i77Var.s;
                        if (computeVerticalScrollRange <= 0 && i77Var.f.K() > 0 && (i = i77Var.Q) < 3) {
                            i77Var.Q = i + 1;
                            i77Var.o(true);
                            return;
                        }
                    }
                    i77Var.Q = 0;
                    float f3 = i77Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += h77Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    zxa zxaVar2 = i77Var.M;
                    if (zxaVar2 != null) {
                        zxaVar2.d();
                    }
                    i77Var.N = z3;
                    final float translationY = h77Var.getTranslationY();
                    final float f5 = i77Var.O;
                    if (!z2) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        i77Var.M = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (i77Var.P && !z2) {
                            i77Var.P = false;
                            h77Var.setLayoutManager(i77Var.getNeededLayoutManager());
                            i77Var.K = true;
                            i77Var.o(true);
                        }
                    } else {
                        zxa zxaVar3 = new zxa(new eo4(translationY));
                        aya ayaVar = new aya(f4);
                        ayaVar.a(1.0f);
                        ayaVar.b(550.0f);
                        zxaVar3.m = ayaVar;
                        i77Var.M = zxaVar3;
                        final float f6 = f2;
                        zxaVar3.b(new av3() {
                            @Override
                            public final void a(zxa zxaVar4, float f7, float f8) {
                                i77 i77Var2 = i77.this;
                                i77Var2.b.setTranslationY(f7);
                                i77Var2.i();
                                float f9 = translationY;
                                i77Var2.O = am.U1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z2) {
                            i77Var.M.a(new t36(i77Var, z3, (byte) 2));
                        }
                        i77Var.M.a(new Object());
                        i77Var.M.h();
                    }
                    if (num != null && i77Var.getVisibility() != num.intValue()) {
                        i77Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                i77Var.Q = 0;
                return;
            case 28:
                ((d97) obj).setVisibility(8);
                return;
            default:
                c48 c48Var = (c48) obj;
                c48Var.z0 = true;
                c48Var.s();
                return;
        }
    }
}
