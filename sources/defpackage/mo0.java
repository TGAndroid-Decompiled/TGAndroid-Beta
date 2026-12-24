package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_checkUsername;
import org.telegram.tlgen.TLMethod_account_updateUsername;
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getMyStickers;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mo0(pk7 pk7Var, pv0 pv0Var, un0 un0Var) {
        this.a = (byte) 3;
        this.b = pk7Var;
        this.c = pv0Var;
        this.d = un0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.g3(new di7(tL_error, (cqc) obj3, tLObject, (pk7) obj, (cqc) obj2, (byte) 3));
                return;
            case 1:
                bm.g3(new di7(tL_error, (cqc) ((y0) obj3), tLObject, (pk7) obj, (cqc) ((rd) obj2), (byte) 2));
                return;
            case 2:
                ap0 ap0Var = (ap0) obj3;
                pk7 pk7Var = (pk7) obj;
                dp0 dp0Var = (dp0) obj2;
                if (tL_error != null) {
                    bm.g3(new d40(ap0Var, tL_error, (byte) 11));
                    return;
                } else if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new vz(dp0Var, (byte) 19));
                    return;
                } else {
                    return;
                }
            case 3:
                bm.g3(new di7(tLObject, (pk7) obj, (pv0) obj3, (un0) obj2, tL_error));
                return;
            case 4:
                bm.g3(new og7((sp0) obj3, (CountDownLatch) obj2, tLObject, (ip0) obj, (byte) 11));
                return;
            case 5:
                bm.g3(new og7((sp0) obj3, (CountDownLatch) obj2, tLObject, (ip0) obj, (byte) 10));
                return;
            case 6:
                bm.g3(new og7((l61) obj3, tLObject, (ry0) obj2, (vu0) obj, (byte) 14));
                return;
            case 7:
                bm.g3(new di7((byte) 5, (vw0) obj3, (String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, tL_error));
                return;
            case 8:
                bm.g3(new di7((vw0) obj3, tLObject, (String[]) obj2, tL_error, (de) obj));
                return;
            case 9:
                bm.g3(new og7((x51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (gx1) obj, (byte) 16));
                return;
            case 10:
                final fg1 fg1Var = (fg1) obj3;
                final de deVar = (de) obj2;
                TLMethod_account_updateUsername tLMethod_account_updateUsername = (TLMethod_account_updateUsername) obj;
                fg1Var.getClass();
                if (tL_error == null) {
                    bm.g3(new tw0(fg1Var, deVar, (TLRPC.User) tLObject, (byte) 14));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            de deVar2 = deVar;
                            fg1 fg1Var2 = fg1Var;
                            fg1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    fg1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e2) {
                                        zf4.g(e2, true);
                                    }
                                    fg1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    bm.g3(new og7(fg1Var, deVar, tL_error, tLMethod_account_updateUsername, (byte) 22));
                    return;
                } else {
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            de deVar2 = deVar;
                            fg1 fg1Var2 = fg1Var;
                            fg1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    fg1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e2) {
                                        zf4.g(e2, true);
                                    }
                                    fg1Var2.m0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                bm.g3(new di7((e) ((fg1) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((TLMethod_account_checkUsername) obj), (byte) 13));
                return;
            case 12:
                bm.g3(new og7((ci1) obj3, (CountDownLatch) obj2, tLObject, (zh1) obj, (byte) 26));
                return;
            case 13:
                bm.g3(new og7((ci1) obj3, (CountDownLatch) obj2, tLObject, (zh1) obj, (byte) 25));
                return;
            case 14:
                bm.g3(new di7((e) ((pj1) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((TLMethod_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                bm.g3(new og7((zv1) obj3, (er1) obj2, tLObject, (mv0) obj, (byte) 28));
                return;
            case 16:
                zv1 zv1Var = (zv1) obj3;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                bm.g3(new gj0((de[]) obj2, (byte) 3));
                if (tL_error == null) {
                    zv1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    bm.g3(new op1(zv1Var, tL_error, tLMethod_messages_editMessage, (byte) 0));
                    return;
                }
            case 17:
                zv1 zv1Var2 = (zv1) obj3;
                long[] jArr = (long[]) obj;
                bm.r((hp1) obj2);
                zv1Var2.w5.k.voiceTranscriptionRated = true;
                zv1Var2.getMessagesStorage().h2(fc7.E0(zv1Var2.w5.k), zv1Var2.w5.i1(), zv1Var2.w5.k);
                ko1 ko1Var = new ko1(zv1Var2, (byte) 24);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                bm.h3(ko1Var, j);
                return;
            case 18:
                bm.g3(new di7((e) ((tb2) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((TLMethod_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                bm.g3(new op1((ni2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                return;
            case 20:
                bm.g3(new di7((byte) 26, (fz2) obj3, tLObject, (ArrayList) obj2, (TLMethod_messages_getMyStickers) obj, tL_error));
                return;
            case 21:
                om3 om3Var = (om3) obj3;
                om3Var.getClass();
                bm.g3(new di7(om3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 27));
                return;
            case 22:
                bm.g3(new qj3((om3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                bm.g3(new hp1((k44) obj3, (de[]) obj2, tLObject, (mnd) obj, false, (byte) 13));
                return;
            case 24:
                bm.g3(new hp1((h54) obj3, (TLMethod_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 14));
                return;
            case 25:
                bm.g3(new ui4((fl4) obj3, (de) obj2, (vj7) obj, (byte) 3));
                return;
            case 26:
                bm.g3(new ui4((mr4) obj3, (e) obj2, (ArrayList) obj, (byte) 4));
                return;
            case 27:
                bm.g3(new n25((e35) obj3, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 1));
                return;
            case 28:
                jg5 jg5Var = (jg5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                bm.g3(new hp1(jg5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    pk7.u1(jg5Var.j1.a).b4(updates, false);
                    return;
                }
                bm.g3(new pi4(jg5Var, tL_error, (byte) 26));
                return;
            default:
                bm.g3(new n25((jg5) obj3, (de) obj2, tLObject, (TLMethod_phone_exportGroupCallInvite) obj, tL_error));
                return;
        }
    }

    public mo0(cqc cqcVar, pk7 pk7Var, cqc cqcVar2, byte b) {
        this.a = b;
        this.c = cqcVar;
        this.b = pk7Var;
        this.d = cqcVar2;
    }

    public mo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
