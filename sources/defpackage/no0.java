package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class no0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public no0(xi7 xi7Var, tv0 tv0Var, vn0 vn0Var) {
        this.a = (byte) 3;
        this.b = xi7Var;
        this.c = tv0Var;
        this.d = vn0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.f3(new ig7(tL_error, (glc) obj3, tLObject, (xi7) obj, (glc) obj2, (byte) 3));
                return;
            case 1:
                bm.f3(new ig7(tL_error, (glc) ((y0) obj3), tLObject, (xi7) obj, (glc) ((rd) obj2), (byte) 2));
                return;
            case 2:
                bp0 bp0Var = (bp0) obj3;
                xi7 xi7Var = (xi7) obj;
                ep0 ep0Var = (ep0) obj2;
                if (tL_error != null) {
                    bm.f3(new f40(bp0Var, tL_error, (byte) 11));
                    return;
                } else if (tLObject != null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new bz(ep0Var, (byte) 20));
                    return;
                } else {
                    return;
                }
            case 3:
                bm.f3(new ig7(tLObject, (xi7) obj, (tv0) obj3, (vn0) obj2, tL_error));
                return;
            case 4:
                bm.f3(new nf7((tp0) obj3, (CountDownLatch) obj2, tLObject, (jp0) obj, (byte) 11));
                return;
            case 5:
                bm.f3(new nf7((tp0) obj3, (CountDownLatch) obj2, tLObject, (jp0) obj, (byte) 10));
                return;
            case 6:
                bm.f3(new nf7((l61) obj3, tLObject, (vy0) obj2, (zu0) obj, (byte) 14));
                return;
            case 7:
                bm.f3(new ig7((zw0) obj3, tL_error, (String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, (byte) 5));
                return;
            case 8:
                bm.f3(new ig7((zw0) obj3, tLObject, (String[]) obj2, tL_error, (de) obj));
                return;
            case 9:
                bm.f3(new nf7((a61) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (qx1) obj, (byte) 16));
                return;
            case 10:
                final gg1 gg1Var = (gg1) obj3;
                final de deVar = (de) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                gg1Var.getClass();
                if (tL_error == null) {
                    bm.f3(new cw0(gg1Var, deVar, (TLRPC.User) tLObject, (byte) 15));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            de deVar2 = deVar;
                            gg1 gg1Var2 = gg1Var;
                            gg1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    gg1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e2) {
                                        mf4.g(e2, true);
                                    }
                                    gg1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    bm.f3(new nf7(gg1Var, deVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            de deVar2 = deVar;
                            gg1 gg1Var2 = gg1Var;
                            gg1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    gg1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e2) {
                                        mf4.g(e2, true);
                                    }
                                    gg1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                bm.f3(new ig7((e) ((gg1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                bm.f3(new nf7((ei1) obj3, (CountDownLatch) obj2, tLObject, (bi1) obj, (byte) 26));
                return;
            case 13:
                bm.f3(new nf7((ei1) obj3, (CountDownLatch) obj2, tLObject, (bi1) obj, (byte) 25));
                return;
            case 14:
                bm.f3(new ig7((e) ((rj1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                bm.f3(new nf7((kw1) obj3, (or1) obj2, tLObject, (qv0) obj, (byte) 28));
                return;
            case 16:
                kw1 kw1Var = (kw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                bm.f3(new fj0((de[]) obj2, (byte) 3));
                if (tL_error == null) {
                    kw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    bm.f3(new yo1(kw1Var, tL_error, tL_messages_editMessage, (byte) 3));
                    return;
                }
            case 17:
                kw1 kw1Var2 = (kw1) obj3;
                long[] jArr = (long[]) obj;
                bm.r((np1) obj2);
                kw1Var2.v5.k.voiceTranscriptionRated = true;
                ml7 messagesStorage = kw1Var2.getMessagesStorage();
                messagesStorage.a.b(new sd7(messagesStorage, kw1Var2.v5.f1(), pa7.B0(kw1Var2.v5.k), kw1Var2.v5.k, (byte) 11));
                so1 so1Var = new so1(kw1Var2, (byte) 23);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                bm.g3(so1Var, j);
                return;
            case 18:
                bm.f3(new ig7((e) ((tb2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                bm.f3(new yo1((ci2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 23));
                return;
            case 20:
                bm.f3(new ig7((yy2) obj3, tL_error, tLObject, (ArrayList) obj2, (TLRPC.TL_messages_getMyStickers) obj, (byte) 26));
                return;
            case 21:
                bm3 bm3Var = (bm3) obj3;
                bm3Var.getClass();
                bm.f3(new ig7((byte) 27, bm3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error));
                return;
            case 22:
                bm.f3(new fj3((bm3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                bm.f3(new np1((x34) obj3, (de[]) obj2, tLObject, (oo6) obj, false, (byte) 15));
                return;
            case 24:
                bm.f3(new np1((u44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                return;
            case 25:
                bm.f3(new ii4((uk4) obj3, (de) obj2, (di7) obj, (byte) 3));
                return;
            case 26:
                bm.f3(new ii4((zq4) obj3, (e) obj2, (ArrayList) obj, (byte) 4));
                return;
            case 27:
                bm.f3(new v15((Object) ((d25) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            case 28:
                xe5 xe5Var = (xe5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                bm.f3(new tb5(xe5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    xi7.s1(xe5Var.j1.a).Z3(updates, false);
                    return;
                }
                bm.f3(new di4(xe5Var, tL_error, (byte) 26));
                return;
            default:
                bm.f3(new v15((Object) ((xe5) obj3), (Object) ((de) obj2), tLObject, (TLObject) ((TL_phone.exportGroupCallInvite) obj), tL_error, (byte) 5));
                return;
        }
    }

    public no0(glc glcVar, xi7 xi7Var, glc glcVar2, byte b) {
        this.a = b;
        this.c = glcVar;
        this.b = xi7Var;
        this.d = glcVar2;
    }

    public no0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
