package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dt1 implements do9 {
    public final rx1 a;

    public dt1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        wf2 wf2Var;
        vh7 messageObject;
        vh7 messageObject2;
        int i2;
        krd krdVar;
        rx1 rx1Var = this.a;
        z = ((e) rx1Var).inPreviewMode;
        if (!z) {
            rx1Var.W4 = true;
            boolean z2 = view instanceof zn1;
            if (z2 && (messageObject2 = ((zn1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > rx1Var.getConnectionsManager().getCurrentTime() && !messageObject2.Z3() && vh7.E0(messageObject2.k) == 777000) {
                        Activity parentActivity = rx1Var.getParentActivity();
                        i2 = ((e) rx1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int i1 = messageObject2.i1();
                        krdVar = ((e) rx1Var).resourceProvider;
                        wg5.q(parentActivity, i2, j, i1, krdVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                zn1 zn1Var = (zn1) view;
                if (zn1Var.getMessageObject().l0) {
                    if (!rx1Var.yb) {
                        Bundle bundle = new Bundle();
                        int i3 = zn1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", rx1Var.q6);
                        bundle.putLong("topic_id", rx1Var.c());
                        bundle.putInt("type", 0);
                        ib1 ib1Var = new ib1(0, i3, bundle);
                        ib1Var.R = rx1Var;
                        rx1Var.presentFragment(ib1Var);
                        return;
                    }
                    return;
                } else if (zn1Var.getMessageObject() != null && (zn1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    rx1Var.getNotificationCenter().k(e38.t3, Long.valueOf(rx1Var.q6));
                    return;
                }
            }
            if (z2) {
                zn1 zn1Var2 = (zn1) view;
                if (zn1Var2.getMessageObject() != null && (zn1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    an.i3(new bf(this, zn1Var2.getMessageObject().R1(), (byte) 17), 16L);
                    return;
                }
            }
            aVar = ((e) rx1Var).actionBar;
            if (!aVar.D() && !rx1Var.m8()) {
                if ((view instanceof wf2) && (messageObject = (wf2Var = (wf2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.m6();
                    messageObject.M1 = true;
                    wf2Var.N1();
                    view.requestLayout();
                    if (i >= 0) {
                        rx1Var.H0.g(i);
                        return;
                    }
                    return;
                }
                rx1Var.f6(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof wf2) {
                fw1 fw1Var = rx1Var.D9;
                wf2 wf2Var2 = (wf2) view;
                if (fw1Var.y(wf2Var2.getMessageObject())) {
                    return;
                }
                z3 = !wf2Var2.O2(f);
            }
            rx1Var.cb(view, f, f2, z3);
        }
    }

    @Override
    public final void q(View view, float f, float f2) {
        vh7 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() != null && !rx1Var.B() && !rx1Var.f8() && !rx1Var.isInPreviewMode() && !rx1Var.l8()) {
            if (view instanceof wf2) {
                messageObject = ((wf2) view).getPrimaryMessageObject();
            } else if (view instanceof zn1) {
                messageObject = ((zn1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            vh7 vh7Var = messageObject;
            if (!(vh7Var.k instanceof TLRPC.TL_message_secret) && vh7Var.z() && !vh7Var.s3() && vh7Var.D != 27) {
                TLRPC.Chat chat = rx1Var.e;
                if (chat == null || yg2.V(chat) || yg2.w(26, rx1Var.e)) {
                    boolean z = false;
                    fm9.b(false);
                    String T = rx1Var.getMediaDataController().T();
                    if (T.startsWith("animated_")) {
                        if (rx1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = rx1Var.y8) != null) {
                            z = yg2.w0(chatFull2, T);
                        }
                        if (z) {
                            rx1Var.Hb(view, vh7Var, null, null, f, f2, jm9.b(T), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx1Var.getMediaDataController().r.get(T);
                    if (tL_availableReaction != null && !vh7Var.C4()) {
                        if (rx1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = rx1Var.y8) != null) {
                            z = yg2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            rx1Var.Hb(view, vh7Var, null, null, f, f2, jm9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean u(View view) {
        boolean z;
        vh7 b;
        a aVar;
        TLRPC.ChatFull chatFull;
        rx1 rx1Var = this.a;
        if (!rx1Var.l8() && (!(view instanceof wf2) || !((wf2) view).d3())) {
            String T = rx1Var.getMediaDataController().T();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx1Var.getMediaDataController().r.get(T);
            if (tL_availableReaction != null || (T != null && T.startsWith("animated_"))) {
                if (rx1Var.q6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (chatFull = rx1Var.y8) != null) {
                    if (tL_availableReaction != null) {
                        T = tL_availableReaction.reaction;
                    }
                    z = yg2.w0(chatFull, T);
                }
                if (z && (b = a4g.b(view)) != null && !b.l0 && !b.z4() && b.z() && !b.k3()) {
                    aVar = ((e) rx1Var).actionBar;
                    if (!aVar.D() && !rx1Var.B() && !rx1Var.f8() && !b.C4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
