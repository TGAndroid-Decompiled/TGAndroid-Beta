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
public final class ka6 implements Runnable {
    public final byte a;
    public final Object b;

    public ka6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        axa axaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                la6 la6Var = (la6) obj;
                z69 z69Var = la6Var.d;
                if (z69Var != null) {
                    la6Var.i0(z69Var.getCurrentLink());
                    return;
                }
                return;
            case 1:
                DictationAsr.x0((mo3) ((oo3) obj).b, false, new Object());
                return;
            case 2:
                gd6 gd6Var = (gd6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = gd6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    fd6 fd6Var = (fd6) obj2;
                    if (fd6Var.b && uptimeMillis - fd6Var.c > 5000) {
                        arrayList.remove(fd6Var);
                        gd6Var.removeView(fd6Var);
                    }
                }
                ka6 ka6Var = gd6Var.h;
                gd6Var.removeCallbacks(ka6Var);
                if (!arrayList.isEmpty()) {
                    gd6Var.postDelayed(ka6Var, 500L);
                    return;
                }
                return;
            case 3:
                ae6 ae6Var = (ae6) obj;
                ArrayList arrayList3 = ae6Var.s;
                ka6 ka6Var2 = ae6Var.F;
                if (ka6Var2 != null) {
                    pl.r(ka6Var2);
                    ae6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(ae6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    zd6 zd6Var = (zd6) arrayList3.get(size2);
                    ArrayList arrayList4 = zd6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            yd6 yd6Var = (yd6) obj3;
                            long j = yd6Var.g;
                            if (j <= 0 || currentTime - yd6Var.d > hk5.b(zd6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new b23(ae6Var, (byte) 29));
                ae6Var.n.O(true);
                ae6Var.t(true);
                ae6Var.l();
                return;
            case 4:
                zk8 zk8Var = ((le6) obj).e.a;
                if (zk8Var != null) {
                    zk8Var.e();
                    return;
                }
                return;
            case 5:
                ((SurfaceTexture) obj).release();
                return;
            case 6:
                if (!((ag6) ((ik) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    ag6.D0().Y0();
                    return;
                }
                return;
            case 7:
                try {
                    td9 currentListView = ((gh6) ((eh6) obj).t0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 8:
                EditTextBoldCursor[] editTextBoldCursorArr = ((vj6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pl.G3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 9:
                yj6 yj6Var = (yj6) obj;
                x89 x89Var = yj6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = yj6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    yj6Var.E.M1(editTextBoldCursor2);
                    x89Var.getAnimatedDrawable().J(0, false, false);
                    x89Var.d();
                    return;
                }
                return;
            case 10:
                ((x89) obj).d();
                return;
            case 11:
                double currentTimeMillis = System.currentTimeMillis();
                fk6 fk6Var = (fk6) ((az3) obj).b;
                double d = fk6Var.R;
                el6 el6Var = fk6Var.w;
                fk6Var.R = currentTimeMillis;
                int i5 = (int) (fk6Var.Q - (currentTimeMillis - d));
                fk6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    el6Var.setTextSize(1, 13.0f);
                    int i9 = fk6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            el6Var.setText(ag6.a0(null, null, 2131744968, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    el6Var.setText(ag6.a0(null, null, 2131752602, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                fk6Var.q();
                int i10 = fk6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    el6Var.setTextSize(1, 15.0f);
                    int i11 = fk6Var.F;
                    if (i11 == 4) {
                        el6Var.setText(ag6.M0(2131745849, null));
                    } else if (i11 == 15) {
                        el6Var.setText(ag6.M0(2131751404, null));
                    } else if (i11 != 11 && i11 != 3) {
                        el6Var.setText(pl.G2(ag6.M0(2131745850, null), true, 0.0f, 0.0f));
                    } else {
                        el6Var.setText(ag6.M0(2131745848, null));
                    }
                    int i12 = lvb.P9;
                    jwb.X(el6Var, i12, null);
                    el6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 12:
                double currentTimeMillis2 = System.currentTimeMillis();
                gl6 gl6Var = ((fl6) obj).b;
                double d2 = currentTimeMillis2 - gl6Var.e0;
                gl6Var.e0 = currentTimeMillis2;
                int i13 = (int) (gl6Var.c0 - d2);
                gl6Var.c0 = i13;
                if (i13 <= 1000) {
                    gl6.n(gl6Var);
                    gl6Var.w.setVisibility(8);
                    el6 el6Var2 = gl6Var.y;
                    if (el6Var2 != null) {
                        el6Var2.setVisibility(0);
                    }
                    gl6Var.s();
                    return;
                }
                return;
            case 13:
                double currentTimeMillis3 = System.currentTimeMillis();
                gl6 gl6Var2 = ((fl6) obj).b;
                double d3 = gl6Var2.d0;
                el6 el6Var3 = gl6Var2.w;
                gl6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (gl6Var2.b0 - (currentTimeMillis3 - d3));
                gl6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = gl6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (gl6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            el6Var3.setText(ag6.a0("ResendSmsAvailableIn", null, 2131745790, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            el6Var3.setText(ag6.a0("SmsAvailableIn", null, 2131744969, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    el6Var3.setText(ag6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                gl6Var2.t();
                int i19 = gl6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        el6Var3.setText(ag6.M0(2131745849, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        el6Var3.setText(ag6.M0(2131745847, "RequestSmsButton"));
                    } else {
                        el6Var3.setText(ag6.M0(2131745848, null));
                    }
                    int i20 = lvb.P9;
                    jwb.X(el6Var3, i20, null);
                    el6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 14:
                ((ia5) obj).run();
                return;
            case 15:
                ((sn6) obj).q();
                return;
            case 16:
                uo6 uo6Var = (uo6) obj;
                uo6Var.k = false;
                uo6Var.e();
                return;
            case 17:
                rp6 rp6Var = (rp6) obj;
                if (rp6Var.d) {
                    rp6Var.e = true;
                    rp6Var.r = false;
                    rp6Var.f = 0.0f;
                    rp6Var.h = SystemClock.uptimeMillis();
                    rp6Var.invalidate();
                    return;
                }
                return;
            case 18:
                ((us6) obj).d();
                return;
            case 19:
                bt6 bt6Var = (bt6) obj;
                try {
                    hw3 hw3Var = new hw3();
                    hw3Var.b = bt6Var;
                    Thread thread = new Thread(hw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 20:
                ((s31) obj).f();
                return;
            case 21:
                rd7 rd7Var = (rd7) obj;
                if (rd7Var != null) {
                    rd7Var.a(null);
                    return;
                }
                return;
            case 22:
                rt7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 23:
                ((py6) obj).n = -1;
                return;
            case 24:
                m57 m57Var = (m57) obj;
                m57Var.f();
                m57Var.e(true);
                return;
            case 25:
                final k67 k67Var = (k67) obj;
                boolean z = k67Var.K;
                boolean z2 = !z;
                z08 z08Var = k67Var.e;
                j67 j67Var = k67Var.b;
                if (j67Var != null && z08Var != null) {
                    if (k67Var.N && (axaVar = k67Var.M) != null && axaVar.f && !z) {
                        k67Var.Q = 0;
                        return;
                    }
                    boolean g = k67Var.g();
                    if (!z) {
                        f = (-k67Var.s) - pl.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = j67Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - z08Var.h) + k67Var.s;
                        if (computeVerticalScrollRange <= 0 && k67Var.f.K() > 0 && (i = k67Var.Q) < 3) {
                            k67Var.Q = i + 1;
                            k67Var.o(true);
                            return;
                        }
                    }
                    k67Var.Q = 0;
                    float f3 = k67Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += j67Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    axa axaVar2 = k67Var.M;
                    if (axaVar2 != null) {
                        axaVar2.d();
                    }
                    k67Var.N = z2;
                    final float translationY = j67Var.getTranslationY();
                    final float f5 = k67Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        k67Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (k67Var.P && !z) {
                            k67Var.P = false;
                            j67Var.setLayoutManager(k67Var.getNeededLayoutManager());
                            k67Var.K = true;
                            k67Var.o(true);
                        }
                    } else {
                        axa axaVar3 = new axa(new zn4(translationY));
                        bxa bxaVar = new bxa(f4);
                        bxaVar.a(1.0f);
                        bxaVar.b(550.0f);
                        axaVar3.m = bxaVar;
                        k67Var.M = axaVar3;
                        final float f6 = f2;
                        axaVar3.b(new uu3() {
                            @Override
                            public final void a(axa axaVar4, float f7, float f8) {
                                k67 k67Var2 = k67.this;
                                k67Var2.b.setTranslationY(f7);
                                k67Var2.i();
                                float f9 = translationY;
                                k67Var2.O = pl.T1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            k67Var.M.a(new l26(k67Var, z2, (byte) 2));
                        }
                        k67Var.M.a(new Object());
                        k67Var.M.h();
                    }
                    if (num != null && k67Var.getVisibility() != num.intValue()) {
                        k67Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                k67Var.Q = 0;
                return;
            case 26:
                ((f87) obj).setVisibility(8);
                return;
            case 27:
                a38 a38Var = (a38) obj;
                a38Var.z0 = true;
                a38Var.s();
                return;
            case 28:
                ((aa7) ((l87) obj).T).n.f();
                return;
            default:
                ((ia7) obj).a();
                return;
        }
    }
}
