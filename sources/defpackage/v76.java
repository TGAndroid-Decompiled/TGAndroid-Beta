package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v76 implements Runnable {
    public final LaunchActivity a;
    public final e b;
    public final int c;
    public final qzc d;
    public final iad e;
    public final AtomicBoolean f;
    public final String h;
    public final boolean n;
    public final boolean r;
    public final boolean s;
    public final boolean w;

    public v76(LaunchActivity launchActivity, e eVar, int i, qzc qzcVar, iad iadVar, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = qzcVar;
        this.e = iadVar;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override
    public final void run() {
        ppb ppbVar;
        String a0;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar != null && LaunchActivity.K1) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed()) {
                qzc qzcVar = this.d;
                long j = qzcVar.id;
                iad iadVar = this.e;
                iqb iqbVar = iadVar.app;
                boolean z = this.f.get();
                int i = this.c;
                String str2 = this.h;
                boolean z2 = this.n;
                boolean z3 = this.r;
                zwf b = zwf.b(i, j, j, null, null, 3, 0, 0L, iqbVar, z, str2, qzcVar, 0, z2, z3);
                if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
                    nxh.c(launchActivity.S, qzcVar.id);
                    ny0 ny0Var = new ny0(launchActivity, eVar.getResourceProvider());
                    fy0 fy0Var = ny0Var.H;
                    if (fy0Var != null) {
                        fy0Var.setWasOpenedByLinkIntent(this.s);
                    }
                    ny0Var.B(!z2);
                    if (z3) {
                        ny0Var.C(true, false, ny0Var.j0);
                    }
                    ny0Var.F0 = false;
                    ny0Var.p0 = launchActivity;
                    ny0Var.x(eVar, b);
                    ny0Var.show();
                    if (iadVar.inactive || this.w) {
                        qzc b2 = gj7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
                        ArrayList<ppb> arrayList = sy6.e0(ny0Var.L).b.bots;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                ppb ppbVar2 = arrayList.get(i2);
                                i2++;
                                ppbVar = ppbVar2;
                                if (ppbVar.bot_id == ny0Var.M) {
                                    break;
                                }
                            } else {
                                ppbVar = null;
                                break;
                            }
                        }
                        if (ppbVar != null) {
                            if (ppbVar.show_in_side_menu) {
                                if (ppbVar.show_in_attach_menu) {
                                    a0 = ki6.a0(null, null, 2131753093, b2.first_name);
                                } else {
                                    a0 = ki6.a0(null, null, 2131753092, b2.first_name);
                                }
                            } else {
                                a0 = ki6.a0(null, null, 2131753094, b2.first_name);
                            }
                            nm.i3(new j20(ny0Var, a0, (byte) 25), 200L);
                        }
                    }
                }
            }
        }
    }
}
