package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class bjb implements pd9 {
    public final bkb a;

    public bjb(bkb bkbVar) {
        this.a = bkbVar;
    }

    public final void a() {
        kgb a;
        bkb bkbVar = this.a;
        ArrayList<kgb> content = bkbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            bkbVar.L1 = a;
        } else {
            a = kgb.a(bkbVar.B0.getLayout(), bkbVar.B0.getContent());
            bkbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        bkbVar.P1 = i;
        yib yibVar = bkbVar.R0;
        if (yibVar != null) {
            yibVar.a(i);
        }
        gib.a(bkbVar.c, bkbVar.L1);
        bkbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        bkb bkbVar = this.a;
        gjb gjbVar = bkbVar.C0;
        if (gjbVar != null && !bkbVar.T1 && !bkbVar.Q1 && gjbVar.isInited()) {
            bkb bkbVar2 = this.a;
            if (bkbVar2.g0 == 0) {
                xl5 xl5Var = bkbVar2.n1;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    bkb bkbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) bkbVar3.v2.get(bkbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                li7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                yn4 yn4Var = this.a.s;
                if (q0) {
                    yn4Var.c(null);
                } else {
                    yn4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        bkb bkbVar = this.a;
        if (bkbVar.g0 == 0 && !bkbVar.Q1 && !bkbVar.R1) {
            Activity activity = bkbVar.b;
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
                bkbVar.d(true);
            }
        }
    }

    public final void d() {
        gjb gjbVar;
        bkb bkbVar = this.a;
        if (!bkbVar.Q1 && !bkbVar.T1 && bkbVar.g0 == 0 && (gjbVar = bkbVar.C0) != null && gjbVar.isInited()) {
            bkbVar.X0.f(true);
            File file = bkbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bkbVar.H1 = null;
            }
            rd1 rd1Var = bkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            bkbVar.H1 = kgb.w(bkbVar.c, "jpg");
            bkbVar.Q1 = true;
            bkbVar.n();
            bkbVar.d2 = false;
            if (bkbVar.C0.isFrontface() && bkbVar.u2 == 1) {
                bkbVar.o();
            }
            if (bkbVar.q0()) {
                yn4 yn4Var = bkbVar.s;
                ox9 ox9Var = new ox9(this, (byte) 18);
                yn4Var.h(yn4Var.p);
                yn4Var.e(1.0f, 320L, new tn4(yn4Var, ox9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        bkb bkbVar = this.a;
        if (!bkbVar.S1 && bkbVar.R1) {
            bkbVar.S1 = true;
            zib zibVar = new zib(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            am.g3(zibVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        gjb gjbVar;
        bkb bkbVar = this.a;
        if (!bkbVar.R1 && !bkbVar.S1 && !bkbVar.T1 && bkbVar.g0 == 0 && (gjbVar = bkbVar.C0) != null && gjbVar.getCameraSession() != null) {
            xl5 xl5Var = bkbVar.m1;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            xl5 xl5Var2 = bkbVar.n1;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
            }
            bkbVar.X0.f(true);
            bkbVar.R1 = true;
            rd1 rd1Var = bkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            File file = bkbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                bkbVar.H1 = null;
            }
            bkbVar.H1 = kgb.w(bkbVar.c, "mp4");
            bkbVar.n();
            bkbVar.d2 = false;
            if (bkbVar.C0.isFrontface() && bkbVar.u2 == 1) {
                bkbVar.o();
            }
            if (bkbVar.q0()) {
                bkbVar.s.c(new ajb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        bkb bkbVar = this.a;
        if (bkbVar.C0 != null) {
            CameraController.getInstance().recordVideo(bkbVar.C0.getCameraSessionObject(), bkbVar.H1, false, new una(this, (byte) 22), new ajb(this, runnable, z), bkbVar.C0, true);
            boolean z3 = true;
            if (bkbVar.P1 != 1) {
                bkbVar.P1 = 1;
                bkbVar.J0.a(false, true);
                if (bkbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bkbVar.i0(z2, true);
                bkbVar.R0.a(bkbVar.P1);
                qd9 qd9Var = bkbVar.P0;
                if (bkbVar.P1 != 1) {
                    z3 = false;
                }
                qd9Var.o0 = -1.0f;
                qd9Var.p0 = z3;
                qd9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.xkc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.h(xkc):void");
    }
}
