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
public final class sm7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public sm7(cq7 cq7Var, Context context, ef efVar, ks7 ks7Var, long j, je2 je2Var, e eVar, TLMethod_messages_migrateChat tLMethod_messages_migrateChat) {
        this.d = cq7Var;
        this.c = context;
        this.e = efVar;
        this.f = ks7Var;
        this.b = j;
        this.g = je2Var;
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
                cq7 cq7Var = (cq7) obj6;
                ef efVar = (ef) obj5;
                ks7 ks7Var = (ks7) obj4;
                je2 je2Var = (je2) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_migrateChat tLMethod_messages_migrateChat = (TLMethod_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        cn.g3(new sf(efVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7Var.e4(updates, false);
                    cn.g3(new dp6(ks7Var, updates, this.b, (byte) 7));
                    return;
                }
                if (je2Var != null) {
                    je2Var.run();
                }
                cn.g3(new xn7(cq7Var, ks7Var, context, efVar, tL_error, eVar, tLMethod_messages_migrateChat, (byte) 0));
                return;
            default:
                final zfb zfbVar = (zfb) obj6;
                final vwc vwcVar = (vwc) obj5;
                final String str = (String) obj4;
                final z6c z6cVar = (z6c) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        b61 Y;
                        String str3;
                        long j2;
                        af6 af6Var;
                        zfb zfbVar2 = zfb.this;
                        TLObject tLObject2 = tLObject;
                        vwc vwcVar2 = vwcVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        z6c z6cVar2 = z6cVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e R = LaunchActivity.R();
                        if (!cn.w1(R)) {
                            Y = b61.b0(R);
                        } else {
                            Y = b61.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.b(new veb(zfbVar2, tL_payments_paymentResult, (byte) 1));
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
                            vwcVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624237, uo6.M0(2131744447, null), cn.W2(uo6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && (af6Var = launchActivity.z0) != null) {
                                af6Var.c(true);
                            }
                            zfbVar2.Q(true);
                            zfbVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!cq7.w1(zfbVar2.a).o5()) {
                                vwcVar2.a(0L, Boolean.FALSE);
                                zfb.d0(context3, z6cVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            thb thbVar = new thb(context3, z6cVar2, j3, 1, chatInvite2.title, new web(zfbVar2, zArr, str5, chatInvite2, vwcVar2, (byte) 0), 0L);
                            thbVar.setOnDismissListener(new xeb((byte) 0, vwcVar2, zArr));
                            thbVar.show();
                        } else {
                            vwcVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, uo6.a0(null, null, 2131743327, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public sm7(zfb zfbVar, vwc vwcVar, long j, String str, Context context, z6c z6cVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = zfbVar;
        this.e = vwcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = z6cVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
