package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jr1 implements j99 {
    public final zv1 a;

    public jr1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        bd2 bd2Var;
        s67 messageObject;
        s67 messageObject2;
        int i2;
        wqb wqbVar;
        zv1 zv1Var = this.a;
        z = ((e) zv1Var).inPreviewMode;
        if (!z) {
            zv1Var.R4 = true;
            boolean z2 = view instanceof dm1;
            if (z2 && (messageObject2 = ((dm1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > zv1Var.getConnectionsManager().getCurrentTime() && !messageObject2.N3() && s67.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = zv1Var.getParentActivity();
                        i2 = ((e) zv1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int e1 = messageObject2.e1();
                        wqbVar = ((e) zv1Var).resourceProvider;
                        s65.q(parentActivity, i2, j, e1, wqbVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                dm1 dm1Var = (dm1) view;
                if (dm1Var.getMessageObject().l0) {
                    if (!zv1Var.nb) {
                        Bundle bundle = new Bundle();
                        int i3 = dm1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", zv1Var.l6);
                        bundle.putLong("topic_id", zv1Var.c());
                        bundle.putInt("type", 0);
                        m91 m91Var = new m91(0, i3, bundle);
                        m91Var.O = zv1Var;
                        zv1Var.presentFragment(m91Var);
                        return;
                    }
                    return;
                } else if (dm1Var.getMessageObject() != null && (dm1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    zv1Var.getNotificationCenter().k(op7.o3, Long.valueOf(zv1Var.l6));
                    return;
                }
            }
            if (z2) {
                dm1 dm1Var2 = (dm1) view;
                if (dm1Var2.getMessageObject() != null && (dm1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    hm.d3(new ze(this, dm1Var2.getMessageObject().N1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.z() && !zv1Var.c8()) {
                if ((view instanceof bd2) && (messageObject = (bd2Var = (bd2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.X5();
                    messageObject.M1 = true;
                    bd2Var.J1();
                    view.requestLayout();
                    if (i >= 0) {
                        zv1Var.D0.g(i);
                        return;
                    }
                    return;
                }
                zv1Var.Y5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof bd2) {
                ou1 ou1Var = zv1Var.v9;
                bd2 bd2Var2 = (bd2) view;
                if (ou1Var.y(bd2Var2.getMessageObject())) {
                    return;
                }
                z3 = !bd2Var2.E2(f);
            }
            zv1Var.Sa(view, f, f2, z3);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        s67 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null && !zv1Var.x() && !zv1Var.X7() && !zv1Var.isInPreviewMode() && !zv1Var.b8()) {
            if (view instanceof bd2) {
                messageObject = ((bd2) view).getPrimaryMessageObject();
            } else if (view instanceof dm1) {
                messageObject = ((dm1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            s67 s67Var = messageObject;
            if (!(s67Var.k instanceof TLRPC.TL_message_secret) && s67Var.z() && !s67Var.g3() && s67Var.D != 27) {
                TLRPC.Chat chat = zv1Var.e;
                if (chat == null || de2.V(chat) || de2.w(26, zv1Var.e)) {
                    boolean z = false;
                    h79.b(false);
                    String S = zv1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (zv1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = zv1Var.r8) != null) {
                            z = de2.w0(chatFull2, S);
                        }
                        if (z) {
                            zv1Var.wb(view, s67Var, null, null, f, f2, l79.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) zv1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !s67Var.q4()) {
                        if (zv1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = zv1Var.r8) != null) {
                            z = de2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            zv1Var.wb(view, s67Var, null, null, f, f2, l79.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean u(View view) {
        boolean z;
        boolean z2;
        s67 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        zv1 zv1Var = this.a;
        if (!zv1Var.b8() && (!((z = view instanceof bd2)) || !((bd2) view).S2())) {
            String S = zv1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) zv1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (zv1Var.l6 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && (chatFull = zv1Var.r8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = de2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((bd2) view).getPrimaryMessageObject();
                    } else if (view instanceof dm1) {
                        messageObject = ((dm1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.n4() && messageObject.z() && !messageObject.Y2()) {
                        aVar = ((e) zv1Var).actionBar;
                        if (!aVar.z() && !zv1Var.x() && !zv1Var.X7() && !messageObject.q4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
