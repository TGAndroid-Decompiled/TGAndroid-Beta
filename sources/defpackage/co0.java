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
public final class co0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public co0(zg7 zg7Var, iv0 iv0Var, kn0 kn0Var) {
        this.a = (byte) 3;
        this.b = zg7Var;
        this.c = iv0Var;
        this.d = kn0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ol.d3(new pe7(tL_error, (qic) obj3, tLObject, (zg7) obj, (qic) obj2, (byte) 3));
                return;
            case 1:
                ol.d3(new pe7(tL_error, (qic) ((y0) obj3), tLObject, (zg7) obj, (qic) ((st) obj2), (byte) 2));
                return;
            case 2:
                qo0 qo0Var = (qo0) obj3;
                zg7 zg7Var = (zg7) obj;
                to0 to0Var = (to0) obj2;
                if (tL_error != null) {
                    ol.d3(new w30(qo0Var, tL_error, (byte) 10));
                    return;
                } else if (tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new e00(to0Var, (byte) 18));
                    return;
                } else {
                    return;
                }
            case 3:
                ol.d3(new pe7(tLObject, (zg7) obj, (iv0) obj3, (kn0) obj2, tL_error));
                return;
            case 4:
                ol.d3(new rd7((ip0) obj3, (CountDownLatch) obj2, tLObject, (yo0) obj, (byte) 11));
                return;
            case 5:
                ol.d3(new rd7((ip0) obj3, (CountDownLatch) obj2, tLObject, (yo0) obj, (byte) 10));
                return;
            case 6:
                ol.d3(new rd7((a61) obj3, tLObject, (ky0) obj2, (ou0) obj, (byte) 14));
                return;
            case 7:
                ol.d3(new pe7((Object) ((ow0) obj3), tL_error, (Object) ((String) obj2), (Object) ((TLRPC.TL_inputInvoiceSlug) obj), (Object) tLObject, (byte) 5));
                return;
            case 8:
                ol.d3(new pe7((ow0) obj3, tLObject, (String[]) obj2, tL_error, (pd) obj));
                return;
            case 9:
                ol.d3(new rd7((p51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (hx1) obj, (byte) 16));
                return;
            case 10:
                final wf1 wf1Var = (wf1) obj3;
                final pd pdVar = (pd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                wf1Var.getClass();
                if (tL_error == null) {
                    ol.d3(new rv0(wf1Var, pdVar, (TLRPC.User) tLObject, (byte) 15));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    ol.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            pd pdVar2 = pdVar;
                            wf1 wf1Var2 = wf1Var;
                            wf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        pdVar2.dismiss();
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    wf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        pdVar2.dismiss();
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
                                    }
                                    wf1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    ol.d3(new rd7(wf1Var, pdVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    ol.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            pd pdVar2 = pdVar;
                            wf1 wf1Var2 = wf1Var;
                            wf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        pdVar2.dismiss();
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    wf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        pdVar2.dismiss();
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
                                    }
                                    wf1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                ol.d3(new pe7((e) ((wf1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                ol.d3(new rd7((uh1) obj3, (CountDownLatch) obj2, tLObject, (rh1) obj, (byte) 26));
                return;
            case 13:
                ol.d3(new rd7((uh1) obj3, (CountDownLatch) obj2, tLObject, (rh1) obj, (byte) 25));
                return;
            case 14:
                ol.d3(new pe7((e) ((hj1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                ol.d3(new rd7((bw1) obj3, (dr1) obj2, tLObject, (fv0) obj, (byte) 28));
                return;
            case 16:
                bw1 bw1Var = (bw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                ol.d3(new ui0((pd[]) obj2, (byte) 3));
                if (tL_error == null) {
                    bw1Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    ol.d3(new po1(bw1Var, tL_error, tL_messages_editMessage, (byte) 3));
                    return;
                }
            case 17:
                bw1 bw1Var2 = (bw1) obj3;
                long[] jArr = (long[]) obj;
                ol.r((cp1) obj2);
                bw1Var2.v5.k.voiceTranscriptionRated = true;
                pj7 messagesStorage = bw1Var2.getMessagesStorage();
                messagesStorage.a.c(new ub7(messagesStorage, bw1Var2.v5.e1(), t87.B0(bw1Var2.v5.k), bw1Var2.v5.k, (byte) 11));
                ho1 ho1Var = new ho1(bw1Var2, (byte) 21);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                ol.e3(ho1Var, j);
                return;
            case 18:
                ol.d3(new pe7((e) ((jb2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                ol.d3(new po1((th2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 23));
                return;
            case 20:
                ol.d3(new pe7((Object) ((oy2) obj3), tL_error, (Object) tLObject, (Object) ((ArrayList) obj2), (Object) ((TLRPC.TL_messages_getMyStickers) obj), (byte) 26));
                return;
            case 21:
                rl3 rl3Var = (rl3) obj3;
                rl3Var.getClass();
                ol.d3(new pe7(rl3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 27));
                return;
            case 22:
                ol.d3(new ti3((rl3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                ol.d3(new cp1((o34) obj3, (pd[]) obj2, tLObject, (sfd) obj, false, (byte) 15));
                return;
            case 24:
                ol.d3(new cp1((l44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                return;
            case 25:
                ol.d3(new ph4((dk4) obj3, (pd) obj2, (fg7) obj, (byte) 3));
                return;
            case 26:
                ol.d3(new ph4((iq4) obj3, (e) obj2, (ArrayList) obj, (byte) 4));
                return;
            case 27:
                ol.d3(new c05((Object) ((k05) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            default:
                ed5 ed5Var = (ed5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                ol.d3(new z95(ed5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    zg7.s1(ed5Var.j1.a).X3(updates, false);
                    return;
                }
                ol.d3(new ji4(ed5Var, tL_error, (byte) 21));
                return;
        }
    }

    public co0(qic qicVar, zg7 zg7Var, qic qicVar2, byte b) {
        this.a = b;
        this.c = qicVar;
        this.b = zg7Var;
        this.d = qicVar2;
    }

    public co0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
