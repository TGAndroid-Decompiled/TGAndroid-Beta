package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class ufb implements ka9 {
    public final ugb a;

    public ufb(ugb ugbVar) {
        this.a = ugbVar;
    }

    public final void a() {
        cdb a;
        ugb ugbVar = this.a;
        ArrayList<cdb> content = ugbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            ugbVar.L1 = a;
        } else {
            a = cdb.a(ugbVar.B0.getLayout(), ugbVar.B0.getContent());
            ugbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        ugbVar.P1 = i;
        rfb rfbVar = ugbVar.R0;
        if (rfbVar != null) {
            rfbVar.a(i);
        }
        afb.a(ugbVar.c, ugbVar.L1);
        ugbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        ugb ugbVar = this.a;
        zfb zfbVar = ugbVar.C0;
        if (zfbVar != null && !ugbVar.T1 && !ugbVar.Q1 && zfbVar.isInited()) {
            ugb ugbVar2 = this.a;
            if (ugbVar2.g0 == 0) {
                lj5 lj5Var = ugbVar2.n1;
                if (lj5Var != null) {
                    lj5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    ugb ugbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) ugbVar3.v2.get(ugbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                fg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                qm4 qm4Var = this.a.s;
                if (q0) {
                    qm4Var.c(null);
                } else {
                    qm4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        ugb ugbVar = this.a;
        if (ugbVar.g0 == 0 && !ugbVar.Q1 && !ugbVar.R1) {
            Activity activity = ugbVar.b;
            if (activity != null) {
                boolean z2 = false;
                if (Build.VERSION.SDK_INT >= 33) {
                    if (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                        z2 = true;
                    }
                    if (z2) {
                        activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 114);
                    }
                } else {
                    if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        z2 = true;
                    }
                    if (z2) {
                        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 114);
                    }
                }
                z = !z2;
            } else {
                z = true;
            }
            if (z) {
                ugbVar.d(true);
            }
        }
    }

    public final void d() {
        zfb zfbVar;
        ugb ugbVar = this.a;
        if (!ugbVar.Q1 && !ugbVar.T1 && ugbVar.g0 == 0 && (zfbVar = ugbVar.C0) != null && zfbVar.isInited()) {
            ugbVar.X0.f(true);
            File file = ugbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ugbVar.H1 = null;
            }
            uc1 uc1Var = ugbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            ugbVar.H1 = cdb.w(ugbVar.c, "jpg");
            ugbVar.Q1 = true;
            ugbVar.n();
            ugbVar.d2 = false;
            if (ugbVar.C0.isFrontface() && ugbVar.u2 == 1) {
                ugbVar.o();
            }
            if (ugbVar.q0()) {
                qm4 qm4Var = ugbVar.s;
                km9 km9Var = new km9(this, (byte) 18);
                qm4Var.h(qm4Var.p);
                qm4Var.e(1.0f, 320L, new lm4(qm4Var, km9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        ugb ugbVar = this.a;
        if (!ugbVar.S1 && ugbVar.R1) {
            ugbVar.S1 = true;
            sfb sfbVar = new sfb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            gl.e3(sfbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        zfb zfbVar;
        ugb ugbVar = this.a;
        if (!ugbVar.R1 && !ugbVar.S1 && !ugbVar.T1 && ugbVar.g0 == 0 && (zfbVar = ugbVar.C0) != null && zfbVar.getCameraSession() != null) {
            lj5 lj5Var = ugbVar.m1;
            if (lj5Var != null) {
                lj5Var.f(true);
            }
            lj5 lj5Var2 = ugbVar.n1;
            if (lj5Var2 != null) {
                lj5Var2.f(true);
            }
            ugbVar.X0.f(true);
            ugbVar.R1 = true;
            uc1 uc1Var = ugbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            File file = ugbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ugbVar.H1 = null;
            }
            ugbVar.H1 = cdb.w(ugbVar.c, "mp4");
            ugbVar.n();
            ugbVar.d2 = false;
            if (ugbVar.C0.isFrontface() && ugbVar.u2 == 1) {
                ugbVar.o();
            }
            if (ugbVar.q0()) {
                ugbVar.s.c(new tfb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        ugb ugbVar = this.a;
        if (ugbVar.C0 != null) {
            CameraController.getInstance().recordVideo(ugbVar.C0.getCameraSessionObject(), ugbVar.H1, false, new cla(this, (byte) 21), new tfb(this, runnable, z), ugbVar.C0, true);
            boolean z3 = true;
            if (ugbVar.P1 != 1) {
                ugbVar.P1 = 1;
                ugbVar.J0.a(false, true);
                if (ugbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ugbVar.i0(z2, true);
                ugbVar.R0.a(ugbVar.P1);
                la9 la9Var = ugbVar.P0;
                if (ugbVar.P1 != 1) {
                    z3 = false;
                }
                la9Var.o0 = -1.0f;
                la9Var.p0 = z3;
                la9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.shc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufb.h(shc):void");
    }
}
