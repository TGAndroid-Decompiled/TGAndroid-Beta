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
public final class dq0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dq0(cq7 cq7Var, fx0 fx0Var, mp0 mp0Var) {
        this.a = (byte) 3;
        this.b = cq7Var;
        this.c = fx0Var;
        this.d = mp0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cn.g3(new rn7(tL_error, (cxc) obj3, tLObject, (cq7) obj, (cxc) obj2, (byte) 3));
                return;
            case 1:
                cn.g3(new rn7(tL_error, (cxc) ((x0) obj3), tLObject, (cq7) obj, (cxc) ((se) obj2), (byte) 2));
                return;
            case 2:
                rq0 rq0Var = (rq0) obj3;
                cq7 cq7Var = (cq7) obj;
                uq0 uq0Var = (uq0) obj2;
                if (tL_error != null) {
                    cn.g3(new a30(rq0Var, tL_error, (byte) 13));
                    return;
                } else if (tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new h00(uq0Var, (byte) 20));
                    return;
                } else {
                    return;
                }
            case 3:
                cn.g3(new rn7(tLObject, (cq7) obj, (fx0) obj3, (mp0) obj2, tL_error));
                return;
            case 4:
                cn.g3(new xl7((jr0) obj3, (CountDownLatch) obj2, tLObject, (zq0) obj, (byte) 11));
                return;
            case 5:
                cn.g3(new xl7((jr0) obj3, (CountDownLatch) obj2, tLObject, (zq0) obj, (byte) 10));
                return;
            case 6:
                cn.g3(new xl7((d81) obj3, tLObject, (h01) obj2, (lw0) obj, (byte) 14));
                return;
            case 7:
                cn.g3(new rn7((byte) 5, (ly0) obj3, (String) obj2, (TLRPC.TL_inputInvoiceSlug) obj, tLObject, tL_error));
                return;
            case 8:
                cn.g3(new rn7((ly0) obj3, tLObject, (String[]) obj2, tL_error, (ef) obj));
                return;
            case 9:
                cn.g3(new xl7((p71) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (gz1) obj, (byte) 16));
                return;
            case 10:
                final yh1 yh1Var = (yh1) obj3;
                final ef efVar = (ef) obj2;
                TLMethod_account_updateUsername tLMethod_account_updateUsername = (TLMethod_account_updateUsername) obj;
                yh1Var.getClass();
                if (tL_error == null) {
                    cn.g3(new jy0(yh1Var, efVar, (TLRPC.User) tLObject, (byte) 14));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ef efVar2 = efVar;
                            yh1 yh1Var2 = yh1Var;
                            yh1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        efVar2.dismiss();
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    yh1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        efVar2.dismiss();
                                    } catch (Exception e2) {
                                        rk4.g(e2, true);
                                    }
                                    yh1Var2.t0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                    cn.g3(new xl7(yh1Var, efVar, tL_error, tLMethod_account_updateUsername, (byte) 22));
                    return;
                } else {
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            ef efVar2 = efVar;
                            yh1 yh1Var2 = yh1Var;
                            yh1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        efVar2.dismiss();
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                    }
                                    yh1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        efVar2.dismiss();
                                    } catch (Exception e2) {
                                        rk4.g(e2, true);
                                    }
                                    yh1Var2.t0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 11:
                cn.g3(new rn7((e) ((yh1) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((TLMethod_account_checkUsername) obj), (byte) 13));
                return;
            case 12:
                cn.g3(new xl7((vj1) obj3, (CountDownLatch) obj2, tLObject, (sj1) obj, (byte) 26));
                return;
            case 13:
                cn.g3(new xl7((vj1) obj3, (CountDownLatch) obj2, tLObject, (sj1) obj, (byte) 25));
                return;
            case 14:
                cn.g3(new rn7((e) ((jl1) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((TLMethod_channels_checkUsername) obj), (byte) 16));
                return;
            case 15:
                cn.g3(new xl7((wx1) obj3, (at1) obj2, tLObject, (cx0) obj, (byte) 28));
                return;
            case 16:
                wx1 wx1Var = (wx1) obj3;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                cn.g3(new sk0((ef[]) obj2, (byte) 3));
                if (tL_error == null) {
                    wx1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    cn.g3(new hr1(wx1Var, tL_error, tLMethod_messages_editMessage, (byte) 0));
                    return;
                }
            case 17:
                wx1 wx1Var2 = (wx1) obj3;
                long[] jArr = (long[]) obj;
                cn.r((br1) obj2);
                wx1Var2.z5.k.voiceTranscriptionRated = true;
                wx1Var2.getMessagesStorage().h2(qh7.E0(wx1Var2.z5.k), wx1Var2.z5.i1(), wx1Var2.z5.k);
                fq1 fq1Var = new fq1(wx1Var2, (byte) 24);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                cn.h3(fq1Var, j);
                return;
            case 18:
                cn.g3(new rn7((e) ((xd2) obj3), (String) obj2, tL_error, tLObject, (TLMethod) ((TLMethod_channels_checkUsername) obj), (byte) 22));
                return;
            case 19:
                cn.g3(new hr1((sk2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                return;
            case 20:
                cn.g3(new rn7((byte) 26, (n13) obj3, tLObject, (ArrayList) obj2, (TLMethod_messages_getMyStickers) obj, tL_error));
                return;
            case 21:
                eq3 eq3Var = (eq3) obj3;
                eq3Var.getClass();
                cn.g3(new rn7(eq3Var, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 27));
                return;
            case 22:
                cn.g3(new in3((eq3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                cn.g3(new br1((k84) obj3, (ef[]) obj2, tLObject, (wvd) obj, (byte) 13));
                return;
            case 24:
                cn.g3(new br1((h94) obj3, (TLMethod_messages_getStickers) obj2, tLObject, (Runnable) obj, (byte) 14));
                return;
            case 25:
                cn.g3(new on4((eq4) obj3, (ef) obj2, (ip7) obj, (byte) 3));
                return;
            case 26:
                cn.g3(new on4((lw4) obj3, (e) obj2, (ArrayList) obj, (byte) 4));
                return;
            case 27:
                cn.g3(new m75((e85) obj3, tLObject, (TLRPC.UserFull) obj2, (TL_account.TL_birthday) obj, tL_error, (byte) 1));
                return;
            case 28:
                ul5 ul5Var = (ul5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                cn.g3(new br1(ul5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    cq7.w1(ul5Var.m1.a).e4(updates, false);
                    return;
                }
                cn.g3(new af5(ul5Var, tL_error, (byte) 4));
                return;
            default:
                cn.g3(new m75((ul5) obj3, (ef) obj2, tLObject, (TLMethod_phone_exportGroupCallInvite) obj, tL_error));
                return;
        }
    }

    public dq0(cxc cxcVar, cq7 cq7Var, cxc cxcVar2, byte b) {
        this.a = b;
        this.c = cxcVar;
        this.b = cq7Var;
        this.d = cxcVar2;
    }

    public dq0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
