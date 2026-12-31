package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class odb implements ja9 {
    public final neb a;

    public odb(neb nebVar) {
        this.a = nebVar;
    }

    public final void a() {
        bbb a;
        neb nebVar = this.a;
        ArrayList<bbb> content = nebVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            nebVar.O1 = a;
        } else {
            a = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
            nebVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        nebVar.S1 = i;
        ldb ldbVar = nebVar.U0;
        if (ldbVar != null) {
            ldbVar.a(i);
        }
        ra1.a(nebVar.c, nebVar.O1);
        nebVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        neb nebVar = this.a;
        tdb tdbVar = nebVar.F0;
        if (tdbVar != null && !nebVar.W1 && !nebVar.T1 && tdbVar.isInited()) {
            neb nebVar2 = this.a;
            if (nebVar2.j0 == 0) {
                wj5 wj5Var = nebVar2.q1;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                    neb nebVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) nebVar3.y2.get(nebVar3.x2)).commit();
                }
                this.a.F0.switchCamera();
                gg7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                xm4 xm4Var = this.a.s;
                if (q0) {
                    xm4Var.c(null);
                } else {
                    xm4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        neb nebVar = this.a;
        if (nebVar.j0 == 0 && !nebVar.T1 && !nebVar.U1) {
            Activity activity = nebVar.b;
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
                nebVar.d(true);
            }
        }
    }

    public final void d() {
        tdb tdbVar;
        neb nebVar = this.a;
        if (!nebVar.T1 && !nebVar.W1 && nebVar.j0 == 0 && (tdbVar = nebVar.F0) != null && tdbVar.isInited()) {
            nebVar.a1.f(true);
            File file = nebVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                nebVar.K1 = null;
            }
            n39 n39Var = nebVar.G0;
            if (n39Var != null) {
                n39Var.f(true);
            }
            nebVar.K1 = bbb.w(nebVar.c, "jpg");
            nebVar.T1 = true;
            nebVar.n();
            nebVar.g2 = false;
            if (nebVar.F0.isFrontface() && nebVar.x2 == 1) {
                nebVar.o();
            }
            if (nebVar.q0()) {
                xm4 xm4Var = nebVar.s;
                pk9 pk9Var = new pk9(this, (byte) 22);
                xm4Var.h(xm4Var.p);
                xm4Var.e(1.0f, 320L, new sm4(xm4Var, pk9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        neb nebVar = this.a;
        if (!nebVar.V1 && nebVar.U1) {
            nebVar.V1 = true;
            mdb mdbVar = new mdb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            pm.i3(mdbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        tdb tdbVar;
        neb nebVar = this.a;
        if (!nebVar.U1 && !nebVar.V1 && !nebVar.W1 && nebVar.j0 == 0 && (tdbVar = nebVar.F0) != null && tdbVar.getCameraSession() != null) {
            wj5 wj5Var = nebVar.p1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            wj5 wj5Var2 = nebVar.q1;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
            }
            nebVar.a1.f(true);
            nebVar.U1 = true;
            n39 n39Var = nebVar.G0;
            if (n39Var != null) {
                n39Var.f(true);
            }
            File file = nebVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                nebVar.K1 = null;
            }
            nebVar.K1 = bbb.w(nebVar.c, "mp4");
            nebVar.n();
            nebVar.g2 = false;
            if (nebVar.F0.isFrontface() && nebVar.x2 == 1) {
                nebVar.o();
            }
            if (nebVar.q0()) {
                nebVar.s.c(new ndb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        neb nebVar = this.a;
        if (nebVar.F0 != null) {
            CameraController.getInstance().recordVideo(nebVar.F0.getCameraSessionObject(), nebVar.K1, false, new i9b(this, (byte) 2), new ndb(this, runnable, z), nebVar.F0, true);
            boolean z3 = true;
            if (nebVar.S1 != 1) {
                nebVar.S1 = 1;
                nebVar.M0.a(false, true);
                if (nebVar.S1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nebVar.i0(z2, true);
                nebVar.U0.a(nebVar.S1);
                ka9 ka9Var = nebVar.S0;
                if (nebVar.S1 != 1) {
                    z3 = false;
                }
                ka9Var.r0 = -1.0f;
                ka9Var.s0 = z3;
                ka9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.yjf r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.odb.h(yjf):void");
    }
}
