package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class eg7 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public eg7(mj7 mj7Var, Context context, de deVar, ul7 ul7Var, long j, kc2 kc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = mj7Var;
        this.c = context;
        this.e = deVar;
        this.f = ul7Var;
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
                mj7 mj7Var = (mj7) obj6;
                de deVar = (de) obj5;
                ul7 ul7Var = (ul7) obj4;
                kc2 kc2Var = (kc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        bm.f3(new qe(deVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    mj7Var.Z3(updates, false);
                    bm.f3(new iw6(ul7Var, updates, this.b, (byte) 5));
                    return;
                }
                if (kc2Var != null) {
                    kc2Var.run();
                }
                bm.f3(new fh7(mj7Var, ul7Var, context, deVar, tL_error, eVar, tL_messages_migrateChat, (byte) 0));
                return;
            default:
                final e7b e7bVar = (e7b) obj6;
                final smc smcVar = (smc) obj5;
                final String str = (String) obj4;
                final ayb aybVar = (ayb) obj3;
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
                        o86 o86Var;
                        e7b e7bVar2 = e7b.this;
                        TLObject tLObject2 = tLObject;
                        smc smcVar2 = smcVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        ayb aybVar2 = aybVar;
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
                            Utilities.d.b(new b6b(e7bVar2, tL_payments_paymentResult, (byte) 1));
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
                            smcVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624223, ii6.M0(2131744554, null), bm.V2(ii6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity != null && (o86Var = launchActivity.w0) != null) {
                                o86Var.c(true);
                            }
                            e7bVar2.Q(true);
                            e7bVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!mj7.s1(e7bVar2.a).j5()) {
                                smcVar2.a(0L, Boolean.FALSE);
                                e7b.d0(context3, aybVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            z8b z8bVar = new z8b(context3, aybVar2, j3, 1, chatInvite2.title, new c98(e7bVar2, zArr, str5, chatInvite2, smcVar2, (byte) 28), 0L);
                            z8bVar.setOnDismissListener(new c6b((byte) 0, smcVar2, zArr));
                            z8bVar.show();
                        } else {
                            smcVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, ii6.a0(null, null, 2131743436, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public eg7(e7b e7bVar, smc smcVar, long j, String str, Context context, ayb aybVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = e7bVar;
        this.e = smcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = aybVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
