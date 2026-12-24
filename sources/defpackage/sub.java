package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class sub implements mn9 {
    public final svb a;

    public sub(svb svbVar) {
        this.a = svbVar;
    }

    public final void a() {
        bsb a;
        svb svbVar = this.a;
        ArrayList<bsb> content = svbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            svbVar.O1 = a;
        } else {
            a = bsb.a(svbVar.E0.getLayout(), svbVar.E0.getContent());
            svbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        svbVar.S1 = i;
        pub pubVar = svbVar.U0;
        if (pubVar != null) {
            pubVar.a(i);
        }
        ytb.a(svbVar.c, svbVar.O1);
        svbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        svb svbVar = this.a;
        yub yubVar = svbVar.F0;
        if (yubVar != null && !svbVar.W1 && !svbVar.T1 && yubVar.isInited()) {
            svb svbVar2 = this.a;
            if (svbVar2.j0 == 0) {
                ws5 ws5Var = svbVar2.q1;
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                    svb svbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) svbVar3.y2.get(svbVar3.x2)).commit();
                }
                this.a.F0.switchCamera();
                pq7.f1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                nt4 nt4Var = this.a.s;
                if (q0) {
                    nt4Var.c(null);
                } else {
                    nt4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        svb svbVar = this.a;
        if (svbVar.j0 == 0 && !svbVar.T1 && !svbVar.U1) {
            Activity activity = svbVar.b;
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
                svbVar.d(true);
            }
        }
    }

    public final void d() {
        yub yubVar;
        svb svbVar = this.a;
        if (!svbVar.T1 && !svbVar.W1 && svbVar.j0 == 0 && (yubVar = svbVar.F0) != null && yubVar.isInited()) {
            svbVar.a1.f(true);
            File file = svbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                svbVar.K1 = null;
            }
            lf1 lf1Var = svbVar.G0;
            if (lf1Var != null) {
                lf1Var.g(true);
            }
            svbVar.K1 = bsb.w(svbVar.c, "jpg");
            svbVar.T1 = true;
            svbVar.n();
            svbVar.g2 = false;
            if (svbVar.F0.isFrontface() && svbVar.x2 == 1) {
                svbVar.o();
            }
            if (svbVar.q0()) {
                nt4 nt4Var = svbVar.s;
                fz9 fz9Var = new fz9(this, (byte) 22);
                nt4Var.h(nt4Var.p);
                nt4Var.e(1.0f, 320L, new it4(nt4Var, fz9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        svb svbVar = this.a;
        if (!svbVar.V1 && svbVar.U1) {
            svbVar.V1 = true;
            qub qubVar = new qub(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            cn.h3(qubVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        yub yubVar;
        svb svbVar = this.a;
        if (!svbVar.U1 && !svbVar.V1 && !svbVar.W1 && svbVar.j0 == 0 && (yubVar = svbVar.F0) != null && yubVar.getCameraSession() != null) {
            ws5 ws5Var = svbVar.p1;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            ws5 ws5Var2 = svbVar.q1;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
            }
            svbVar.a1.f(true);
            svbVar.U1 = true;
            lf1 lf1Var = svbVar.G0;
            if (lf1Var != null) {
                lf1Var.g(true);
            }
            File file = svbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                svbVar.K1 = null;
            }
            svbVar.K1 = bsb.w(svbVar.c, "mp4");
            svbVar.n();
            svbVar.g2 = false;
            if (svbVar.F0.isFrontface() && svbVar.x2 == 1) {
                svbVar.o();
            }
            if (svbVar.q0()) {
                svbVar.s.c(new rub(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        svb svbVar = this.a;
        if (svbVar.F0 != null) {
            CameraController.getInstance().recordVideo(svbVar.F0.getCameraSessionObject(), svbVar.K1, false, new wka(this, (byte) 27), new rub(this, runnable, z), svbVar.F0, true);
            boolean z3 = true;
            if (svbVar.S1 != 1) {
                svbVar.S1 = 1;
                svbVar.M0.a(false, true);
                if (svbVar.S1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                svbVar.i0(z2, true);
                svbVar.U0.a(svbVar.S1);
                nn9 nn9Var = svbVar.S0;
                if (svbVar.S1 != 1) {
                    z3 = false;
                }
                nn9Var.r0 = -1.0f;
                nn9Var.s0 = z3;
                nn9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.kyc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sub.h(kyc):void");
    }
}
