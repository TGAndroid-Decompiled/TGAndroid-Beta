package defpackage;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.TimeZone;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
public final class gb6 implements Runnable {
    public final byte a;
    public final Object b;

    public gb6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        float f;
        int i;
        float max;
        hsa hsaVar;
        byte b = this.a;
        float f2 = 0.0f;
        int i2 = 8;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((SurfaceTexture) obj).release();
                return;
            case 1:
                if (!((sc6) ((zj) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    sc6.D0().Y0();
                    return;
                }
                return;
            case 2:
                try {
                    l99 currentListView = ((yd6) ((wd6) obj).j0).R0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 3:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ng6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    gl.F3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 4:
                qg6 qg6Var = (qg6) obj;
                m49 m49Var = qg6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = qg6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    qg6Var.E.L1(editTextBoldCursor2);
                    m49Var.getAnimatedDrawable().I(0, false, false);
                    m49Var.d();
                    return;
                }
                return;
            case 5:
                ((m49) obj).d();
                return;
            case 6:
                double currentTimeMillis = System.currentTimeMillis();
                xg6 xg6Var = (xg6) ((ex3) obj).b;
                double d = xg6Var.R;
                wh6 wh6Var = xg6Var.w;
                xg6Var.R = currentTimeMillis;
                int i3 = (int) (xg6Var.Q - (currentTimeMillis - d));
                xg6Var.Q = i3;
                if (i3 >= 1000) {
                    int i4 = i3 / 1000;
                    int i5 = i4 / 60;
                    int i6 = i4 - (i5 * 60);
                    wh6Var.setTextSize(1, 13.0f);
                    int i7 = xg6Var.F;
                    if (i7 != 4 && i7 != 3 && i7 != 11) {
                        if (i7 == 2) {
                            wh6Var.setText(sc6.a0(null, null, 2131745016, Integer.valueOf(i5), Integer.valueOf(i6)));
                            return;
                        }
                        return;
                    }
                    wh6Var.setText(sc6.a0(null, null, 2131752602, Integer.valueOf(i5), Integer.valueOf(i6)));
                    return;
                }
                xg6Var.q();
                int i8 = xg6Var.F;
                if (i8 == 3 || i8 == 4 || i8 == 2 || i8 == 11) {
                    wh6Var.setTextSize(1, 15.0f);
                    int i9 = xg6Var.F;
                    if (i9 == 4) {
                        wh6Var.setText(sc6.M0(2131745896, null));
                    } else if (i9 == 15) {
                        wh6Var.setText(sc6.M0(2131751404, null));
                    } else if (i9 != 11 && i9 != 3) {
                        wh6Var.setText(gl.F2(sc6.M0(2131745897, null), true, 0.0f, 0.0f));
                    } else {
                        wh6Var.setText(sc6.M0(2131745895, null));
                    }
                    int i10 = pqb.P9;
                    nrb.X(wh6Var, i10, null);
                    wh6Var.setTag(2131296388, Integer.valueOf(i10));
                    return;
                }
                return;
            case 7:
                double currentTimeMillis2 = System.currentTimeMillis();
                yh6 yh6Var = ((xh6) obj).b;
                double d2 = currentTimeMillis2 - yh6Var.e0;
                yh6Var.e0 = currentTimeMillis2;
                int i11 = (int) (yh6Var.c0 - d2);
                yh6Var.c0 = i11;
                if (i11 <= 1000) {
                    yh6.n(yh6Var);
                    yh6Var.w.setVisibility(8);
                    wh6 wh6Var2 = yh6Var.y;
                    if (wh6Var2 != null) {
                        wh6Var2.setVisibility(0);
                    }
                    yh6Var.s();
                    return;
                }
                return;
            case 8:
                double currentTimeMillis3 = System.currentTimeMillis();
                yh6 yh6Var2 = ((xh6) obj).b;
                double d3 = yh6Var2.d0;
                wh6 wh6Var3 = yh6Var2.w;
                yh6Var2.d0 = currentTimeMillis3;
                int i12 = (int) (yh6Var2.b0 - (currentTimeMillis3 - d3));
                yh6Var2.b0 = i12;
                if (i12 >= 1000) {
                    int i13 = i12 / 1000;
                    int i14 = i13 / 60;
                    int i15 = i13 - (i14 * 60);
                    int i16 = yh6Var2.j0;
                    if (i16 != 4 && i16 != 3 && i16 != 11) {
                        if (yh6Var2.i0 == 2 && (i16 == 2 || i16 == 17 || i16 == 16)) {
                            wh6Var3.setText(sc6.a0("ResendSmsAvailableIn", null, 2131745838, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else if (i16 == 2 || i16 == 17 || i16 == 16) {
                            wh6Var3.setText(sc6.a0("SmsAvailableIn", null, 2131745017, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else {
                            return;
                        }
                    }
                    wh6Var3.setText(sc6.a0("CallAvailableIn", null, 2131752603, Integer.valueOf(i14), Integer.valueOf(i15)));
                    return;
                }
                yh6Var2.t();
                int i17 = yh6Var2.j0;
                if (i17 == 3 || i17 == 4 || i17 == 2 || i17 == 17 || i17 == 16 || i17 == 11) {
                    if (i17 == 4) {
                        wh6Var3.setText(sc6.M0(2131745896, "RequestCallButton"));
                    } else if (i17 != 11 && i17 != 3) {
                        wh6Var3.setText(sc6.M0(2131745894, "RequestSmsButton"));
                    } else {
                        wh6Var3.setText(sc6.M0(2131745895, null));
                    }
                    int i18 = pqb.P9;
                    nrb.X(wh6Var3, i18, null);
                    wh6Var3.setTag(2131296388, Integer.valueOf(i18));
                    return;
                }
                return;
            case 9:
                ((d75) obj).run();
                return;
            case 10:
                ((mk6) obj).q();
                return;
            case 11:
                ol6 ol6Var = (ol6) obj;
                ol6Var.k = false;
                ol6Var.c();
                return;
            case 12:
                mm6 mm6Var = (mm6) obj;
                if (mm6Var.d) {
                    mm6Var.e = true;
                    mm6Var.r = false;
                    mm6Var.f = 0.0f;
                    mm6Var.h = SystemClock.uptimeMillis();
                    mm6Var.invalidate();
                    return;
                }
                return;
            case 13:
                rd1 rd1Var = (rd1) obj;
                if (PhotoViewer.q0().V0()) {
                    gb6 gb6Var = new gb6(rd1Var, (byte) 13);
                    MediaController.Z1 = gb6Var;
                    gl.e3(gb6Var, 2000L);
                    return;
                }
                MediaController.Z1 = null;
                MediaController.U();
                return;
            case 14:
                ((pp6) obj).d();
                return;
            case 15:
                wp6 wp6Var = (wp6) obj;
                try {
                    i04 i04Var = new i04();
                    i04Var.b = wp6Var;
                    Thread thread = new Thread(i04Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 16:
                ((u21) obj).f();
                return;
            case 17:
                ja7 ja7Var = (ja7) obj;
                if (ja7Var != null) {
                    ja7Var.a(null);
                    return;
                }
                return;
            case 18:
                ep7.e().k(296, 0, (TLRPC.Document) obj, 7);
                return;
            case 19:
                ((kv6) obj).n = -1;
                return;
            case 20:
                h27 h27Var = (h27) obj;
                h27Var.f();
                h27Var.e(true);
                return;
            case 21:
                final f37 f37Var = (f37) obj;
                boolean z = f37Var.K;
                boolean z2 = !z;
                qw7 qw7Var = f37Var.e;
                e37 e37Var = f37Var.b;
                if (e37Var != null && qw7Var != null) {
                    if (f37Var.N && (hsaVar = f37Var.M) != null && hsaVar.f && !z) {
                        f37Var.Q = 0;
                        return;
                    }
                    boolean g = f37Var.g();
                    if (!z) {
                        f = (-f37Var.s) - gl.M(6.0f);
                    } else {
                        int computeVerticalScrollRange = e37Var.computeVerticalScrollRange();
                        f = (computeVerticalScrollRange - qw7Var.h) + f37Var.s;
                        if (computeVerticalScrollRange <= 0 && f37Var.f.K() > 0 && (i = f37Var.Q) < 3) {
                            f37Var.Q = i + 1;
                            f37Var.o(true);
                            return;
                        }
                    }
                    f37Var.Q = 0;
                    float f3 = f37Var.w;
                    if (g) {
                        max = -Math.max(0.0f, f3 - f);
                    } else {
                        max = Math.max(0.0f, f3 - f) + (-f3);
                    }
                    if (!z && !g) {
                        max += e37Var.computeVerticalScrollOffset();
                    }
                    final float f4 = max;
                    hsa hsaVar2 = f37Var.M;
                    if (hsaVar2 != null) {
                        hsaVar2.d();
                    }
                    f37Var.N = z2;
                    final float translationY = e37Var.getTranslationY();
                    final float f5 = f37Var.O;
                    if (!z) {
                        f2 = 1.0f;
                    }
                    if (translationY == f4) {
                        f37Var.M = null;
                        if (z) {
                            i2 = 0;
                        }
                        num = Integer.valueOf(i2);
                        if (f37Var.P && !z) {
                            f37Var.P = false;
                            e37Var.setLayoutManager(f37Var.getNeededLayoutManager());
                            f37Var.K = true;
                            f37Var.o(true);
                        }
                    } else {
                        hsa hsaVar3 = new hsa(new tl4(translationY));
                        isa isaVar = new isa(f4);
                        isaVar.a(1.0f);
                        isaVar.b(550.0f);
                        hsaVar3.m = isaVar;
                        f37Var.M = hsaVar3;
                        final float f6 = f2;
                        hsaVar3.b(new at3() {
                            @Override
                            public final void a(hsa hsaVar4, float f7, float f8) {
                                f37 f37Var2 = f37.this;
                                f37Var2.b.setTranslationY(f7);
                                f37Var2.i();
                                float f9 = translationY;
                                f37Var2.O = gl.S1(f5, f6, (f7 - f9) / (f4 - f9));
                            }
                        });
                        if (!z) {
                            f37Var.M.a(new gz5(f37Var, z2, (byte) 2));
                        }
                        f37Var.M.a(new Object());
                        f37Var.M.h();
                    }
                    if (num != null && f37Var.getVisibility() != num.intValue()) {
                        f37Var.setVisibility(num.intValue());
                        return;
                    }
                    return;
                }
                f37Var.Q = 0;
                return;
            case 22:
                ((r12) obj).setVisibility(8);
                return;
            case 23:
                ry7 ry7Var = (ry7) obj;
                ry7Var.z0 = true;
                ry7Var.s();
                return;
            case 24:
                ((t67) ((f57) obj).T).n.f();
                return;
            case 25:
                ((b77) obj).a();
                return;
            case 26:
                gl.F3(((h87) obj).p1);
                return;
            case 27:
                ((in1) obj).run();
                return;
            case 28:
                g8b g8bVar = ((ge7) obj).E;
                if (g8bVar != null) {
                    g8bVar.p(3, true);
                    return;
                }
                return;
            default:
                ((cf2) obj).a(null);
                return;
        }
    }
}
