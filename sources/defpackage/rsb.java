package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class rsb implements sl9 {
    public final qtb a;

    public rsb(qtb qtbVar) {
        this.a = qtbVar;
    }

    public final void a() {
        aqb a;
        qtb qtbVar = this.a;
        ArrayList<aqb> content = qtbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            qtbVar.O1 = a;
        } else {
            a = aqb.a(qtbVar.E0.getLayout(), qtbVar.E0.getContent());
            qtbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        qtbVar.S1 = i;
        osb osbVar = qtbVar.U0;
        if (osbVar != null) {
            osbVar.a(i);
        }
        wrb.a(qtbVar.c, qtbVar.O1);
        qtbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        qtb qtbVar = this.a;
        wsb wsbVar = qtbVar.F0;
        if (wsbVar != null && !qtbVar.W1 && !qtbVar.T1 && wsbVar.isInited()) {
            qtb qtbVar2 = this.a;
            if (qtbVar2.j0 == 0) {
                pr5 pr5Var = qtbVar2.q1;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                    qtb qtbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) qtbVar3.y2.get(qtbVar3.x2)).commit();
                }
                this.a.F0.switchCamera();
                ep7.e1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                hs4 hs4Var = this.a.s;
                if (q0) {
                    hs4Var.c(null);
                } else {
                    hs4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        qtb qtbVar = this.a;
        if (qtbVar.j0 == 0 && !qtbVar.T1 && !qtbVar.U1) {
            Activity activity = qtbVar.b;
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
                qtbVar.d(true);
            }
        }
    }

    public final void d() {
        wsb wsbVar;
        qtb qtbVar = this.a;
        if (!qtbVar.T1 && !qtbVar.W1 && qtbVar.j0 == 0 && (wsbVar = qtbVar.F0) != null && wsbVar.isInited()) {
            qtbVar.a1.f(true);
            File file = qtbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                qtbVar.K1 = null;
            }
            le1 le1Var = qtbVar.G0;
            if (le1Var != null) {
                le1Var.h(true);
            }
            qtbVar.K1 = aqb.w(qtbVar.c, "jpg");
            qtbVar.T1 = true;
            qtbVar.n();
            qtbVar.g2 = false;
            if (qtbVar.F0.isFrontface() && qtbVar.x2 == 1) {
                qtbVar.o();
            }
            if (qtbVar.q0()) {
                hs4 hs4Var = qtbVar.s;
                nx9 nx9Var = new nx9(this, (byte) 19);
                hs4Var.h(hs4Var.p);
                hs4Var.e(1.0f, 320L, new cs4(hs4Var, nx9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        qtb qtbVar = this.a;
        if (!qtbVar.V1 && qtbVar.U1) {
            qtbVar.V1 = true;
            psb psbVar = new psb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            cm.g3(psbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        wsb wsbVar;
        qtb qtbVar = this.a;
        if (!qtbVar.U1 && !qtbVar.V1 && !qtbVar.W1 && qtbVar.j0 == 0 && (wsbVar = qtbVar.F0) != null && wsbVar.getCameraSession() != null) {
            pr5 pr5Var = qtbVar.p1;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            pr5 pr5Var2 = qtbVar.q1;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
            }
            qtbVar.a1.f(true);
            qtbVar.U1 = true;
            le1 le1Var = qtbVar.G0;
            if (le1Var != null) {
                le1Var.h(true);
            }
            File file = qtbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                qtbVar.K1 = null;
            }
            qtbVar.K1 = aqb.w(qtbVar.c, "mp4");
            qtbVar.n();
            qtbVar.g2 = false;
            if (qtbVar.F0.isFrontface() && qtbVar.x2 == 1) {
                qtbVar.o();
            }
            if (qtbVar.q0()) {
                qtbVar.s.c(new qsb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        qtb qtbVar = this.a;
        if (qtbVar.F0 != null) {
            CameraController.getInstance().recordVideo(qtbVar.F0.getCameraSessionObject(), qtbVar.K1, false, new uva(this, (byte) 23), new qsb(this, runnable, z), qtbVar.F0, true);
            boolean z3 = true;
            if (qtbVar.S1 != 1) {
                qtbVar.S1 = 1;
                qtbVar.M0.a(false, true);
                if (qtbVar.S1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qtbVar.i0(z2, true);
                qtbVar.U0.a(qtbVar.S1);
                tl9 tl9Var = qtbVar.S0;
                if (qtbVar.S1 != 1) {
                    z3 = false;
                }
                tl9Var.r0 = -1.0f;
                tl9Var.s0 = z3;
                tl9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.yvc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsb.h(yvc):void");
    }
}
