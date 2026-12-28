package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vf7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public vf7(gj7 gj7Var, Context context, ze zeVar, rl7 rl7Var, long j, zb2 zb2Var, e eVar, a1e a1eVar) {
        this.d = gj7Var;
        this.c = context;
        this.e = zeVar;
        this.f = rl7Var;
        this.b = j;
        this.g = zb2Var;
        this.h = eVar;
        this.i = a1eVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj6;
                ze zeVar = (ze) obj5;
                rl7 rl7Var = (rl7) obj4;
                zb2 zb2Var = (zb2) obj3;
                e eVar = (e) obj2;
                a1e a1eVar = (a1e) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        nm.h3(new eg(zeVar, context));
                    }
                    ezc ezcVar = (ezc) tLObject;
                    gj7Var.f4(ezcVar, false);
                    nm.h3(new ti6(rl7Var, ezcVar, this.b, (byte) 7));
                    return;
                }
                if (zb2Var != null) {
                    zb2Var.run();
                }
                nm.h3(new xg7(gj7Var, rl7Var, context, zeVar, tL_error, eVar, a1eVar, (byte) 0));
                return;
            default:
                final o5b o5bVar = (o5b) obj6;
                final w7f w7fVar = (w7f) obj5;
                final String str = (String) obj4;
                final wie wieVar = (wie) obj3;
                final dwb dwbVar = (dwb) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        u41 Y;
                        String str3;
                        long j2;
                        u86 u86Var;
                        o5b o5bVar2 = o5b.this;
                        TLObject tLObject2 = tLObject;
                        w7f w7fVar2 = w7fVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        wie wieVar2 = wieVar;
                        dwb dwbVar2 = dwbVar;
                        String str5 = str2;
                        e R = LaunchActivity.R();
                        if (!nm.w1(R)) {
                            Y = u41.b0(R);
                        } else {
                            Y = u41.Y();
                        }
                        if (tLObject2 instanceof gfd) {
                            gfd gfdVar = (gfd) tLObject2;
                            Utilities.d.b(new m4b(o5bVar2, gfdVar, (byte) 1));
                            ezc ezcVar2 = gfdVar.updates;
                            zsc zscVar = ezcVar2.update;
                            if (zscVar instanceof ltc) {
                                j2 = -((ltc) zscVar).channel_id;
                            } else {
                                j2 = 0;
                            }
                            if (ezcVar2.updates != null) {
                                for (int i = 0; i < gfdVar.updates.updates.size(); i++) {
                                    if (gfdVar.updates.updates.get(i) instanceof ltc) {
                                        j2 = -((ltc) gfdVar.updates.updates.get(i)).channel_id;
                                    }
                                }
                            }
                            w7fVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624237, ki6.M0(2131744447, null), nm.X2(ki6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && (u86Var = launchActivity.z0) != null) {
                                u86Var.c(true);
                            }
                            o5bVar2.Q(true);
                            o5bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!gj7.w1(o5bVar2.a).p5()) {
                                w7fVar2.a(0L, Boolean.FALSE);
                                o5b.d0(context3, wieVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            h7b h7bVar = new h7b(context3, wieVar2, j3, 1, dwbVar2.title, new n4b(o5bVar2, zArr, str5, dwbVar2, w7fVar2, (byte) 0), 0L);
                            h7bVar.setOnDismissListener(new g4b((byte) 1, w7fVar2, zArr));
                            h7bVar.show();
                        } else {
                            w7fVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, ki6.a0(null, null, 2131743327, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public vf7(o5b o5bVar, w7f w7fVar, long j, String str, Context context, wie wieVar, dwb dwbVar, String str2) {
        this.d = o5bVar;
        this.e = w7fVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = wieVar;
        this.h = dwbVar;
        this.i = str2;
    }
}
