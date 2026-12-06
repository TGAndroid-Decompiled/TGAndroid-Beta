package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ke7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public ke7(qh7 qh7Var, Context context, wd wdVar, ak7 ak7Var, long j, cc2 cc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = qh7Var;
        this.c = context;
        this.e = wdVar;
        this.f = ak7Var;
        this.b = j;
        this.g = cc2Var;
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
                qh7 qh7Var = (qh7) obj6;
                wd wdVar = (wd) obj5;
                ak7 ak7Var = (ak7) obj4;
                cc2 cc2Var = (cc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        ul.e3(new je(wdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7Var.Z3(updates, false);
                    ul.e3(new qu6(ak7Var, updates, this.b, (byte) 5));
                    return;
                }
                if (cc2Var != null) {
                    cc2Var.run();
                }
                ul.e3(new lf7(qh7Var, ak7Var, context, wdVar, tL_error, eVar, tL_messages_migrateChat, (byte) 0));
                return;
            default:
                final x4b x4bVar = (x4b) obj6;
                final fkc fkcVar = (fkc) obj5;
                final String str = (String) obj4;
                final nvb nvbVar = (nvb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        h41 Y;
                        String str3;
                        long j2;
                        k66 k66Var;
                        x4b x4bVar2 = x4b.this;
                        TLObject tLObject2 = tLObject;
                        fkc fkcVar2 = fkcVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        nvb nvbVar2 = nvbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e Q = LaunchActivity.Q();
                        if (!ul.u1(Q)) {
                            Y = h41.b0(Q);
                        } else {
                            Y = h41.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.b(new u3b(x4bVar2, tL_payments_paymentResult, (byte) 1));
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
                            fkcVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624223, fg6.M0(2131744593, null), ul.U2(fg6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && (k66Var = launchActivity.w0) != null) {
                                k66Var.c(true);
                            }
                            x4bVar2.Q(true);
                            x4bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!qh7.s1(x4bVar2.a).j5()) {
                                fkcVar2.a(0L, Boolean.FALSE);
                                x4b.d0(context3, nvbVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            q6b q6bVar = new q6b(context3, nvbVar2, j3, 1, chatInvite2.title, new rv7(x4bVar2, zArr, str5, chatInvite2, fkcVar2, (byte) 28), 0L);
                            q6bVar.setOnDismissListener(new v3b((byte) 0, fkcVar2, zArr));
                            q6bVar.show();
                        } else {
                            fkcVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, fg6.a0(null, null, 2131743475, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public ke7(x4b x4bVar, fkc fkcVar, long j, String str, Context context, nvb nvbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = x4bVar;
        this.e = fkcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = nvbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
