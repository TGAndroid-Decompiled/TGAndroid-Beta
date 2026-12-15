package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class nkb implements re9 {
    public final nlb a;

    public nkb(nlb nlbVar) {
        this.a = nlbVar;
    }

    public final void a() {
        whb a;
        nlb nlbVar = this.a;
        ArrayList<whb> content = nlbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            nlbVar.L1 = a;
        } else {
            a = whb.a(nlbVar.B0.getLayout(), nlbVar.B0.getContent());
            nlbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        nlbVar.P1 = i;
        kkb kkbVar = nlbVar.R0;
        if (kkbVar != null) {
            kkbVar.a(i);
        }
        tjb.a(nlbVar.c, nlbVar.L1);
        nlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        nlb nlbVar = this.a;
        skb skbVar = nlbVar.C0;
        if (skbVar != null && !nlbVar.T1 && !nlbVar.Q1 && skbVar.isInited()) {
            nlb nlbVar2 = this.a;
            if (nlbVar2.g0 == 0) {
                sm5 sm5Var = nlbVar2.n1;
                if (sm5Var != null) {
                    sm5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    nlb nlbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) nlbVar3.v2.get(nlbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                ij7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                mo4 mo4Var = this.a.s;
                if (q0) {
                    mo4Var.c(null);
                } else {
                    mo4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        nlb nlbVar = this.a;
        if (nlbVar.g0 == 0 && !nlbVar.Q1 && !nlbVar.R1) {
            Activity activity = nlbVar.b;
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
                nlbVar.d(true);
            }
        }
    }

    public final void d() {
        skb skbVar;
        nlb nlbVar = this.a;
        if (!nlbVar.Q1 && !nlbVar.T1 && nlbVar.g0 == 0 && (skbVar = nlbVar.C0) != null && skbVar.isInited()) {
            nlbVar.X0.f(true);
            File file = nlbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                nlbVar.H1 = null;
            }
            ud1 ud1Var = nlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            nlbVar.H1 = whb.w(nlbVar.c, "jpg");
            nlbVar.Q1 = true;
            nlbVar.n();
            nlbVar.d2 = false;
            if (nlbVar.C0.isFrontface() && nlbVar.u2 == 1) {
                nlbVar.o();
            }
            if (nlbVar.q0()) {
                mo4 mo4Var = nlbVar.s;
                kq9 kq9Var = new kq9(this, (byte) 19);
                mo4Var.h(mo4Var.p);
                mo4Var.e(1.0f, 320L, new ho4(mo4Var, kq9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        nlb nlbVar = this.a;
        if (!nlbVar.S1 && nlbVar.R1) {
            nlbVar.S1 = true;
            lkb lkbVar = new lkb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            bm.g3(lkbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        skb skbVar;
        nlb nlbVar = this.a;
        if (!nlbVar.R1 && !nlbVar.S1 && !nlbVar.T1 && nlbVar.g0 == 0 && (skbVar = nlbVar.C0) != null && skbVar.getCameraSession() != null) {
            sm5 sm5Var = nlbVar.m1;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            sm5 sm5Var2 = nlbVar.n1;
            if (sm5Var2 != null) {
                sm5Var2.f(true);
            }
            nlbVar.X0.f(true);
            nlbVar.R1 = true;
            ud1 ud1Var = nlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            File file = nlbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                nlbVar.H1 = null;
            }
            nlbVar.H1 = whb.w(nlbVar.c, "mp4");
            nlbVar.n();
            nlbVar.d2 = false;
            if (nlbVar.C0.isFrontface() && nlbVar.u2 == 1) {
                nlbVar.o();
            }
            if (nlbVar.q0()) {
                nlbVar.s.c(new mkb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        nlb nlbVar = this.a;
        if (nlbVar.C0 != null) {
            CameraController.getInstance().recordVideo(nlbVar.C0.getCameraSessionObject(), nlbVar.H1, false, new jpa(this, (byte) 21), new mkb(this, runnable, z), nlbVar.C0, true);
            boolean z3 = true;
            if (nlbVar.P1 != 1) {
                nlbVar.P1 = 1;
                nlbVar.J0.a(false, true);
                if (nlbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nlbVar.i0(z2, true);
                nlbVar.R0.a(nlbVar.P1);
                se9 se9Var = nlbVar.P0;
                if (nlbVar.P1 != 1) {
                    z3 = false;
                }
                se9Var.o0 = -1.0f;
                se9Var.p0 = z3;
                se9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.qmc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nkb.h(qmc):void");
    }
}
