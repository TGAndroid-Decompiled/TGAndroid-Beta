package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qr1 implements rd9 {
    public final gw1 a;

    public qr1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        k97 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null && !gw1Var.z() && !gw1Var.W7() && !gw1Var.isInPreviewMode() && !gw1Var.a8()) {
            if (view instanceof qd2) {
                messageObject = ((qd2) view).getPrimaryMessageObject();
            } else if (view instanceof km1) {
                messageObject = ((km1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            k97 k97Var = messageObject;
            if (!(k97Var.k instanceof TLRPC.TL_message_secret) && k97Var.z() && !k97Var.h3() && k97Var.D != 27) {
                TLRPC.Chat chat = gw1Var.e;
                if (chat == null || se2.V(chat) || se2.w(26, gw1Var.e)) {
                    boolean z = false;
                    sb9.b(false);
                    String S = gw1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (gw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = gw1Var.s8) != null) {
                            z = se2.w0(chatFull2, S);
                        }
                        if (z) {
                            gw1Var.wb(view, k97Var, null, null, f, f2, wb9.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !k97Var.r4()) {
                        if (gw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = gw1Var.s8) != null) {
                            z = se2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            gw1Var.wb(view, k97Var, null, null, f, f2, wb9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        qd2 qd2Var;
        k97 messageObject;
        k97 messageObject2;
        int i2;
        nvb nvbVar;
        gw1 gw1Var = this.a;
        z = ((e) gw1Var).inPreviewMode;
        if (!z) {
            gw1Var.R4 = true;
            boolean z2 = view instanceof km1;
            if (z2 && (messageObject2 = ((km1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > gw1Var.getConnectionsManager().getCurrentTime() && !messageObject2.O3() && k97.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = gw1Var.getParentActivity();
                        i2 = ((e) gw1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int f1 = messageObject2.f1();
                        nvbVar = ((e) gw1Var).resourceProvider;
                        h95.q(parentActivity, i2, j, f1, nvbVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                km1 km1Var = (km1) view;
                if (km1Var.getMessageObject().l0) {
                    if (!gw1Var.ob) {
                        Bundle bundle = new Bundle();
                        int i3 = km1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", gw1Var.l6);
                        bundle.putLong("topic_id", gw1Var.c());
                        bundle.putInt("type", 0);
                        p91 p91Var = new p91(0, i3, bundle);
                        p91Var.O = gw1Var;
                        gw1Var.presentFragment(p91Var);
                        return;
                    }
                    return;
                } else if (km1Var.getMessageObject() != null && (km1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    gw1Var.getNotificationCenter().k(yt7.q3, Long.valueOf(gw1Var.l6));
                    return;
                }
            }
            if (z2) {
                km1 km1Var2 = (km1) view;
                if (km1Var2.getMessageObject() != null && (km1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    ul.f3(new ne(this, km1Var2.getMessageObject().O1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.b8()) {
                if ((view instanceof qd2) && (messageObject = (qd2Var = (qd2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.Z5();
                    messageObject.M1 = true;
                    qd2Var.I1();
                    view.requestLayout();
                    if (i >= 0) {
                        gw1Var.D0.g(i);
                        return;
                    }
                    return;
                }
                gw1Var.Y5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof qd2) {
                vu1 vu1Var = gw1Var.w9;
                qd2 qd2Var2 = (qd2) view;
                if (vu1Var.y(qd2Var2.getMessageObject())) {
                    return;
                }
                z3 = !qd2Var2.C2(f);
            }
            gw1Var.Ra(view, f, f2, z3);
        }
    }

    @Override
    public final boolean o0(View view) {
        boolean z;
        boolean z2;
        k97 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        gw1 gw1Var = this.a;
        if (!gw1Var.a8() && (!((z = view instanceof qd2)) || !((qd2) view).Q2())) {
            String S = gw1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (gw1Var.l6 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && (chatFull = gw1Var.s8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = se2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((qd2) view).getPrimaryMessageObject();
                    } else if (view instanceof km1) {
                        messageObject = ((km1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.o4() && messageObject.z() && !messageObject.Z2()) {
                        aVar = ((e) gw1Var).actionBar;
                        if (!aVar.C() && !gw1Var.z() && !gw1Var.W7() && !messageObject.r4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
