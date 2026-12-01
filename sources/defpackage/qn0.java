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
public final class qn0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qn0(fg7 fg7Var, wu0 wu0Var, ym0 ym0Var) {
        this.a = (byte) 3;
        this.b = fg7Var;
        this.c = wu0Var;
        this.d = ym0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                gl.d3(new wd7(tL_error, (phc) obj3, tLObject, (fg7) obj, (phc) obj2, (byte) 3));
                return;
            case 1:
                gl.d3(new wd7(tL_error, (phc) ((y0) obj3), tLObject, (fg7) obj, (phc) ((et) obj2), (byte) 2));
                return;
            case 2:
                eo0 eo0Var = (eo0) obj3;
                fg7 fg7Var = (fg7) obj;
                ho0 ho0Var = (ho0) obj2;
                if (tL_error != null) {
                    gl.d3(new j30(eo0Var, tL_error, (byte) 10));
                    return;
                } else if (tLObject != null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new rz(ho0Var, (byte) 18));
                    return;
                } else {
                    return;
                }
            case 3:
                gl.d3(new wd7(tLObject, (fg7) obj, (wu0) obj3, (ym0) obj2, tL_error));
                return;
            case 4:
                gl.d3(new yc7((wo0) obj3, (CountDownLatch) obj2, tLObject, (mo0) obj, (byte) 11));
                return;
            case 5:
                gl.d3(new yc7((wo0) obj3, (CountDownLatch) obj2, tLObject, (mo0) obj, (byte) 10));
                return;
            case 6:
                gl.d3(new yc7((o51) obj3, tLObject, (yx0) obj2, (cu0) obj, (byte) 14));
                return;
            case 7:
                gl.d3(new wd7((Object) ((cw0) obj3), tL_error, (Object) ((String) obj2), (Object) ((TLRPC.TL_inputInvoiceSlug) obj), (Object) tLObject, (byte) 5));
                return;
            case 8:
                gl.d3(new wd7((cw0) obj3, tLObject, (String[]) obj2, tL_error, (hd) obj));
                return;
            case 9:
                gl.d3(new yc7((d51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (uw1) obj, (byte) 16));
                return;
            case 10:
                final jf1 jf1Var = (jf1) obj3;
                final hd hdVar = (hd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                jf1Var.getClass();
                if (tL_error == null) {
                    gl.d3(new fv0(jf1Var, hdVar, (TLRPC.User) tLObject, (byte) 15));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            hd hdVar2 = hdVar;
                            jf1 jf1Var2 = jf1Var;
                            jf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    jf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e2) {
                                        zd4.g(e2, true);
                                    }
                                    jf1Var2.l0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    gl.d3(new yc7(jf1Var, hdVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            hd hdVar2 = hdVar;
                            jf1 jf1Var2 = jf1Var;
                            jf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                    }
                                    jf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        hdVar2.dismiss();
                                    } catch (Exception e2) {
                                        zd4.g(e2, true);
                                    }
                                    jf1Var2.l0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                gl.d3(new wd7((e) ((jf1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                gl.d3(new yc7((hh1) obj3, (CountDownLatch) obj2, tLObject, (eh1) obj, (byte) 26));
                return;
            case 13:
                gl.d3(new yc7((hh1) obj3, (CountDownLatch) obj2, tLObject, (eh1) obj, (byte) 25));
                return;
            case 14:
                gl.d3(new wd7((e) ((ui1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                gl.d3(new yc7((ov1) obj3, (qq1) obj2, tLObject, (tu0) obj, (byte) 28));
                return;
            case 16:
                ov1 ov1Var = (ov1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                gl.d3(new hi0((hd[]) obj2, (byte) 3));
                if (tL_error == null) {
                    ov1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    gl.d3(new co1(ov1Var, tL_error, tL_messages_editMessage, (byte) 3));
                    return;
                }
            case 17:
                ov1 ov1Var2 = (ov1) obj3;
                long[] jArr = (long[]) obj;
                gl.r((po1) obj2);
                ov1Var2.v5.k.voiceTranscriptionRated = true;
                ui7 messagesStorage = ov1Var2.getMessagesStorage();
                messagesStorage.a.c(new bb7(messagesStorage, ov1Var2.v5.e1(), z77.B0(ov1Var2.v5.k), ov1Var2.v5.k, (byte) 11));
                un1 un1Var = new un1(ov1Var2, (byte) 21);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                gl.e3(un1Var, j);
                return;
            case 18:
                gl.d3(new wd7((e) ((wa2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                gl.d3(new co1((gh2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 23));
                return;
            case 20:
                gl.d3(new wd7((Object) ((vx2) obj3), tL_error, (Object) tLObject, (Object) ((ArrayList) obj2), (Object) ((TLRPC.TL_messages_getMyStickers) obj), (byte) 26));
                return;
            case 21:
                yk3 yk3Var = (yk3) obj3;
                yk3Var.getClass();
                gl.d3(new wd7(yk3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 27));
                return;
            case 22:
                gl.d3(new ai3((yk3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                gl.d3(new po1((t24) obj3, (hd[]) obj2, tLObject, (oed) obj, false, (byte) 15));
                return;
            case 24:
                gl.d3(new po1((q34) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                return;
            case 25:
                gl.d3(new tg4((ij4) obj3, (hd) obj2, (lf7) obj, (byte) 3));
                return;
            case 26:
                gl.d3(new tg4((op4) obj3, (e) obj2, (ArrayList) obj, (byte) 4));
                return;
            case 27:
                gl.d3(new hz4((Object) ((pz4) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            default:
                jc5 jc5Var = (jc5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                gl.d3(new e95(jc5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    fg7.s1(jc5Var.j1.a).Y3(updates, false);
                    return;
                }
                gl.d3(new nh4(jc5Var, tL_error, (byte) 21));
                return;
        }
    }

    public qn0(phc phcVar, fg7 fg7Var, phc phcVar2, byte b) {
        this.a = b;
        this.c = phcVar;
        this.b = fg7Var;
        this.d = phcVar2;
    }

    public qn0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
