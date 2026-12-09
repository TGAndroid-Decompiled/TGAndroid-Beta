package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mv0 implements zkc {
    public final byte a;
    public final zw0 b;
    public final xw0 c;
    public final String d;

    public mv0(zw0 zw0Var, xw0 xw0Var, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = xw0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        po7 po7Var;
        byte b = this.a;
        String str = this.d;
        xw0 xw0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) rpb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                zw0 zw0Var2 = this.b;
                xw0 xw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = zw0Var2.getContext();
                        int i2 = zw0Var2.N;
                        TLRPC.User user = zw0Var2.V;
                        tv0 tv0Var = new tv0(zw0Var2, xw0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        iwb iwbVar = zw0Var2.e;
                        a33.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, tv0Var, iwbVar, new m41(zw0Var2, iwbVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        uv0 uv0Var = new uv0(zw0Var2, zArr, str2, tL_buttonTypeRequestPeer, xw0Var2);
                        po7 po7Var2 = po7.l2;
                        e Q = LaunchActivity.Q();
                        if (Q == null) {
                            po7Var = null;
                        } else {
                            po7Var = po7.l2;
                            if (po7Var == null) {
                                po7 po7Var3 = new po7(Q, i, bool, bool2, uv0Var);
                                po7Var3.show();
                                po7.l2 = po7Var3;
                                po7Var = po7Var3;
                            }
                        }
                        if (po7Var != null) {
                            po7Var.setOnDismissListener(new vv0(zw0Var2, zArr, xw0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle j = bh4.j(15, "onlySelect", "dialogsType", true);
                        j.putLong("requestPeerBotId", zw0Var2.V.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            j.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        bw0 bw0Var = new bw0(zw0Var2, j, zArr2, xw0Var2);
                        bw0Var.E2 = new uv0(zw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, xw0Var2);
                        e S = LaunchActivity.S();
                        if (S != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            S.showAsSheet(bw0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                iwb iwbVar2 = zw0Var2.e;
                if (tL_error != null) {
                    new m41(zw0Var2, iwbVar2).g0(tL_error, false);
                    zw0Var2.u(xw0Var2, "requested_chat_failed", zw0.x(str2, "req_id"));
                    return;
                }
                new m41(zw0Var2, iwbVar2).f0("UNKNOWN_BUTTON", false);
                zw0Var2.u(xw0Var2, "requested_chat_failed", zw0.x(str2, "req_id"));
                return;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    xi7.s1(zw0Var.N).Z3(updates, false);
                    zw0Var.u(xw0Var, "requested_chat_sent", zw0.x(str, "req_id"));
                    return;
                }
                iwb iwbVar3 = zw0Var.e;
                if (tL_error2 != null) {
                    new m41(zw0Var, iwbVar3).g0(tL_error2, false);
                    zw0Var.u(xw0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                    return;
                }
                new m41(zw0Var, iwbVar3).f0("UNKNOWN_BUTTON", false);
                zw0Var.u(xw0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                return;
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    xi7.s1(zw0Var.N).Z3(updates2, false);
                    zw0Var.u(xw0Var, "requested_chat_sent", zw0.x(str, "req_id"));
                    return;
                }
                iwb iwbVar4 = zw0Var.e;
                if (tL_error3 != null) {
                    new m41(zw0Var, iwbVar4).g0(tL_error3, false);
                    zw0Var.u(xw0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                    return;
                }
                new m41(zw0Var, iwbVar4).f0("UNKNOWN_BUTTON", false);
                zw0Var.u(xw0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                return;
        }
    }
}
