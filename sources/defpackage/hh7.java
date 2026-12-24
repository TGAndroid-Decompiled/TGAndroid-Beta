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
public final class hh7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public hh7(pk7 pk7Var, Context context, de deVar, ym7 ym7Var, long j, jc2 jc2Var, e eVar, TLMethod_messages_migrateChat tLMethod_messages_migrateChat) {
        this.d = pk7Var;
        this.c = context;
        this.e = deVar;
        this.f = ym7Var;
        this.b = j;
        this.g = jc2Var;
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
                pk7 pk7Var = (pk7) obj6;
                de deVar = (de) obj5;
                ym7 ym7Var = (ym7) obj4;
                jc2 jc2Var = (jc2) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_migrateChat tLMethod_messages_migrateChat = (TLMethod_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        bm.g3(new qe(deVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7Var.b4(updates, false);
                    bm.g3(new kx6(ym7Var, updates, this.b, (byte) 4));
                    return;
                }
                if (jc2Var != null) {
                    jc2Var.run();
                }
                bm.g3(new li7(pk7Var, ym7Var, context, deVar, tL_error, eVar, tLMethod_messages_migrateChat, (byte) 0));
                return;
            default:
                final a9b a9bVar = (a9b) obj6;
                final vpc vpcVar = (vpc) obj5;
                final String str = (String) obj4;
                final k0c k0cVar = (k0c) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        j41 Y;
                        String str3;
                        long j2;
                        d96 d96Var;
                        a9b a9bVar2 = a9b.this;
                        TLObject tLObject2 = tLObject;
                        vpc vpcVar2 = vpcVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        k0c k0cVar2 = k0cVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e R = LaunchActivity.R();
                        if (!bm.w1(R)) {
                            Y = j41.b0(R);
                        } else {
                            Y = j41.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.b(new x7b(a9bVar2, tL_payments_paymentResult, (byte) 1));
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
                            vpcVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624224, wi6.M0(2131744475, null), bm.W2(wi6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity != null && (d96Var = launchActivity.w0) != null) {
                                d96Var.c(true);
                            }
                            a9bVar2.Q(true);
                            a9bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!pk7.u1(a9bVar2.a).l5()) {
                                vpcVar2.a(0L, Boolean.FALSE);
                                a9b.d0(context3, k0cVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            uab uabVar = new uab(context3, k0cVar2, j3, 1, chatInvite2.title, new y7b(a9bVar2, zArr, str5, chatInvite2, vpcVar2, (byte) 0), 0L);
                            uabVar.setOnDismissListener(new z7b((byte) 0, vpcVar2, zArr));
                            uabVar.show();
                        } else {
                            vpcVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, wi6.a0(null, null, 2131743355, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public hh7(a9b a9bVar, vpc vpcVar, long j, String str, Context context, k0c k0cVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = a9bVar;
        this.e = vpcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = k0cVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
