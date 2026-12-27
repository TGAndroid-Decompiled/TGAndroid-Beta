package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class lub implements gn9 {
    public final lvb a;

    public lub(lvb lvbVar) {
        this.a = lvbVar;
    }

    public final void a() {
        urb a;
        lvb lvbVar = this.a;
        ArrayList<urb> content = lvbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            lvbVar.O1 = a;
        } else {
            a = urb.a(lvbVar.E0.getLayout(), lvbVar.E0.getContent());
            lvbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        lvbVar.S1 = i;
        iub iubVar = lvbVar.U0;
        if (iubVar != null) {
            iubVar.a(i);
        }
        rtb.a(lvbVar.c, lvbVar.O1);
        lvbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        lvb lvbVar = this.a;
        rub rubVar = lvbVar.F0;
        if (rubVar != null && !lvbVar.W1 && !lvbVar.T1 && rubVar.isInited()) {
            lvb lvbVar2 = this.a;
            if (lvbVar2.j0 == 0) {
                ns5 ns5Var = lvbVar2.q1;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                    lvb lvbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) lvbVar3.y2.get(lvbVar3.x2)).commit();
                }
                this.a.F0.switchCamera();
                kq7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                gt4 gt4Var = this.a.s;
                if (q0) {
                    gt4Var.c(null);
                } else {
                    gt4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        lvb lvbVar = this.a;
        if (lvbVar.j0 == 0 && !lvbVar.T1 && !lvbVar.U1) {
            Activity activity = lvbVar.b;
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
                lvbVar.d(true);
            }
        }
    }

    public final void d() {
        rub rubVar;
        lvb lvbVar = this.a;
        if (!lvbVar.T1 && !lvbVar.W1 && lvbVar.j0 == 0 && (rubVar = lvbVar.F0) != null && rubVar.isInited()) {
            lvbVar.a1.f(true);
            File file = lvbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                lvbVar.K1 = null;
            }
            ff1 ff1Var = lvbVar.G0;
            if (ff1Var != null) {
                ff1Var.g(true);
            }
            lvbVar.K1 = urb.w(lvbVar.c, "jpg");
            lvbVar.T1 = true;
            lvbVar.n();
            lvbVar.g2 = false;
            if (lvbVar.F0.isFrontface() && lvbVar.x2 == 1) {
                lvbVar.o();
            }
            if (lvbVar.q0()) {
                gt4 gt4Var = lvbVar.s;
                rx9 rx9Var = new rx9(this, (byte) 22);
                gt4Var.h(gt4Var.p);
                gt4Var.e(1.0f, 320L, new bt4(gt4Var, rx9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        lvb lvbVar = this.a;
        if (!lvbVar.V1 && lvbVar.U1) {
            lvbVar.V1 = true;
            jub jubVar = new jub(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            an.i3(jubVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        rub rubVar;
        lvb lvbVar = this.a;
        if (!lvbVar.U1 && !lvbVar.V1 && !lvbVar.W1 && lvbVar.j0 == 0 && (rubVar = lvbVar.F0) != null && rubVar.getCameraSession() != null) {
            ns5 ns5Var = lvbVar.p1;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            ns5 ns5Var2 = lvbVar.q1;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
            }
            lvbVar.a1.f(true);
            lvbVar.U1 = true;
            ff1 ff1Var = lvbVar.G0;
            if (ff1Var != null) {
                ff1Var.g(true);
            }
            File file = lvbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                lvbVar.K1 = null;
            }
            lvbVar.K1 = urb.w(lvbVar.c, "mp4");
            lvbVar.n();
            lvbVar.g2 = false;
            if (lvbVar.F0.isFrontface() && lvbVar.x2 == 1) {
                lvbVar.o();
            }
            if (lvbVar.q0()) {
                lvbVar.s.c(new kub(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        lvb lvbVar = this.a;
        if (lvbVar.F0 != null) {
            CameraController.getInstance().recordVideo(lvbVar.F0.getCameraSessionObject(), lvbVar.K1, false, new qha(this, (byte) 28), new kub(this, runnable, z), lvbVar.F0, true);
            boolean z3 = true;
            if (lvbVar.S1 != 1) {
                lvbVar.S1 = 1;
                lvbVar.M0.a(false, true);
                if (lvbVar.S1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lvbVar.i0(z2, true);
                lvbVar.U0.a(lvbVar.S1);
                hn9 hn9Var = lvbVar.S0;
                if (lvbVar.S1 != 1) {
                    z3 = false;
                }
                hn9Var.r0 = -1.0f;
                hn9Var.s0 = z3;
                hn9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.qhe r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lub.h(qhe):void");
    }
}
