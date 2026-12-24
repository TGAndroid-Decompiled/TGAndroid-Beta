package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_migrateChat;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hn7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public hn7(pq7 pq7Var, Context context, ef efVar, ys7 ys7Var, long j, ke2 ke2Var, e eVar, TLMethod_messages_migrateChat tLMethod_messages_migrateChat) {
        this.d = pq7Var;
        this.c = context;
        this.e = efVar;
        this.f = ys7Var;
        this.b = j;
        this.g = ke2Var;
        this.h = eVar;
        this.i = tLMethod_messages_migrateChat;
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
                pq7 pq7Var = (pq7) obj6;
                ef efVar = (ef) obj5;
                ys7 ys7Var = (ys7) obj4;
                ke2 ke2Var = (ke2) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_migrateChat tLMethod_messages_migrateChat = (TLMethod_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        cn.g3(new sf(efVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7Var.d4(updates, false);
                    cn.g3(new gp6(ys7Var, updates, this.b, (byte) 6));
                    return;
                }
                if (ke2Var != null) {
                    ke2Var.run();
                }
                cn.g3(new lo7(pq7Var, ys7Var, context, efVar, tL_error, eVar, tLMethod_messages_migrateChat, (byte) 0));
                return;
            default:
                final ygb ygbVar = (ygb) obj6;
                final dyc dycVar = (dyc) obj5;
                final String str = (String) obj4;
                final h8c h8cVar = (h8c) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        d61 Y;
                        String str3;
                        long j2;
                        df6 df6Var;
                        ygb ygbVar2 = ygb.this;
                        TLObject tLObject2 = tLObject;
                        dyc dycVar2 = dycVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        h8c h8cVar2 = h8cVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e R = LaunchActivity.R();
                        if (!cn.w1(R)) {
                            Y = d61.b0(R);
                        } else {
                            Y = d61.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.b(new ufb(ygbVar2, tL_payments_paymentResult, (byte) 1));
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
                            dycVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624237, xo6.M0(2131744444, null), cn.W2(xo6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.O1;
                            if (launchActivity != null && (df6Var = launchActivity.z0) != null) {
                                df6Var.c(true);
                            }
                            ygbVar2.Q(true);
                            ygbVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!pq7.v1(ygbVar2.a).n5()) {
                                dycVar2.a(0L, Boolean.FALSE);
                                ygb.d0(context3, h8cVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            sib sibVar = new sib(context3, h8cVar2, j3, 1, chatInvite2.title, new vfb(ygbVar2, zArr, str5, chatInvite2, dycVar2, (byte) 0), 0L);
                            sibVar.setOnDismissListener(new wfb((byte) 0, dycVar2, zArr));
                            sibVar.show();
                        } else {
                            dycVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, xo6.a0(null, null, 2131743324, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public hn7(ygb ygbVar, dyc dycVar, long j, String str, Context context, h8c h8cVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = ygbVar;
        this.e = dycVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = h8cVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
