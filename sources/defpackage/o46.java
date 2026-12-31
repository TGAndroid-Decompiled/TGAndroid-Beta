package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o46 implements Runnable {
    public final LaunchActivity a;
    public final e b;
    public final int c;
    public final s8d d;
    public final ild e;
    public final AtomicBoolean f;
    public final String h;
    public final boolean n;
    public final boolean r;
    public final boolean s;
    public final boolean w;

    public o46(LaunchActivity launchActivity, e eVar, int i, s8d s8dVar, ild ildVar, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = s8dVar;
        this.e = ildVar;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override
    public final void run() {
        mkb mkbVar;
        String a0;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar != null && LaunchActivity.K1) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed()) {
                s8d s8dVar = this.d;
                long j = s8dVar.id;
                ild ildVar = this.e;
                jlb jlbVar = ildVar.app;
                boolean z = this.f.get();
                int i = this.c;
                String str2 = this.h;
                boolean z2 = this.n;
                boolean z3 = this.r;
                m8g b = m8g.b(i, j, j, null, null, 3, 0, 0L, jlbVar, z, str2, s8dVar, 0, z2, z3);
                if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
                    i9i.c(launchActivity.S, s8dVar.id);
                    cy0 cy0Var = new cy0(launchActivity, eVar.getResourceProvider());
                    ux0 ux0Var = cy0Var.H;
                    if (ux0Var != null) {
                        ux0Var.setWasOpenedByLinkIntent(this.s);
                    }
                    cy0Var.B(!z2);
                    if (z3) {
                        cy0Var.C(true, false, cy0Var.j0);
                    }
                    cy0Var.F0 = false;
                    cy0Var.p0 = launchActivity;
                    cy0Var.x(eVar, b);
                    cy0Var.show();
                    if (ildVar.inactive || this.w) {
                        s8d b2 = gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M));
                        ArrayList<mkb> arrayList = cw6.e0(cy0Var.L).b.bots;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                mkb mkbVar2 = arrayList.get(i2);
                                i2++;
                                mkbVar = mkbVar2;
                                if (mkbVar.bot_id == cy0Var.M) {
                                    break;
                                }
                            } else {
                                mkbVar = null;
                                break;
                            }
                        }
                        if (mkbVar != null) {
                            if (mkbVar.show_in_side_menu) {
                                if (mkbVar.show_in_attach_menu) {
                                    a0 = rf6.a0(null, null, 2131753093, b2.first_name);
                                } else {
                                    a0 = rf6.a0(null, null, 2131753092, b2.first_name);
                                }
                            } else {
                                a0 = rf6.a0(null, null, 2131753094, b2.first_name);
                            }
                            pm.i3(new e20(cy0Var, a0, (byte) 25), 200L);
                        }
                    }
                }
            }
        }
    }
}
