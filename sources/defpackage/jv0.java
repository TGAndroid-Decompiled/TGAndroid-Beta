package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jv0 implements rjf {
    public final byte a;
    public final ww0 b;
    public final uw0 c;
    public final String d;

    public jv0(ww0 ww0Var, uw0 uw0Var, String str, byte b) {
        this.a = b;
        this.b = ww0Var;
        this.c = uw0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        bm7 bm7Var;
        byte b = this.a;
        String str = this.d;
        uw0 uw0Var = this.c;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                jxb jxbVar = (jxb) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) jvd.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                ww0 ww0Var2 = this.b;
                uw0 uw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = ww0Var2.getContext();
                        int i2 = ww0Var2.Q;
                        s8d s8dVar = ww0Var2.b0;
                        qv0 qv0Var = new qv0(ww0Var2, uw0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        wue wueVar = ww0Var2.e;
                        b13.e(context, i2, s8dVar, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, qv0Var, wueVar, new j41(ww0Var2, wueVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        rv0 rv0Var = new rv0(ww0Var2, zArr, str2, tL_buttonTypeRequestPeer, uw0Var2);
                        bm7 bm7Var2 = bm7.o2;
                        e R = LaunchActivity.R();
                        if (R == null) {
                            bm7Var = null;
                        } else {
                            bm7Var = bm7.o2;
                            if (bm7Var == null) {
                                bm7 bm7Var3 = new bm7(R, i, bool, bool2, rv0Var);
                                bm7Var3.show();
                                bm7.o2 = bm7Var3;
                                bm7Var = bm7Var3;
                            }
                        }
                        if (bm7Var != null) {
                            bm7Var.setOnDismissListener(new sv0(ww0Var2, zArr, uw0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle l = of4.l(15, "onlySelect", "dialogsType", true);
                        l.putLong("requestPeerBotId", ww0Var2.b0.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            l.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        yv0 yv0Var = new yv0(ww0Var2, l, zArr2, uw0Var2);
                        yv0Var.H2 = new rv0(ww0Var2, zArr2, str2, tL_buttonTypeRequestPeer, uw0Var2);
                        e T = LaunchActivity.T();
                        if (T != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            T.showAsSheet(yv0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                wue wueVar2 = ww0Var2.e;
                if (jxbVar != null) {
                    new j41(ww0Var2, wueVar2).f0(jxbVar, false);
                    ww0Var2.u(uw0Var2, "requested_chat_failed", ww0.x(str2, "req_id"));
                    return;
                }
                new j41(ww0Var2, wueVar2).g0("UNKNOWN_BUTTON", false);
                ww0Var2.u(uw0Var2, "requested_chat_failed", ww0.x(str2, "req_id"));
                return;
            case 1:
                g8d g8dVar = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (g8dVar != null) {
                    gg7.w1(ww0Var.Q).d4(g8dVar, false);
                    ww0Var.u(uw0Var, "requested_chat_sent", ww0.x(str, "req_id"));
                    return;
                }
                wue wueVar3 = ww0Var.e;
                if (jxbVar2 != null) {
                    new j41(ww0Var, wueVar3).f0(jxbVar2, false);
                    ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str, "req_id"));
                    return;
                }
                new j41(ww0Var, wueVar3).g0("UNKNOWN_BUTTON", false);
                ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str, "req_id"));
                return;
            default:
                g8d g8dVar2 = (g8d) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (g8dVar2 != null) {
                    gg7.w1(ww0Var.Q).d4(g8dVar2, false);
                    ww0Var.u(uw0Var, "requested_chat_sent", ww0.x(str, "req_id"));
                    return;
                }
                wue wueVar4 = ww0Var.e;
                if (jxbVar3 != null) {
                    new j41(ww0Var, wueVar4).f0(jxbVar3, false);
                    ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str, "req_id"));
                    return;
                }
                new j41(ww0Var, wueVar4).g0("UNKNOWN_BUTTON", false);
                ww0Var.u(uw0Var, "requested_chat_failed", ww0.x(str, "req_id"));
                return;
        }
    }
}
