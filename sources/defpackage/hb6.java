package defpackage;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hb6 implements Runnable {
    public final byte a;
    public final Object b;

    public hb6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        pta ptaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                xb6 xb6Var = (xb6) obj;
                ArrayList arrayList = xb6Var.s;
                hb6 hb6Var = xb6Var.F;
                if (hb6Var != null) {
                    hl.r(hb6Var);
                    xb6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(xb6Var.O).getCurrentTime();
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    wb6 wb6Var = (wb6) arrayList.get(size);
                    ArrayList arrayList2 = wb6Var.f;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            vb6 vb6Var = (vb6) obj2;
                            long j = vb6Var.g;
                            if (j <= 0 || currentTime - vb6Var.d > gi5.b(wb6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList.remove(size);
                        }
                    }
                }
                Collections.sort(arrayList, new p03(xb6Var, (byte) 29));
                xb6Var.n.O(true);
                xb6Var.t(true);
                xb6Var.l();
                return;
            case 1:
                wh8 wh8Var = ((ic6) obj).e.a;
                if (wh8Var != null) {
                    wh8Var.e();
                    return;
                }
                return;
            case 2:
                ((SurfaceTexture) obj).release();
                return;
            case 3:
                if (!((xd6) ((ak) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    xd6.D0().Y0();
                    return;
                }
                return;
            case 4:
                try {
                    ra9 currentListView = ((df6) ((bf6) obj).p0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 5:
                EditTextBoldCursor[] editTextBoldCursorArr = ((sh6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    hl.F3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 6:
                vh6 vh6Var = (vh6) obj;
                s59 s59Var = vh6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = vh6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    vh6Var.E.L1(editTextBoldCursor2);
                    s59Var.getAnimatedDrawable().I(0, false, false);
                    s59Var.d();
                    return;
                }
                return;
            case 7:
                ((s59) obj).d();
                return;
            case 8:
                double currentTimeMillis = System.currentTimeMillis();
                ci6 ci6Var = (ci6) ((hx3) obj).b;
                double d = ci6Var.R;
                bj6 bj6Var = ci6Var.w;
                ci6Var.R = currentTimeMillis;
                int i4 = (int) (ci6Var.Q - (currentTimeMillis - d));
                ci6Var.Q = i4;
                if (i4 >= 1000) {
                    int i5 = i4 / 1000;
                    int i6 = i5 / 60;
                    int i7 = i5 - (i6 * 60);
                    bj6Var.setTextSize(1, 13.0f);
                    int i8 = ci6Var.F;
                    if (i8 != 4 && i8 != 3 && i8 != 11) {
                        if (i8 == 2) {
                            bj6Var.setText(xd6.a0(null, null, 2131745016, Integer.valueOf(i6), Integer.valueOf(i7)));
                            return;
                        }
                        return;
                    }
                    bj6Var.setText(xd6.a0(null, null, 2131752602, Integer.valueOf(i6), Integer.valueOf(i7)));
                    return;
                }
                ci6Var.q();
                int i9 = ci6Var.F;
                if (i9 == 3 || i9 == 4 || i9 == 2 || i9 == 11) {
                    bj6Var.setTextSize(1, 15.0f);
                    int i10 = ci6Var.F;
                    if (i10 == 4) {
                        bj6Var.setText(xd6.M0(2131745896, null));
                    } else if (i10 == 15) {
                        bj6Var.setText(xd6.M0(2131751404, null));
                    } else if (i10 != 11 && i10 != 3) {
                        bj6Var.setText(hl.F2(xd6.M0(2131745897, null), true, 0.0f, 0.0f));
                    } else {
                        bj6Var.setText(xd6.M0(2131745895, null));
                    }
                    int i11 = xrb.P9;
                    vsb.X(bj6Var, i11, null);
                    bj6Var.setTag(2131296388, Integer.valueOf(i11));
                    return;
                }
                return;
            case 9:
                double currentTimeMillis2 = System.currentTimeMillis();
                dj6 dj6Var = ((cj6) obj).b;
                double d2 = currentTimeMillis2 - dj6Var.e0;
                dj6Var.e0 = currentTimeMillis2;
                int i12 = (int) (dj6Var.c0 - d2);
                dj6Var.c0 = i12;
                if (i12 <= 1000) {
                    dj6.n(dj6Var);
                    dj6Var.w.setVisibility(8);
                    bj6 bj6Var2 = dj6Var.y;
                    if (bj6Var2 != null) {
                        bj6Var2.setVisibility(0);
                    }
                    dj6Var.s();
                    return;
                }
                return;
            case 10:
                double currentTimeMillis3 = System.currentTimeMillis();
                dj6 dj6Var2 = ((cj6) obj).b;
                double d3 = dj6Var2.d0;
                bj6 bj6Var3 = dj6Var2.w;
                dj6Var2.d0 = currentTimeMillis3;
                int i13 = (int) (dj6Var2.b0 - (currentTimeMillis3 - d3));
                dj6Var2.b0 = i13;
                if (i13 >= 1000) {
                    int i14 = i13 / 1000;
                    int i15 = i14 / 60;
                    int i16 = i14 - (i15 * 60);
                    int i17 = dj6Var2.j0;
                    if (i17 != 4 && i17 != 3 && i17 != 11) {
                        if (dj6Var2.i0 == 2 && (i17 == 2 || i17 == 17 || i17 == 16)) {
                            bj6Var3.setText(xd6.a0("ResendSmsAvailableIn", null, 2131745838, Integer.valueOf(i15), Integer.valueOf(i16)));
                            return;
                        } else if (i17 == 2 || i17 == 17 || i17 == 16) {
                            bj6Var3.setText(xd6.a0("SmsAvailableIn", null, 2131745017, Integer.valueOf(i15), Integer.valueOf(i16)));
                            return;
                        } else {
                            return;
                        }
                    }
                    bj6Var3.setText(xd6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i15), Integer.valueOf(i16)));
                    return;
                }
                dj6Var2.t();
                int i18 = dj6Var2.j0;
                if (i18 == 3 || i18 == 4 || i18 == 2 || i18 == 17 || i18 == 16 || i18 == 11) {
                    if (i18 == 4) {
                        bj6Var3.setText(xd6.M0(2131745896, "RequestCallButton"));
                    } else if (i18 != 11 && i18 != 3) {
                        bj6Var3.setText(xd6.M0(2131745894, "RequestSmsButton"));
                    } else {
                        bj6Var3.setText(xd6.M0(2131745895, null));
                    }
                    int i19 = xrb.P9;
                    vsb.X(bj6Var3, i19, null);
                    bj6Var3.setTag(2131296388, Integer.valueOf(i19));
                    return;
                }
                return;
            case 11:
                ((h85) obj).run();
                return;
            case 12:
                ((ql6) obj).q();
                return;
            case 13:
                sm6 sm6Var = (sm6) obj;
                sm6Var.k = false;
                sm6Var.c();
                return;
            case 14:
                pn6 pn6Var = (pn6) obj;
                if (pn6Var.d) {
                    pn6Var.e = true;
                    pn6Var.r = false;
                    pn6Var.f = 0.0f;
                    pn6Var.h = SystemClock.uptimeMillis();
                    pn6Var.invalidate();
                    return;
                }
                return;
            case 15:
                ((sq6) obj).d();
                return;
            case 16:
                zq6 zq6Var = (zq6) obj;
                try {
                    l04 l04Var = new l04();
                    l04Var.b = zq6Var;
                    Thread thread = new Thread(l04Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 17:
                ((u21) obj).f();
                return;
            case 18:
                lb7 lb7Var = (lb7) obj;
                if (lb7Var != null) {
                    lb7Var.a(null);
                    return;
                }
                return;
            case 19:
                lq7.e().k(296, 0, (TLRPC.Document) obj, 7);
                return;
            case 20:
                ((nw6) obj).n = -1;
                return;
            case 21:
                j37 j37Var = (j37) obj;
                j37Var.f();
                j37Var.e(true);
                return;
            case 22:
                final h47 h47Var = (h47) obj;
                boolean z = h47Var.K;
                boolean z2 = !z;
                xx7 xx7Var = h47Var.e;
                g47 g47Var = h47Var.b;
                if (g47Var != null && xx7Var != null) {
                    if (h47Var.N && (ptaVar = h47Var.M) != null && ptaVar.f && !z) {
                        h47Var.Q = 0;
                        return;
                    }
                    boolean g = h47Var.g();
                    if (!z) {
                        f = (-h47Var.s) - hl.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = g47Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - xx7Var.h) + h47Var.s;
                        if (computeVerticalScrollRange <= 0 && h47Var.f.K() > 0 && (i = h47Var.Q) < 3) {
                            h47Var.Q = i + 1;
                            h47Var.o(true);
                            return;
                        }
                    }
                    h47Var.Q = 0;
                    float f3 = h47Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += g47Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    pta ptaVar2 = h47Var.M;
                    if (ptaVar2 != null) {
                        ptaVar2.d();
                    }
                    h47Var.N = z2;
                    final float translationY = g47Var.getTranslationY();
                    final float f5 = h47Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        h47Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (h47Var.P && !z) {
                            h47Var.P = false;
                            g47Var.setLayoutManager(h47Var.getNeededLayoutManager());
                            h47Var.K = true;
                            h47Var.o(true);
                        }
                    } else {
                        pta ptaVar3 = new pta(new yl4(translationY));
                        qta qtaVar = new qta(f4);
                        qtaVar.a(1.0f);
                        qtaVar.b(550.0f);
                        ptaVar3.m = qtaVar;
                        h47Var.M = ptaVar3;
                        final float f6 = f2;
                        ptaVar3.b(new et3() {
                            @Override
                            public final void a(pta ptaVar4, float f7, float f8) {
                                h47 h47Var2 = h47.this;
                                h47Var2.b.setTranslationY(f7);
                                h47Var2.i();
                                float f9 = translationY;
                                h47Var2.O = hl.S1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            h47Var.M.a(new j06(h47Var, z2, (byte) 2));
                        }
                        h47Var.M.a(new Object());
                        h47Var.M.h();
                    }
                    if (num != null && h47Var.getVisibility() != num.intValue()) {
                        h47Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                h47Var.Q = 0;
                return;
            case 23:
                ((r12) obj).setVisibility(8);
                return;
            case 24:
                yz7 yz7Var = (yz7) obj;
                yz7Var.z0 = true;
                yz7Var.s();
                return;
            case 25:
                ((v77) ((h67) obj).T).n.f();
                return;
            case 26:
                ((d87) obj).a();
                return;
            case 27:
                hl.F3(((j97) obj).p1);
                return;
            case 28:
                ((in1) obj).run();
                return;
            default:
                n9b n9bVar = ((if7) obj).E;
                if (n9bVar != null) {
                    n9bVar.p(3, true);
                    return;
                }
                return;
        }
    }
}
