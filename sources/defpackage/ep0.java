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
public final class ep0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ep0(ep7 ep7Var, hw0 hw0Var, no0 no0Var) {
        this.a = (byte) 3;
        this.b = ep7Var;
        this.c = hw0Var;
        this.d = no0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cm.f3(new nm7(tL_error, (yvc) obj3, tLObject, (ep7) obj, (yvc) obj2, (byte) 3));
                return;
            case 1:
                cm.f3(new nm7(tL_error, (yvc) ((x0) obj3), tLObject, (ep7) obj, (yvc) ((sd) obj2), (byte) 2));
                return;
            case 2:
                sp0 sp0Var = (sp0) obj3;
                ep7 ep7Var = (ep7) obj;
                vp0 vp0Var = (vp0) obj2;
                if (tL_error != null) {
                    cm.f3(new n40(sp0Var, tL_error, (byte) 12));
                    return;
                } else if (tLObject != null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new a00(vp0Var, (byte) 18));
                    return;
                } else {
                    return;
                }
            case 3:
                cm.f3(new nm7(tLObject, (ep7) obj, (hw0) obj3, (no0) obj2, tL_error));
                return;
            case 4:
                cm.f3(new tl7((kq0) obj3, (CountDownLatch) obj2, tLObject, (aq0) obj, (byte) 11));
                return;
            case 5:
                cm.f3(new tl7((kq0) obj3, (CountDownLatch) obj2, tLObject, (aq0) obj, (byte) 10));
                return;
            case 6:
                cm.f3(new tl7((f71) obj3, tLObject, (jz0) obj2, (nv0) obj, (byte) 14));
                return;
            case 7:
                cm.f3(new nm7((nx0) obj3, tL_error, (String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, (byte) 5));
                return;
            case 8:
                cm.f3(new nm7((nx0) obj3, tLObject, (String[]) obj2, tL_error, (ee) obj));
                return;
            case 9:
                cm.f3(new tl7((r61) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (iy1) obj, (byte) 16));
                return;
            case 10:
                final ch1 ch1Var = (ch1) obj3;
                final ee eeVar = (ee) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                ch1Var.getClass();
                if (tL_error == null) {
                    cm.f3(new lx0(ch1Var, eeVar, (TLRPC.User) tLObject, (byte) 14));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    cm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ee eeVar2 = eeVar;
                            ch1 ch1Var2 = ch1Var;
                            ch1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        eeVar2.dismiss();
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    ch1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        eeVar2.dismiss();
                                    } catch (Exception e2) {
                                        pj4.g(e2, true);
                                    }
                                    ch1Var2.t0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    cm.f3(new tl7(ch1Var, eeVar, tL_error, updateusername, (byte) 22));
                    return;
                } else {
                    cm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ee eeVar2 = eeVar;
                            ch1 ch1Var2 = ch1Var;
                            ch1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        eeVar2.dismiss();
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    ch1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        eeVar2.dismiss();
                                    } catch (Exception e2) {
                                        pj4.g(e2, true);
                                    }
                                    ch1Var2.t0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                cm.f3(new nm7((e) ((ch1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TL_account.checkUsername) obj), (byte) 13));
                return;
            case 12:
                cm.f3(new tl7((zi1) obj3, (CountDownLatch) obj2, tLObject, (wi1) obj, (byte) 26));
                return;
            case 13:
                cm.f3(new tl7((zi1) obj3, (CountDownLatch) obj2, tLObject, (wi1) obj, (byte) 25));
                return;
            case 14:
                cm.f3(new nm7((e) ((mk1) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                cm.f3(new tl7((zw1) obj3, (es1) obj2, tLObject, (ew0) obj, (byte) 28));
                return;
            case 16:
                zw1 zw1Var = (zw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                cm.f3(new sj0((ee[]) obj2, (byte) 3));
                if (tL_error == null) {
                    zw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    cm.f3(new hq1(zw1Var, tL_error, tL_messages_editMessage, (byte) 0));
                    return;
                }
            case 17:
                zw1 zw1Var2 = (zw1) obj3;
                long[] jArr = (long[]) obj;
                cm.r((eq1) obj2);
                zw1Var2.y5.k.voiceTranscriptionRated = true;
                zw1Var2.getMessagesStorage().h2(ug7.B0(zw1Var2.y5.k), zw1Var2.y5.f1(), zw1Var2.y5.k);
                jp1 jp1Var = new jp1(zw1Var2, (byte) 23);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                cm.g3(jp1Var, j);
                return;
            case 18:
                cm.f3(new nm7((e) ((xc2) obj3), (String) obj2, tL_error, tLObject, (TLObject) ((TLRPC.TL_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                cm.f3(new hq1((qj2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 21));
                return;
            case 20:
                cm.f3(new nm7((n03) obj3, tL_error, tLObject, (ArrayList) obj2, (TLRPC.TL_messages_getMyStickers) obj, (byte) 26));
                return;
            case 21:
                bp3 bp3Var = (bp3) obj3;
                bp3Var.getClass();
                cm.f3(new nm7((byte) 27, bp3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error));
                return;
            case 22:
                cm.f3(new fm3((bp3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                cm.f3(new eq1((f74) obj3, (ee[]) obj2, tLObject, (sud) obj, (byte) 15));
                return;
            case 24:
                cm.f3(new eq1((c84) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, (byte) 16));
                return;
            case 25:
                cm.f3(new dn4((zo4) obj3, (ee) obj2, (ko7) obj, (byte) 1));
                return;
            case 26:
                cm.f3(new dn4((jv4) obj3, (e) obj2, (ArrayList) obj, (byte) 2));
                return;
            case 27:
                cm.f3(new q65((Object) ((y65) obj3), (Object) tLObject, (Object) ((TLRPC.UserFull) obj2), (Object) ((TL_account.TL_birthday) obj), (Object) tL_error, (byte) 0));
                return;
            case 28:
                rk5 rk5Var = (rk5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                cm.f3(new yf5(rk5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 1));
                            } else {
                                i++;
                            }
                        }
                    }
                    ep7.s1(rk5Var.m1.a).Z3(updates, false);
                    return;
                }
                cm.f3(new dg5(rk5Var, tL_error, (byte) 2));
                return;
            default:
                cm.f3(new q65((Object) ((rk5) obj3), (Object) ((ee) obj2), tLObject, (TLObject) ((TL_phone.exportGroupCallInvite) obj), tL_error, (byte) 5));
                return;
        }
    }

    public ep0(yvc yvcVar, ep7 ep7Var, yvc yvcVar2, byte b) {
        this.a = b;
        this.c = yvcVar;
        this.b = ep7Var;
        this.d = yvcVar2;
    }

    public ep0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
