package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class kib implements tc9 {
    public final kjb a;

    public kib(kjb kjbVar) {
        this.a = kjbVar;
    }

    public final void a() {
        ufb a;
        kjb kjbVar = this.a;
        ArrayList<ufb> content = kjbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            kjbVar.L1 = a;
        } else {
            a = ufb.a(kjbVar.B0.getLayout(), kjbVar.B0.getContent());
            kjbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        kjbVar.P1 = i;
        hib hibVar = kjbVar.R0;
        if (hibVar != null) {
            hibVar.a(i);
        }
        qhb.a(kjbVar.c, kjbVar.L1);
        kjbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        kjb kjbVar = this.a;
        pib pibVar = kjbVar.C0;
        if (pibVar != null && !kjbVar.T1 && !kjbVar.Q1 && pibVar.isInited()) {
            kjb kjbVar2 = this.a;
            if (kjbVar2.g0 == 0) {
                uk5 uk5Var = kjbVar2.n1;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    kjb kjbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) kjbVar3.v2.get(kjbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                qh7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                un4 un4Var = this.a.s;
                if (q0) {
                    un4Var.c(null);
                } else {
                    un4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        kjb kjbVar = this.a;
        if (kjbVar.g0 == 0 && !kjbVar.Q1 && !kjbVar.R1) {
            Activity activity = kjbVar.b;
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
                kjbVar.d(true);
            }
        }
    }

    public final void d() {
        pib pibVar;
        kjb kjbVar = this.a;
        if (!kjbVar.Q1 && !kjbVar.T1 && kjbVar.g0 == 0 && (pibVar = kjbVar.C0) != null && pibVar.isInited()) {
            kjbVar.X0.f(true);
            File file = kjbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kjbVar.H1 = null;
            }
            md1 md1Var = kjbVar.D0;
            if (md1Var != null) {
                md1Var.g(true);
            }
            kjbVar.H1 = ufb.w(kjbVar.c, "jpg");
            kjbVar.Q1 = true;
            kjbVar.n();
            kjbVar.d2 = false;
            if (kjbVar.C0.isFrontface() && kjbVar.u2 == 1) {
                kjbVar.o();
            }
            if (kjbVar.q0()) {
                un4 un4Var = kjbVar.s;
                ax9 ax9Var = new ax9(this, (byte) 17);
                un4Var.h(un4Var.p);
                un4Var.e(1.0f, 320L, new pn4(un4Var, ax9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        kjb kjbVar = this.a;
        if (!kjbVar.S1 && kjbVar.R1) {
            kjbVar.S1 = true;
            iib iibVar = new iib(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            ul.f3(iibVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        pib pibVar;
        kjb kjbVar = this.a;
        if (!kjbVar.R1 && !kjbVar.S1 && !kjbVar.T1 && kjbVar.g0 == 0 && (pibVar = kjbVar.C0) != null && pibVar.getCameraSession() != null) {
            uk5 uk5Var = kjbVar.m1;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = kjbVar.n1;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
            }
            kjbVar.X0.f(true);
            kjbVar.R1 = true;
            md1 md1Var = kjbVar.D0;
            if (md1Var != null) {
                md1Var.g(true);
            }
            File file = kjbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kjbVar.H1 = null;
            }
            kjbVar.H1 = ufb.w(kjbVar.c, "mp4");
            kjbVar.n();
            kjbVar.d2 = false;
            if (kjbVar.C0.isFrontface() && kjbVar.u2 == 1) {
                kjbVar.o();
            }
            if (kjbVar.q0()) {
                kjbVar.s.c(new jib(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        kjb kjbVar = this.a;
        if (kjbVar.C0 != null) {
            CameraController.getInstance().recordVideo(kjbVar.C0.getCameraSessionObject(), kjbVar.H1, false, new rqa(this, (byte) 20), new jib(this, runnable, z), kjbVar.C0, true);
            boolean z3 = true;
            if (kjbVar.P1 != 1) {
                kjbVar.P1 = 1;
                kjbVar.J0.a(false, true);
                if (kjbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kjbVar.i0(z2, true);
                kjbVar.R0.a(kjbVar.P1);
                uc9 uc9Var = kjbVar.P0;
                if (kjbVar.P1 != 1) {
                    z3 = false;
                }
                uc9Var.o0 = -1.0f;
                uc9Var.p0 = z3;
                uc9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.mkc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kib.h(mkc):void");
    }
}
