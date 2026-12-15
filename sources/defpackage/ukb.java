package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class ukb implements ue9 {
    public final ulb a;

    public ukb(ulb ulbVar) {
        this.a = ulbVar;
    }

    public final void a() {
        dib a;
        ulb ulbVar = this.a;
        ArrayList<dib> content = ulbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            ulbVar.L1 = a;
        } else {
            a = dib.a(ulbVar.B0.getLayout(), ulbVar.B0.getContent());
            ulbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        ulbVar.P1 = i;
        rkb rkbVar = ulbVar.R0;
        if (rkbVar != null) {
            rkbVar.a(i);
        }
        akb.a(ulbVar.c, ulbVar.L1);
        ulbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        ulb ulbVar = this.a;
        zkb zkbVar = ulbVar.C0;
        if (zkbVar != null && !ulbVar.T1 && !ulbVar.Q1 && zkbVar.isInited()) {
            ulb ulbVar2 = this.a;
            if (ulbVar2.g0 == 0) {
                um5 um5Var = ulbVar2.n1;
                if (um5Var != null) {
                    um5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    ulb ulbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) ulbVar3.v2.get(ulbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                lj7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                oo4 oo4Var = this.a.s;
                if (q0) {
                    oo4Var.c(null);
                } else {
                    oo4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        ulb ulbVar = this.a;
        if (ulbVar.g0 == 0 && !ulbVar.Q1 && !ulbVar.R1) {
            Activity activity = ulbVar.b;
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
                ulbVar.d(true);
            }
        }
    }

    public final void d() {
        zkb zkbVar;
        ulb ulbVar = this.a;
        if (!ulbVar.Q1 && !ulbVar.T1 && ulbVar.g0 == 0 && (zkbVar = ulbVar.C0) != null && zkbVar.isInited()) {
            ulbVar.X0.f(true);
            File file = ulbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ulbVar.H1 = null;
            }
            ud1 ud1Var = ulbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            ulbVar.H1 = dib.w(ulbVar.c, "jpg");
            ulbVar.Q1 = true;
            ulbVar.n();
            ulbVar.d2 = false;
            if (ulbVar.C0.isFrontface() && ulbVar.u2 == 1) {
                ulbVar.o();
            }
            if (ulbVar.q0()) {
                oo4 oo4Var = ulbVar.s;
                hp9 hp9Var = new hp9(this, (byte) 20);
                oo4Var.h(oo4Var.p);
                oo4Var.e(1.0f, 320L, new jo4(oo4Var, hp9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        ulb ulbVar = this.a;
        if (!ulbVar.S1 && ulbVar.R1) {
            ulbVar.S1 = true;
            skb skbVar = new skb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            bm.g3(skbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        zkb zkbVar;
        ulb ulbVar = this.a;
        if (!ulbVar.R1 && !ulbVar.S1 && !ulbVar.T1 && ulbVar.g0 == 0 && (zkbVar = ulbVar.C0) != null && zkbVar.getCameraSession() != null) {
            um5 um5Var = ulbVar.m1;
            if (um5Var != null) {
                um5Var.f(true);
            }
            um5 um5Var2 = ulbVar.n1;
            if (um5Var2 != null) {
                um5Var2.f(true);
            }
            ulbVar.X0.f(true);
            ulbVar.R1 = true;
            ud1 ud1Var = ulbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            File file = ulbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ulbVar.H1 = null;
            }
            ulbVar.H1 = dib.w(ulbVar.c, "mp4");
            ulbVar.n();
            ulbVar.d2 = false;
            if (ulbVar.C0.isFrontface() && ulbVar.u2 == 1) {
                ulbVar.o();
            }
            if (ulbVar.q0()) {
                ulbVar.s.c(new tkb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        ulb ulbVar = this.a;
        if (ulbVar.C0 != null) {
            CameraController.getInstance().recordVideo(ulbVar.C0.getCameraSessionObject(), ulbVar.H1, false, new mpa(this, (byte) 21), new tkb(this, runnable, z), ulbVar.C0, true);
            boolean z3 = true;
            if (ulbVar.P1 != 1) {
                ulbVar.P1 = 1;
                ulbVar.J0.a(false, true);
                if (ulbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ulbVar.i0(z2, true);
                ulbVar.R0.a(ulbVar.P1);
                ve9 ve9Var = ulbVar.P0;
                if (ulbVar.P1 != 1) {
                    z3 = false;
                }
                ve9Var.o0 = -1.0f;
                ve9Var.p0 = z3;
                ve9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.xmc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ukb.h(xmc):void");
    }
}
