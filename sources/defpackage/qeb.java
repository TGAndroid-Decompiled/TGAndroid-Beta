package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class qeb implements h99 {
    public final qfb a;

    public qeb(qfb qfbVar) {
        this.a = qfbVar;
    }

    public final void a() {
        zbb a;
        qfb qfbVar = this.a;
        ArrayList<zbb> content = qfbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            qfbVar.L1 = a;
        } else {
            a = zbb.a(qfbVar.B0.getLayout(), qfbVar.B0.getContent());
            qfbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        qfbVar.P1 = i;
        neb nebVar = qfbVar.R0;
        if (nebVar != null) {
            nebVar.a(i);
        }
        wdb.a(qfbVar.c, qfbVar.L1);
        qfbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        qfb qfbVar = this.a;
        veb vebVar = qfbVar.C0;
        if (vebVar != null && !qfbVar.T1 && !qfbVar.Q1 && vebVar.isInited()) {
            qfb qfbVar2 = this.a;
            if (qfbVar2.g0 == 0) {
                ni5 ni5Var = qfbVar2.n1;
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    qfb qfbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) qfbVar3.v2.get(qfbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                ef7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                sl4 sl4Var = this.a.s;
                if (q0) {
                    sl4Var.c(null);
                } else {
                    sl4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        qfb qfbVar = this.a;
        if (qfbVar.g0 == 0 && !qfbVar.Q1 && !qfbVar.R1) {
            Activity activity = qfbVar.b;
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
                qfbVar.d(true);
            }
        }
    }

    public final void d() {
        veb vebVar;
        qfb qfbVar = this.a;
        if (!qfbVar.Q1 && !qfbVar.T1 && qfbVar.g0 == 0 && (vebVar = qfbVar.C0) != null && vebVar.isInited()) {
            qfbVar.X0.f(true);
            File file = qfbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                qfbVar.H1 = null;
            }
            jc1 jc1Var = qfbVar.D0;
            if (jc1Var != null) {
                jc1Var.g(true);
            }
            qfbVar.H1 = zbb.w(qfbVar.c, "jpg");
            qfbVar.Q1 = true;
            qfbVar.n();
            qfbVar.d2 = false;
            if (qfbVar.C0.isFrontface() && qfbVar.u2 == 1) {
                qfbVar.o();
            }
            if (qfbVar.q0()) {
                sl4 sl4Var = qfbVar.s;
                hl9 hl9Var = new hl9(this, (byte) 18);
                sl4Var.h(sl4Var.p);
                sl4Var.e(1.0f, 320L, new nl4(sl4Var, hl9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        qfb qfbVar = this.a;
        if (!qfbVar.S1 && qfbVar.R1) {
            qfbVar.S1 = true;
            oeb oebVar = new oeb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            hl.e3(oebVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        veb vebVar;
        qfb qfbVar = this.a;
        if (!qfbVar.R1 && !qfbVar.S1 && !qfbVar.T1 && qfbVar.g0 == 0 && (vebVar = qfbVar.C0) != null && vebVar.getCameraSession() != null) {
            ni5 ni5Var = qfbVar.m1;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            ni5 ni5Var2 = qfbVar.n1;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
            }
            qfbVar.X0.f(true);
            qfbVar.R1 = true;
            jc1 jc1Var = qfbVar.D0;
            if (jc1Var != null) {
                jc1Var.g(true);
            }
            File file = qfbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                qfbVar.H1 = null;
            }
            qfbVar.H1 = zbb.w(qfbVar.c, "mp4");
            qfbVar.n();
            qfbVar.d2 = false;
            if (qfbVar.C0.isFrontface() && qfbVar.u2 == 1) {
                qfbVar.o();
            }
            if (qfbVar.q0()) {
                qfbVar.s.c(new peb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        qfb qfbVar = this.a;
        if (qfbVar.C0 != null) {
            CameraController.getInstance().recordVideo(qfbVar.C0.getCameraSessionObject(), qfbVar.H1, false, new bna(this, (byte) 20), new peb(this, runnable, z), qfbVar.C0, true);
            boolean z3 = true;
            if (qfbVar.P1 != 1) {
                qfbVar.P1 = 1;
                qfbVar.J0.a(false, true);
                if (qfbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qfbVar.i0(z2, true);
                qfbVar.R0.a(qfbVar.P1);
                i99 i99Var = qfbVar.P0;
                if (qfbVar.P1 != 1) {
                    z3 = false;
                }
                i99Var.o0 = -1.0f;
                i99Var.p0 = z3;
                i99Var.invalidate();
            }
        }
    }

    public final void h(defpackage.ngc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qeb.h(ngc):void");
    }
}
