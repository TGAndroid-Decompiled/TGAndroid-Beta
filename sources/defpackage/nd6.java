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
public final class nd6 implements Runnable {
    public final byte a;
    public final Object b;

    public nd6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        j7b j7bVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((od6) obj).a.E0.setVisibility(8);
                return;
            case 1:
                zd6 zd6Var = (zd6) obj;
                LaunchActivity launchActivity = zd6Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    zd6Var.requestLayout();
                    return;
                }
                return;
            case 2:
                ig6 ig6Var = ((ag6) obj).c;
                ig6Var.q1.presentFragment(njb.l0(ig6Var.Z0(), true));
                return;
            case 3:
                zh6 zh6Var = (zh6) obj;
                hg9 hg9Var = zh6Var.d;
                if (hg9Var != null) {
                    zh6Var.p0(hg9Var.getCurrentLink());
                    return;
                }
                return;
            case 4:
                uk6 uk6Var = (uk6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = uk6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    tk6 tk6Var = (tk6) obj2;
                    if (tk6Var.b && uptimeMillis - tk6Var.c > 5000) {
                        arrayList.remove(tk6Var);
                        uk6Var.removeView(tk6Var);
                    }
                }
                nd6 nd6Var = uk6Var.h;
                uk6Var.removeCallbacks(nd6Var);
                if (!arrayList.isEmpty()) {
                    uk6Var.postDelayed(nd6Var, 500L);
                    return;
                }
                return;
            case 5:
                ol6 ol6Var = (ol6) obj;
                ArrayList arrayList3 = ol6Var.s;
                nd6 nd6Var2 = ol6Var.I;
                if (nd6Var2 != null) {
                    cm.r(nd6Var2);
                    ol6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(ol6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    nl6 nl6Var = (nl6) arrayList3.get(size2);
                    ArrayList arrayList4 = nl6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            ml6 ml6Var = (ml6) obj3;
                            long j = ml6Var.g;
                            if (j <= 0 || currentTime - ml6Var.d > ir5.b(nl6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new al6(ol6Var, (byte) 0));
                ol6Var.n.O(true);
                ol6Var.t(true);
                ol6Var.l();
                return;
            case 6:
                zt8 zt8Var = ((zl6) obj).e.a;
                if (zt8Var != null) {
                    zt8Var.e();
                    return;
                }
                return;
            case 7:
                ((SurfaceTexture) obj).release();
                return;
            case 8:
                if (!((on6) ((vk) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    on6.D0().Y0();
                    return;
                }
                return;
            case 9:
                try {
                    bn9 currentListView = ((vo6) ((to6) obj).d0).U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 10:
                EditTextBoldCursor[] editTextBoldCursorArr = ((kr6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cm.H3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 11:
                nr6 nr6Var = (nr6) obj;
                ei9 ei9Var = nr6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = nr6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    nr6Var.H.V1(editTextBoldCursor2);
                    ei9Var.getAnimatedDrawable().J(0, false, false);
                    ei9Var.d();
                    return;
                }
                return;
            case 12:
                ((ei9) obj).d();
                return;
            case 13:
                double currentTimeMillis = System.currentTimeMillis();
                ur6 ur6Var = (ur6) ((r24) obj).b;
                double d = ur6Var.U;
                ws6 ws6Var = ur6Var.w;
                ur6Var.U = currentTimeMillis;
                int i5 = (int) (ur6Var.T - (currentTimeMillis - d));
                ur6Var.T = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    ws6Var.setTextSize(1, 13.0f);
                    int i9 = ur6Var.I;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            ws6Var.setText(on6.a0(null, null, 2131744894, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    ws6Var.setText(on6.a0(null, null, 2131752604, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                ur6Var.q();
                int i10 = ur6Var.I;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    ws6Var.setTextSize(1, 15.0f);
                    int i11 = ur6Var.I;
                    if (i11 == 4) {
                        ws6Var.setText(on6.M0(2131745781, null));
                    } else if (i11 == 15) {
                        ws6Var.setText(on6.M0(2131751406, null));
                    } else if (i11 != 11 && i11 != 3) {
                        ws6Var.setText(cm.H2(on6.M0(2131745782, null), true, 0.0f, 0.0f));
                    } else {
                        ws6Var.setText(on6.M0(2131745780, null));
                    }
                    int i12 = j6c.J9;
                    m7c.X(ws6Var, i12, null);
                    ws6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 14:
                double currentTimeMillis2 = System.currentTimeMillis();
                ys6 ys6Var = ((xs6) obj).b;
                double d2 = currentTimeMillis2 - ys6Var.h0;
                ys6Var.h0 = currentTimeMillis2;
                int i13 = (int) (ys6Var.f0 - d2);
                ys6Var.f0 = i13;
                if (i13 <= 1000) {
                    ys6.n(ys6Var);
                    ys6Var.w.setVisibility(8);
                    ws6 ws6Var2 = ys6Var.y;
                    if (ws6Var2 != null) {
                        ws6Var2.setVisibility(0);
                    }
                    ys6Var.s();
                    return;
                }
                return;
            case 15:
                double currentTimeMillis3 = System.currentTimeMillis();
                ys6 ys6Var2 = ((xs6) obj).b;
                double d3 = ys6Var2.g0;
                ws6 ws6Var3 = ys6Var2.w;
                ys6Var2.g0 = currentTimeMillis3;
                int i14 = (int) (ys6Var2.e0 - (currentTimeMillis3 - d3));
                ys6Var2.e0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = ys6Var2.m0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (ys6Var2.l0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            ws6Var3.setText(on6.a0("ResendSmsAvailableIn", null, 2131745722, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            ws6Var3.setText(on6.a0("SmsAvailableIn", null, 2131744895, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    ws6Var3.setText(on6.a0("CallAvailableIn", null, 2131752605, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                ys6Var2.t();
                int i19 = ys6Var2.m0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        ws6Var3.setText(on6.M0(2131745781, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        ws6Var3.setText(on6.M0(2131745779, "RequestSmsButton"));
                    } else {
                        ws6Var3.setText(on6.M0(2131745780, null));
                    }
                    int i20 = j6c.J9;
                    m7c.X(ws6Var3, i20, null);
                    ws6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 16:
                ((yf5) obj).run();
                return;
            case 17:
                ((kv6) obj).q();
                return;
            case 18:
                rw6 rw6Var = (rw6) obj;
                rw6Var.k = false;
                rw6Var.e();
                return;
            case 19:
                wx6 wx6Var = (wx6) obj;
                if (wx6Var.d) {
                    wx6Var.e = true;
                    wx6Var.r = false;
                    wx6Var.f = 0.0f;
                    wx6Var.h = SystemClock.uptimeMillis();
                    wx6Var.invalidate();
                    return;
                }
                return;
            case 20:
                ((m07) obj).d();
                return;
            case 21:
                n07 n07Var = (n07) obj;
                if (!n07Var.a) {
                    n07Var.a = true;
                    n07Var.b = null;
                    n07Var.c = null;
                    rh5 rh5Var = n07Var.d;
                    n07Var.d = null;
                    if (rh5Var != null) {
                        rh5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                u07 u07Var = (u07) obj;
                try {
                    rz3 rz3Var = new rz3();
                    rz3Var.b = u07Var;
                    Thread thread = new Thread(rz3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 23:
                ((u41) obj).f();
                return;
            case 24:
                gl7 gl7Var = (gl7) obj;
                if (gl7Var != null) {
                    gl7Var.a(null);
                    return;
                }
                return;
            case 25:
                v18.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 26:
                ((f67) obj).n = -1;
                return;
            case 27:
                bd7 bd7Var = (bd7) obj;
                bd7Var.f();
                bd7Var.e(true);
                return;
            case 28:
                final zd7 zd7Var = (zd7) obj;
                boolean z2 = zd7Var.N;
                boolean z3 = !z2;
                w98 w98Var = zd7Var.e;
                yd7 yd7Var = zd7Var.b;
                if (yd7Var != null && w98Var != null) {
                    if (zd7Var.Q && (j7bVar = zd7Var.P) != null && j7bVar.f && !z2) {
                        zd7Var.T = 0;
                        return;
                    }
                    boolean g = zd7Var.g();
                    if (!z2) {
                        f = (-zd7Var.s) - cm.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = yd7Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - w98Var.h) + zd7Var.s;
                        if (computeVerticalScrollRange <= 0 && zd7Var.f.K() > 0 && (i = zd7Var.T) < 3) {
                            zd7Var.T = i + 1;
                            zd7Var.o(true);
                            return;
                        }
                    }
                    zd7Var.T = 0;
                    float f3 = zd7Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z2 && !g) {
                        max += yd7Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    j7b j7bVar2 = zd7Var.P;
                    if (j7bVar2 != null) {
                        j7bVar2.d();
                    }
                    zd7Var.Q = z3;
                    final float translationY = yd7Var.getTranslationY();
                    final float f5 = zd7Var.R;
                    if (!z2) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        zd7Var.P = null;
                        if (z2) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (zd7Var.S && !z2) {
                            zd7Var.S = false;
                            yd7Var.setLayoutManager(zd7Var.getNeededLayoutManager());
                            zd7Var.N = true;
                            zd7Var.o(true);
                        }
                    } else {
                        j7b j7bVar3 = new j7b(new ns4(translationY));
                        k7b k7bVar = new k7b(f4);
                        k7bVar.a(1.0f);
                        k7bVar.b(550.0f);
                        j7bVar3.m = k7bVar;
                        zd7Var.P = j7bVar3;
                        final float f6 = f2;
                        j7bVar3.b(new ey3() {
                            @Override
                            public final void a(j7b j7bVar4, float f7, float f8) {
                                zd7 zd7Var2 = zd7.this;
                                zd7Var2.b.setTranslationY(f7);
                                zd7Var2.i();
                                float f9 = translationY;
                                zd7Var2.R = cm.U1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z2) {
                            zd7Var.P.a(new y96(zd7Var, z3, (byte) 2));
                        }
                        zd7Var.P.a(new Object());
                        zd7Var.P.h();
                    }
                    if (num != null && zd7Var.getVisibility() != num.intValue()) {
                        zd7Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                zd7Var.T = 0;
                return;
            default:
                ((uf7) obj).setVisibility(8);
                return;
        }
    }
}
