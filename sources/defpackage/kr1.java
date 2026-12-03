package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kr1 implements ac9 {
    public final bw1 a;

    public kr1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void J(View view, float f, float f2) {
        s87 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null && !bw1Var.y() && !bw1Var.W7() && !bw1Var.isInPreviewMode() && !bw1Var.a8()) {
            if (view instanceof ld2) {
                messageObject = ((ld2) view).getPrimaryMessageObject();
            } else if (view instanceof em1) {
                messageObject = ((em1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            s87 s87Var = messageObject;
            if (!(s87Var.k instanceof TLRPC.TL_message_secret) && s87Var.z() && !s87Var.g3() && s87Var.D != 27) {
                TLRPC.Chat chat = bw1Var.e;
                if (chat == null || ne2.V(chat) || ne2.w(26, bw1Var.e)) {
                    boolean z = false;
                    aa9.b(false);
                    String S = bw1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (bw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = bw1Var.s8) != null) {
                            z = ne2.w0(chatFull2, S);
                        }
                        if (z) {
                            bw1Var.wb(view, s87Var, null, null, f, f2, ea9.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) bw1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !s87Var.q4()) {
                        if (bw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = bw1Var.s8) != null) {
                            z = ne2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            bw1Var.wb(view, s87Var, null, null, f, f2, ea9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean f0(View view) {
        boolean z;
        boolean z2;
        s87 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        bw1 bw1Var = this.a;
        if (!bw1Var.a8() && (!((z = view instanceof ld2)) || !((ld2) view).S2())) {
            String S = bw1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) bw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (bw1Var.l6 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && (chatFull = bw1Var.s8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = ne2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((ld2) view).getPrimaryMessageObject();
                    } else if (view instanceof em1) {
                        messageObject = ((em1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.n4() && messageObject.z() && !messageObject.Y2()) {
                        aVar = ((e) bw1Var).actionBar;
                        if (!aVar.B() && !bw1Var.y() && !bw1Var.W7() && !messageObject.q4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        ld2 ld2Var;
        s87 messageObject;
        s87 messageObject2;
        int i2;
        rtb rtbVar;
        bw1 bw1Var = this.a;
        z = ((e) bw1Var).inPreviewMode;
        if (!z) {
            bw1Var.R4 = true;
            boolean z2 = view instanceof em1;
            if (z2 && (messageObject2 = ((em1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > bw1Var.getConnectionsManager().getCurrentTime() && !messageObject2.N3() && s87.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = bw1Var.getParentActivity();
                        i2 = ((e) bw1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int e1 = messageObject2.e1();
                        rtbVar = ((e) bw1Var).resourceProvider;
                        r85.q(parentActivity, i2, j, e1, rtbVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                em1 em1Var = (em1) view;
                if (em1Var.getMessageObject().l0) {
                    if (!bw1Var.ob) {
                        Bundle bundle = new Bundle();
                        int i3 = em1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", bw1Var.l6);
                        bundle.putLong("topic_id", bw1Var.c());
                        bundle.putInt("type", 0);
                        j91 j91Var = new j91(0, i3, bundle);
                        j91Var.O = bw1Var;
                        bw1Var.presentFragment(j91Var);
                        return;
                    }
                    return;
                } else if (em1Var.getMessageObject() != null && (em1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    bw1Var.getNotificationCenter().k(ds7.o3, Long.valueOf(bw1Var.l6));
                    return;
                }
            }
            if (z2) {
                em1 em1Var2 = (em1) view;
                if (em1Var2.getMessageObject() != null && (em1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    ol.e3(new ge(this, em1Var2.getMessageObject().N1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) bw1Var).actionBar;
            if (!aVar.B() && !bw1Var.b8()) {
                if ((view instanceof ld2) && (messageObject = (ld2Var = (ld2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.Y5();
                    messageObject.M1 = true;
                    ld2Var.J1();
                    view.requestLayout();
                    if (i >= 0) {
                        bw1Var.D0.g(i);
                        return;
                    }
                    return;
                }
                bw1Var.Y5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof ld2) {
                qu1 qu1Var = bw1Var.w9;
                ld2 ld2Var2 = (ld2) view;
                if (qu1Var.y(ld2Var2.getMessageObject())) {
                    return;
                }
                z3 = !ld2Var2.E2(f);
            }
            bw1Var.Ra(view, f, f2, z3);
        }
    }
}
