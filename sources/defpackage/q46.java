package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TimeZone;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class q46 implements Runnable {
    public final byte a;
    public final Object b;

    public q46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        s46 s46Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                long currentTimeMillis = System.currentTimeMillis();
                t46 t46Var = (t46) ((r46) obj).b;
                Intro.setPage(t46Var.L);
                Intro.setDate(((float) (currentTimeMillis - t46Var.N)) / 1000.0f);
                Intro.onDrawFrame(0);
                s46 s46Var2 = t46Var.M;
                if (s46Var2 != null && s46Var2.isAlive() && (eGLDisplay = (s46Var = t46Var.M).c) != null && (eGLSurface = s46Var.f) != null) {
                    try {
                        s46Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 1:
                t46 t46Var2 = (t46) ((jx0) obj).c;
                t46Var2.presentFragment(new bv6(), true);
                t46Var2.Q = true;
                return;
            case 2:
                ((s46) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 3:
                c56 c56Var = (c56) obj;
                c56Var.f.e.smoothScrollTo(0, c56Var.getHeight());
                return;
            case 4:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 5:
                ls4 ls4Var = (ls4) obj;
                qa6 qa6Var = (qa6) ls4Var.c;
                if (qa6Var == qa6.b) {
                    ls4Var.a(qa6.a, true);
                    return;
                } else if (qa6Var == qa6.c) {
                    ls4Var.a(qa6.d, true);
                    return;
                } else {
                    return;
                }
            case 6:
                kb6 kb6Var = ((fs8) obj).F1;
                if (kb6Var != null) {
                    kb6Var.E0();
                    return;
                }
                return;
            case 7:
                ((j31) obj).b();
                return;
            case 8:
                ((te6) obj).a.E0.setVisibility(8);
                return;
            case 9:
                ef6 ef6Var = (ef6) obj;
                LaunchActivity launchActivity = ef6Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    ef6Var.requestLayout();
                    return;
                }
                return;
            case 10:
                ph6 ph6Var = ((hh6) obj).c;
                ph6Var.q1.presentFragment(mkb.l0(ph6Var.a1(), true));
                return;
            case 11:
                gj6 gj6Var = (gj6) obj;
                bh9 bh9Var = gj6Var.d;
                if (bh9Var != null) {
                    gj6Var.p0(bh9Var.getCurrentLink());
                    return;
                }
                return;
            case 12:
                bm6 bm6Var = (bm6) obj;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = bm6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    am6 am6Var = (am6) obj2;
                    if (am6Var.b && uptimeMillis - am6Var.c > 5000) {
                        arrayList.remove(am6Var);
                        bm6Var.removeView(am6Var);
                    }
                }
                q46 q46Var = bm6Var.h;
                bm6Var.removeCallbacks(q46Var);
                if (!arrayList.isEmpty()) {
                    bm6Var.postDelayed(q46Var, 500L);
                    return;
                }
                return;
            case 13:
                um6 um6Var = (um6) obj;
                ArrayList arrayList3 = um6Var.s;
                q46 q46Var2 = um6Var.I;
                if (q46Var2 != null) {
                    cn.r(q46Var2);
                    um6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(um6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    tm6 tm6Var = (tm6) arrayList3.get(size2);
                    ArrayList arrayList4 = tm6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj3 = arrayList4.get(i2);
                            i2++;
                            sm6 sm6Var = (sm6) obj3;
                            long j = sm6Var.g;
                            if (j <= 0 || currentTime - sm6Var.d > ls5.b(tm6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new gm6(um6Var, (byte) 0));
                um6Var.n.O(true);
                um6Var.t(true);
                um6Var.l();
                return;
            case 14:
                lu8 lu8Var = ((fn6) obj).e.a;
                if (lu8Var != null) {
                    lu8Var.e();
                    return;
                }
                return;
            case 15:
                ((SurfaceTexture) obj).release();
                return;
            case 16:
                if (!((uo6) ((vl) obj).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    uo6.D0().Y0();
                    return;
                }
                return;
            case 17:
                try {
                    un9 currentListView = ((zp6) obj).c0.U0.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 18:
                EditTextBoldCursor[] editTextBoldCursorArr = ((ss6) obj).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cn.I3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 19:
                vs6 vs6Var = (vs6) obj;
                yi9 yi9Var = vs6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = vs6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    vs6Var.H.d2(editTextBoldCursor2);
                    yi9Var.getAnimatedDrawable().J(0, false, false);
                    yi9Var.d();
                    return;
                }
                return;
            case 20:
                ((yi9) obj).d();
                return;
            case 21:
                double currentTimeMillis2 = System.currentTimeMillis();
                ct6 ct6Var = (ct6) ((x34) obj).b;
                double d = ct6Var.U;
                du6 du6Var = ct6Var.w;
                ct6Var.U = currentTimeMillis2;
                int i3 = (int) (ct6Var.T - (currentTimeMillis2 - d));
                ct6Var.T = i3;
                if (i3 >= 1000) {
                    int i4 = i3 / 1000;
                    int i5 = i4 / 60;
                    int i6 = i4 - (i5 * 60);
                    du6Var.setTextSize(1, 13.0f);
                    int i7 = ct6Var.I;
                    if (i7 != 4 && i7 != 3 && i7 != 11) {
                        if (i7 == 2) {
                            du6Var.setText(uo6.a0(null, null, 2131744823, Integer.valueOf(i5), Integer.valueOf(i6)));
                            return;
                        }
                        return;
                    }
                    du6Var.setText(uo6.a0(null, null, 2131752572, Integer.valueOf(i5), Integer.valueOf(i6)));
                    return;
                }
                ct6Var.q();
                int i8 = ct6Var.I;
                if (i8 == 3 || i8 == 4 || i8 == 2 || i8 == 11) {
                    du6Var.setTextSize(1, 15.0f);
                    int i9 = ct6Var.I;
                    if (i9 == 4) {
                        du6Var.setText(uo6.M0(2131745739, null));
                    } else if (i9 == 15) {
                        du6Var.setText(uo6.M0(2131751370, null));
                    } else if (i9 != 11 && i9 != 3) {
                        du6Var.setText(cn.I2(uo6.M0(2131745740, null), true, 0.0f, 0.0f));
                    } else {
                        du6Var.setText(uo6.M0(2131745738, null));
                    }
                    int i10 = d7c.J9;
                    f8c.X(du6Var, i10, null);
                    du6Var.setTag(2131296388, Integer.valueOf(i10));
                    return;
                }
                return;
            case 22:
                double currentTimeMillis3 = System.currentTimeMillis();
                fu6 fu6Var = ((eu6) obj).b;
                double d2 = currentTimeMillis3 - fu6Var.h0;
                fu6Var.h0 = currentTimeMillis3;
                int i11 = (int) (fu6Var.f0 - d2);
                fu6Var.f0 = i11;
                if (i11 <= 1000) {
                    fu6.n(fu6Var);
                    fu6Var.w.setVisibility(8);
                    du6 du6Var2 = fu6Var.y;
                    if (du6Var2 != null) {
                        du6Var2.setVisibility(0);
                    }
                    fu6Var.s();
                    return;
                }
                return;
            case 23:
                double currentTimeMillis4 = System.currentTimeMillis();
                fu6 fu6Var2 = ((eu6) obj).b;
                double d3 = fu6Var2.g0;
                du6 du6Var3 = fu6Var2.w;
                fu6Var2.g0 = currentTimeMillis4;
                int i12 = (int) (fu6Var2.e0 - (currentTimeMillis4 - d3));
                fu6Var2.e0 = i12;
                if (i12 >= 1000) {
                    int i13 = i12 / 1000;
                    int i14 = i13 / 60;
                    int i15 = i13 - (i14 * 60);
                    int i16 = fu6Var2.m0;
                    if (i16 != 4 && i16 != 3 && i16 != 11) {
                        if (fu6Var2.l0 == 2 && (i16 == 2 || i16 == 17 || i16 == 16)) {
                            du6Var3.setText(uo6.a0("ResendSmsAvailableIn", null, 2131745680, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else if (i16 == 2 || i16 == 17 || i16 == 16) {
                            du6Var3.setText(uo6.a0("SmsAvailableIn", null, 2131744824, Integer.valueOf(i14), Integer.valueOf(i15)));
                            return;
                        } else {
                            return;
                        }
                    }
                    du6Var3.setText(uo6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i14), Integer.valueOf(i15)));
                    return;
                }
                fu6Var2.t();
                int i17 = fu6Var2.m0;
                if (i17 == 3 || i17 == 4 || i17 == 2 || i17 == 17 || i17 == 16 || i17 == 11) {
                    if (i17 == 4) {
                        du6Var3.setText(uo6.M0(2131745739, "RequestCallButton"));
                    } else if (i17 != 11 && i17 != 3) {
                        du6Var3.setText(uo6.M0(2131745737, "RequestSmsButton"));
                    } else {
                        du6Var3.setText(uo6.M0(2131745738, null));
                    }
                    int i18 = d7c.J9;
                    f8c.X(du6Var3, i18, null);
                    du6Var3.setTag(2131296388, Integer.valueOf(i18));
                    return;
                }
                return;
            case 24:
                ((ti5) obj).run();
                return;
            case 25:
                ((rw6) obj).q();
                return;
            case 26:
                ux6 ux6Var = (ux6) obj;
                ux6Var.k = false;
                ux6Var.e();
                return;
            case 27:
                ry6 ry6Var = (ry6) obj;
                if (ry6Var.d) {
                    ry6Var.e = true;
                    ry6Var.r = false;
                    ry6Var.f = 0.0f;
                    ry6Var.h = SystemClock.uptimeMillis();
                    ry6Var.invalidate();
                    return;
                }
                return;
            case 28:
                ((i17) obj).d();
                return;
            default:
                j17 j17Var = (j17) obj;
                if (!j17Var.a) {
                    j17Var.a = true;
                    j17Var.b = null;
                    j17Var.c = null;
                    tf5 tf5Var = j17Var.d;
                    j17Var.d = null;
                    if (tf5Var != null) {
                        tf5Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
