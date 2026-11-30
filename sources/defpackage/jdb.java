package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class jdb implements b89 {
    public final jeb a;

    public jdb(jeb jebVar) {
        this.a = jebVar;
    }

    public final void a() {
        rab a;
        jeb jebVar = this.a;
        ArrayList<rab> content = jebVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            jebVar.L1 = a;
        } else {
            a = rab.a(jebVar.B0.getLayout(), jebVar.B0.getContent());
            jebVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        jebVar.P1 = i;
        gdb gdbVar = jebVar.R0;
        if (gdbVar != null) {
            gdbVar.a(i);
        }
        qcb.a(jebVar.c, jebVar.L1);
        jebVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        jeb jebVar = this.a;
        odb odbVar = jebVar.C0;
        if (odbVar != null && !jebVar.T1 && !jebVar.Q1 && odbVar.isInited()) {
            jeb jebVar2 = this.a;
            if (jebVar2.g0 == 0) {
                jh5 jh5Var = jebVar2.n1;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    jeb jebVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) jebVar3.v2.get(jebVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                ce7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                nl4 nl4Var = this.a.s;
                if (q0) {
                    nl4Var.c(null);
                } else {
                    nl4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        jeb jebVar = this.a;
        if (jebVar.g0 == 0 && !jebVar.Q1 && !jebVar.R1) {
            Activity activity = jebVar.b;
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
                jebVar.d(true);
            }
        }
    }

    public final void d() {
        odb odbVar;
        jeb jebVar = this.a;
        if (!jebVar.Q1 && !jebVar.T1 && jebVar.g0 == 0 && (odbVar = jebVar.C0) != null && odbVar.isInited()) {
            jebVar.X0.f(true);
            File file = jebVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                jebVar.H1 = null;
            }
            v09 v09Var = jebVar.D0;
            if (v09Var != null) {
                v09Var.f(true);
            }
            jebVar.H1 = rab.w(jebVar.c, "jpg");
            jebVar.Q1 = true;
            jebVar.n();
            jebVar.d2 = false;
            if (jebVar.C0.isFrontface() && jebVar.u2 == 1) {
                jebVar.o();
            }
            if (jebVar.q0()) {
                nl4 nl4Var = jebVar.s;
                ak9 ak9Var = new ak9(this, (byte) 18);
                nl4Var.h(nl4Var.p);
                nl4Var.e(1.0f, 320L, new il4(nl4Var, ak9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        jeb jebVar = this.a;
        if (!jebVar.S1 && jebVar.R1) {
            jebVar.S1 = true;
            hdb hdbVar = new hdb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            gl.e3(hdbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        odb odbVar;
        jeb jebVar = this.a;
        if (!jebVar.R1 && !jebVar.S1 && !jebVar.T1 && jebVar.g0 == 0 && (odbVar = jebVar.C0) != null && odbVar.getCameraSession() != null) {
            jh5 jh5Var = jebVar.m1;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            jh5 jh5Var2 = jebVar.n1;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
            }
            jebVar.X0.f(true);
            jebVar.R1 = true;
            v09 v09Var = jebVar.D0;
            if (v09Var != null) {
                v09Var.f(true);
            }
            File file = jebVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                jebVar.H1 = null;
            }
            jebVar.H1 = rab.w(jebVar.c, "mp4");
            jebVar.n();
            jebVar.d2 = false;
            if (jebVar.C0.isFrontface() && jebVar.u2 == 1) {
                jebVar.o();
            }
            if (jebVar.q0()) {
                jebVar.s.c(new idb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        jeb jebVar = this.a;
        if (jebVar.C0 != null) {
            CameraController.getInstance().recordVideo(jebVar.C0.getCameraSessionObject(), jebVar.H1, false, new qia(this, (byte) 21), new idb(this, runnable, z), jebVar.C0, true);
            boolean z3 = true;
            if (jebVar.P1 != 1) {
                jebVar.P1 = 1;
                jebVar.J0.a(false, true);
                if (jebVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jebVar.i0(z2, true);
                jebVar.R0.a(jebVar.P1);
                c89 c89Var = jebVar.P0;
                if (jebVar.P1 != 1) {
                    z3 = false;
                }
                c89Var.o0 = -1.0f;
                c89Var.p0 = z3;
                c89Var.invalidate();
            }
        }
    }

    public final void h(defpackage.gfc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jdb.h(gfc):void");
    }
}
