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
public final class pa6 implements Runnable {
    public final byte a;
    public final Object b;

    public pa6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        jxa jxaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                qa6 qa6Var = (qa6) obj;
                i79 i79Var = qa6Var.d;
                if (i79Var != null) {
                    qa6Var.i0(i79Var.getCurrentLink());
                    return;
                }
                return;
            case 1:
                DictationAsr.x0((so3) ((uo3) obj).b, false, new Object());
                return;
            case 2:
                ld6 ld6Var = (ld6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = ld6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    kd6 kd6Var = (kd6) obj2;
                    if (kd6Var.b && uptimeMillis - kd6Var.c > 5000) {
                        arrayList.remove(kd6Var);
                        ld6Var.removeView(kd6Var);
                    }
                }
                pa6 pa6Var = ld6Var.h;
                ld6Var.removeCallbacks(pa6Var);
                if (!arrayList.isEmpty()) {
                    ld6Var.postDelayed(pa6Var, 500L);
                    return;
                }
                return;
            case 3:
                fe6 fe6Var = (fe6) obj;
                ArrayList arrayList3 = fe6Var.s;
                pa6 pa6Var2 = fe6Var.F;
                if (pa6Var2 != null) {
                    ul.r(pa6Var2);
                    fe6Var.F = null;
                }
                int currentTime = ConnectionsManager.getInstance(fe6Var.O).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    ee6 ee6Var = (ee6) arrayList3.get(size2);
                    ArrayList arrayList4 = ee6Var.f;
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size3) {
                            Object obj3 = arrayList4.get(i4);
                            i4++;
                            de6 de6Var = (de6) obj3;
                            long j = de6Var.g;
                            if (j <= 0 || currentTime - de6Var.d > nk5.b(ee6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new g23(fe6Var, (byte) 29));
                fe6Var.n.O(true);
                fe6Var.t(true);
                fe6Var.l();
                return;
            case 4:
                gl8 gl8Var = ((qe6) obj).e.a;
                if (gl8Var != null) {
                    gl8Var.e();
                    return;
                }
                return;
            case 5:
                ((SurfaceTexture) obj).release();
                return;
            case 6:
                if (!((fg6) ((ok) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    fg6.D0().Y0();
                    return;
                }
                return;
            case 7:
                try {
                    ce9 currentListView = ((lh6) ((jh6) obj).W).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 8:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ak6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    ul.G3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 9:
                dk6 dk6Var = (dk6) obj;
                g99 g99Var = dk6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = dk6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    dk6Var.E.M1(editTextBoldCursor2);
                    g99Var.getAnimatedDrawable().J(0, false, false);
                    g99Var.d();
                    return;
                }
                return;
            case 10:
                ((g99) obj).d();
                return;
            case 11:
                double currentTimeMillis = System.currentTimeMillis();
                kk6 kk6Var = (kk6) ((ez3) obj).b;
                double d = kk6Var.R;
                jl6 jl6Var = kk6Var.w;
                kk6Var.R = currentTimeMillis;
                int i5 = (int) (kk6Var.Q - (currentTimeMillis - d));
                kk6Var.Q = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    jl6Var.setTextSize(1, 13.0f);
                    int i9 = kk6Var.F;
                    if (i9 != 4 && i9 != 3 && i9 != 11) {
                        if (i9 == 2) {
                            jl6Var.setText(fg6.a0(null, null, 2131744969, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                    jl6Var.setText(fg6.a0(null, null, 2131752603, Integer.valueOf(i7), Integer.valueOf(i8)));
                    return;
                }
                kk6Var.q();
                int i10 = kk6Var.F;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    jl6Var.setTextSize(1, 15.0f);
                    int i11 = kk6Var.F;
                    if (i11 == 4) {
                        jl6Var.setText(fg6.M0(2131745850, null));
                    } else if (i11 == 15) {
                        jl6Var.setText(fg6.M0(2131751405, null));
                    } else if (i11 != 11 && i11 != 3) {
                        jl6Var.setText(ul.G2(fg6.M0(2131745851, null), true, 0.0f, 0.0f));
                    } else {
                        jl6Var.setText(fg6.M0(2131745849, null));
                    }
                    int i12 = svb.P9;
                    qwb.X(jl6Var, i12, null);
                    jl6Var.setTag(2131296388, Integer.valueOf(i12));
                    return;
                }
                return;
            case 12:
                double currentTimeMillis2 = System.currentTimeMillis();
                ll6 ll6Var = ((kl6) obj).b;
                double d2 = currentTimeMillis2 - ll6Var.e0;
                ll6Var.e0 = currentTimeMillis2;
                int i13 = (int) (ll6Var.c0 - d2);
                ll6Var.c0 = i13;
                if (i13 <= 1000) {
                    ll6.n(ll6Var);
                    ll6Var.w.setVisibility(8);
                    jl6 jl6Var2 = ll6Var.y;
                    if (jl6Var2 != null) {
                        jl6Var2.setVisibility(0);
                    }
                    ll6Var.s();
                    return;
                }
                return;
            case 13:
                double currentTimeMillis3 = System.currentTimeMillis();
                ll6 ll6Var2 = ((kl6) obj).b;
                double d3 = ll6Var2.d0;
                jl6 jl6Var3 = ll6Var2.w;
                ll6Var2.d0 = currentTimeMillis3;
                int i14 = (int) (ll6Var2.b0 - (currentTimeMillis3 - d3));
                ll6Var2.b0 = i14;
                if (i14 >= 1000) {
                    int i15 = i14 / 1000;
                    int i16 = i15 / 60;
                    int i17 = i15 - (i16 * 60);
                    int i18 = ll6Var2.j0;
                    if (i18 != 4 && i18 != 3 && i18 != 11) {
                        if (ll6Var2.i0 == 2 && (i18 == 2 || i18 == 17 || i18 == 16)) {
                            jl6Var3.setText(fg6.a0("ResendSmsAvailableIn", null, 2131745791, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else if (i18 == 2 || i18 == 17 || i18 == 16) {
                            jl6Var3.setText(fg6.a0("SmsAvailableIn", null, 2131744970, Integer.valueOf(i16), Integer.valueOf(i17)));
                            return;
                        } else {
                            return;
                        }
                    }
                    jl6Var3.setText(fg6.a0("CallAvailableIn", null, 2131752604, Integer.valueOf(i16), Integer.valueOf(i17)));
                    return;
                }
                ll6Var2.t();
                int i19 = ll6Var2.j0;
                if (i19 == 3 || i19 == 4 || i19 == 2 || i19 == 17 || i19 == 16 || i19 == 11) {
                    if (i19 == 4) {
                        jl6Var3.setText(fg6.M0(2131745850, "RequestCallButton"));
                    } else if (i19 != 11 && i19 != 3) {
                        jl6Var3.setText(fg6.M0(2131745848, "RequestSmsButton"));
                    } else {
                        jl6Var3.setText(fg6.M0(2131745849, null));
                    }
                    int i20 = svb.P9;
                    qwb.X(jl6Var3, i20, null);
                    jl6Var3.setTag(2131296388, Integer.valueOf(i20));
                    return;
                }
                return;
            case 14:
                ((oa5) obj).run();
                return;
            case 15:
                ((yn6) obj).q();
                return;
            case 16:
                ap6 ap6Var = (ap6) obj;
                ap6Var.k = false;
                ap6Var.e();
                return;
            case 17:
                xp6 xp6Var = (xp6) obj;
                if (xp6Var.d) {
                    xp6Var.e = true;
                    xp6Var.r = false;
                    xp6Var.f = 0.0f;
                    xp6Var.h = SystemClock.uptimeMillis();
                    xp6Var.invalidate();
                    return;
                }
                return;
            case 18:
                ((at6) obj).d();
                return;
            case 19:
                ht6 ht6Var = (ht6) obj;
                try {
                    lw3 lw3Var = new lw3();
                    lw3Var.b = ht6Var;
                    Thread thread = new Thread(lw3Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 20:
                ((x31) obj).f();
                return;
            case 21:
                vd7 vd7Var = (vd7) obj;
                if (vd7Var != null) {
                    vd7Var.a(null);
                    return;
                }
                return;
            case 22:
                yt7.e().k(298, 0, (TLRPC.Document) obj, 7);
                return;
            case 23:
                ((uy6) obj).n = -1;
                return;
            case 24:
                s57 s57Var = (s57) obj;
                s57Var.f();
                s57Var.e(true);
                return;
            case 25:
                final q67 q67Var = (q67) obj;
                boolean z = q67Var.K;
                boolean z2 = !z;
                g18 g18Var = q67Var.e;
                p67 p67Var = q67Var.b;
                if (p67Var != null && g18Var != null) {
                    if (q67Var.N && (jxaVar = q67Var.M) != null && jxaVar.f && !z) {
                        q67Var.Q = 0;
                        return;
                    }
                    boolean g = q67Var.g();
                    if (!z) {
                        f = (-q67Var.s) - ul.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = p67Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - g18Var.h) + q67Var.s;
                        if (computeVerticalScrollRange <= 0 && q67Var.f.K() > 0 && (i = q67Var.Q) < 3) {
                            q67Var.Q = i + 1;
                            q67Var.o(true);
                            return;
                        }
                    }
                    q67Var.Q = 0;
                    float f3 = q67Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += p67Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    jxa jxaVar2 = q67Var.M;
                    if (jxaVar2 != null) {
                        jxaVar2.d();
                    }
                    q67Var.N = z2;
                    final float translationY = p67Var.getTranslationY();
                    final float f5 = q67Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        q67Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (q67Var.P && !z) {
                            q67Var.P = false;
                            p67Var.setLayoutManager(q67Var.getNeededLayoutManager());
                            q67Var.K = true;
                            q67Var.o(true);
                        }
                    } else {
                        jxa jxaVar3 = new jxa(new ao4(translationY));
                        kxa kxaVar = new kxa(f4);
                        kxaVar.a(1.0f);
                        kxaVar.b(550.0f);
                        jxaVar3.m = kxaVar;
                        q67Var.M = jxaVar3;
                        final float f6 = f2;
                        jxaVar3.b(new yu3() {
                            @Override
                            public final void a(jxa jxaVar4, float f7, float f8) {
                                q67 q67Var2 = q67.this;
                                q67Var2.b.setTranslationY(f7);
                                q67Var2.i();
                                float f9 = translationY;
                                q67Var2.O = ul.T1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            q67Var.M.a(new q26(q67Var, z2, (byte) 2));
                        }
                        q67Var.M.a(new Object());
                        q67Var.M.h();
                    }
                    if (num != null && q67Var.getVisibility() != num.intValue()) {
                        q67Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                q67Var.Q = 0;
                return;
            case 26:
                ((l87) obj).setVisibility(8);
                return;
            case 27:
                h38 h38Var = (h38) obj;
                h38Var.z0 = true;
                h38Var.s();
                return;
            case 28:
                ((ga7) ((r87) obj).T).n.f();
                return;
            default:
                ((oa7) obj).a();
                return;
        }
    }
}
