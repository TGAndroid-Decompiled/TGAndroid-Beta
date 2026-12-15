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
public final class d86 implements Runnable {
    public final byte a;
    public final Object b;

    public d86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        jza jzaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e86) obj).a.B0.setVisibility(8);
                return;
            case 1:
                p86 p86Var = (p86) obj;
                LaunchActivity launchActivity = p86Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    p86Var.requestLayout();
                    return;
                }
                return;
            case 2:
                za6 za6Var = ((ra6) obj).c;
                za6Var.n1.presentFragment(pbb.f0(za6Var.Z0(), true));
                return;
            case 3:
                qc6 qc6Var = (qc6) obj;
                g99 g99Var = qc6Var.d;
                if (g99Var != null) {
                    qc6Var.j0(g99Var.getCurrentLink());
                    return;
                }
                return;
            case 4:
                DictationAsr.z0((hp3) ((jp3) obj).b, false, new Object());
                return;
            case 5:
                lf6 lf6Var = (lf6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = lf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    kf6 kf6Var = (kf6) obj2;
                    if (kf6Var.b && uptimeMillis - kf6Var.c > 5000) {
                        arrayList.remove(kf6Var);
                        lf6Var.removeView(kf6Var);
                    }
                }
                d86 d86Var = lf6Var.h;
                lf6Var.removeCallbacks(d86Var);
                if (!arrayList.isEmpty()) {
                    lf6Var.postDelayed(d86Var, 500L);
                    return;
                }
                return;
            case 6:
                fg6 fg6Var = (fg6) obj;
                ArrayList arrayList3 = fg6Var.s;
                d86 d86Var2 = fg6Var.F;
                if (d86Var2 != null) {
                    bm.r(d86Var2);
                    fg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(fg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    eg6 eg6Var = (eg6) arrayList3.get(size2);
                    ArrayList arrayList4 = eg6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            dg6 dg6Var = (dg6) obj3;
                            long j = dg6Var.g;
                            if (j <= 0 || currentTime - dg6Var.d > lm5.b(eg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new rf6(fg6Var, (byte) 0));
                fg6Var.n.O(true);
                fg6Var.t(true);
                fg6Var.l();
                return;
            case 7:
                dn8 dn8Var = ((qg6) obj).e.a;
                if (dn8Var != null) {
                    dn8Var.e();
                    return;
                }
                return;
            case 8:
                ((SurfaceTexture) obj).release();
                return;
            case 9:
                if (!((fi6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    fi6.D0().Y0();
                    return;
                }
                return;
            case 10:
                try {
                    ag9 currentListView = ((lj6) ((jj6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 11:
                EditTextBoldCursor[] editTextBoldCursorArr = ((am6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 12:
                dm6 dm6Var = (dm6) obj;
                db9 db9Var = dm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = dm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    dm6Var.E.O1(editTextBoldCursor2);
                    db9Var.getAnimatedDrawable().J(0, false, false);
                    db9Var.d();
                    return;
                }
                return;
            case 13:
                ((db9) obj).d();
                return;
            case 14:
                double currentTimeMillis = System.currentTimeMillis();
                km6 km6Var = (km6) ((uz3) obj).b;
                double d = km6Var.R;
                kn6 kn6Var = km6Var.w;
                km6Var.R = currentTimeMillis;
                int i5 = (int) (km6Var.Q - (currentTimeMillis - d));
                km6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    kn6Var.setTextSize(1, 13.0f);
                    int i9 = km6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            kn6Var.setText(fi6.a0(null, null, 2131744930, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    kn6Var.setText(fi6.a0(null, null, 2131752604, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                km6Var.q();
                int i10 = km6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    kn6Var.setTextSize(1, 15.0f);
                    int i11 = km6Var.F;
                    if (i11 == 4) {
                        kn6Var.setText(fi6.M0(2131745817, null));
                    } else if (i11 == 15) {
                        kn6Var.setText(fi6.M0(2131751406, null));
                    } else if (i11 != 11 && i11 != 3) {
                        kn6Var.setText(bm.H2(fi6.M0(2131745818, null), true, 0.0f, 0.0f));
                    } else {
                        kn6Var.setText(fi6.M0(2131745816, null));
                    }
                    int i12 = vxb.J9;
                    xyb.X(kn6Var, i12, null);
                    kn6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 15:
                double currentTimeMillis2 = System.currentTimeMillis();
                mn6 mn6Var = ((ln6) obj).b;
                double d2 = currentTimeMillis2 - mn6Var.e0;
                mn6Var.e0 = currentTimeMillis2;
                int i13 = (int) (mn6Var.c0 - d2);
                mn6Var.c0 = i13;
                if (i13 <= 1000) {
                    mn6.n(mn6Var);
                    mn6Var.w.setVisibility(8);
                    kn6 kn6Var2 = mn6Var.y;
                    if (kn6Var2 != null) {
                        kn6Var2.setVisibility(0);
                    }
                    mn6Var.s();
                    return;
                }
                return;
            case 16:
                double currentTimeMillis3 = System.currentTimeMillis();
                mn6 mn6Var2 = ((ln6) obj).b;
                double d3 = mn6Var2.d0;
                kn6 kn6Var3 = mn6Var2.w;
                mn6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (mn6Var2.b0 - (currentTimeMillis3 - d3));
                mn6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = mn6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (mn6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            kn6Var3.setText(fi6.a0("ResendSmsAvailableIn", null, 2131745758, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            kn6Var3.setText(fi6.a0("SmsAvailableIn", null, 2131744931, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    kn6Var3.setText(fi6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                mn6Var2.t();
                int i19 = mn6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        kn6Var3.setText(fi6.M0(2131745817, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        kn6Var3.setText(fi6.M0(2131745815, "RequestSmsButton"));
                    } else {
                        kn6Var3.setText(fi6.M0(2131745816, null));
                    }
                    int i20 = vxb.J9;
                    xyb.X(kn6Var3, i20, null);
                    kn6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 17:
                ((eb5) obj).run();
                return;
            case 18:
                ((yp6) obj).q();
                return;
            case 19:
                ar6 ar6Var = (ar6) obj;
                ar6Var.k = false;
                ar6Var.e();
                return;
            case 20:
                xr6 xr6Var = (xr6) obj;
                if (xr6Var.d) {
                    xr6Var.e = true;
                    xr6Var.r = false;
                    xr6Var.f = 0.0f;
                    xr6Var.h = SystemClock.uptimeMillis();
                    xr6Var.invalidate();
                    return;
                }
                return;
            case 21:
                ((ou6) obj).d();
                return;
            case 22:
                vu6 vu6Var = (vu6) obj;
                try {
                    bx3 bx3Var = new bx3();
                    bx3Var.b = vu6Var;
                    Thread thread = new Thread(bx3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 23:
                ((c41) obj).f();
                return;
            case 24:
                lf7 lf7Var = (lf7) obj;
                if (lf7Var != null) {
                    lf7Var.a(null);
                    return;
                }
                return;
            case 25:
                ov7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 26:
                ((i07) obj).n = -1;
                return;
            case 27:
                f77 f77Var = (f77) obj;
                f77Var.f();
                f77Var.e(true);
                return;
            case 28:
                final d87 d87Var = (d87) obj;
                boolean z2 = d87Var.K;
                boolean z3 = !z2;
                b38 b38Var = d87Var.e;
                c87 c87Var = d87Var.b;
                if (c87Var != null && b38Var != null) {
                    if (d87Var.N && (jzaVar = d87Var.M) != null && jzaVar.f && !z2) {
                        d87Var.Q = 0;
                        return;
                    }
                    boolean g = d87Var.g();
                    if (!z2) {
                        f = (-d87Var.s) - bm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = c87Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - b38Var.h) + d87Var.s;
                        if (computeVerticalScrollRange <= 0 && d87Var.f.K() > 0 && (i = d87Var.Q) < 3) {
                            d87Var.Q = i + 1;
                            d87Var.o(true);
                            return;
                        }
                    }
                    d87Var.Q = 0;
                    float f3 = d87Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += c87Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    jza jzaVar2 = d87Var.M;
                    if (jzaVar2 != null) {
                        jzaVar2.d();
                    }
                    d87Var.N = z3;
                    final float translationY = c87Var.getTranslationY();
                    final float f5 = d87Var.O;
                    if (!z2) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        d87Var.M = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (d87Var.P && !z2) {
                            d87Var.P = false;
                            c87Var.setLayoutManager(d87Var.getNeededLayoutManager());
                            d87Var.K = true;
                            d87Var.o(true);
                        }
                    } else {
                        jza jzaVar3 = new jza(new so4(translationY));
                        kza kzaVar = new kza(f4);
                        kzaVar.a(1.0f);
                        kzaVar.b(550.0f);
                        jzaVar3.m = kzaVar;
                        d87Var.M = jzaVar3;
                        final float f6 = f2;
                        jzaVar3.b(new ov3() {
                            @Override
                            public final void a(jza jzaVar4, float f7, float f8) {
                                d87 d87Var2 = d87.this;
                                d87Var2.b.setTranslationY(f7);
                                d87Var2.i();
                                float f9 = translationY;
                                d87Var2.O = bm.U1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z2) {
                            d87Var.M.a(new p46(d87Var, z3, (byte) 2));
                        }
                        d87Var.M.a(new Object());
                        d87Var.M.h();
                    }
                    if (num != null && d87Var.getVisibility() != num.intValue()) {
                        d87Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                d87Var.Q = 0;
                return;
            default:
                ((y97) obj).setVisibility(8);
                return;
        }
    }
}
