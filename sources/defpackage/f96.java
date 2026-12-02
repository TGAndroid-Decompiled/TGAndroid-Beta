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
public final class f96 implements Runnable {
    public final byte a;
    public final Object b;

    public f96(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        uua uuaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                g96 g96Var = (g96) obj;
                z49 z49Var = g96Var.d;
                if (z49Var != null) {
                    g96Var.i0(z49Var.getCurrentLink());
                    return;
                }
                return;
            case 1:
                DictationAsr.l0((sn3) ((un3) obj).b, false, new Object());
                return;
            case 2:
                bc6 bc6Var = (bc6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = bc6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ac6 ac6Var = (ac6) obj2;
                    if (ac6Var.b && uptimeMillis - ac6Var.c > 5000) {
                        arrayList.remove(ac6Var);
                        bc6Var.removeView(ac6Var);
                    }
                }
                f96 f96Var = bc6Var.h;
                bc6Var.removeCallbacks(f96Var);
                if (!arrayList.isEmpty()) {
                    bc6Var.postDelayed(f96Var, 500L);
                    return;
                }
                return;
            case 3:
                uc6 uc6Var = (uc6) obj;
                ArrayList arrayList3 = uc6Var.s;
                f96 f96Var2 = uc6Var.F;
                if (f96Var2 != null) {
                    gl.r(f96Var2);
                    uc6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(uc6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    tc6 tc6Var = (tc6) arrayList3.get(size2);
                    ArrayList arrayList4 = tc6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            sc6 sc6Var = (sc6) obj3;
                            long j = sc6Var.g;
                            if (j <= 0 || currentTime - sc6Var.d > dj5.b(tc6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new i13(uc6Var, (byte) 29));
                uc6Var.n.O(true);
                uc6Var.t(true);
                uc6Var.l();
                return;
            case 4:
                cj8 cj8Var = ((fd6) obj).e.a;
                if (cj8Var != null) {
                    cj8Var.e();
                    return;
                }
                return;
            case 5:
                ((SurfaceTexture) obj).release();
                return;
            case 6:
                if (!((ue6) ((zj) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ue6.D0().Y0();
                    return;
                }
                return;
            case 7:
                try {
                    ub9 currentListView = ((ag6) ((yf6) obj).p0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 8:
                EditTextBoldCursor[] editTextBoldCursorArr = ((pi6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    gl.F3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 9:
                si6 si6Var = (si6) obj;
                w69 w69Var = si6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = si6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    si6Var.E.M1(editTextBoldCursor2);
                    w69Var.getAnimatedDrawable().I(0, false, false);
                    w69Var.d();
                    return;
                }
                return;
            case 10:
                ((w69) obj).d();
                return;
            case 11:
                double currentTimeMillis = System.currentTimeMillis();
                zi6 zi6Var = (zi6) ((ey3) obj).b;
                double d = zi6Var.R;
                yj6 yj6Var = zi6Var.w;
                zi6Var.R = currentTimeMillis;
                int i5 = (int) (zi6Var.Q - (currentTimeMillis - d));
                zi6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    yj6Var.setTextSize(1, 13.0f);
                    int i9 = zi6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            yj6Var.setText(ue6.a0(null, null, 2131745011, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    yj6Var.setText(ue6.a0(null, null, 2131752602, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                zi6Var.q();
                int i10 = zi6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    yj6Var.setTextSize(1, 15.0f);
                    int i11 = zi6Var.F;
                    if (i11 == 4) {
                        yj6Var.setText(ue6.M0(2131745891, null));
                    } else if (i11 == 15) {
                        yj6Var.setText(ue6.M0(2131751404, null));
                    } else if (i11 != 11 && i11 != 3) {
                        yj6Var.setText(gl.F2(ue6.M0(2131745892, null), true, 0.0f, 0.0f));
                    } else {
                        yj6Var.setText(ue6.M0(2131745890, null));
                    }
                    int i12 = etb.P9;
                    cub.X(yj6Var, i12, null);
                    yj6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 12:
                double currentTimeMillis2 = System.currentTimeMillis();
                ak6 ak6Var = ((zj6) obj).b;
                double d2 = currentTimeMillis2 - ak6Var.e0;
                ak6Var.e0 = currentTimeMillis2;
                int i13 = (int) (ak6Var.c0 - d2);
                ak6Var.c0 = i13;
                if (i13 <= 1000) {
                    ak6.n(ak6Var);
                    ak6Var.w.setVisibility(8);
                    yj6 yj6Var2 = ak6Var.y;
                    if (yj6Var2 != null) {
                        yj6Var2.setVisibility(0);
                    }
                    ak6Var.s();
                    return;
                }
                return;
            case 13:
                double currentTimeMillis3 = System.currentTimeMillis();
                ak6 ak6Var2 = ((zj6) obj).b;
                double d3 = ak6Var2.d0;
                yj6 yj6Var3 = ak6Var2.w;
                ak6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (ak6Var2.b0 - (currentTimeMillis3 - d3));
                ak6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = ak6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (ak6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            yj6Var3.setText(ue6.a0("ResendSmsAvailableIn", null, 2131745833, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            yj6Var3.setText(ue6.a0("SmsAvailableIn", null, 2131745012, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    yj6Var3.setText(ue6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                ak6Var2.t();
                int i19 = ak6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        yj6Var3.setText(ue6.M0(2131745891, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        yj6Var3.setText(ue6.M0(2131745889, "RequestSmsButton"));
                    } else {
                        yj6Var3.setText(ue6.M0(2131745890, null));
                    }
                    int i20 = etb.P9;
                    cub.X(yj6Var3, i20, null);
                    yj6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 14:
                ((e95) obj).run();
                return;
            case 15:
                ((nm6) obj).q();
                return;
            case 16:
                pn6 pn6Var = (pn6) obj;
                pn6Var.k = false;
                pn6Var.e();
                return;
            case 17:
                mo6 mo6Var = (mo6) obj;
                if (mo6Var.d) {
                    mo6Var.e = true;
                    mo6Var.r = false;
                    mo6Var.f = 0.0f;
                    mo6Var.h = SystemClock.uptimeMillis();
                    mo6Var.invalidate();
                    return;
                }
                return;
            case 18:
                ((pr6) obj).d();
                return;
            case 19:
                wr6 wr6Var = (wr6) obj;
                try {
                    lv3 lv3Var = new lv3();
                    lv3Var.b = wr6Var;
                    Thread thread = new Thread(lv3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 20:
                ((f31) obj).f();
                return;
            case 21:
                mc7 mc7Var = (mc7) obj;
                if (mc7Var != null) {
                    mc7Var.a(null);
                    return;
                }
                return;
            case 22:
                or7.e().k(296, 0, (TLRPC.Document) obj, 7);
                return;
            case 23:
                ((kx6) obj).n = -1;
                return;
            case 24:
                h47 h47Var = (h47) obj;
                h47Var.f();
                h47Var.e(true);
                return;
            case 25:
                final f57 f57Var = (f57) obj;
                boolean z = f57Var.K;
                boolean z2 = !z;
                cz7 cz7Var = f57Var.e;
                e57 e57Var = f57Var.b;
                if (e57Var != null && cz7Var != null) {
                    if (f57Var.N && (uuaVar = f57Var.M) != null && uuaVar.f && !z) {
                        f57Var.Q = 0;
                        return;
                    }
                    boolean g = f57Var.g();
                    if (!z) {
                        f = (-f57Var.s) - gl.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = e57Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - cz7Var.h) + f57Var.s;
                        if (computeVerticalScrollRange <= 0 && f57Var.f.K() > 0 && (i = f57Var.Q) < 3) {
                            f57Var.Q = i + 1;
                            f57Var.o(true);
                            return;
                        }
                    }
                    f57Var.Q = 0;
                    float f3 = f57Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += e57Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    uua uuaVar2 = f57Var.M;
                    if (uuaVar2 != null) {
                        uuaVar2.d();
                    }
                    f57Var.N = z2;
                    final float translationY = e57Var.getTranslationY();
                    final float f5 = f57Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        f57Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (f57Var.P && !z) {
                            f57Var.P = false;
                            e57Var.setLayoutManager(f57Var.getNeededLayoutManager());
                            f57Var.K = true;
                            f57Var.o(true);
                        }
                    } else {
                        uua uuaVar3 = new uua(new vm4(translationY));
                        vua vuaVar = new vua(f4);
                        vuaVar.a(1.0f);
                        vuaVar.b(550.0f);
                        uuaVar3.m = vuaVar;
                        f57Var.M = uuaVar3;
                        final float f6 = f2;
                        uuaVar3.b(new yt3() {
                            @Override
                            public final void a(uua uuaVar4, float f7, float f8) {
                                f57 f57Var2 = f57.this;
                                f57Var2.b.setTranslationY(f7);
                                f57Var2.i();
                                float f9 = translationY;
                                f57Var2.O = gl.S1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            f57Var.M.a(new g16(f57Var, z2, (byte) 2));
                        }
                        f57Var.M.a(new Object());
                        f57Var.M.h();
                    }
                    if (num != null && f57Var.getVisibility() != num.intValue()) {
                        f57Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                f57Var.Q = 0;
                return;
            case 26:
                ((a77) obj).setVisibility(8);
                return;
            case 27:
                d18 d18Var = (d18) obj;
                d18Var.z0 = true;
                d18Var.s();
                return;
            case 28:
                ((v87) ((g77) obj).T).n.f();
                return;
            default:
                ((d97) obj).a();
                return;
        }
    }
}
