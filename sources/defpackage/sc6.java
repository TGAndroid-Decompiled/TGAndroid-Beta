package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sc6 implements Runnable {
    public final LaunchActivity a;
    public final e b;
    public final int c;
    public final TLRPC.User d;
    public final TLRPC.TL_messages_botApp e;
    public final AtomicBoolean f;
    public final String h;
    public final boolean n;
    public final boolean r;
    public final boolean s;
    public final boolean w;

    public sc6(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = user;
        this.e = tL_messages_botApp;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override
    public final void run() {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        String a0;
        String str = LaunchActivity.G1;
        e eVar = this.b;
        if (eVar != null && LaunchActivity.I1) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed()) {
                TLRPC.User user = this.d;
                long j = user.id;
                TLRPC.TL_messages_botApp tL_messages_botApp = this.e;
                TLRPC.BotApp botApp = tL_messages_botApp.app;
                boolean z = this.f.get();
                int i = this.c;
                String str2 = this.h;
                boolean z2 = this.n;
                boolean z3 = this.r;
                tkd b = tkd.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
                if (launchActivity.O() == null || launchActivity.O().l(b) == null) {
                    alf.c(launchActivity.S, user.id);
                    ty0 ty0Var = new ty0(launchActivity, eVar.getResourceProvider());
                    ly0 ly0Var = ty0Var.H;
                    if (ly0Var != null) {
                        ly0Var.setWasOpenedByLinkIntent(this.s);
                    }
                    ty0Var.B(!z2);
                    if (z3) {
                        ty0Var.C(true, false, ty0Var.j0);
                    }
                    ty0Var.F0 = false;
                    ty0Var.p0 = launchActivity;
                    ty0Var.x(eVar, b);
                    ty0Var.show();
                    if (tL_messages_botApp.inactive || this.w) {
                        TLRPC.User X1 = ep7.s1(ty0Var.L).X1(Long.valueOf(ty0Var.M));
                        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(ty0Var.L).b.bots;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                                i2++;
                                tL_attachMenuBot = tL_attachMenuBot2;
                                if (tL_attachMenuBot.bot_id == ty0Var.M) {
                                    break;
                                }
                            } else {
                                tL_attachMenuBot = null;
                                break;
                            }
                        }
                        if (tL_attachMenuBot != null) {
                            if (tL_attachMenuBot.show_in_side_menu) {
                                if (tL_attachMenuBot.show_in_attach_menu) {
                                    a0 = on6.a0(null, null, 2131753125, X1.first_name);
                                } else {
                                    a0 = on6.a0(null, null, 2131753124, X1.first_name);
                                }
                            } else {
                                a0 = on6.a0(null, null, 2131753126, X1.first_name);
                            }
                            cm.g3(new n40(ty0Var, a0, (byte) 24), 200L);
                        }
                    }
                }
            }
        }
    }
}
