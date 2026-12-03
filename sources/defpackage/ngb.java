package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class ngb implements cb9 {
    public final nhb a;

    public ngb(nhb nhbVar) {
        this.a = nhbVar;
    }

    public final void a() {
        vdb a;
        nhb nhbVar = this.a;
        ArrayList<vdb> content = nhbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            nhbVar.L1 = a;
        } else {
            a = vdb.a(nhbVar.B0.getLayout(), nhbVar.B0.getContent());
            nhbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        nhbVar.P1 = i;
        kgb kgbVar = nhbVar.R0;
        if (kgbVar != null) {
            kgbVar.a(i);
        }
        tfb.a(nhbVar.c, nhbVar.L1);
        nhbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        nhb nhbVar = this.a;
        sgb sgbVar = nhbVar.C0;
        if (sgbVar != null && !nhbVar.T1 && !nhbVar.Q1 && sgbVar.isInited()) {
            nhb nhbVar2 = this.a;
            if (nhbVar2.g0 == 0) {
                ek5 ek5Var = nhbVar2.n1;
                if (ek5Var != null) {
                    ek5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    nhb nhbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) nhbVar3.v2.get(nhbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                yg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                in4 in4Var = this.a.s;
                if (q0) {
                    in4Var.c(null);
                } else {
                    in4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        nhb nhbVar = this.a;
        if (nhbVar.g0 == 0 && !nhbVar.Q1 && !nhbVar.R1) {
            Activity activity = nhbVar.b;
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
                nhbVar.d(true);
            }
        }
    }

    public final void d() {
        sgb sgbVar;
        nhb nhbVar = this.a;
        if (!nhbVar.Q1 && !nhbVar.T1 && nhbVar.g0 == 0 && (sgbVar = nhbVar.C0) != null && sgbVar.isInited()) {
            nhbVar.X0.f(true);
            File file = nhbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                nhbVar.H1 = null;
            }
            gd1 gd1Var = nhbVar.D0;
            if (gd1Var != null) {
                gd1Var.g(true);
            }
            nhbVar.H1 = vdb.w(nhbVar.c, "jpg");
            nhbVar.Q1 = true;
            nhbVar.n();
            nhbVar.d2 = false;
            if (nhbVar.C0.isFrontface() && nhbVar.u2 == 1) {
                nhbVar.o();
            }
            if (nhbVar.q0()) {
                in4 in4Var = nhbVar.s;
                an9 an9Var = new an9(this, (byte) 18);
                in4Var.h(in4Var.p);
                in4Var.e(1.0f, 320L, new dn4(in4Var, an9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        nhb nhbVar = this.a;
        if (!nhbVar.S1 && nhbVar.R1) {
            nhbVar.S1 = true;
            lgb lgbVar = new lgb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            ol.e3(lgbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        sgb sgbVar;
        nhb nhbVar = this.a;
        if (!nhbVar.R1 && !nhbVar.S1 && !nhbVar.T1 && nhbVar.g0 == 0 && (sgbVar = nhbVar.C0) != null && sgbVar.getCameraSession() != null) {
            ek5 ek5Var = nhbVar.m1;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            ek5 ek5Var2 = nhbVar.n1;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
            }
            nhbVar.X0.f(true);
            nhbVar.R1 = true;
            gd1 gd1Var = nhbVar.D0;
            if (gd1Var != null) {
                gd1Var.g(true);
            }
            File file = nhbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                nhbVar.H1 = null;
            }
            nhbVar.H1 = vdb.w(nhbVar.c, "mp4");
            nhbVar.n();
            nhbVar.d2 = false;
            if (nhbVar.C0.isFrontface() && nhbVar.u2 == 1) {
                nhbVar.o();
            }
            if (nhbVar.q0()) {
                nhbVar.s.c(new mgb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        nhb nhbVar = this.a;
        if (nhbVar.C0 != null) {
            CameraController.getInstance().recordVideo(nhbVar.C0.getCameraSessionObject(), nhbVar.H1, false, new woa(this, (byte) 20), new mgb(this, runnable, z), nhbVar.C0, true);
            boolean z3 = true;
            if (nhbVar.P1 != 1) {
                nhbVar.P1 = 1;
                nhbVar.J0.a(false, true);
                if (nhbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nhbVar.i0(z2, true);
                nhbVar.R0.a(nhbVar.P1);
                db9 db9Var = nhbVar.P0;
                if (nhbVar.P1 != 1) {
                    z3 = false;
                }
                db9Var.o0 = -1.0f;
                db9Var.p0 = z3;
                db9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.pic r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngb.h(pic):void");
    }
}
