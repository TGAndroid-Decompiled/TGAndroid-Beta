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
public final class v86 implements Runnable {
    public final byte a;
    public final Object b;

    public v86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        l1b l1bVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((w86) obj).a.B0.setVisibility(8);
                return;
            case 1:
                h96 h96Var = (h96) obj;
                LaunchActivity launchActivity = h96Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    h96Var.requestLayout();
                    return;
                }
                return;
            case 2:
                qb6 qb6Var = ((ib6) obj).c;
                qb6Var.n1.presentFragment(pdb.e0(qb6Var.a1(), true));
                return;
            case 3:
                hd6 hd6Var = (hd6) obj;
                hb9 hb9Var = hd6Var.d;
                if (hb9Var != null) {
                    hd6Var.i0(hb9Var.getCurrentLink());
                    return;
                }
                return;
            case 4:
                cg6 cg6Var = (cg6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = cg6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    bg6 bg6Var = (bg6) obj2;
                    if (bg6Var.b && uptimeMillis - bg6Var.c > 5000) {
                        arrayList.remove(bg6Var);
                        cg6Var.removeView(bg6Var);
                    }
                }
                v86 v86Var = cg6Var.h;
                cg6Var.removeCallbacks(v86Var);
                if (!arrayList.isEmpty()) {
                    cg6Var.postDelayed(v86Var, 500L);
                    return;
                }
                return;
            case 5:
                wg6 wg6Var = (wg6) obj;
                ArrayList arrayList3 = wg6Var.s;
                v86 v86Var2 = wg6Var.F;
                if (v86Var2 != null) {
                    bm.r(v86Var2);
                    wg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(wg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    vg6 vg6Var = (vg6) arrayList3.get(size2);
                    ArrayList arrayList4 = vg6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            ug6 ug6Var = (ug6) obj3;
                            long j = ug6Var.g;
                            if (j <= 0 || currentTime - ug6Var.d > bn5.b(vg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new ig6(wg6Var, (byte) 0));
                wg6Var.n.O(true);
                wg6Var.t(true);
                wg6Var.l();
                return;
            case 6:
                zo8 zo8Var = ((hh6) obj).e.a;
                if (zo8Var != null) {
                    zo8Var.e();
                    return;
                }
                return;
            case 7:
                ((SurfaceTexture) obj).release();
                return;
            case 8:
                if (!((wi6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    wi6.D0().Y0();
                    return;
                }
                return;
            case 9:
                try {
                    bi9 currentListView = ((ck6) ((ak6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((sm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.I3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 11:
                vm6 vm6Var = (vm6) obj;
                fd9 fd9Var = vm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = vm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    vm6Var.E.W1(editTextBoldCursor2);
                    fd9Var.getAnimatedDrawable().J(0, false, false);
                    fd9Var.d();
                    return;
                }
                return;
            case 12:
                ((fd9) obj).d();
                return;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                cn6 cn6Var = (cn6) ((xz3) obj).b;
                double d = cn6Var.R;
                do6 do6Var = cn6Var.w;
                cn6Var.R = currentTimeMillis;
                int i5 = (int) (cn6Var.Q - (currentTimeMillis - d));
                cn6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    do6Var.setTextSize(1, 13.0f);
                    int i9 = cn6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            do6Var.setText(wi6.a0(null, null, 2131744851, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    do6Var.setText(wi6.a0(null, null, 2131752604, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                cn6Var.q();
                int i10 = cn6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    do6Var.setTextSize(1, 15.0f);
                    int i11 = cn6Var.F;
                    if (i11 == 4) {
                        do6Var.setText(wi6.M0(2131745767, null));
                    } else if (i11 == 15) {
                        do6Var.setText(wi6.M0(2131751403, null));
                    } else if (i11 != 11 && i11 != 3) {
                        do6Var.setText(bm.I2(wi6.M0(2131745768, null), true, 0.0f, 0.0f));
                    } else {
                        do6Var.setText(wi6.M0(2131745766, null));
                    }
                    int i12 = p0c.J9;
                    r1c.X(do6Var, i12, null);
                    do6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                fo6 fo6Var = ((eo6) obj).b;
                double d2 = currentTimeMillis2 - fo6Var.e0;
                fo6Var.e0 = currentTimeMillis2;
                int i13 = (int) (fo6Var.c0 - d2);
                fo6Var.c0 = i13;
                if (i13 <= 1000) {
                    fo6.n(fo6Var);
                    fo6Var.w.setVisibility(8);
                    do6 do6Var2 = fo6Var.y;
                    if (do6Var2 != null) {
                        do6Var2.setVisibility(0);
                    }
                    fo6Var.s();
                    return;
                }
                return;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                fo6 fo6Var2 = ((eo6) obj).b;
                double d3 = fo6Var2.d0;
                do6 do6Var3 = fo6Var2.w;
                fo6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (fo6Var2.b0 - (currentTimeMillis3 - d3));
                fo6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = fo6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (fo6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            do6Var3.setText(wi6.a0("ResendSmsAvailableIn", null, 2131745708, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            do6Var3.setText(wi6.a0("SmsAvailableIn", null, 2131744852, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    do6Var3.setText(wi6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                fo6Var2.t();
                int i19 = fo6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        do6Var3.setText(wi6.M0(2131745767, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        do6Var3.setText(wi6.M0(2131745765, "RequestSmsButton"));
                    } else {
                        do6Var3.setText(wi6.M0(2131745766, null));
                    }
                    int i20 = p0c.J9;
                    r1c.X(do6Var3, i20, null);
                    do6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 16:
                ((hd5) obj).run();
                return;
            case 17:
                ((tq6) obj).q();
                return;
            case 18:
                as6 as6Var = (as6) obj;
                as6Var.k = false;
                as6Var.e();
                return;
            case 19:
                et6 et6Var = (et6) obj;
                if (et6Var.d) {
                    et6Var.e = true;
                    et6Var.r = false;
                    et6Var.f = 0.0f;
                    et6Var.h = SystemClock.uptimeMillis();
                    et6Var.invalidate();
                    return;
                }
                return;
            case 20:
                ((uv6) obj).d();
                return;
            case 21:
                vv6 vv6Var = (vv6) obj;
                if (!vv6Var.a) {
                    vv6Var.a = true;
                    vv6Var.b = null;
                    vv6Var.c = null;
                    ga5 ga5Var = vv6Var.d;
                    vv6Var.d = null;
                    if (ga5Var != null) {
                        ga5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                cw6 cw6Var = (cw6) obj;
                try {
                    gx3 gx3Var = new gx3();
                    gx3Var.b = cw6Var;
                    Thread thread = new Thread(gx3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 23:
                ((z31) obj).f();
                return;
            case 24:
                ug7 ug7Var = (ug7) obj;
                if (ug7Var != null) {
                    ug7Var.a(null);
                    return;
                }
                return;
            case 25:
                xw7.e().k(301, 0, (TLRPC.Document) obj, 7);
                return;
            case 26:
                ((q17) obj).n = -1;
                return;
            case 27:
                o87 o87Var = (o87) obj;
                o87Var.f();
                o87Var.e(true);
                return;
            case 28:
                final l97 l97Var = (l97) obj;
                boolean z2 = l97Var.K;
                boolean z3 = !z2;
                x48 x48Var = l97Var.e;
                k97 k97Var = l97Var.b;
                if (k97Var != null && x48Var != null) {
                    if (l97Var.N && (l1bVar = l97Var.M) != null && l1bVar.f && !z2) {
                        l97Var.Q = 0;
                        return;
                    }
                    boolean g = l97Var.g();
                    if (!z2) {
                        f = (-l97Var.s) - bm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = k97Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - x48Var.h) + l97Var.s;
                        if (computeVerticalScrollRange <= 0 && l97Var.f.K() > 0 && (i = l97Var.Q) < 3) {
                            l97Var.Q = i + 1;
                            l97Var.o(true);
                            return;
                        }
                    }
                    l97Var.Q = 0;
                    float f3 = l97Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += k97Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    l1b l1bVar2 = l97Var.M;
                    if (l1bVar2 != null) {
                        l1bVar2.d();
                    }
                    l97Var.N = z3;
                    final float translationY = k97Var.getTranslationY();
                    final float f5 = l97Var.O;
                    if (!z2) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        l97Var.M = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (l97Var.P && !z2) {
                            l97Var.P = false;
                            k97Var.setLayoutManager(l97Var.getNeededLayoutManager());
                            l97Var.K = true;
                            l97Var.o(true);
                        }
                    } else {
                        l1b l1bVar3 = new l1b(new to4(translationY));
                        m1b m1bVar = new m1b(f4);
                        m1bVar.a(1.0f);
                        m1bVar.b(550.0f);
                        l1bVar3.m = m1bVar;
                        l97Var.M = l1bVar3;
                        final float f6 = f2;
                        l1bVar3.b(new sv3() {
                            @Override
                            public final void a(l1b l1bVar4, float f7, float f8) {
                                l97 l97Var2 = l97.this;
                                l97Var2.b.setTranslationY(f7);
                                l97Var2.i();
                                float f9 = translationY;
                                l97Var2.O = bm.V1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z2) {
                            l97Var.M.a(new f56(l97Var, z3, (byte) 2));
                        }
                        l97Var.M.a(new Object());
                        l97Var.M.h();
                    }
                    if (num != null && l97Var.getVisibility() != num.intValue()) {
                        l97Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                l97Var.Q = 0;
                return;
            default:
                ((gb7) obj).setVisibility(8);
                return;
        }
    }
}
