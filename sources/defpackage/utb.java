package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class utb implements mm9 {
    public final uub a;

    public utb(uub uubVar) {
        this.a = uubVar;
    }

    public final void a() {
        crb a;
        uub uubVar = this.a;
        ArrayList<crb> content = uubVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            uubVar.O1 = a;
        } else {
            a = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
            uubVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        uubVar.S1 = i;
        rtb rtbVar = uubVar.U0;
        if (rtbVar != null) {
            rtbVar.a(i);
        }
        atb.a(uubVar.c, uubVar.O1);
        uubVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        uub uubVar = this.a;
        ztb ztbVar = uubVar.F0;
        if (ztbVar != null && !uubVar.W1 && !uubVar.T1 && ztbVar.isInited()) {
            uub uubVar2 = this.a;
            if (uubVar2.j0 == 0) {
                ss5 ss5Var = uubVar2.q1;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                    uub uubVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) uubVar3.y2.get(uubVar3.x2)).commit();
                }
                this.a.F0.switchCamera();
                cq7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                lt4 lt4Var = this.a.s;
                if (q0) {
                    lt4Var.c(null);
                } else {
                    lt4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        uub uubVar = this.a;
        if (uubVar.j0 == 0 && !uubVar.T1 && !uubVar.U1) {
            Activity activity = uubVar.b;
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
                uubVar.d(true);
            }
        }
    }

    public final void d() {
        ztb ztbVar;
        uub uubVar = this.a;
        if (!uubVar.T1 && !uubVar.W1 && uubVar.j0 == 0 && (ztbVar = uubVar.F0) != null && ztbVar.isInited()) {
            uubVar.a1.f(true);
            File file = uubVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                uubVar.K1 = null;
            }
            jf1 jf1Var = uubVar.G0;
            if (jf1Var != null) {
                jf1Var.g(true);
            }
            uubVar.K1 = crb.w(uubVar.c, "jpg");
            uubVar.T1 = true;
            uubVar.n();
            uubVar.g2 = false;
            if (uubVar.F0.isFrontface() && uubVar.x2 == 1) {
                uubVar.o();
            }
            if (uubVar.q0()) {
                lt4 lt4Var = uubVar.s;
                yw9 yw9Var = new yw9(this, (byte) 22);
                lt4Var.h(lt4Var.p);
                lt4Var.e(1.0f, 320L, new gt4(lt4Var, yw9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        uub uubVar = this.a;
        if (!uubVar.V1 && uubVar.U1) {
            uubVar.V1 = true;
            stb stbVar = new stb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            cn.h3(stbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        ztb ztbVar;
        uub uubVar = this.a;
        if (!uubVar.U1 && !uubVar.V1 && !uubVar.W1 && uubVar.j0 == 0 && (ztbVar = uubVar.F0) != null && ztbVar.getCameraSession() != null) {
            ss5 ss5Var = uubVar.p1;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            ss5 ss5Var2 = uubVar.q1;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
            }
            uubVar.a1.f(true);
            uubVar.U1 = true;
            jf1 jf1Var = uubVar.G0;
            if (jf1Var != null) {
                jf1Var.g(true);
            }
            File file = uubVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                uubVar.K1 = null;
            }
            uubVar.K1 = crb.w(uubVar.c, "mp4");
            uubVar.n();
            uubVar.g2 = false;
            if (uubVar.F0.isFrontface() && uubVar.x2 == 1) {
                uubVar.o();
            }
            if (uubVar.q0()) {
                uubVar.s.c(new ttb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        uub uubVar = this.a;
        if (uubVar.F0 != null) {
            CameraController.getInstance().recordVideo(uubVar.F0.getCameraSessionObject(), uubVar.K1, false, new cka(this, (byte) 26), new ttb(this, runnable, z), uubVar.F0, true);
            boolean z3 = true;
            if (uubVar.S1 != 1) {
                uubVar.S1 = 1;
                uubVar.M0.a(false, true);
                if (uubVar.S1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uubVar.i0(z2, true);
                uubVar.U0.a(uubVar.S1);
                nm9 nm9Var = uubVar.S0;
                if (uubVar.S1 != 1) {
                    z3 = false;
                }
                nm9Var.r0 = -1.0f;
                nm9Var.s0 = z3;
                nm9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.cxc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.utb.h(cxc):void");
    }
}
