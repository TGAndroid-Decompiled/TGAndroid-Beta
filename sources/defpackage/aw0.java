package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class aw0 implements rvc {
    public final byte a;
    public final nx0 b;
    public final kx0 c;
    public final String d;

    public aw0(nx0 nx0Var, kx0 kx0Var, String str, byte b) {
        this.a = b;
        this.b = nx0Var;
        this.c = kx0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        zu7 zu7Var;
        byte b = this.a;
        String str = this.d;
        kx0 kx0Var = this.c;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) nzb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                nx0 nx0Var2 = this.b;
                kx0 kx0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = nx0Var2.getContext();
                        int i2 = nx0Var2.Q;
                        TLRPC.User user = nx0Var2.b0;
                        hw0 hw0Var = new hw0(nx0Var2, kx0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        f6c f6cVar = nx0Var2.e;
                        q43.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, hw0Var, f6cVar, new d51(nx0Var2, f6cVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        iw0 iw0Var = new iw0(nx0Var2, zArr, str2, tL_buttonTypeRequestPeer, kx0Var2);
                        zu7 zu7Var2 = zu7.o2;
                        e Q = LaunchActivity.Q();
                        if (Q == null) {
                            zu7Var = null;
                        } else {
                            zu7Var = zu7.o2;
                            if (zu7Var == null) {
                                zu7 zu7Var3 = new zu7(Q, i, bool, bool2, iw0Var);
                                zu7Var3.show();
                                zu7.o2 = zu7Var3;
                                zu7Var = zu7Var3;
                            }
                        }
                        if (zu7Var != null) {
                            zu7Var.setOnDismissListener(new jw0(nx0Var2, zArr, kx0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle k = nk4.k(15, "onlySelect", "dialogsType", true);
                        k.putLong("requestPeerBotId", nx0Var2.b0.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            k.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        pw0 pw0Var = new pw0(nx0Var2, k, zArr2, kx0Var2);
                        pw0Var.H2 = new iw0(nx0Var2, zArr2, str2, tL_buttonTypeRequestPeer, kx0Var2);
                        e S = LaunchActivity.S();
                        if (S != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            S.showAsSheet(pw0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                f6c f6cVar2 = nx0Var2.e;
                if (tL_error != null) {
                    new d51(nx0Var2, f6cVar2).g0(tL_error, false);
                    nx0Var2.u(kx0Var2, "requested_chat_failed", nx0.x(str2, "req_id"));
                    return;
                }
                new d51(nx0Var2, f6cVar2).f0("UNKNOWN_BUTTON", false);
                nx0Var2.u(kx0Var2, "requested_chat_failed", nx0.x(str2, "req_id"));
                return;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ep7.s1(nx0Var.Q).Z3(updates, false);
                    nx0Var.u(kx0Var, "requested_chat_sent", nx0.x(str, "req_id"));
                    return;
                }
                f6c f6cVar3 = nx0Var.e;
                if (tL_error2 != null) {
                    new d51(nx0Var, f6cVar3).g0(tL_error2, false);
                    nx0Var.u(kx0Var, "requested_chat_failed", nx0.x(str, "req_id"));
                    return;
                }
                new d51(nx0Var, f6cVar3).f0("UNKNOWN_BUTTON", false);
                nx0Var.u(kx0Var, "requested_chat_failed", nx0.x(str, "req_id"));
                return;
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    ep7.s1(nx0Var.Q).Z3(updates2, false);
                    nx0Var.u(kx0Var, "requested_chat_sent", nx0.x(str, "req_id"));
                    return;
                }
                f6c f6cVar4 = nx0Var.e;
                if (tL_error3 != null) {
                    new d51(nx0Var, f6cVar4).g0(tL_error3, false);
                    nx0Var.u(kx0Var, "requested_chat_failed", nx0.x(str, "req_id"));
                    return;
                }
                new d51(nx0Var, f6cVar4).f0("UNKNOWN_BUTTON", false);
                nx0Var.u(kx0Var, "requested_chat_failed", nx0.x(str, "req_id"));
                return;
        }
    }
}
