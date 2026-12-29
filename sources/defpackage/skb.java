package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class skb implements uf9 {
    public final rlb a;

    public skb(rlb rlbVar) {
        this.a = rlbVar;
    }

    public final void a() {
        fib a;
        rlb rlbVar = this.a;
        ArrayList<fib> content = rlbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            rlbVar.O1 = a;
        } else {
            a = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
            rlbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        rlbVar.S1 = i;
        pkb pkbVar = rlbVar.U0;
        if (pkbVar != null) {
            pkbVar.a(i);
        }
        gb1.a(rlbVar.c, rlbVar.O1);
        rlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        rlb rlbVar = this.a;
        xkb xkbVar = rlbVar.F0;
        if (xkbVar != null && !rlbVar.W1 && !rlbVar.T1 && xkbVar.isInited()) {
            rlb rlbVar2 = this.a;
            if (rlbVar2.j0 == 0) {
                an5 an5Var = rlbVar2.q1;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                    rlb rlbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) rlbVar3.y2.get(rlbVar3.x2)).commit();
                }
                this.a.F0.switchCamera();
                mk7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                jp4 jp4Var = this.a.s;
                if (q0) {
                    jp4Var.c(null);
                } else {
                    jp4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        rlb rlbVar = this.a;
        if (rlbVar.j0 == 0 && !rlbVar.T1 && !rlbVar.U1) {
            Activity activity = rlbVar.b;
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
                rlbVar.d(true);
            }
        }
    }

    public final void d() {
        xkb xkbVar;
        rlb rlbVar = this.a;
        if (!rlbVar.T1 && !rlbVar.W1 && rlbVar.j0 == 0 && (xkbVar = rlbVar.F0) != null && xkbVar.isInited()) {
            rlbVar.a1.f(true);
            File file = rlbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                rlbVar.K1 = null;
            }
            w89 w89Var = rlbVar.G0;
            if (w89Var != null) {
                w89Var.f(true);
            }
            rlbVar.K1 = fib.w(rlbVar.c, "jpg");
            rlbVar.T1 = true;
            rlbVar.n();
            rlbVar.g2 = false;
            if (rlbVar.F0.isFrontface() && rlbVar.x2 == 1) {
                rlbVar.o();
            }
            if (rlbVar.q0()) {
                jp4 jp4Var = rlbVar.s;
                fq9 fq9Var = new fq9(this, (byte) 22);
                jp4Var.h(jp4Var.p);
                jp4Var.e(1.0f, 320L, new ep4(jp4Var, fq9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        rlb rlbVar = this.a;
        if (!rlbVar.V1 && rlbVar.U1) {
            rlbVar.V1 = true;
            qkb qkbVar = new qkb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            nm.i3(qkbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        xkb xkbVar;
        rlb rlbVar = this.a;
        if (!rlbVar.U1 && !rlbVar.V1 && !rlbVar.W1 && rlbVar.j0 == 0 && (xkbVar = rlbVar.F0) != null && xkbVar.getCameraSession() != null) {
            an5 an5Var = rlbVar.p1;
            if (an5Var != null) {
                an5Var.f(true);
            }
            an5 an5Var2 = rlbVar.q1;
            if (an5Var2 != null) {
                an5Var2.f(true);
            }
            rlbVar.a1.f(true);
            rlbVar.U1 = true;
            w89 w89Var = rlbVar.G0;
            if (w89Var != null) {
                w89Var.f(true);
            }
            File file = rlbVar.K1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                rlbVar.K1 = null;
            }
            rlbVar.K1 = fib.w(rlbVar.c, "mp4");
            rlbVar.n();
            rlbVar.g2 = false;
            if (rlbVar.F0.isFrontface() && rlbVar.x2 == 1) {
                rlbVar.o();
            }
            if (rlbVar.q0()) {
                rlbVar.s.c(new rkb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        rlb rlbVar = this.a;
        if (rlbVar.F0 != null) {
            CameraController.getInstance().recordVideo(rlbVar.F0.getCameraSessionObject(), rlbVar.K1, false, new w6a(this, (byte) 29), new rkb(this, runnable, z), rlbVar.F0, true);
            boolean z3 = true;
            if (rlbVar.S1 != 1) {
                rlbVar.S1 = 1;
                rlbVar.M0.a(false, true);
                if (rlbVar.S1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rlbVar.i0(z2, true);
                rlbVar.U0.a(rlbVar.S1);
                vf9 vf9Var = rlbVar.S0;
                if (rlbVar.S1 != 1) {
                    z3 = false;
                }
                vf9Var.r0 = -1.0f;
                vf9Var.s0 = z3;
                vf9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.ubf r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skb.h(ubf):void");
    }
}
