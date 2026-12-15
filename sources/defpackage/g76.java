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
public final class g76 implements Runnable {
    public final byte a;
    public final Object b;

    public g76(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        final float f2;
        pza pzaVar;
        byte b = this.a;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u11) obj).b();
                return;
            case 1:
                ((j86) obj).a.B0.setVisibility(8);
                return;
            case 2:
                u86 u86Var = (u86) obj;
                LaunchActivity launchActivity = u86Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.F();
                if (z != launchActivity.N0) {
                    u86Var.requestLayout();
                    return;
                }
                return;
            case 3:
                eb6 eb6Var = ((wa6) obj).c;
                eb6Var.n1.presentFragment(vbb.f0(eb6Var.Z0(), true));
                return;
            case 4:
                vc6 vc6Var = (vc6) obj;
                m99 m99Var = vc6Var.d;
                if (m99Var != null) {
                    vc6Var.j0(m99Var.getCurrentLink());
                    return;
                }
                return;
            case 5:
                qf6 qf6Var = (qf6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = qf6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    pf6 pf6Var = (pf6) obj2;
                    if (pf6Var.b && uptimeMillis - pf6Var.c > 5000) {
                        arrayList.remove(pf6Var);
                        qf6Var.removeView(pf6Var);
                    }
                }
                g76 g76Var = qf6Var.h;
                qf6Var.removeCallbacks(g76Var);
                if (!arrayList.isEmpty()) {
                    qf6Var.postDelayed(g76Var, 500L);
                    return;
                }
                return;
            case 6:
                kg6 kg6Var = (kg6) obj;
                ArrayList arrayList3 = kg6Var.s;
                g76 g76Var2 = kg6Var.F;
                if (g76Var2 != null) {
                    bm.r(g76Var2);
                    kg6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(kg6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    jg6 jg6Var = (jg6) arrayList3.get(size2);
                    ArrayList arrayList4 = jg6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            ig6 ig6Var = (ig6) obj3;
                            long j = ig6Var.g;
                            if (j <= 0 || currentTime - ig6Var.d > qm5.b(jg6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new wf6(kg6Var, (byte) 0));
                kg6Var.n.O(true);
                kg6Var.t(true);
                kg6Var.l();
                return;
            case 7:
                jn8 jn8Var = ((vg6) obj).e.a;
                if (jn8Var != null) {
                    jn8Var.e();
                    return;
                }
                return;
            case 8:
                ((SurfaceTexture) obj).release();
                return;
            case 9:
                if (!((ki6) ((uk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ki6.D0().Y0();
                    return;
                }
                return;
            case 10:
                try {
                    gg9 currentListView = ((qj6) ((oj6) obj).a0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 11:
                EditTextBoldCursor[] editTextBoldCursorArr = ((fm6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 12:
                im6 im6Var = (im6) obj;
                jb9 jb9Var = im6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = im6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    im6Var.E.O1(editTextBoldCursor2);
                    jb9Var.getAnimatedDrawable().J(0, false, false);
                    jb9Var.d();
                    return;
                }
                return;
            case 13:
                ((jb9) obj).d();
                return;
            case 14:
                double currentTimeMillis = System.currentTimeMillis();
                pm6 pm6Var = (pm6) ((xz3) obj).b;
                double d = pm6Var.R;
                pn6 pn6Var = pm6Var.w;
                pm6Var.R = currentTimeMillis;
                int i5 = (int) (pm6Var.Q - (currentTimeMillis - d));
                pm6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    pn6Var.setTextSize(1, 13.0f);
                    int i9 = pm6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            pn6Var.setText(ki6.a0(null, null, 2131744930, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    pn6Var.setText(ki6.a0(null, null, 2131752604, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                pm6Var.q();
                int i10 = pm6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    pn6Var.setTextSize(1, 15.0f);
                    int i11 = pm6Var.F;
                    if (i11 == 4) {
                        pn6Var.setText(ki6.M0(2131745817, null));
                    } else if (i11 == 15) {
                        pn6Var.setText(ki6.M0(2131751406, null));
                    } else if (i11 != 11 && i11 != 3) {
                        pn6Var.setText(bm.H2(ki6.M0(2131745818, null), true, 0.0f, 0.0f));
                    } else {
                        pn6Var.setText(ki6.M0(2131745816, null));
                    }
                    int i12 = gyb.J9;
                    izb.X(pn6Var, i12, null);
                    pn6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 15:
                double currentTimeMillis2 = System.currentTimeMillis();
                rn6 rn6Var = ((qn6) obj).b;
                double d2 = currentTimeMillis2 - rn6Var.e0;
                rn6Var.e0 = currentTimeMillis2;
                int i13 = (int) (rn6Var.c0 - d2);
                rn6Var.c0 = i13;
                if (i13 <= 1000) {
                    rn6.n(rn6Var);
                    rn6Var.w.setVisibility(8);
                    pn6 pn6Var2 = rn6Var.y;
                    if (pn6Var2 != null) {
                        pn6Var2.setVisibility(0);
                    }
                    rn6Var.s();
                    return;
                }
                return;
            case 16:
                double currentTimeMillis3 = System.currentTimeMillis();
                rn6 rn6Var2 = ((qn6) obj).b;
                double d3 = rn6Var2.d0;
                pn6 pn6Var3 = rn6Var2.w;
                rn6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (rn6Var2.b0 - (currentTimeMillis3 - d3));
                rn6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = rn6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (rn6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            pn6Var3.setText(ki6.a0("ResendSmsAvailableIn", null, 2131745758, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            pn6Var3.setText(ki6.a0("SmsAvailableIn", null, 2131744931, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    pn6Var3.setText(ki6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                rn6Var2.t();
                int i19 = rn6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        pn6Var3.setText(ki6.M0(2131745817, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        pn6Var3.setText(ki6.M0(2131745815, "RequestSmsButton"));
                    } else {
                        pn6Var3.setText(ki6.M0(2131745816, null));
                    }
                    int i20 = gyb.J9;
                    izb.X(pn6Var3, i20, null);
                    pn6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 17:
                ((kb5) obj).run();
                return;
            case 18:
                ((dq6) obj).q();
                return;
            case 19:
                fr6 fr6Var = (fr6) obj;
                fr6Var.k = false;
                fr6Var.e();
                return;
            case 20:
                cs6 cs6Var = (cs6) obj;
                if (cs6Var.d) {
                    cs6Var.e = true;
                    cs6Var.r = false;
                    cs6Var.f = 0.0f;
                    cs6Var.h = SystemClock.uptimeMillis();
                    cs6Var.invalidate();
                    return;
                }
                return;
            case 21:
                ((tu6) obj).d();
                return;
            case 22:
                uu6 uu6Var = (uu6) obj;
                if (!uu6Var.a) {
                    uu6Var.a = true;
                    uu6Var.b = null;
                    uu6Var.c = null;
                    yc5 yc5Var = uu6Var.d;
                    uu6Var.d = null;
                    if (yc5Var != null) {
                        yc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                bv6 bv6Var = (bv6) obj;
                try {
                    ex3 ex3Var = new ex3();
                    ex3Var.b = bv6Var;
                    Thread thread = new Thread(ex3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 24:
                ((c41) obj).f();
                return;
            case 25:
                rf7 rf7Var = (rf7) obj;
                if (rf7Var != null) {
                    rf7Var.a(null);
                    return;
                }
                return;
            case 26:
                uv7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 27:
                ((o07) obj).n = -1;
                return;
            case 28:
                l77 l77Var = (l77) obj;
                l77Var.f();
                l77Var.e(true);
                return;
            default:
                final j87 j87Var = (j87) obj;
                boolean z2 = j87Var.K;
                boolean z3 = !z2;
                j38 j38Var = j87Var.e;
                i87 i87Var = j87Var.b;
                if (i87Var != null && j38Var != null) {
                    if (j87Var.N && (pzaVar = j87Var.M) != null && pzaVar.f && !z2) {
                        j87Var.Q = 0;
                        return;
                    }
                    boolean g = j87Var.g();
                    if (!z2) {
                        f = (-j87Var.s) - bm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = i87Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - j38Var.h) + j87Var.s;
                        if (computeVerticalScrollRange <= 0 && j87Var.f.K() > 0 && (i = j87Var.Q) < 3) {
                            j87Var.Q = i + 1;
                            j87Var.o(true);
                            return;
                        }
                    }
                    j87Var.Q = 0;
                    float f3 = j87Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += i87Var.computeVerticalScrollOffset();
                    }
                    pza pzaVar2 = j87Var.M;
                    if (pzaVar2 != null) {
                        pzaVar2.d();
                    }
                    j87Var.N = z3;
                    final float translationY = i87Var.getTranslationY();
                    final float f4 = j87Var.O;
                    if (!z2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    if (translationY == max) {
                        j87Var.M = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (j87Var.P && !z2) {
                            j87Var.P = false;
                            i87Var.setLayoutManager(j87Var.getNeededLayoutManager());
                            j87Var.K = true;
                            j87Var.o(true);
                        }
                    } else {
                        pza pzaVar3 = new pza(new vo4(translationY));
                        qza qzaVar = new qza(max);
                        qzaVar.a(1.0f);
                        qzaVar.b(550.0f);
                        pzaVar3.m = qzaVar;
                        j87Var.M = pzaVar3;
                        final float f5 = max;
                        pzaVar3.b(new rv3() {
                            @Override
                            public final void a(pza pzaVar4, float f6, float f7) {
                                j87 j87Var2 = j87.this;
                                j87Var2.b.setTranslationY(f6);
                                j87Var2.i();
                                float f8 = translationY;
                                j87Var2.O = bm.U1(f4, f2, (f6 - f8) / (f5 - f8));
                            }
                        });
                        if (!z2) {
                            j87Var.M.a(new u46(j87Var, z3, (byte) 2));
                        }
                        j87Var.M.a(new Object());
                        j87Var.M.h();
                    }
                    if (num != null && j87Var.getVisibility() != num.intValue()) {
                        j87Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                j87Var.Q = 0;
                return;
        }
    }
}
