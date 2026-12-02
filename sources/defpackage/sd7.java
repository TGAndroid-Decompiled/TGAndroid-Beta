package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sd7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public sd7(zg7 zg7Var, Context context, pd pdVar, jj7 jj7Var, long j, xb2 xb2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = zg7Var;
        this.c = context;
        this.e = pdVar;
        this.f = jj7Var;
        this.b = j;
        this.g = xb2Var;
        this.h = eVar;
        this.i = tL_messages_migrateChat;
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
                zg7 zg7Var = (zg7) obj6;
                pd pdVar = (pd) obj5;
                jj7 jj7Var = (jj7) obj4;
                xb2 xb2Var = (xb2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        ol.d3(new ce(pdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    zg7Var.X3(updates, false);
                    ol.d3(new zt6(jj7Var, updates, this.b, (byte) 6));
                    return;
                }
                if (xb2Var != null) {
                    xb2Var.run();
                }
                ol.d3(new ve7(zg7Var, jj7Var, context, pdVar, tL_error, eVar, tL_messages_migrateChat, (byte) 0));
                return;
            default:
                final c3b c3bVar = (c3b) obj6;
                final jic jicVar = (jic) obj5;
                final String str = (String) obj4;
                final stb stbVar = (stb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        b41 Y;
                        String str3;
                        long j2;
                        v56 v56Var;
                        c3b c3bVar2 = c3b.this;
                        TLObject tLObject2 = tLObject;
                        jic jicVar2 = jicVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        stb stbVar2 = stbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e Q = LaunchActivity.Q();
                        if (!ol.t1(Q)) {
                            Y = b41.b0(Q);
                        } else {
                            Y = b41.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.c(new y1b(c3bVar2, tL_payments_paymentResult, (byte) 1));
                            TLRPC.Updates updates2 = tL_payments_paymentResult.updates;
                            TLRPC.Update update = updates2.update;
                            if (update instanceof TL_update.TL_updateChannel) {
                                j2 = -((TL_update.TL_updateChannel) update).channel_id;
                            } else {
                                j2 = 0;
                            }
                            if (updates2.updates != null) {
                                for (int i = 0; i < tL_payments_paymentResult.updates.updates.size(); i++) {
                                    if (tL_payments_paymentResult.updates.updates.get(i) instanceof TL_update.TL_updateChannel) {
                                        j2 = -((TL_update.TL_updateChannel) tL_payments_paymentResult.updates.updates.get(i)).channel_id;
                                    }
                                }
                            }
                            jicVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624222, pf6.M0(2131744637, null), ol.T2(pf6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && (v56Var = launchActivity.w0) != null) {
                                v56Var.c(true);
                            }
                            c3bVar2.Q(true);
                            c3bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!zg7.s1(c3bVar2.a).h5()) {
                                jicVar2.a(0L, Boolean.FALSE);
                                c3b.d0(context3, stbVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            v4b v4bVar = new v4b(context3, stbVar2, j3, 1, chatInvite2.title, new zt7(c3bVar2, zArr, str5, chatInvite2, jicVar2, (byte) 27), 0L);
                            v4bVar.setOnDismissListener(new z1b((byte) 0, jicVar2, zArr));
                            v4bVar.show();
                        } else {
                            jicVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, pf6.a0(null, null, 2131743519, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public sd7(c3b c3bVar, jic jicVar, long j, String str, Context context, stb stbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = c3bVar;
        this.e = jicVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = stbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
