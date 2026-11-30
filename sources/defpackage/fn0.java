package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fn0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fn0(ef7 ef7Var, ku0 ku0Var, nm0 nm0Var) {
        this.a = (byte) 3;
        this.b = ef7Var;
        this.c = ku0Var;
        this.d = nm0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hl.d3(new vc7(tL_error, (ngc) obj3, tLObject, (ef7) obj, (ngc) obj2, (byte) 3));
                return;
            case 1:
                hl.d3(new vc7(tL_error, (ngc) ((y0) obj3), tLObject, (ef7) obj, (ngc) ((ft) obj2), (byte) 2));
                return;
            case 2:
                tn0 tn0Var = (tn0) obj3;
                ef7 ef7Var = (ef7) obj;
                wn0 wn0Var = (wn0) obj2;
                if (tL_error != null) {
                    hl.d3(new z20(tn0Var, tL_error, (byte) 10));
                    return;
                } else if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new oz(wn0Var, (byte) 16));
                    return;
                } else {
                    return;
                }
            case 3:
                hl.d3(new vc7(tLObject, (ef7) obj, (ku0) obj3, (nm0) obj2, tL_error));
                return;
            case 4:
                hl.d3(new xb7((lo0) obj3, (CountDownLatch) obj2, tLObject, (bo0) obj, (byte) 11));
                return;
            case 5:
                hl.d3(new xb7((lo0) obj3, (CountDownLatch) obj2, tLObject, (bo0) obj, (byte) 10));
                return;
            case 6:
                hl.d3(new xb7((d51) obj3, tLObject, (nx0) obj2, (qt0) obj, (byte) 14));
                return;
            case 7:
                hl.d3(new vc7((Object) ((rv0) obj3), tL_error, (Object) ((String) obj2), (Object) ((TLRPC.TL_inputInvoiceSlug) obj), (Object) tLObject, (byte) 5));
                return;
            case 8:
                hl.d3(new vc7((rv0) obj3, tLObject, (String[]) obj2, tL_error, (id) obj));
                return;
            case 9:
                hl.d3(new xb7((s41) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (iw1) obj, (byte) 16));
                return;
            case 10:
                final xe1 xe1Var = (xe1) obj3;
                final id idVar = (id) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                xe1Var.getClass();
                if (tL_error == null) {
                    hl.d3(new tu0(xe1Var, idVar, (TLRPC.User) tLObject, (byte) 15));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            id idVar2 = idVar;
                            xe1 xe1Var2 = xe1Var;
                            xe1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        idVar2.dismiss();
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    xe1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        idVar2.dismiss();
                                    } catch (Exception e2) {
                                        ed4.g(e2, true);
                                    }
                                    xe1Var2.l0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    hl.d3(new xb7(xe1Var, idVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            id idVar2 = idVar;
                            xe1 xe1Var2 = xe1Var;
                            xe1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        idVar2.dismiss();
                                    } catch (Exception e) {
                                        ed4.g(e, true);
                                    }
                                    xe1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        idVar2.dismiss();
                                    } catch (Exception e2) {
                                        ed4.g(e2, true);
                                    }
                                    xe1Var2.l0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                hl.d3(new vc7((e) ((xe1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                hl.d3(new xb7((vg1) obj3, (CountDownLatch) obj2, tLObject, (sg1) obj, (byte) 26));
                return;
            case 13:
                hl.d3(new xb7((vg1) obj3, (CountDownLatch) obj2, tLObject, (sg1) obj, (byte) 25));
                return;
            case 14:
                hl.d3(new vc7((e) ((ii1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                hl.d3(new xb7((cv1) obj3, (eq1) obj2, tLObject, (hu0) obj, (byte) 28));
                return;
            case 16:
                cv1 cv1Var = (cv1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                hl.d3(new xh0((id[]) obj2, (byte) 3));
                if (tL_error == null) {
                    cv1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    hl.d3(new qn1(cv1Var, tL_error, tL_messages_editMessage, (byte) 3));
                    return;
                }
            case 17:
                cv1 cv1Var2 = (cv1) obj3;
                long[] jArr = (long[]) obj;
                hl.r((co1) obj2);
                cv1Var2.v5.k.voiceTranscriptionRated = true;
                uh7 messagesStorage = cv1Var2.getMessagesStorage();
                messagesStorage.a.c(new aa7(messagesStorage, cv1Var2.v5.e1(), a77.B0(cv1Var2.v5.k), cv1Var2.v5.k, (byte) 11));
                in1 in1Var = new in1(cv1Var2, (byte) 21);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                hl.e3(in1Var, j);
                return;
            case 18:
                hl.d3(new vc7((e) ((ca2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                hl.d3(new qn1((ng2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 24));
                return;
            case 20:
                hl.d3(new vc7((Object) ((cx2) obj3), tL_error, (Object) tLObject, (Object) ((ArrayList) obj2), (Object) ((TLRPC.TL_messages_getMyStickers) obj), (byte) 26));
                return;
            case 21:
                gk3 gk3Var = (gk3) obj3;
                gk3Var.getClass();
                hl.d3(new vc7(gk3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 27));
                return;
            case 22:
                hl.d3(new hh3((gk3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                hl.d3(new co1((x14) obj3, (id[]) obj2, tLObject, (pdd) obj, false, (byte) 15));
                return;
            case 24:
                hl.d3(new co1((u24) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                return;
            case 25:
                hl.d3(new uf4((mi4) obj3, (id) obj2, (ke7) obj, (byte) 4));
                return;
            case 26:
                hl.d3(new uf4((so4) obj3, (e) obj2, (ArrayList) obj, (byte) 5));
                return;
            case 27:
                hl.d3(new ly4((Object) ((ty4) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            default:
                lb5 lb5Var = (lb5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                hl.d3(new h85(lb5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    ef7.s1(lb5Var.n1.a).Y3(updates, false);
                    return;
                }
                hl.d3(new vf4(lb5Var, tL_error, (byte) 22));
                return;
        }
    }

    public fn0(ngc ngcVar, ef7 ef7Var, ngc ngcVar2, byte b) {
        this.a = b;
        this.c = ngcVar;
        this.b = ef7Var;
        this.d = ngcVar2;
    }

    public fn0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
