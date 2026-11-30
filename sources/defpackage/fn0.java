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

    public fn0(ce7 ce7Var, ku0 ku0Var, nm0 nm0Var) {
        this.a = (byte) 3;
        this.b = ce7Var;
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
                gl.d3(new tb7(tL_error, (gfc) obj3, tLObject, (ce7) obj, (gfc) obj2, (byte) 3));
                return;
            case 1:
                gl.d3(new tb7(tL_error, (gfc) ((y0) obj3), tLObject, (ce7) obj, (gfc) ((ft) obj2), (byte) 2));
                return;
            case 2:
                tn0 tn0Var = (tn0) obj3;
                ce7 ce7Var = (ce7) obj;
                wn0 wn0Var = (wn0) obj2;
                if (tL_error != null) {
                    gl.d3(new z20(tn0Var, tL_error, (byte) 10));
                    return;
                } else if (tLObject != null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new oz(wn0Var, (byte) 16));
                    return;
                } else {
                    return;
                }
            case 3:
                gl.d3(new tb7(tLObject, (ce7) obj, (ku0) obj3, (nm0) obj2, tL_error));
                return;
            case 4:
                gl.d3(new va7((lo0) obj3, (CountDownLatch) obj2, tLObject, (bo0) obj, (byte) 11));
                return;
            case 5:
                gl.d3(new va7((lo0) obj3, (CountDownLatch) obj2, tLObject, (bo0) obj, (byte) 10));
                return;
            case 6:
                gl.d3(new va7((d51) obj3, tLObject, (nx0) obj2, (qt0) obj, (byte) 14));
                return;
            case 7:
                gl.d3(new tb7((Object) ((rv0) obj3), tL_error, (Object) ((String) obj2), (Object) ((TLRPC.TL_inputInvoiceSlug) obj), (Object) tLObject, (byte) 5));
                return;
            case 8:
                gl.d3(new tb7((rv0) obj3, tLObject, (String[]) obj2, tL_error, (hd) obj));
                return;
            case 9:
                gl.d3(new va7((s41) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (iw1) obj, (byte) 16));
                return;
            case 10:
                final xe1 xe1Var = (xe1) obj3;
                final hd hdVar = (hd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                xe1Var.getClass();
                if (tL_error == null) {
                    gl.d3(new tu0(xe1Var, hdVar, (TLRPC.User) tLObject, (byte) 15));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            hd hdVar2 = hdVar;
                            xe1 xe1Var2 = xe1Var;
                            xe1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    xe1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e2) {
                                        yc4.g(e2, true);
                                    }
                                    xe1Var2.k0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    gl.d3(new va7(xe1Var, hdVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            hd hdVar2 = hdVar;
                            xe1 xe1Var2 = xe1Var;
                            xe1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                    }
                                    xe1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e2) {
                                        yc4.g(e2, true);
                                    }
                                    xe1Var2.k0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                gl.d3(new tb7((e) ((xe1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                gl.d3(new va7((vg1) obj3, (CountDownLatch) obj2, tLObject, (sg1) obj, (byte) 26));
                return;
            case 13:
                gl.d3(new va7((vg1) obj3, (CountDownLatch) obj2, tLObject, (sg1) obj, (byte) 25));
                return;
            case 14:
                gl.d3(new tb7((e) ((ii1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                gl.d3(new va7((cv1) obj3, (eq1) obj2, tLObject, (hu0) obj, (byte) 28));
                return;
            case 16:
                cv1 cv1Var = (cv1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                gl.d3(new xh0((hd[]) obj2, (byte) 3));
                if (tL_error == null) {
                    cv1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    gl.d3(new qn1(cv1Var, tL_error, tL_messages_editMessage, (byte) 3));
                    return;
                }
            case 17:
                cv1 cv1Var2 = (cv1) obj3;
                long[] jArr = (long[]) obj;
                gl.r((co1) obj2);
                cv1Var2.v5.k.voiceTranscriptionRated = true;
                rg7 messagesStorage = cv1Var2.getMessagesStorage();
                messagesStorage.a.c(new y87(messagesStorage, cv1Var2.v5.e1(), y57.B0(cv1Var2.v5.k), cv1Var2.v5.k, (byte) 11));
                in1 in1Var = new in1(cv1Var2, (byte) 21);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                gl.e3(in1Var, j);
                return;
            case 18:
                gl.d3(new tb7((e) ((ba2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                gl.d3(new qn1((mg2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 24));
                return;
            case 20:
                gl.d3(new tb7((Object) ((ax2) obj3), tL_error, (Object) tLObject, (Object) ((ArrayList) obj2), (Object) ((TLRPC.TL_messages_getMyStickers) obj), (byte) 26));
                return;
            case 21:
                dk3 dk3Var = (dk3) obj3;
                dk3Var.getClass();
                gl.d3(new tb7(dk3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 27));
                return;
            case 22:
                gl.d3(new eh3((dk3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                gl.d3(new co1((u14) obj3, (hd[]) obj2, tLObject, (wbd) obj, false, (byte) 15));
                return;
            case 24:
                gl.d3(new co1((r24) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                return;
            case 25:
                gl.d3(new of4((fi4) obj3, (hd) obj2, (id7) obj, (byte) 4));
                return;
            case 26:
                gl.d3(new of4((no4) obj3, (e) obj2, (ArrayList) obj, (byte) 5));
                return;
            case 27:
                gl.d3(new qx4((Object) ((yx4) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            default:
                ha5 ha5Var = (ha5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                gl.d3(new d75(ha5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    ce7.s1(ha5Var.n1.a).Y3(updates, false);
                    return;
                }
                gl.d3(new pf4(ha5Var, tL_error, (byte) 21));
                return;
        }
    }

    public fn0(gfc gfcVar, ce7 ce7Var, gfc gfcVar2, byte b) {
        this.a = b;
        this.c = gfcVar;
        this.b = ce7Var;
        this.d = gfcVar2;
    }

    public fn0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
