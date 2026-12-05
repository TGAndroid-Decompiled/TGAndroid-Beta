package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kr1 implements id9 {
    public final bw1 a;

    public kr1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void H(View view, float f, float f2) {
        e97 messageObject;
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
            e97 e97Var = messageObject;
            if (!(e97Var.k instanceof TLRPC.TL_message_secret) && e97Var.z() && !e97Var.h3() && e97Var.D != 27) {
                TLRPC.Chat chat = bw1Var.e;
                if (chat == null || ne2.V(chat) || ne2.w(26, bw1Var.e)) {
                    boolean z = false;
                    jb9.b(false);
                    String S = bw1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (bw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = bw1Var.s8) != null) {
                            z = ne2.w0(chatFull2, S);
                        }
                        if (z) {
                            bw1Var.wb(view, e97Var, null, null, f, f2, nb9.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) bw1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !e97Var.r4()) {
                        if (bw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = bw1Var.s8) != null) {
                            z = ne2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            bw1Var.wb(view, e97Var, null, null, f, f2, nb9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean e0(View view) {
        boolean z;
        boolean z2;
        e97 messageObject;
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
                    if (messageObject != null && !messageObject.l0 && !messageObject.o4() && messageObject.z() && !messageObject.Z2()) {
                        aVar = ((e) bw1Var).actionBar;
                        if (!aVar.C() && !bw1Var.y() && !bw1Var.W7() && !messageObject.r4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        ld2 ld2Var;
        e97 messageObject;
        e97 messageObject2;
        int i2;
        hvb hvbVar;
        bw1 bw1Var = this.a;
        z = ((e) bw1Var).inPreviewMode;
        if (!z) {
            bw1Var.R4 = true;
            boolean z2 = view instanceof em1;
            if (z2 && (messageObject2 = ((em1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > bw1Var.getConnectionsManager().getCurrentTime() && !messageObject2.O3() && e97.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = bw1Var.getParentActivity();
                        i2 = ((e) bw1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int f1 = messageObject2.f1();
                        hvbVar = ((e) bw1Var).resourceProvider;
                        b95.q(parentActivity, i2, j, f1, hvbVar, null);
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
                        k91 k91Var = new k91(0, i3, bundle);
                        k91Var.O = bw1Var;
                        bw1Var.presentFragment(k91Var);
                        return;
                    }
                    return;
                } else if (em1Var.getMessageObject() != null && (em1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    bw1Var.getNotificationCenter().k(rt7.q3, Long.valueOf(bw1Var.l6));
                    return;
                }
            }
            if (z2) {
                em1 em1Var2 = (em1) view;
                if (em1Var2.getMessageObject() != null && (em1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    pl.f3(new he(this, em1Var2.getMessageObject().O1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) bw1Var).actionBar;
            if (!aVar.C() && !bw1Var.b8()) {
                if ((view instanceof ld2) && (messageObject = (ld2Var = (ld2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.Z5();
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
