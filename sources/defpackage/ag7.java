package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ag7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public ag7(ij7 ij7Var, Context context, de deVar, ql7 ql7Var, long j, kc2 kc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = ij7Var;
        this.c = context;
        this.e = deVar;
        this.f = ql7Var;
        this.b = j;
        this.g = kc2Var;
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
                ij7 ij7Var = (ij7) obj6;
                de deVar = (de) obj5;
                ql7 ql7Var = (ql7) obj4;
                kc2 kc2Var = (kc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        bm.f3(new qe(deVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ij7Var.Z3(updates, false);
                    bm.f3(new ew6(ql7Var, updates, this.b, (byte) 5));
                    return;
                }
                if (kc2Var != null) {
                    kc2Var.run();
                }
                bm.f3(new bh7(ij7Var, ql7Var, context, deVar, tL_error, eVar, tL_messages_migrateChat, (byte) 0));
                return;
            default:
                final a7b a7bVar = (a7b) obj6;
                final jmc jmcVar = (jmc) obj5;
                final String str = (String) obj4;
                final rxb rxbVar = (rxb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        m41 Y;
                        String str3;
                        long j2;
                        l86 l86Var;
                        a7b a7bVar2 = a7b.this;
                        TLObject tLObject2 = tLObject;
                        jmc jmcVar2 = jmcVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        rxb rxbVar2 = rxbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e Q = LaunchActivity.Q();
                        if (!bm.v1(Q)) {
                            Y = m41.b0(Q);
                        } else {
                            Y = m41.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.b(new x5b(a7bVar2, tL_payments_paymentResult, (byte) 1));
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
                            jmcVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624223, fi6.M0(2131744554, null), bm.V2(fi6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity != null && (l86Var = launchActivity.w0) != null) {
                                l86Var.c(true);
                            }
                            a7bVar2.Q(true);
                            a7bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!ij7.s1(a7bVar2.a).j5()) {
                                jmcVar2.a(0L, Boolean.FALSE);
                                a7b.d0(context3, rxbVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            v8b v8bVar = new v8b(context3, rxbVar2, j3, 1, chatInvite2.title, new y88(a7bVar2, zArr, str5, chatInvite2, jmcVar2, (byte) 28), 0L);
                            v8bVar.setOnDismissListener(new y5b((byte) 0, jmcVar2, zArr));
                            v8bVar.show();
                        } else {
                            jmcVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, fi6.a0(null, null, 2131743436, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public ag7(a7b a7bVar, jmc jmcVar, long j, String str, Context context, rxb rxbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = a7bVar;
        this.e = jmcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = rxbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
