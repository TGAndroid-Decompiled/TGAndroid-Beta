package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sb7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public sb7(ye7 ye7Var, Context context, ie ieVar, ih7 ih7Var, long j, hb2 hb2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = ye7Var;
        this.c = context;
        this.e = ieVar;
        this.f = ih7Var;
        this.b = j;
        this.g = hb2Var;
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
                ye7 ye7Var = (ye7) obj6;
                ie ieVar = (ie) obj5;
                ih7 ih7Var = (ih7) obj4;
                hb2 hb2Var = (hb2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        hm.c3(new ve(ieVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ye7Var.Z3(updates, false);
                    hm.c3(new as6(ih7Var, updates, this.b, (byte) 6));
                    return;
                }
                if (hb2Var != null) {
                    hb2Var.run();
                }
                hm.c3(new vc7(ye7Var, ih7Var, context, ieVar, tL_error, eVar, tL_messages_migrateChat, (byte) 0));
                return;
            default:
                final e0b e0bVar = (e0b) obj6;
                final kfc kfcVar = (kfc) obj5;
                final String str = (String) obj4;
                final wqb wqbVar = (wqb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        d41 Y;
                        String str3;
                        long j2;
                        v36 v36Var;
                        e0b e0bVar2 = e0b.this;
                        TLObject tLObject2 = tLObject;
                        kfc kfcVar2 = kfcVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        wqb wqbVar2 = wqbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e Q = LaunchActivity.Q();
                        if (!hm.s1(Q)) {
                            Y = d41.b0(Q);
                        } else {
                            Y = d41.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.c(new aza(e0bVar2, tL_payments_paymentResult, (byte) 1));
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
                            kfcVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624220, nd6.M0(2131744619, null), hm.S2(nd6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && (v36Var = launchActivity.w0) != null) {
                                v36Var.c(true);
                            }
                            e0bVar2.Q(true);
                            e0bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!ye7.t1(e0bVar2.a).j5()) {
                                kfcVar2.a(0L, Boolean.FALSE);
                                e0b.d0(context3, wqbVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            x1b x1bVar = new x1b(context3, wqbVar2, j3, 1, chatInvite2.title, new hr7(e0bVar2, zArr, str5, chatInvite2, kfcVar2, (byte) 27), 0L);
                            x1bVar.setOnDismissListener(new bza((byte) 0, kfcVar2, zArr));
                            x1bVar.show();
                        } else {
                            kfcVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, nd6.a0(null, null, 2131743501, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public sb7(e0b e0bVar, kfc kfcVar, long j, String str, Context context, wqb wqbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = e0bVar;
        this.e = kfcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = wqbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
