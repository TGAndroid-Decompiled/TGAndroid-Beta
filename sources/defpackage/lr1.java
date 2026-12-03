package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lr1 implements bc9 {
    public final cw1 a;

    public lr1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override
    public final void J(View view, float f, float f2) {
        u87 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() != null && !cw1Var.y() && !cw1Var.W7() && !cw1Var.isInPreviewMode() && !cw1Var.a8()) {
            if (view instanceof md2) {
                messageObject = ((md2) view).getPrimaryMessageObject();
            } else if (view instanceof fm1) {
                messageObject = ((fm1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            u87 u87Var = messageObject;
            if (!(u87Var.k instanceof TLRPC.TL_message_secret) && u87Var.z() && !u87Var.h3() && u87Var.D != 27) {
                TLRPC.Chat chat = cw1Var.e;
                if (chat == null || oe2.V(chat) || oe2.w(26, cw1Var.e)) {
                    boolean z = false;
                    ca9.b(false);
                    String S = cw1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (cw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = cw1Var.s8) != null) {
                            z = oe2.w0(chatFull2, S);
                        }
                        if (z) {
                            cw1Var.wb(view, u87Var, null, null, f, f2, ga9.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) cw1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !u87Var.r4()) {
                        if (cw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = cw1Var.s8) != null) {
                            z = oe2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            cw1Var.wb(view, u87Var, null, null, f, f2, ga9.c(tL_availableReaction), true, false, false, false);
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
        u87 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        cw1 cw1Var = this.a;
        if (!cw1Var.a8() && (!((z = view instanceof md2)) || !((md2) view).S2())) {
            String S = cw1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) cw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (cw1Var.l6 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && (chatFull = cw1Var.s8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = oe2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((md2) view).getPrimaryMessageObject();
                    } else if (view instanceof fm1) {
                        messageObject = ((fm1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.o4() && messageObject.z() && !messageObject.Z2()) {
                        aVar = ((e) cw1Var).actionBar;
                        if (!aVar.B() && !cw1Var.y() && !cw1Var.W7() && !messageObject.r4()) {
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
        md2 md2Var;
        u87 messageObject;
        u87 messageObject2;
        int i2;
        stb stbVar;
        cw1 cw1Var = this.a;
        z = ((e) cw1Var).inPreviewMode;
        if (!z) {
            cw1Var.R4 = true;
            boolean z2 = view instanceof fm1;
            if (z2 && (messageObject2 = ((fm1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > cw1Var.getConnectionsManager().getCurrentTime() && !messageObject2.O3() && u87.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = cw1Var.getParentActivity();
                        i2 = ((e) cw1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int f1 = messageObject2.f1();
                        stbVar = ((e) cw1Var).resourceProvider;
                        t85.q(parentActivity, i2, j, f1, stbVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                fm1 fm1Var = (fm1) view;
                if (fm1Var.getMessageObject().l0) {
                    if (!cw1Var.ob) {
                        Bundle bundle = new Bundle();
                        int i3 = fm1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", cw1Var.l6);
                        bundle.putLong("topic_id", cw1Var.c());
                        bundle.putInt("type", 0);
                        k91 k91Var = new k91(0, i3, bundle);
                        k91Var.O = cw1Var;
                        cw1Var.presentFragment(k91Var);
                        return;
                    }
                    return;
                } else if (fm1Var.getMessageObject() != null && (fm1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    cw1Var.getNotificationCenter().k(es7.o3, Long.valueOf(cw1Var.l6));
                    return;
                }
            }
            if (z2) {
                fm1 fm1Var2 = (fm1) view;
                if (fm1Var2.getMessageObject() != null && (fm1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    pl.f3(new he(this, fm1Var2.getMessageObject().O1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) cw1Var).actionBar;
            if (!aVar.B() && !cw1Var.b8()) {
                if ((view instanceof md2) && (messageObject = (md2Var = (md2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.Z5();
                    messageObject.M1 = true;
                    md2Var.J1();
                    view.requestLayout();
                    if (i >= 0) {
                        cw1Var.D0.g(i);
                        return;
                    }
                    return;
                }
                cw1Var.Y5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof md2) {
                ru1 ru1Var = cw1Var.w9;
                md2 md2Var2 = (md2) view;
                if (ru1Var.y(md2Var2.getMessageObject())) {
                    return;
                }
                z3 = !md2Var2.E2(f);
            }
            cw1Var.Ra(view, f, f2, z3);
        }
    }
}
