package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class ogb implements db9 {
    public final ohb a;

    public ogb(ohb ohbVar) {
        this.a = ohbVar;
    }

    public final void a() {
        wdb a;
        ohb ohbVar = this.a;
        ArrayList<wdb> content = ohbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            ohbVar.L1 = a;
        } else {
            a = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
            ohbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        ohbVar.P1 = i;
        lgb lgbVar = ohbVar.R0;
        if (lgbVar != null) {
            lgbVar.a(i);
        }
        ufb.a(ohbVar.c, ohbVar.L1);
        ohbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        ohb ohbVar = this.a;
        tgb tgbVar = ohbVar.C0;
        if (tgbVar != null && !ohbVar.T1 && !ohbVar.Q1 && tgbVar.isInited()) {
            ohb ohbVar2 = this.a;
            if (ohbVar2.g0 == 0) {
                gk5 gk5Var = ohbVar2.n1;
                if (gk5Var != null) {
                    gk5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    ohb ohbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) ohbVar3.v2.get(ohbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                ah7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                kn4 kn4Var = this.a.s;
                if (q0) {
                    kn4Var.c(null);
                } else {
                    kn4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        ohb ohbVar = this.a;
        if (ohbVar.g0 == 0 && !ohbVar.Q1 && !ohbVar.R1) {
            Activity activity = ohbVar.b;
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
                ohbVar.d(true);
            }
        }
    }

    public final void d() {
        tgb tgbVar;
        ohb ohbVar = this.a;
        if (!ohbVar.Q1 && !ohbVar.T1 && ohbVar.g0 == 0 && (tgbVar = ohbVar.C0) != null && tgbVar.isInited()) {
            ohbVar.X0.f(true);
            File file = ohbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ohbVar.H1 = null;
            }
            hd1 hd1Var = ohbVar.D0;
            if (hd1Var != null) {
                hd1Var.g(true);
            }
            ohbVar.H1 = wdb.w(ohbVar.c, "jpg");
            ohbVar.Q1 = true;
            ohbVar.n();
            ohbVar.d2 = false;
            if (ohbVar.C0.isFrontface() && ohbVar.u2 == 1) {
                ohbVar.o();
            }
            if (ohbVar.q0()) {
                kn4 kn4Var = ohbVar.s;
                bn9 bn9Var = new bn9(this, (byte) 18);
                kn4Var.h(kn4Var.p);
                kn4Var.e(1.0f, 320L, new fn4(kn4Var, bn9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        ohb ohbVar = this.a;
        if (!ohbVar.S1 && ohbVar.R1) {
            ohbVar.S1 = true;
            mgb mgbVar = new mgb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            pl.f3(mgbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        tgb tgbVar;
        ohb ohbVar = this.a;
        if (!ohbVar.R1 && !ohbVar.S1 && !ohbVar.T1 && ohbVar.g0 == 0 && (tgbVar = ohbVar.C0) != null && tgbVar.getCameraSession() != null) {
            gk5 gk5Var = ohbVar.m1;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            gk5 gk5Var2 = ohbVar.n1;
            if (gk5Var2 != null) {
                gk5Var2.f(true);
            }
            ohbVar.X0.f(true);
            ohbVar.R1 = true;
            hd1 hd1Var = ohbVar.D0;
            if (hd1Var != null) {
                hd1Var.g(true);
            }
            File file = ohbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ohbVar.H1 = null;
            }
            ohbVar.H1 = wdb.w(ohbVar.c, "mp4");
            ohbVar.n();
            ohbVar.d2 = false;
            if (ohbVar.C0.isFrontface() && ohbVar.u2 == 1) {
                ohbVar.o();
            }
            if (ohbVar.q0()) {
                ohbVar.s.c(new ngb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        ohb ohbVar = this.a;
        if (ohbVar.C0 != null) {
            CameraController.getInstance().recordVideo(ohbVar.C0.getCameraSessionObject(), ohbVar.H1, false, new xoa(this, (byte) 20), new ngb(this, runnable, z), ohbVar.C0, true);
            boolean z3 = true;
            if (ohbVar.P1 != 1) {
                ohbVar.P1 = 1;
                ohbVar.J0.a(false, true);
                if (ohbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ohbVar.i0(z2, true);
                ohbVar.R0.a(ohbVar.P1);
                eb9 eb9Var = ohbVar.P0;
                if (ohbVar.P1 != 1) {
                    z3 = false;
                }
                eb9Var.o0 = -1.0f;
                eb9Var.p0 = z3;
                eb9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.qic r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ogb.h(qic):void");
    }
}
