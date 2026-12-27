package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class m46 implements Runnable {
    public final byte a;
    public final Object b;

    public m46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((n46) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                x46 x46Var = (x46) obj;
                x46Var.f.e.smoothScrollTo(0, x46Var.getHeight());
                return;
            case 2:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 3:
                fs4 fs4Var = (fs4) obj;
                la6 la6Var = (la6) fs4Var.c;
                if (la6Var == la6.b) {
                    fs4Var.a(la6.a, true);
                    return;
                } else if (la6Var == la6.c) {
                    fs4Var.a(la6.d, true);
                    return;
                } else {
                    return;
                }
            case 4:
                fb6 fb6Var = ((bt8) obj).F1;
                if (fb6Var != null) {
                    fb6Var.E0();
                    return;
                }
                return;
            case 5:
                ((f31) obj).b();
                return;
            case 6:
                ((oe6) obj).a.E0.setVisibility(8);
                return;
            case 7:
                ze6 ze6Var = (ze6) obj;
                LaunchActivity launchActivity = ze6Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    ze6Var.requestLayout();
                    return;
                }
                return;
            case 8:
                kh6 kh6Var = ((ch6) obj).c;
                kh6Var.q1.presentFragment(elb.m0(kh6Var.a1(), true));
                return;
            case 9:
                cj6 cj6Var = (cj6) obj;
                vh9 vh9Var = cj6Var.d;
                if (vh9Var != null) {
                    cj6Var.q0(vh9Var.getCurrentLink());
                    return;
                }
                return;
            case 10:
                xl6 xl6Var = (xl6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = xl6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    wl6 wl6Var = (wl6) obj2;
                    if (wl6Var.b && uptimeMillis - wl6Var.c > 5000) {
                        arrayList.remove(wl6Var);
                        xl6Var.removeView(wl6Var);
                    }
                }
                m46 m46Var = xl6Var.h;
                xl6Var.removeCallbacks(m46Var);
                if (!arrayList.isEmpty()) {
                    xl6Var.postDelayed(m46Var, 500L);
                    return;
                }
                return;
            case 11:
                qm6 qm6Var = (qm6) obj;
                ArrayList arrayList3 = qm6Var.s;
                m46 m46Var2 = qm6Var.I;
                if (m46Var2 != null) {
                    an.r(m46Var2);
                    qm6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(qm6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    pm6 pm6Var = (pm6) arrayList3.get(size2);
                    ArrayList arrayList4 = pm6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            om6 om6Var = (om6) obj3;
                            long j = om6Var.g;
                            if (j <= 0 || currentTime - om6Var.d > gs5.b(pm6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new cm6(qm6Var, (byte) 0));
                qm6Var.n.O(true);
                qm6Var.t(true);
                qm6Var.l();
                return;
            case 12:
                hv8 hv8Var = ((bn6) obj).e.a;
                if (hv8Var != null) {
                    hv8Var.e();
                    return;
                }
                return;
            case 13:
                ((SurfaceTexture) obj).release();
                return;
            case 14:
                if (!((qo6) ((tl) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    qo6.D0().Y0();
                    return;
                }
                return;
            case 15:
                try {
                    oo9 currentListView = ((vp6) obj).c0.U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 16:
                EditTextBoldCursor[] editTextBoldCursorArr = ((os6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    an.J3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 17:
                rs6 rs6Var = (rs6) obj;
                tj9 tj9Var = rs6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = rs6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    rs6Var.H.d2(editTextBoldCursor2);
                    tj9Var.getAnimatedDrawable().J(0, false, false);
                    tj9Var.d();
                    return;
                }
                return;
            case 18:
                ((tj9) obj).d();
                return;
            case 19:
                double currentTimeMillis = System.currentTimeMillis();
                ys6 ys6Var = (ys6) ((u34) obj).b;
                double d = ys6Var.U;
                au6 au6Var = ys6Var.w;
                ys6Var.U = currentTimeMillis;
                int i3 = (int) (ys6Var.T - (currentTimeMillis - d));
                ys6Var.T = i3;
                if (i3 >= 1000) {
                    int i4 = i3 / 1000;
                    int i5 = i4 / 60;
                    int i6 = i4 - (i5 * 60);
                    au6Var.setTextSize(1, 13.0f);
                    int i7 = ys6Var.I;
                    if (i7 != 4 && i7 != 3 && i7 != 11) {
                        if (i7 == 2) {
                            au6Var.setText(qo6.a0(null, null, 2131744823, Integer.valueOf(i5), Integer.valueOf(i6)));
                            return;
                        }
                        return;
                    }
                    au6Var.setText(qo6.a0(null, null, 2131752572, Integer.valueOf(i5), Integer.valueOf(i6)));
                    return;
                }
                ys6Var.q();
                int i8 = ys6Var.I;
                if (i8 == 3 || i8 == 4 || i8 == 2 || i8 == 11) {
                    au6Var.setTextSize(1, 15.0f);
                    int i9 = ys6Var.I;
                    if (i9 == 4) {
                        au6Var.setText(qo6.M0(2131745739, null));
                    } else if (i9 == 15) {
                        au6Var.setText(qo6.M0(2131751370, null));
                    } else if (i9 != 11 && i9 != 3) {
                        au6Var.setText(an.J2(qo6.M0(2131745740, null), true, 0.0f, 0.0f));
                    } else {
                        au6Var.setText(qo6.M0(2131745738, null));
                    }
                    int i10 = ord.J9;
                    qsd.X(au6Var, i10, null);
                    au6Var.setTag(2131296388, Integer.valueOf(i10));
                    return;
                }
                return;
            case 20:
                double currentTimeMillis2 = System.currentTimeMillis();
                cu6 cu6Var = ((bu6) obj).b;
                double d2 = currentTimeMillis2 - cu6Var.h0;
                cu6Var.h0 = currentTimeMillis2;
                int i11 = (int) (cu6Var.f0 - d2);
                cu6Var.f0 = i11;
                if (i11 <= 1000) {
                    cu6.n(cu6Var);
                    cu6Var.w.setVisibility(8);
                    au6 au6Var2 = cu6Var.y;
                    if (au6Var2 != null) {
                        au6Var2.setVisibility(0);
                    }
                    cu6Var.s();
                    return;
                }
                return;
            case 21:
                double currentTimeMillis3 = System.currentTimeMillis();
                cu6 cu6Var2 = ((bu6) obj).b;
                double d3 = cu6Var2.g0;
                au6 au6Var3 = cu6Var2.w;
                cu6Var2.g0 = currentTimeMillis3;
                int i12 = (int) (cu6Var2.e0 - (currentTimeMillis3 - d3));
                cu6Var2.e0 = i12;
                if (i12 >= 1000) {
                    int i13 = i12 / 1000;
                    int i14 = i13 / 60;
                    int i15 = i13 - (i14 * 60);
                    int i16 = cu6Var2.m0;
                    if (i16 != 4 && i16 != 3 && i16 != 11) {
                        if (cu6Var2.l0 == 2 && (i16 == 2 || i16 == 17 || i16 == 16)) {
                            au6Var3.setText(qo6.a0("ResendSmsAvailableIn", null, 2131745680, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else if (i16 == 2 || i16 == 17 || i16 == 16) {
                            au6Var3.setText(qo6.a0("SmsAvailableIn", null, 2131744824, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else {
                            return;
                        }
                    }
                    au6Var3.setText(qo6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i14), Integer.valueOf(i15)));
                    return;
                }
                cu6Var2.t();
                int i17 = cu6Var2.m0;
                if (i17 == 3 || i17 == 4 || i17 == 2 || i17 == 17 || i17 == 16 || i17 == 11) {
                    if (i17 == 4) {
                        au6Var3.setText(qo6.M0(2131745739, "RequestCallButton"));
                    } else if (i17 != 11 && i17 != 3) {
                        au6Var3.setText(qo6.M0(2131745737, "RequestSmsButton"));
                    } else {
                        au6Var3.setText(qo6.M0(2131745738, null));
                    }
                    int i18 = ord.J9;
                    qsd.X(au6Var3, i18, null);
                    au6Var3.setTag(2131296388, Integer.valueOf(i18));
                    return;
                }
                return;
            case 22:
                ((oi5) obj).run();
                return;
            case 23:
                ((nw6) obj).q();
                return;
            case 24:
                vx6 vx6Var = (vx6) obj;
                vx6Var.k = false;
                vx6Var.e();
                return;
            case 25:
                zy6 zy6Var = (zy6) obj;
                if (zy6Var.d) {
                    zy6Var.e = true;
                    zy6Var.r = false;
                    zy6Var.f = 0.0f;
                    zy6Var.h = SystemClock.uptimeMillis();
                    zy6Var.invalidate();
                    return;
                }
                return;
            case 26:
                ((q17) obj).d();
                return;
            case 27:
                r17 r17Var = (r17) obj;
                if (!r17Var.a) {
                    r17Var.a = true;
                    r17Var.b = null;
                    r17Var.c = null;
                    pf5 pf5Var = r17Var.d;
                    r17Var.d = null;
                    if (pf5Var != null) {
                        pf5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                y17 y17Var = (y17) obj;
                try {
                    u04 u04Var = new u04();
                    u04Var.b = y17Var;
                    Thread thread = new Thread(u04Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                ((o51) obj).f();
                return;
        }
    }
}
