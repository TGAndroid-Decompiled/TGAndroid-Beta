package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pu0 implements ihc {
    public final byte a;
    public final cw0 b;
    public final aw0 c;
    public final String d;

    public pu0(cw0 cw0Var, aw0 aw0Var, String str, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = aw0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        am7 am7Var;
        byte b = this.a;
        String str = this.d;
        aw0 aw0Var = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) dmb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                cw0 cw0Var2 = this.b;
                aw0 aw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = cw0Var2.getContext();
                        int i2 = cw0Var2.N;
                        TLRPC.User user = cw0Var2.V;
                        wu0 wu0Var = new wu0(cw0Var2, aw0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        vsb vsbVar = cw0Var2.e;
                        w13.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, wu0Var, vsbVar, new p31(cw0Var2, vsbVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        xu0 xu0Var = new xu0(cw0Var2, zArr, str2, tL_buttonTypeRequestPeer, aw0Var2);
                        am7 am7Var2 = am7.l2;
                        e Q = LaunchActivity.Q();
                        if (Q == null) {
                            am7Var = null;
                        } else {
                            am7Var = am7.l2;
                            if (am7Var == null) {
                                am7 am7Var3 = new am7(Q, i, bool, bool2, xu0Var);
                                am7Var3.show();
                                am7.l2 = am7Var3;
                                am7Var = am7Var3;
                            }
                        }
                        if (am7Var != null) {
                            am7Var.setOnDismissListener(new yu0(cw0Var2, zArr, aw0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle j = nf4.j(15, "onlySelect", "dialogsType", true);
                        j.putLong("requestPeerBotId", cw0Var2.V.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            j.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        ev0 ev0Var = new ev0(cw0Var2, j, zArr2, aw0Var2);
                        ev0Var.E2 = new xu0(cw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, aw0Var2);
                        e S = LaunchActivity.S();
                        if (S != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            S.showAsSheet(ev0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                vsb vsbVar2 = cw0Var2.e;
                if (tL_error != null) {
                    new p31(cw0Var2, vsbVar2).g0(tL_error, false);
                    cw0Var2.u(aw0Var2, "requested_chat_failed", cw0.x(str2, "req_id"));
                    return;
                }
                new p31(cw0Var2, vsbVar2).f0("UNKNOWN_BUTTON", false);
                cw0Var2.u(aw0Var2, "requested_chat_failed", cw0.x(str2, "req_id"));
                return;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    fg7.s1(cw0Var.N).Y3(updates, false);
                    cw0Var.u(aw0Var, "requested_chat_sent", cw0.x(str, "req_id"));
                    return;
                }
                vsb vsbVar3 = cw0Var.e;
                if (tL_error2 != null) {
                    new p31(cw0Var, vsbVar3).g0(tL_error2, false);
                    cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                    return;
                }
                new p31(cw0Var, vsbVar3).f0("UNKNOWN_BUTTON", false);
                cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                return;
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    fg7.s1(cw0Var.N).Y3(updates2, false);
                    cw0Var.u(aw0Var, "requested_chat_sent", cw0.x(str, "req_id"));
                    return;
                }
                vsb vsbVar4 = cw0Var.e;
                if (tL_error3 != null) {
                    new p31(cw0Var, vsbVar4).g0(tL_error3, false);
                    cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                    return;
                }
                new p31(cw0Var, vsbVar4).f0("UNKNOWN_BUTTON", false);
                cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                return;
        }
    }
}
