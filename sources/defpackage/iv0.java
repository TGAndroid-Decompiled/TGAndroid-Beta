package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class iv0 implements vpc {
    public final byte a;
    public final vw0 b;
    public final sw0 c;
    public final String d;

    public iv0(vw0 vw0Var, sw0 sw0Var, String str, byte b) {
        this.a = b;
        this.b = vw0Var;
        this.c = sw0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        gq7 gq7Var;
        byte b = this.a;
        String str = this.d;
        sw0 sw0Var = this.c;
        vw0 vw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) rtb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                vw0 vw0Var2 = this.b;
                sw0 sw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = vw0Var2.getContext();
                        int i2 = vw0Var2.N;
                        TLRPC.User user = vw0Var2.V;
                        pv0 pv0Var = new pv0(vw0Var2, sw0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        k0c k0cVar = vw0Var2.e;
                        i33.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, pv0Var, k0cVar, new j41(vw0Var2, k0cVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        qv0 qv0Var = new qv0(vw0Var2, zArr, str2, tL_buttonTypeRequestPeer, sw0Var2);
                        gq7 gq7Var2 = gq7.l2;
                        e R = LaunchActivity.R();
                        if (R == null) {
                            gq7Var = null;
                        } else {
                            gq7Var = gq7.l2;
                            if (gq7Var == null) {
                                gq7 gq7Var3 = new gq7(R, i, bool, bool2, qv0Var);
                                gq7Var3.show();
                                gq7.l2 = gq7Var3;
                                gq7Var = gq7Var3;
                            }
                        }
                        if (gq7Var != null) {
                            gq7Var.setOnDismissListener(new rv0(vw0Var2, zArr, sw0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle j = ho4.j(15, "onlySelect", "dialogsType", true);
                        j.putLong("requestPeerBotId", vw0Var2.V.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            j.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        xv0 xv0Var = new xv0(vw0Var2, j, zArr2, sw0Var2);
                        xv0Var.E2 = new qv0(vw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, sw0Var2);
                        e T = LaunchActivity.T();
                        if (T != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            T.showAsSheet(xv0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                k0c k0cVar2 = vw0Var2.e;
                if (tL_error != null) {
                    new j41(vw0Var2, k0cVar2).g0(tL_error, false);
                    vw0Var2.u(sw0Var2, "requested_chat_failed", vw0.x(str2, "req_id"));
                    return;
                }
                new j41(vw0Var2, k0cVar2).f0("UNKNOWN_BUTTON", false);
                vw0Var2.u(sw0Var2, "requested_chat_failed", vw0.x(str2, "req_id"));
                return;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    pk7.u1(vw0Var.N).b4(updates, false);
                    vw0Var.u(sw0Var, "requested_chat_sent", vw0.x(str, "req_id"));
                    return;
                }
                k0c k0cVar3 = vw0Var.e;
                if (tL_error2 != null) {
                    new j41(vw0Var, k0cVar3).g0(tL_error2, false);
                    vw0Var.u(sw0Var, "requested_chat_failed", vw0.x(str, "req_id"));
                    return;
                }
                new j41(vw0Var, k0cVar3).f0("UNKNOWN_BUTTON", false);
                vw0Var.u(sw0Var, "requested_chat_failed", vw0.x(str, "req_id"));
                return;
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    pk7.u1(vw0Var.N).b4(updates2, false);
                    vw0Var.u(sw0Var, "requested_chat_sent", vw0.x(str, "req_id"));
                    return;
                }
                k0c k0cVar4 = vw0Var.e;
                if (tL_error3 != null) {
                    new j41(vw0Var, k0cVar4).g0(tL_error3, false);
                    vw0Var.u(sw0Var, "requested_chat_failed", vw0.x(str, "req_id"));
                    return;
                }
                new j41(vw0Var, k0cVar4).f0("UNKNOWN_BUTTON", false);
                vw0Var.u(sw0Var, "requested_chat_failed", vw0.x(str, "req_id"));
                return;
        }
    }
}
