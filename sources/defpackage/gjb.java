package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class gjb implements yd9 {
    public final gkb a;

    public gjb(gkb gkbVar) {
        this.a = gkbVar;
    }

    public final void a() {
        pgb a;
        gkb gkbVar = this.a;
        ArrayList<pgb> content = gkbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            gkbVar.L1 = a;
        } else {
            a = pgb.a(gkbVar.B0.getLayout(), gkbVar.B0.getContent());
            gkbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        gkbVar.P1 = i;
        djb djbVar = gkbVar.R0;
        if (djbVar != null) {
            djbVar.a(i);
        }
        mib.a(gkbVar.c, gkbVar.L1);
        gkbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        gkb gkbVar = this.a;
        ljb ljbVar = gkbVar.C0;
        if (ljbVar != null && !gkbVar.T1 && !gkbVar.Q1 && ljbVar.isInited()) {
            gkb gkbVar2 = this.a;
            if (gkbVar2.g0 == 0) {
                yl5 yl5Var = gkbVar2.n1;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    gkb gkbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) gkbVar3.v2.get(gkbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                xi7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                zn4 zn4Var = this.a.s;
                if (q0) {
                    zn4Var.c(null);
                } else {
                    zn4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        gkb gkbVar = this.a;
        if (gkbVar.g0 == 0 && !gkbVar.Q1 && !gkbVar.R1) {
            Activity activity = gkbVar.b;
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
                gkbVar.d(true);
            }
        }
    }

    public final void d() {
        ljb ljbVar;
        gkb gkbVar = this.a;
        if (!gkbVar.Q1 && !gkbVar.T1 && gkbVar.g0 == 0 && (ljbVar = gkbVar.C0) != null && ljbVar.isInited()) {
            gkbVar.X0.f(true);
            File file = gkbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                gkbVar.H1 = null;
            }
            rd1 rd1Var = gkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            gkbVar.H1 = pgb.w(gkbVar.c, "jpg");
            gkbVar.Q1 = true;
            gkbVar.n();
            gkbVar.d2 = false;
            if (gkbVar.C0.isFrontface() && gkbVar.u2 == 1) {
                gkbVar.o();
            }
            if (gkbVar.q0()) {
                zn4 zn4Var = gkbVar.s;
                xx9 xx9Var = new xx9(this, (byte) 18);
                zn4Var.h(zn4Var.p);
                zn4Var.e(1.0f, 320L, new un4(zn4Var, xx9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        gkb gkbVar = this.a;
        if (!gkbVar.S1 && gkbVar.R1) {
            gkbVar.S1 = true;
            ejb ejbVar = new ejb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            bm.g3(ejbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        ljb ljbVar;
        gkb gkbVar = this.a;
        if (!gkbVar.R1 && !gkbVar.S1 && !gkbVar.T1 && gkbVar.g0 == 0 && (ljbVar = gkbVar.C0) != null && ljbVar.getCameraSession() != null) {
            yl5 yl5Var = gkbVar.m1;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            yl5 yl5Var2 = gkbVar.n1;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
            }
            gkbVar.X0.f(true);
            gkbVar.R1 = true;
            rd1 rd1Var = gkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            File file = gkbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                gkbVar.H1 = null;
            }
            gkbVar.H1 = pgb.w(gkbVar.c, "mp4");
            gkbVar.n();
            gkbVar.d2 = false;
            if (gkbVar.C0.isFrontface() && gkbVar.u2 == 1) {
                gkbVar.o();
            }
            if (gkbVar.q0()) {
                gkbVar.s.c(new fjb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        gkb gkbVar = this.a;
        if (gkbVar.C0 != null) {
            CameraController.getInstance().recordVideo(gkbVar.C0.getCameraSessionObject(), gkbVar.H1, false, new hoa(this, (byte) 21), new fjb(this, runnable, z), gkbVar.C0, true);
            boolean z3 = true;
            if (gkbVar.P1 != 1) {
                gkbVar.P1 = 1;
                gkbVar.J0.a(false, true);
                if (gkbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gkbVar.i0(z2, true);
                gkbVar.R0.a(gkbVar.P1);
                zd9 zd9Var = gkbVar.P0;
                if (gkbVar.P1 != 1) {
                    z3 = false;
                }
                zd9Var.o0 = -1.0f;
                zd9Var.p0 = z3;
                zd9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.glc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gjb.h(glc):void");
    }
}
