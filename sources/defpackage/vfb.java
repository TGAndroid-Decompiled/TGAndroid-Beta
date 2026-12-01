package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class vfb implements la9 {
    public final vgb a;

    public vfb(vgb vgbVar) {
        this.a = vgbVar;
    }

    public final void a() {
        ddb a;
        vgb vgbVar = this.a;
        ArrayList<ddb> content = vgbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            vgbVar.L1 = a;
        } else {
            a = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
            vgbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        vgbVar.P1 = i;
        sfb sfbVar = vgbVar.R0;
        if (sfbVar != null) {
            sfbVar.a(i);
        }
        bfb.a(vgbVar.c, vgbVar.L1);
        vgbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        vgb vgbVar = this.a;
        agb agbVar = vgbVar.C0;
        if (agbVar != null && !vgbVar.T1 && !vgbVar.Q1 && agbVar.isInited()) {
            vgb vgbVar2 = this.a;
            if (vgbVar2.g0 == 0) {
                kj5 kj5Var = vgbVar2.n1;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    vgb vgbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) vgbVar3.v2.get(vgbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                fg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                pm4 pm4Var = this.a.s;
                if (q0) {
                    pm4Var.c(null);
                } else {
                    pm4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        vgb vgbVar = this.a;
        if (vgbVar.g0 == 0 && !vgbVar.Q1 && !vgbVar.R1) {
            Activity activity = vgbVar.b;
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
                vgbVar.d(true);
            }
        }
    }

    public final void d() {
        agb agbVar;
        vgb vgbVar = this.a;
        if (!vgbVar.Q1 && !vgbVar.T1 && vgbVar.g0 == 0 && (agbVar = vgbVar.C0) != null && agbVar.isInited()) {
            vgbVar.X0.f(true);
            File file = vgbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                vgbVar.H1 = null;
            }
            uc1 uc1Var = vgbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            vgbVar.H1 = ddb.w(vgbVar.c, "jpg");
            vgbVar.Q1 = true;
            vgbVar.n();
            vgbVar.d2 = false;
            if (vgbVar.C0.isFrontface() && vgbVar.u2 == 1) {
                vgbVar.o();
            }
            if (vgbVar.q0()) {
                pm4 pm4Var = vgbVar.s;
                lm9 lm9Var = new lm9(this, (byte) 18);
                pm4Var.h(pm4Var.p);
                pm4Var.e(1.0f, 320L, new km4(pm4Var, lm9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        vgb vgbVar = this.a;
        if (!vgbVar.S1 && vgbVar.R1) {
            vgbVar.S1 = true;
            tfb tfbVar = new tfb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            gl.e3(tfbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        agb agbVar;
        vgb vgbVar = this.a;
        if (!vgbVar.R1 && !vgbVar.S1 && !vgbVar.T1 && vgbVar.g0 == 0 && (agbVar = vgbVar.C0) != null && agbVar.getCameraSession() != null) {
            kj5 kj5Var = vgbVar.m1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            kj5 kj5Var2 = vgbVar.n1;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
            }
            vgbVar.X0.f(true);
            vgbVar.R1 = true;
            uc1 uc1Var = vgbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            File file = vgbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                vgbVar.H1 = null;
            }
            vgbVar.H1 = ddb.w(vgbVar.c, "mp4");
            vgbVar.n();
            vgbVar.d2 = false;
            if (vgbVar.C0.isFrontface() && vgbVar.u2 == 1) {
                vgbVar.o();
            }
            if (vgbVar.q0()) {
                vgbVar.s.c(new ufb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        vgb vgbVar = this.a;
        if (vgbVar.C0 != null) {
            CameraController.getInstance().recordVideo(vgbVar.C0.getCameraSessionObject(), vgbVar.H1, false, new ioa(this, (byte) 20), new ufb(this, runnable, z), vgbVar.C0, true);
            boolean z3 = true;
            if (vgbVar.P1 != 1) {
                vgbVar.P1 = 1;
                vgbVar.J0.a(false, true);
                if (vgbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vgbVar.i0(z2, true);
                vgbVar.R0.a(vgbVar.P1);
                ma9 ma9Var = vgbVar.P0;
                if (vgbVar.P1 != 1) {
                    z3 = false;
                }
                ma9Var.o0 = -1.0f;
                ma9Var.p0 = z3;
                ma9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.vhc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfb.h(vhc):void");
    }
}
