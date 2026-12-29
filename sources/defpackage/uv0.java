package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uv0 implements nbf {
    public final byte a;
    public final hx0 b;
    public final fx0 c;
    public final String d;

    public uv0(hx0 hx0Var, fx0 fx0Var, String str, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = fx0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        hq7 hq7Var;
        byte b = this.a;
        String str = this.d;
        fx0 fx0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) hmd.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                hx0 hx0Var2 = this.b;
                fx0 fx0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = hx0Var2.getContext();
                        int i2 = hx0Var2.Q;
                        k2d k2dVar = hx0Var2.b0;
                        bw0 bw0Var = new bw0(hx0Var2, fx0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        ule uleVar = hx0Var2.e;
                        q23.e(context, i2, k2dVar, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, bw0Var, uleVar, new v41(hx0Var2, uleVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        cw0 cw0Var = new cw0(hx0Var2, zArr, str2, tL_buttonTypeRequestPeer, fx0Var2);
                        hq7 hq7Var2 = hq7.o2;
                        e R = LaunchActivity.R();
                        if (R == null) {
                            hq7Var = null;
                        } else {
                            hq7Var = hq7.o2;
                            if (hq7Var == null) {
                                hq7 hq7Var3 = new hq7(R, i, bool, bool2, cw0Var);
                                hq7Var3.show();
                                hq7.o2 = hq7Var3;
                                hq7Var = hq7Var3;
                            }
                        }
                        if (hq7Var != null) {
                            hq7Var.setOnDismissListener(new dw0(hx0Var2, zArr, fx0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle k = sh4.k(15, "onlySelect", "dialogsType", true);
                        k.putLong("requestPeerBotId", hx0Var2.b0.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            k.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        jw0 jw0Var = new jw0(hx0Var2, k, zArr2, fx0Var2);
                        jw0Var.H2 = new cw0(hx0Var2, zArr2, str2, tL_buttonTypeRequestPeer, fx0Var2);
                        e T = LaunchActivity.T();
                        if (T != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            T.showAsSheet(jw0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                ule uleVar2 = hx0Var2.e;
                if (tL_error != null) {
                    new v41(hx0Var2, uleVar2).g0(tL_error, false);
                    hx0Var2.u(fx0Var2, "requested_chat_failed", hx0.x(str2, "req_id"));
                    return;
                }
                new v41(hx0Var2, uleVar2).f0("UNKNOWN_BUTTON", false);
                hx0Var2.u(fx0Var2, "requested_chat_failed", hx0.x(str2, "req_id"));
                return;
            case 1:
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (y1dVar != null) {
                    mk7.w1(hx0Var.Q).d4(y1dVar, false);
                    hx0Var.u(fx0Var, "requested_chat_sent", hx0.x(str, "req_id"));
                    return;
                }
                ule uleVar3 = hx0Var.e;
                if (tL_error2 != null) {
                    new v41(hx0Var, uleVar3).g0(tL_error2, false);
                    hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                    return;
                }
                new v41(hx0Var, uleVar3).f0("UNKNOWN_BUTTON", false);
                hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                return;
            default:
                y1d y1dVar2 = (y1d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (y1dVar2 != null) {
                    mk7.w1(hx0Var.Q).d4(y1dVar2, false);
                    hx0Var.u(fx0Var, "requested_chat_sent", hx0.x(str, "req_id"));
                    return;
                }
                ule uleVar4 = hx0Var.e;
                if (tL_error3 != null) {
                    new v41(hx0Var, uleVar4).g0(tL_error3, false);
                    hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                    return;
                }
                new v41(hx0Var, uleVar4).f0("UNKNOWN_BUTTON", false);
                hx0Var.u(fx0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                return;
        }
    }
}
