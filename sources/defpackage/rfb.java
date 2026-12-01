package defpackage;

import android.app.Activity;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
public final class rfb implements ha9 {
    public final rgb a;

    public rfb(rgb rgbVar) {
        this.a = rgbVar;
    }

    public final void a() {
        zcb a;
        rgb rgbVar = this.a;
        ArrayList<zcb> content = rgbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            rgbVar.L1 = a;
        } else {
            a = zcb.a(rgbVar.B0.getLayout(), rgbVar.B0.getContent());
            rgbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        rgbVar.P1 = i;
        ofb ofbVar = rgbVar.R0;
        if (ofbVar != null) {
            ofbVar.a(i);
        }
        xeb.a(rgbVar.c, rgbVar.L1);
        rgbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        rgb rgbVar = this.a;
        wfb wfbVar = rgbVar.C0;
        if (wfbVar != null && !rgbVar.T1 && !rgbVar.Q1 && wfbVar.isInited()) {
            rgb rgbVar2 = this.a;
            if (rgbVar2.g0 == 0) {
                kj5 kj5Var = rgbVar2.n1;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                    rgb rgbVar3 = this.a;
                    a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) rgbVar3.v2.get(rgbVar3.u2)).commit();
                }
                this.a.C0.switchCamera();
                fg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
                boolean q0 = this.a.q0();
                pm4 pm4Var = this.a.s;
                if (q0) {
                    pm4Var.c(null);
                } else {
                    pm4Var.d();
                }
            }
        }
    }

    public final void c() {
        boolean z;
        rgb rgbVar = this.a;
        if (rgbVar.g0 == 0 && !rgbVar.Q1 && !rgbVar.R1) {
            Activity activity = rgbVar.b;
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
                rgbVar.d(true);
            }
        }
    }

    public final void d() {
        wfb wfbVar;
        rgb rgbVar = this.a;
        if (!rgbVar.Q1 && !rgbVar.T1 && rgbVar.g0 == 0 && (wfbVar = rgbVar.C0) != null && wfbVar.isInited()) {
            rgbVar.X0.f(true);
            File file = rgbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                rgbVar.H1 = null;
            }
            uc1 uc1Var = rgbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            rgbVar.H1 = zcb.w(rgbVar.c, "jpg");
            rgbVar.Q1 = true;
            rgbVar.n();
            rgbVar.d2 = false;
            if (rgbVar.C0.isFrontface() && rgbVar.u2 == 1) {
                rgbVar.o();
            }
            if (rgbVar.q0()) {
                pm4 pm4Var = rgbVar.s;
                hm9 hm9Var = new hm9(this, (byte) 18);
                pm4Var.h(pm4Var.p);
                pm4Var.e(1.0f, 320L, new km4(pm4Var, hm9Var, (byte) 0));
                return;
            }
            h(null);
        }
    }

    public final void e(boolean z) {
        long j;
        rgb rgbVar = this.a;
        if (!rgbVar.S1 && rgbVar.R1) {
            rgbVar.S1 = true;
            pfb pfbVar = new pfb(this, (byte) 0);
            if (z) {
                j = 0;
            } else {
                j = 400;
            }
            gl.e3(pfbVar, j);
        }
    }

    public final void f(Runnable runnable, boolean z) {
        wfb wfbVar;
        rgb rgbVar = this.a;
        if (!rgbVar.R1 && !rgbVar.S1 && !rgbVar.T1 && rgbVar.g0 == 0 && (wfbVar = rgbVar.C0) != null && wfbVar.getCameraSession() != null) {
            kj5 kj5Var = rgbVar.m1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            kj5 kj5Var2 = rgbVar.n1;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
            }
            rgbVar.X0.f(true);
            rgbVar.R1 = true;
            uc1 uc1Var = rgbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            File file = rgbVar.H1;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                rgbVar.H1 = null;
            }
            rgbVar.H1 = zcb.w(rgbVar.c, "mp4");
            rgbVar.n();
            rgbVar.d2 = false;
            if (rgbVar.C0.isFrontface() && rgbVar.u2 == 1) {
                rgbVar.o();
            }
            if (rgbVar.q0()) {
                rgbVar.s.c(new qfb(this, z, runnable));
            } else {
                g(runnable, z);
            }
        }
    }

    public final void g(Runnable runnable, boolean z) {
        boolean z2;
        rgb rgbVar = this.a;
        if (rgbVar.C0 != null) {
            CameraController.getInstance().recordVideo(rgbVar.C0.getCameraSessionObject(), rgbVar.H1, false, new zka(this, (byte) 21), new qfb(this, runnable, z), rgbVar.C0, true);
            boolean z3 = true;
            if (rgbVar.P1 != 1) {
                rgbVar.P1 = 1;
                rgbVar.J0.a(false, true);
                if (rgbVar.P1 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rgbVar.i0(z2, true);
                rgbVar.R0.a(rgbVar.P1);
                ia9 ia9Var = rgbVar.P0;
                if (rgbVar.P1 != 1) {
                    z3 = false;
                }
                ia9Var.o0 = -1.0f;
                ia9Var.p0 = z3;
                ia9Var.invalidate();
            }
        }
    }

    public final void h(defpackage.phc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfb.h(phc):void");
    }
}
