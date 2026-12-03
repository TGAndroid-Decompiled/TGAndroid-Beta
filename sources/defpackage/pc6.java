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
public final class pc6 implements Runnable {
    public final byte a;
    public final Object b;

    public pc6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        mva mvaVar;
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
                vc6 vc6Var = (vc6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = vc6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    uc6 uc6Var = (uc6) obj2;
                    if (uc6Var.b && uptimeMillis - uc6Var.c > 5000) {
                        arrayList.remove(uc6Var);
                        vc6Var.removeView(uc6Var);
                    }
                }
                pc6 pc6Var = vc6Var.h;
                vc6Var.removeCallbacks(pc6Var);
                if (!arrayList.isEmpty()) {
                    vc6Var.postDelayed(pc6Var, 500L);
                    return;
                }
                return;
            case 2:
                od6 od6Var = (od6) obj;
                ArrayList arrayList3 = od6Var.s;
                pc6 pc6Var2 = od6Var.F;
                if (pc6Var2 != null) {
                    ol.r(pc6Var2);
                    od6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(od6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    nd6 nd6Var = (nd6) arrayList3.get(size2);
                    ArrayList arrayList4 = nd6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            md6 md6Var = (md6) obj3;
                            long j = md6Var.g;
                            if (j <= 0 || currentTime - md6Var.d > xj5.b(nd6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new b23(od6Var, (byte) 29));
                od6Var.n.O(true);
                od6Var.t(true);
                od6Var.l();
                return;
            case 3:
                rj8 rj8Var = ((zd6) obj).e.a;
                if (rj8Var != null) {
                    rj8Var.e();
                    return;
                }
                return;
            case 4:
                ((SurfaceTexture) obj).release();
                return;
            case 5:
                if (!((of6) ((hk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    of6.D0().Y0();
                    return;
                }
                return;
            case 6:
                try {
                    lc9 currentListView = ((ug6) ((sg6) obj).t0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 7:
                EditTextBoldCursor[] editTextBoldCursorArr = ((jj6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ol.F3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 8:
                mj6 mj6Var = (mj6) obj;
                n79 n79Var = mj6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = mj6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    mj6Var.E.M1(editTextBoldCursor2);
                    n79Var.getAnimatedDrawable().J(0, false, false);
                    n79Var.d();
                    return;
                }
                return;
            case 9:
                ((n79) obj).d();
                return;
            case 10:
                double currentTimeMillis = System.currentTimeMillis();
                tj6 tj6Var = (tj6) ((yy3) obj).b;
                double d = tj6Var.R;
                sk6 sk6Var = tj6Var.w;
                tj6Var.R = currentTimeMillis;
                int i5 = (int) (tj6Var.Q - (currentTimeMillis - d));
                tj6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    sk6Var.setTextSize(1, 13.0f);
                    int i9 = tj6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            sk6Var.setText(of6.a0(null, null, 2131745011, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    sk6Var.setText(of6.a0(null, null, 2131752602, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                tj6Var.q();
                int i10 = tj6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    sk6Var.setTextSize(1, 15.0f);
                    int i11 = tj6Var.F;
                    if (i11 == 4) {
                        sk6Var.setText(of6.M0(2131745891, null));
                    } else if (i11 == 15) {
                        sk6Var.setText(of6.M0(2131751404, null));
                    } else if (i11 != 11 && i11 != 3) {
                        sk6Var.setText(ol.F2(of6.M0(2131745892, null), true, 0.0f, 0.0f));
                    } else {
                        sk6Var.setText(of6.M0(2131745890, null));
                    }
                    int i12 = wtb.P9;
                    uub.X(sk6Var, i12, null);
                    sk6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 11:
                double currentTimeMillis2 = System.currentTimeMillis();
                uk6 uk6Var = ((tk6) obj).b;
                double d2 = currentTimeMillis2 - uk6Var.e0;
                uk6Var.e0 = currentTimeMillis2;
                int i13 = (int) (uk6Var.c0 - d2);
                uk6Var.c0 = i13;
                if (i13 <= 1000) {
                    uk6.n(uk6Var);
                    uk6Var.w.setVisibility(8);
                    sk6 sk6Var2 = uk6Var.y;
                    if (sk6Var2 != null) {
                        sk6Var2.setVisibility(0);
                    }
                    uk6Var.s();
                    return;
                }
                return;
            case 12:
                double currentTimeMillis3 = System.currentTimeMillis();
                uk6 uk6Var2 = ((tk6) obj).b;
                double d3 = uk6Var2.d0;
                sk6 sk6Var3 = uk6Var2.w;
                uk6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (uk6Var2.b0 - (currentTimeMillis3 - d3));
                uk6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = uk6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (uk6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            sk6Var3.setText(of6.a0("ResendSmsAvailableIn", null, 2131745833, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            sk6Var3.setText(of6.a0("SmsAvailableIn", null, 2131745012, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    sk6Var3.setText(of6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                uk6Var2.t();
                int i19 = uk6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        sk6Var3.setText(of6.M0(2131745891, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        sk6Var3.setText(of6.M0(2131745889, "RequestSmsButton"));
                    } else {
                        sk6Var3.setText(of6.M0(2131745890, null));
                    }
                    int i20 = wtb.P9;
                    uub.X(sk6Var3, i20, null);
                    sk6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 13:
                ((y95) obj).run();
                return;
            case 14:
                ((gn6) obj).q();
                return;
            case 15:
                io6 io6Var = (io6) obj;
                io6Var.k = false;
                io6Var.e();
                return;
            case 16:
                fp6 fp6Var = (fp6) obj;
                if (fp6Var.d) {
                    fp6Var.e = true;
                    fp6Var.r = false;
                    fp6Var.f = 0.0f;
                    fp6Var.h = SystemClock.uptimeMillis();
                    fp6Var.invalidate();
                    return;
                }
                return;
            case 17:
                ((is6) obj).d();
                return;
            case 18:
                ps6 ps6Var = (ps6) obj;
                try {
                    fw3 fw3Var = new fw3();
                    fw3Var.b = ps6Var;
                    Thread thread = new Thread(fw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 19:
                ((r31) obj).f();
                return;
            case 20:
                ed7 ed7Var = (ed7) obj;
                if (ed7Var != null) {
                    ed7Var.a(null);
                    return;
                }
                return;
            case 21:
                ds7.e().k(296, 0, (TLRPC.Document) obj, 7);
                return;
            case 22:
                ((cy6) obj).n = -1;
                return;
            case 23:
                a57 a57Var = (a57) obj;
                a57Var.f();
                a57Var.e(true);
                return;
            case 24:
                final y57 y57Var = (y57) obj;
                boolean z = y57Var.K;
                boolean z2 = !z;
                rz7 rz7Var = y57Var.e;
                x57 x57Var = y57Var.b;
                if (x57Var != null && rz7Var != null) {
                    if (y57Var.N && (mvaVar = y57Var.M) != null && mvaVar.f && !z) {
                        y57Var.Q = 0;
                        return;
                    }
                    boolean g = y57Var.g();
                    if (!z) {
                        f = (-y57Var.s) - ol.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = x57Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - rz7Var.h) + y57Var.s;
                        if (computeVerticalScrollRange <= 0 && y57Var.f.K() > 0 && (i = y57Var.Q) < 3) {
                            y57Var.Q = i + 1;
                            y57Var.o(true);
                            return;
                        }
                    }
                    y57Var.Q = 0;
                    float f3 = y57Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += x57Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    mva mvaVar2 = y57Var.M;
                    if (mvaVar2 != null) {
                        mvaVar2.d();
                    }
                    y57Var.N = z2;
                    final float translationY = x57Var.getTranslationY();
                    final float f5 = y57Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        y57Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (y57Var.P && !z) {
                            y57Var.P = false;
                            x57Var.setLayoutManager(y57Var.getNeededLayoutManager());
                            y57Var.K = true;
                            y57Var.o(true);
                        }
                    } else {
                        mva mvaVar3 = new mva(new on4(translationY));
                        nva nvaVar = new nva(f4);
                        nvaVar.a(1.0f);
                        nvaVar.b(550.0f);
                        mvaVar3.m = nvaVar;
                        y57Var.M = mvaVar3;
                        final float f6 = f2;
                        mvaVar3.b(new su3() {
                            @Override
                            public final void a(mva mvaVar4, float f7, float f8) {
                                y57 y57Var2 = y57.this;
                                y57Var2.b.setTranslationY(f7);
                                y57Var2.i();
                                float f9 = translationY;
                                y57Var2.O = ol.S1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            y57Var.M.a(new a26(y57Var, z2, (byte) 2));
                        }
                        y57Var.M.a(new Object());
                        y57Var.M.h();
                    }
                    if (num != null && y57Var.getVisibility() != num.intValue()) {
                        y57Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                y57Var.Q = 0;
                return;
            case 25:
                ((t77) obj).setVisibility(8);
                return;
            case 26:
                s18 s18Var = (s18) obj;
                s18Var.z0 = true;
                s18Var.s();
                return;
            case 27:
                ((o97) ((z77) obj).T).n.f();
                return;
            case 28:
                ((w97) obj).a();
                return;
            default:
                ol.F3(((cb7) obj).l1);
                return;
        }
    }
}
