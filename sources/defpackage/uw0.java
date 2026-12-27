package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uw0 implements jhe {
    public final byte a;
    public final hy0 b;
    public final ey0 c;
    public final String d;

    public uw0(hy0 hy0Var, ey0 ey0Var, String str, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = ey0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        gw7 gw7Var;
        byte b = this.a;
        String str = this.d;
        ey0 ey0Var = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) erc.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                hy0 hy0Var2 = this.b;
                ey0 ey0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = hy0Var2.getContext();
                        int i2 = hy0Var2.Q;
                        TLRPC.User user = hy0Var2.b0;
                        bx0 bx0Var = new bx0(hy0Var2, ey0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        krd krdVar = hy0Var2.e;
                        k53.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, bx0Var, krdVar, new x51(hy0Var2, krdVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        cx0 cx0Var = new cx0(hy0Var2, zArr, str2, tL_buttonTypeRequestPeer, ey0Var2);
                        gw7 gw7Var2 = gw7.o2;
                        e R = LaunchActivity.R();
                        if (R == null) {
                            gw7Var = null;
                        } else {
                            gw7Var = gw7.o2;
                            if (gw7Var == null) {
                                gw7 gw7Var3 = new gw7(R, i, bool, bool2, cx0Var);
                                gw7Var3.show();
                                gw7.o2 = gw7Var3;
                                gw7Var = gw7Var3;
                            }
                        }
                        if (gw7Var != null) {
                            gw7Var.setOnDismissListener(new dx0(hy0Var2, zArr, ey0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle k = kl4.k(15, "onlySelect", "dialogsType", true);
                        k.putLong("requestPeerBotId", hy0Var2.b0.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            k.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        jx0 jx0Var = new jx0(hy0Var2, k, zArr2, ey0Var2);
                        jx0Var.H2 = new cx0(hy0Var2, zArr2, str2, tL_buttonTypeRequestPeer, ey0Var2);
                        e T = LaunchActivity.T();
                        if (T != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            T.showAsSheet(jx0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                krd krdVar2 = hy0Var2.e;
                if (tL_error != null) {
                    new x51(hy0Var2, krdVar2).g0(tL_error, false);
                    hy0Var2.u(ey0Var2, "requested_chat_failed", hy0.x(str2, "req_id"));
                    return;
                }
                new x51(hy0Var2, krdVar2).f0("UNKNOWN_BUTTON", false);
                hy0Var2.u(ey0Var2, "requested_chat_failed", hy0.x(str2, "req_id"));
                return;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    kq7.w1(hy0Var.Q).f4(updates, false);
                    hy0Var.u(ey0Var, "requested_chat_sent", hy0.x(str, "req_id"));
                    return;
                }
                krd krdVar3 = hy0Var.e;
                if (tL_error2 != null) {
                    new x51(hy0Var, krdVar3).g0(tL_error2, false);
                    hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                    return;
                }
                new x51(hy0Var, krdVar3).f0("UNKNOWN_BUTTON", false);
                hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                return;
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    kq7.w1(hy0Var.Q).f4(updates2, false);
                    hy0Var.u(ey0Var, "requested_chat_sent", hy0.x(str, "req_id"));
                    return;
                }
                krd krdVar4 = hy0Var.e;
                if (tL_error3 != null) {
                    new x51(hy0Var, krdVar4).g0(tL_error3, false);
                    hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                    return;
                }
                new x51(hy0Var, krdVar4).f0("UNKNOWN_BUTTON", false);
                hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                return;
        }
    }
}
