package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class sdb implements i89 {
    public final seb a;

    public sdb(seb sebVar) {
        this.a = sebVar;
    }

    public final void a() {
        zab a;
        seb sebVar = this.a;
        ArrayList<zab> content = sebVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            sebVar.L1 = a;
        } else {
            a = zab.a(sebVar.B0.getLayout(), sebVar.B0.getContent());
            sebVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        sebVar.P1 = i;
        pdb pdbVar = sebVar.R0;
        if (pdbVar != null) {
            pdbVar.a(i);
        }
        ycb.a(sebVar.c, sebVar.L1);
        sebVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        seb sebVar = this.a;
        xdb xdbVar = sebVar.C0;
        if (xdbVar != null && !sebVar.T1 && !sebVar.Q1 && xdbVar.isInited()) {
            seb sebVar2 = this.a;
            if (sebVar2.g0 == 0) {
                ei5 ei5Var = sebVar2.n1;
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    seb sebVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) sebVar3.v2.get(sebVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                ye7.f1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                vl4 vl4Var = this.a.s;
                if (q0) {
                    vl4Var.c(null);
                } else {
                    vl4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        seb sebVar = this.a;
        if (sebVar.g0 == 0 && !sebVar.Q1 && !sebVar.R1) {
            Activity activity = sebVar.b;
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
                sebVar.d(true);
            }
        }
    }

    public final void d() {
        xdb xdbVar;
        seb sebVar = this.a;
        if (!sebVar.Q1 && !sebVar.T1 && sebVar.g0 == 0 && (xdbVar = sebVar.C0) != null && xdbVar.isInited()) {
            sebVar.X0.f(true);
            File file = sebVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                sebVar.H1 = null;
            }
            d19 d19Var = sebVar.D0;
            if (d19Var != null) {
                d19Var.f(true);
            }
            sebVar.H1 = zab.w(sebVar.c, "jpg");
            sebVar.Q1 = true;
            sebVar.n();
            sebVar.d2 = false;
            if (sebVar.C0.isFrontface() && sebVar.u2 == 1) {
                sebVar.o();
            }
            if (sebVar.q0()) {
                vl4 vl4Var = sebVar.s;
                kk9 kk9Var = new kk9(this, (byte) 18);
                vl4Var.h(vl4Var.p);
                vl4Var.e(1.0f, 320L, new ql4(vl4Var, kk9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        seb sebVar = this.a;
        if (!sebVar.S1 && sebVar.R1) {
            sebVar.S1 = true;
            qdb qdbVar = new qdb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            hm.d3(qdbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        xdb xdbVar;
        seb sebVar = this.a;
        if (!sebVar.R1 && !sebVar.S1 && !sebVar.T1 && sebVar.g0 == 0 && (xdbVar = sebVar.C0) != null && xdbVar.getCameraSession() != null) {
            ei5 ei5Var = sebVar.m1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            ei5 ei5Var2 = sebVar.n1;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
            }
            sebVar.X0.f(true);
            sebVar.R1 = true;
            d19 d19Var = sebVar.D0;
            if (d19Var != null) {
                d19Var.f(true);
            }
            File file = sebVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                sebVar.H1 = null;
            }
            sebVar.H1 = zab.w(sebVar.c, "mp4");
            sebVar.n();
            sebVar.d2 = false;
            if (sebVar.C0.isFrontface() && sebVar.u2 == 1) {
                sebVar.o();
            }
            if (sebVar.q0()) {
                sebVar.s.c(new rdb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        seb sebVar = this.a;
        if (sebVar.C0 != null) {
            CameraController.getInstance().recordVideo(sebVar.C0.getCameraSessionObject(), sebVar.H1, false, new eha(this, (byte) 23), new rdb(this, runnable, z), sebVar.C0, true);
            boolean z3 = true;
            if (sebVar.P1 != 1) {
                sebVar.P1 = 1;
                sebVar.J0.a(false, true);
                if (sebVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sebVar.i0(z2, true);
                sebVar.R0.a(sebVar.P1);
                k89 k89Var = sebVar.P0;
                if (sebVar.P1 != 1) {
                    z3 = false;
                }
                k89Var.o0 = -1.0f;
                k89Var.p0 = z3;
                k89Var.invalidate();
            }
        }
    }

    public final void h(defpackage.rfc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdb.h(rfc):void");
    }
}
