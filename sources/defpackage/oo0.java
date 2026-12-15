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
public final class oo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public oo0(lj7 lj7Var, tv0 tv0Var, wn0 wn0Var) {
        this.a = (byte) 3;
        this.b = lj7Var;
        this.c = tv0Var;
        this.d = wn0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.f3(new vg7(tL_error, (xmc) obj3, tLObject, (lj7) obj, (xmc) obj2, (byte) 3));
                return;
            case 1:
                bm.f3(new vg7(tL_error, (xmc) ((y0) obj3), tLObject, (lj7) obj, (xmc) ((rd) obj2), (byte) 2));
                return;
            case 2:
                cp0 cp0Var = (cp0) obj3;
                lj7 lj7Var = (lj7) obj;
                fp0 fp0Var = (fp0) obj2;
                if (tL_error != null) {
                    bm.f3(new d40(cp0Var, tL_error, (byte) 11));
                    return;
                } else if (tLObject != null) {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new uz(fp0Var, (byte) 19));
                    return;
                } else {
                    return;
                }
            case 3:
                bm.f3(new vg7(tLObject, (lj7) obj, (tv0) obj3, (wn0) obj2, tL_error));
                return;
            case 4:
                bm.f3(new bg7((up0) obj3, (CountDownLatch) obj2, tLObject, (kp0) obj, (byte) 11));
                return;
            case 5:
                bm.f3(new bg7((up0) obj3, (CountDownLatch) obj2, tLObject, (kp0) obj, (byte) 10));
                return;
            case 6:
                bm.f3(new bg7((o61) obj3, tLObject, (vy0) obj2, (zu0) obj, (byte) 14));
                return;
            case 7:
                bm.f3(new vg7((zw0) obj3, tL_error, (String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, (byte) 5));
                return;
            case 8:
                bm.f3(new vg7((zw0) obj3, tLObject, (String[]) obj2, tL_error, (de) obj));
                return;
            case 9:
                bm.f3(new bg7((a61) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (nx1) obj, (byte) 16));
                return;
            case 10:
                final ig1 ig1Var = (ig1) obj3;
                final de deVar = (de) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                ig1Var.getClass();
                if (tL_error == null) {
                    bm.f3(new xw0(ig1Var, deVar, (TLRPC.User) tLObject, (byte) 14));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            de deVar2 = deVar;
                            ig1 ig1Var2 = ig1Var;
                            ig1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    ig1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e2) {
                                        bg4.g(e2, true);
                                    }
                                    ig1Var2.n0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    bm.f3(new bg7(ig1Var, deVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            de deVar2 = deVar;
                            ig1 ig1Var2 = ig1Var;
                            ig1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    ig1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        deVar2.dismiss();
                                    } catch (Exception e2) {
                                        bg4.g(e2, true);
                                    }
                                    ig1Var2.n0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                bm.f3(new vg7((e) ((ig1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                bm.f3(new bg7((fi1) obj3, (CountDownLatch) obj2, tLObject, (ci1) obj, (byte) 26));
                return;
            case 13:
                bm.f3(new bg7((fi1) obj3, (CountDownLatch) obj2, tLObject, (ci1) obj, (byte) 25));
                return;
            case 14:
                bm.f3(new vg7((e) ((sj1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                bm.f3(new bg7((gw1) obj3, (kr1) obj2, tLObject, (qv0) obj, (byte) 28));
                return;
            case 16:
                gw1 gw1Var = (gw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                bm.f3(new gj0((de[]) obj2, (byte) 3));
                if (tL_error == null) {
                    gw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    bm.f3(new ip1(gw1Var, tL_error, tL_messages_editMessage, (byte) 0));
                    return;
                }
            case 17:
                gw1 gw1Var2 = (gw1) obj3;
                long[] jArr = (long[]) obj;
                bm.r((kp1) obj2);
                gw1Var2.v5.k.voiceTranscriptionRated = true;
                gw1Var2.getMessagesStorage().h2(ab7.B0(gw1Var2.v5.k), gw1Var2.v5.f1(), gw1Var2.v5.k);
                oo1 oo1Var = new oo1(gw1Var2, (byte) 23);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                bm.g3(oo1Var, j);
                return;
            case 18:
                bm.f3(new vg7((e) ((ub2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                bm.f3(new ip1((ni2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 21));
                return;
            case 20:
                bm.f3(new vg7((iz2) obj3, tL_error, tLObject, (ArrayList) obj2, (TLRPC.TL_messages_getMyStickers) obj, (byte) 26));
                return;
            case 21:
                om3 om3Var = (om3) obj3;
                om3Var.getClass();
                bm.f3(new vg7((byte) 27, om3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error));
                return;
            case 22:
                bm.f3(new rj3((om3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                bm.f3(new kp1((l44) obj3, (de[]) obj2, tLObject, (akd) obj, false, (byte) 15));
                return;
            case 24:
                bm.f3(new kp1((i54) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                return;
            case 25:
                bm.f3(new oj4((hl4) obj3, (de) obj2, (qi7) obj, (byte) 1));
                return;
            case 26:
                bm.f3(new oj4((mr4) obj3, (e) obj2, (ArrayList) obj, (byte) 2));
                return;
            case 27:
                bm.f3(new l25((Object) ((t25) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            case 28:
                uf5 uf5Var = (uf5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                bm.f3(new gb5(uf5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 1));
                            } else {
                                i++;
                            }
                        }
                    }
                    lj7.s1(uf5Var.j1.a).Z3(updates, false);
                    return;
                }
                bm.f3(new ri4(uf5Var, tL_error, (byte) 25));
                return;
            default:
                bm.f3(new l25((Object) ((uf5) obj3), (Object) ((de) obj2), tLObject, (TLObject) ((TL_phone.exportGroupCallInvite) obj), tL_error, (byte) 5));
                return;
        }
    }

    public oo0(xmc xmcVar, lj7 lj7Var, xmc xmcVar2, byte b) {
        this.a = b;
        this.c = xmcVar;
        this.b = lj7Var;
        this.d = xmcVar2;
    }

    public oo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
