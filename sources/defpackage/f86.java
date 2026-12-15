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
public final class f86 implements Runnable {
    public final byte a;
    public final Object b;

    public f86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        mza mzaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g86) obj).a.B0.setVisibility(8);
                return;
            case 1:
                r86 r86Var = (r86) obj;
                LaunchActivity launchActivity = r86Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    r86Var.requestLayout();
                    return;
                }
                return;
            case 2:
                bb6 bb6Var = ((ta6) obj).c;
                bb6Var.n1.presentFragment(sbb.f0(bb6Var.Z0(), true));
                return;
            case 3:
                sc6 sc6Var = (sc6) obj;
                j99 j99Var = sc6Var.d;
                if (j99Var != null) {
                    sc6Var.j0(j99Var.getCurrentLink());
                    return;
                }
                return;
            case 4:
                nf6 nf6Var = (nf6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = nf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    mf6 mf6Var = (mf6) obj2;
                    if (mf6Var.b && uptimeMillis - mf6Var.c > 5000) {
                        arrayList.remove(mf6Var);
                        nf6Var.removeView(mf6Var);
                    }
                }
                f86 f86Var = nf6Var.h;
                nf6Var.removeCallbacks(f86Var);
                if (!arrayList.isEmpty()) {
                    nf6Var.postDelayed(f86Var, 500L);
                    return;
                }
                return;
            case 5:
                hg6 hg6Var = (hg6) obj;
                ArrayList arrayList3 = hg6Var.s;
                f86 f86Var2 = hg6Var.F;
                if (f86Var2 != null) {
                    bm.r(f86Var2);
                    hg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(hg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    gg6 gg6Var = (gg6) arrayList3.get(size2);
                    ArrayList arrayList4 = gg6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            fg6 fg6Var = (fg6) obj3;
                            long j = fg6Var.g;
                            if (j <= 0 || currentTime - fg6Var.d > nm5.b(gg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new tf6(hg6Var, (byte) 0));
                hg6Var.n.O(true);
                hg6Var.t(true);
                hg6Var.l();
                return;
            case 6:
                gn8 gn8Var = ((sg6) obj).e.a;
                if (gn8Var != null) {
                    gn8Var.e();
                    return;
                }
                return;
            case 7:
                ((SurfaceTexture) obj).release();
                return;
            case 8:
                if (!((hi6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    hi6.D0().Y0();
                    return;
                }
                return;
            case 9:
                try {
                    dg9 currentListView = ((nj6) ((lj6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((cm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 11:
                fm6 fm6Var = (fm6) obj;
                gb9 gb9Var = fm6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = fm6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    fm6Var.E.O1(editTextBoldCursor2);
                    gb9Var.getAnimatedDrawable().J(0, false, false);
                    gb9Var.d();
                    return;
                }
                return;
            case 12:
                ((gb9) obj).d();
                return;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                mm6 mm6Var = (mm6) ((wz3) obj).b;
                double d = mm6Var.R;
                mn6 mn6Var = mm6Var.w;
                mm6Var.R = currentTimeMillis;
                int i5 = (int) (mm6Var.Q - (currentTimeMillis - d));
                mm6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    mn6Var.setTextSize(1, 13.0f);
                    int i9 = mm6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            mn6Var.setText(hi6.a0(null, null, 2131744930, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    mn6Var.setText(hi6.a0(null, null, 2131752604, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                mm6Var.q();
                int i10 = mm6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    mn6Var.setTextSize(1, 15.0f);
                    int i11 = mm6Var.F;
                    if (i11 == 4) {
                        mn6Var.setText(hi6.M0(2131745817, null));
                    } else if (i11 == 15) {
                        mn6Var.setText(hi6.M0(2131751406, null));
                    } else if (i11 != 11 && i11 != 3) {
                        mn6Var.setText(bm.H2(hi6.M0(2131745818, null), true, 0.0f, 0.0f));
                    } else {
                        mn6Var.setText(hi6.M0(2131745816, null));
                    }
                    int i12 = cyb.J9;
                    ezb.X(mn6Var, i12, null);
                    mn6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                on6 on6Var = ((nn6) obj).b;
                double d2 = currentTimeMillis2 - on6Var.e0;
                on6Var.e0 = currentTimeMillis2;
                int i13 = (int) (on6Var.c0 - d2);
                on6Var.c0 = i13;
                if (i13 <= 1000) {
                    on6.n(on6Var);
                    on6Var.w.setVisibility(8);
                    mn6 mn6Var2 = on6Var.y;
                    if (mn6Var2 != null) {
                        mn6Var2.setVisibility(0);
                    }
                    on6Var.s();
                    return;
                }
                return;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                on6 on6Var2 = ((nn6) obj).b;
                double d3 = on6Var2.d0;
                mn6 mn6Var3 = on6Var2.w;
                on6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (on6Var2.b0 - (currentTimeMillis3 - d3));
                on6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = on6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (on6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            mn6Var3.setText(hi6.a0("ResendSmsAvailableIn", null, 2131745758, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            mn6Var3.setText(hi6.a0("SmsAvailableIn", null, 2131744931, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    mn6Var3.setText(hi6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                on6Var2.t();
                int i19 = on6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        mn6Var3.setText(hi6.M0(2131745817, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        mn6Var3.setText(hi6.M0(2131745815, "RequestSmsButton"));
                    } else {
                        mn6Var3.setText(hi6.M0(2131745816, null));
                    }
                    int i20 = cyb.J9;
                    ezb.X(mn6Var3, i20, null);
                    mn6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 16:
                ((gb5) obj).run();
                return;
            case 17:
                ((aq6) obj).q();
                return;
            case 18:
                cr6 cr6Var = (cr6) obj;
                cr6Var.k = false;
                cr6Var.e();
                return;
            case 19:
                zr6 zr6Var = (zr6) obj;
                if (zr6Var.d) {
                    zr6Var.e = true;
                    zr6Var.r = false;
                    zr6Var.f = 0.0f;
                    zr6Var.h = SystemClock.uptimeMillis();
                    zr6Var.invalidate();
                    return;
                }
                return;
            case 20:
                ((qu6) obj).d();
                return;
            case 21:
                ru6 ru6Var = (ru6) obj;
                if (!ru6Var.a) {
                    ru6Var.a = true;
                    ru6Var.b = null;
                    ru6Var.c = null;
                    vc5 vc5Var = ru6Var.d;
                    ru6Var.d = null;
                    if (vc5Var != null) {
                        vc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                yu6 yu6Var = (yu6) obj;
                try {
                    dx3 dx3Var = new dx3();
                    dx3Var.b = yu6Var;
                    Thread thread = new Thread(dx3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 23:
                ((c41) obj).f();
                return;
            case 24:
                of7 of7Var = (of7) obj;
                if (of7Var != null) {
                    of7Var.a(null);
                    return;
                }
                return;
            case 25:
                rv7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 26:
                ((l07) obj).n = -1;
                return;
            case 27:
                i77 i77Var = (i77) obj;
                i77Var.f();
                i77Var.e(true);
                return;
            case 28:
                final g87 g87Var = (g87) obj;
                boolean z2 = g87Var.K;
                boolean z3 = !z2;
                f38 f38Var = g87Var.e;
                f87 f87Var = g87Var.b;
                if (f87Var != null && f38Var != null) {
                    if (g87Var.N && (mzaVar = g87Var.M) != null && mzaVar.f && !z2) {
                        g87Var.Q = 0;
                        return;
                    }
                    boolean g = g87Var.g();
                    if (!z2) {
                        f = (-g87Var.s) - bm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = f87Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - f38Var.h) + g87Var.s;
                        if (computeVerticalScrollRange <= 0 && g87Var.f.K() > 0 && (i = g87Var.Q) < 3) {
                            g87Var.Q = i + 1;
                            g87Var.o(true);
                            return;
                        }
                    }
                    g87Var.Q = 0;
                    float f3 = g87Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += f87Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    mza mzaVar2 = g87Var.M;
                    if (mzaVar2 != null) {
                        mzaVar2.d();
                    }
                    g87Var.N = z3;
                    final float translationY = f87Var.getTranslationY();
                    final float f5 = g87Var.O;
                    if (!z2) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        g87Var.M = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (g87Var.P && !z2) {
                            g87Var.P = false;
                            f87Var.setLayoutManager(g87Var.getNeededLayoutManager());
                            g87Var.K = true;
                            g87Var.o(true);
                        }
                    } else {
                        mza mzaVar3 = new mza(new uo4(translationY));
                        nza nzaVar = new nza(f4);
                        nzaVar.a(1.0f);
                        nzaVar.b(550.0f);
                        mzaVar3.m = nzaVar;
                        g87Var.M = mzaVar3;
                        final float f6 = f2;
                        mzaVar3.b(new qv3() {
                            @Override
                            public final void a(mza mzaVar4, float f7, float f8) {
                                g87 g87Var2 = g87.this;
                                g87Var2.b.setTranslationY(f7);
                                g87Var2.i();
                                float f9 = translationY;
                                g87Var2.O = bm.U1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z2) {
                            g87Var.M.a(new r46(g87Var, z3, (byte) 2));
                        }
                        g87Var.M.a(new Object());
                        g87Var.M.h();
                    }
                    if (num != null && g87Var.getVisibility() != num.intValue()) {
                        g87Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                g87Var.Q = 0;
                return;
            default:
                ((ba7) obj).setVisibility(8);
                return;
        }
    }
}
