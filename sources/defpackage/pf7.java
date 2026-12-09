package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pf7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public pf7(xi7 xi7Var, Context context, de deVar, gl7 gl7Var, long j, dc2 dc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = xi7Var;
        this.c = context;
        this.e = deVar;
        this.f = gl7Var;
        this.b = j;
        this.g = dc2Var;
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
                xi7 xi7Var = (xi7) obj6;
                de deVar = (de) obj5;
                gl7 gl7Var = (gl7) obj4;
                dc2 dc2Var = (dc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        bm.f3(new qe(deVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    xi7Var.Z3(updates, false);
                    bm.f3(new vv6(gl7Var, updates, this.b, (byte) 5));
                    return;
                }
                if (dc2Var != null) {
                    dc2Var.run();
                }
                bm.f3(new rg7(xi7Var, gl7Var, context, deVar, tL_error, eVar, tL_messages_migrateChat, (byte) 0));
                return;
            default:
                final s5b s5bVar = (s5b) obj6;
                final zkc zkcVar = (zkc) obj5;
                final String str = (String) obj4;
                final iwb iwbVar = (iwb) obj3;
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
                        s76 s76Var;
                        s5b s5bVar2 = s5b.this;
                        TLObject tLObject2 = tLObject;
                        zkc zkcVar2 = zkcVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        iwb iwbVar2 = iwbVar;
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
                            Utilities.d.b(new p4b(s5bVar2, tL_payments_paymentResult, (byte) 1));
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
                            zkcVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624223, kh6.M0(2131744584, null), bm.V2(kh6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && (s76Var = launchActivity.w0) != null) {
                                s76Var.c(true);
                            }
                            s5bVar2.Q(true);
                            s5bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!xi7.s1(s5bVar2.a).j5()) {
                                zkcVar2.a(0L, Boolean.FALSE);
                                s5b.d0(context3, iwbVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            m7b m7bVar = new m7b(context3, iwbVar2, j3, 1, chatInvite2.title, new q4b(s5bVar2, zArr, str5, chatInvite2, zkcVar2, (byte) 0), 0L);
                            m7bVar.setOnDismissListener(new r4b((byte) 0, zkcVar2, zArr));
                            m7bVar.show();
                        } else {
                            zkcVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, kh6.a0(null, null, 2131743466, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public pf7(s5b s5bVar, zkc zkcVar, long j, String str, Context context, iwb iwbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = s5bVar;
        this.e = zkcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = iwbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
