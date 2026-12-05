package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class bib implements kc9 {
    public final bjb a;

    public bib(bjb bjbVar) {
        this.a = bjbVar;
    }

    public final void a() {
        lfb a;
        bjb bjbVar = this.a;
        ArrayList<lfb> content = bjbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            bjbVar.L1 = a;
        } else {
            a = lfb.a(bjbVar.B0.getLayout(), bjbVar.B0.getContent());
            bjbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        bjbVar.P1 = i;
        yhb yhbVar = bjbVar.R0;
        if (yhbVar != null) {
            yhbVar.a(i);
        }
        hhb.a(bjbVar.c, bjbVar.L1);
        bjbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        bjb bjbVar = this.a;
        gib gibVar = bjbVar.C0;
        if (gibVar != null && !bjbVar.T1 && !bjbVar.Q1 && gibVar.isInited()) {
            bjb bjbVar2 = this.a;
            if (bjbVar2.g0 == 0) {
                ok5 ok5Var = bjbVar2.n1;
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    bjb bjbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) bjbVar3.v2.get(bjbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                kh7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                tn4 tn4Var = this.a.s;
                if (q0) {
                    tn4Var.c(null);
                } else {
                    tn4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        bjb bjbVar = this.a;
        if (bjbVar.g0 == 0 && !bjbVar.Q1 && !bjbVar.R1) {
            Activity activity = bjbVar.b;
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
                bjbVar.d(true);
            }
        }
    }

    public final void d() {
        gib gibVar;
        bjb bjbVar = this.a;
        if (!bjbVar.Q1 && !bjbVar.T1 && bjbVar.g0 == 0 && (gibVar = bjbVar.C0) != null && gibVar.isInited()) {
            bjbVar.X0.f(true);
            File file = bjbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bjbVar.H1 = null;
            }
            hd1 hd1Var = bjbVar.D0;
            if (hd1Var != null) {
                hd1Var.g(true);
            }
            bjbVar.H1 = lfb.w(bjbVar.c, "jpg");
            bjbVar.Q1 = true;
            bjbVar.n();
            bjbVar.d2 = false;
            if (bjbVar.C0.isFrontface() && bjbVar.u2 == 1) {
                bjbVar.o();
            }
            if (bjbVar.q0()) {
                tn4 tn4Var = bjbVar.s;
                pw9 pw9Var = new pw9(this, (byte) 17);
                tn4Var.h(tn4Var.p);
                tn4Var.e(1.0f, 320L, new on4(tn4Var, pw9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        bjb bjbVar = this.a;
        if (!bjbVar.S1 && bjbVar.R1) {
            bjbVar.S1 = true;
            zhb zhbVar = new zhb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            pl.f3(zhbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        gib gibVar;
        bjb bjbVar = this.a;
        if (!bjbVar.R1 && !bjbVar.S1 && !bjbVar.T1 && bjbVar.g0 == 0 && (gibVar = bjbVar.C0) != null && gibVar.getCameraSession() != null) {
            ok5 ok5Var = bjbVar.m1;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            ok5 ok5Var2 = bjbVar.n1;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
            }
            bjbVar.X0.f(true);
            bjbVar.R1 = true;
            hd1 hd1Var = bjbVar.D0;
            if (hd1Var != null) {
                hd1Var.g(true);
            }
            File file = bjbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bjbVar.H1 = null;
            }
            bjbVar.H1 = lfb.w(bjbVar.c, "mp4");
            bjbVar.n();
            bjbVar.d2 = false;
            if (bjbVar.C0.isFrontface() && bjbVar.u2 == 1) {
                bjbVar.o();
            }
            if (bjbVar.q0()) {
                bjbVar.s.c(new aib(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        bjb bjbVar = this.a;
        if (bjbVar.C0 != null) {
            CameraController.getInstance().recordVideo(bjbVar.C0.getCameraSessionObject(), bjbVar.H1, false, new eqa(this, (byte) 20), new aib(this, runnable, z), bjbVar.C0, true);
            boolean z3 = true;
            if (bjbVar.P1 != 1) {
                bjbVar.P1 = 1;
                bjbVar.J0.a(false, true);
                if (bjbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bjbVar.i0(z2, true);
                bjbVar.R0.a(bjbVar.P1);
                lc9 lc9Var = bjbVar.P0;
                if (bjbVar.P1 != 1) {
                    z3 = false;
                }
                lc9Var.o0 = -1.0f;
                lc9Var.p0 = z3;
                lc9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.fkc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bib.h(fkc):void");
    }
}
