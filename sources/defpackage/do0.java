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
public final class do0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public do0(ah7 ah7Var, jv0 jv0Var, ln0 ln0Var) {
        this.a = (byte) 3;
        this.b = ah7Var;
        this.c = jv0Var;
        this.d = ln0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pl.e3(new pe7(tL_error, (qic) obj3, tLObject, (ah7) obj, (qic) obj2, (byte) 3));
                return;
            case 1:
                pl.e3(new pe7(tL_error, (qic) ((y0) obj3), tLObject, (ah7) obj, (qic) ((tt) obj2), (byte) 2));
                return;
            case 2:
                ro0 ro0Var = (ro0) obj3;
                ah7 ah7Var = (ah7) obj;
                uo0 uo0Var = (uo0) obj2;
                if (tL_error != null) {
                    pl.e3(new x30(ro0Var, tL_error, (byte) 10));
                    return;
                } else if (tLObject != null) {
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new f00(uo0Var, (byte) 18));
                    return;
                } else {
                    return;
                }
            case 3:
                pl.e3(new pe7(tLObject, (ah7) obj, (jv0) obj3, (ln0) obj2, tL_error));
                return;
            case 4:
                pl.e3(new dd7((jp0) obj3, (CountDownLatch) obj2, tLObject, (zo0) obj, (byte) 11));
                return;
            case 5:
                pl.e3(new dd7((jp0) obj3, (CountDownLatch) obj2, tLObject, (zo0) obj, (byte) 10));
                return;
            case 6:
                pl.e3(new dd7((b61) obj3, tLObject, (ly0) obj2, (pu0) obj, (byte) 14));
                return;
            case 7:
                pl.e3(new pe7((pw0) obj3, tL_error, (String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, (byte) 5));
                return;
            case 8:
                pl.e3(new pe7((pw0) obj3, tLObject, (String[]) obj2, tL_error, (qd) obj));
                return;
            case 9:
                pl.e3(new dd7((q51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (ix1) obj, (byte) 16));
                return;
            case 10:
                final xf1 xf1Var = (xf1) obj3;
                final qd qdVar = (qd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                xf1Var.getClass();
                if (tL_error == null) {
                    pl.e3(new sv0(xf1Var, qdVar, (TLRPC.User) tLObject, (byte) 15));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            qd qdVar2 = qdVar;
                            xf1 xf1Var2 = xf1Var;
                            xf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        qdVar2.dismiss();
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    xf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        qdVar2.dismiss();
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
                                    }
                                    xf1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    pl.e3(new dd7(xf1Var, qdVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    pl.e3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            qd qdVar2 = qdVar;
                            xf1 xf1Var2 = xf1Var;
                            xf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        qdVar2.dismiss();
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                    }
                                    xf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        qdVar2.dismiss();
                                    } catch (Exception e2) {
                                        ve4.g(e2, true);
                                    }
                                    xf1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                pl.e3(new pe7((e) ((xf1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                pl.e3(new dd7((vh1) obj3, (CountDownLatch) obj2, tLObject, (sh1) obj, (byte) 26));
                return;
            case 13:
                pl.e3(new dd7((vh1) obj3, (CountDownLatch) obj2, tLObject, (sh1) obj, (byte) 25));
                return;
            case 14:
                pl.e3(new pe7((e) ((ij1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                pl.e3(new dd7((cw1) obj3, (er1) obj2, tLObject, (gv0) obj, (byte) 28));
                return;
            case 16:
                cw1 cw1Var = (cw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                pl.e3(new vi0((qd[]) obj2, (byte) 3));
                if (tL_error == null) {
                    cw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    pl.e3(new ko1(cw1Var, tL_error, tL_messages_editMessage, (byte) 3));
                    return;
                }
            case 17:
                cw1 cw1Var2 = (cw1) obj3;
                long[] jArr = (long[]) obj;
                pl.r((ep1) obj2);
                cw1Var2.v5.k.voiceTranscriptionRated = true;
                pj7 messagesStorage = cw1Var2.getMessagesStorage();
                messagesStorage.a.b(new ub7(messagesStorage, cw1Var2.v5.f1(), u87.B0(cw1Var2.v5.k), cw1Var2.v5.k, (byte) 11));
                no1 no1Var = new no1(cw1Var2, (byte) 21);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                pl.f3(no1Var, j);
                return;
            case 18:
                pl.e3(new pe7((e) ((kb2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                pl.e3(new ko1((uh2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 23));
                return;
            case 20:
                pl.e3(new pe7((py2) obj3, tL_error, tLObject, (ArrayList) obj2, (TLRPC.TL_messages_getMyStickers) obj, (byte) 26));
                return;
            case 21:
                sl3 sl3Var = (sl3) obj3;
                sl3Var.getClass();
                pl.e3(new pe7((byte) 27, sl3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error));
                return;
            case 22:
                pl.e3(new ui3((sl3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                pl.e3(new ep1((p34) obj3, (qd[]) obj2, tLObject, (rfd) obj, false, (byte) 15));
                return;
            case 24:
                pl.e3(new ep1((m44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                return;
            case 25:
                pl.e3(new ph4((dk4) obj3, (qd) obj2, (gg7) obj, (byte) 3));
                return;
            case 26:
                pl.e3(new ph4((jq4) obj3, (e) obj2, (ArrayList) obj, (byte) 4));
                return;
            case 27:
                pl.e3(new d05((Object) ((l05) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            default:
                fd5 fd5Var = (fd5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                pl.e3(new aa5(fd5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    ah7.s1(fd5Var.j1.a).Z3(updates, false);
                    return;
                }
                pl.e3(new ji4(fd5Var, tL_error, (byte) 21));
                return;
        }
    }

    public do0(qic qicVar, ah7 ah7Var, qic qicVar2, byte b) {
        this.a = b;
        this.c = qicVar;
        this.b = ah7Var;
        this.d = qicVar2;
    }

    public do0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
