package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qr1 implements tf9 {
    public final gw1 a;

    public qr1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        yd2 yd2Var;
        bb7 messageObject;
        bb7 messageObject2;
        int i2;
        ayb aybVar;
        gw1 gw1Var = this.a;
        z = ((e) gw1Var).inPreviewMode;
        if (!z) {
            gw1Var.R4 = true;
            boolean z2 = view instanceof lm1;
            if (z2 && (messageObject2 = ((lm1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > gw1Var.getConnectionsManager().getCurrentTime() && !messageObject2.P3() && bb7.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = gw1Var.getParentActivity();
                        i2 = ((e) gw1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int f1 = messageObject2.f1();
                        aybVar = ((e) gw1Var).resourceProvider;
                        fb5.q(parentActivity, i2, j, f1, aybVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                lm1 lm1Var = (lm1) view;
                if (lm1Var.getMessageObject().l0) {
                    if (!gw1Var.rb) {
                        Bundle bundle = new Bundle();
                        int i3 = lm1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", gw1Var.l6);
                        bundle.putLong("topic_id", gw1Var.c());
                        bundle.putInt("type", 0);
                        y91 y91Var = new y91(0, i3, bundle);
                        y91Var.O = gw1Var;
                        gw1Var.presentFragment(y91Var);
                        return;
                    }
                    return;
                } else if (lm1Var.getMessageObject() != null && (lm1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    gw1Var.getNotificationCenter().k(sv7.q3, Long.valueOf(gw1Var.l6));
                    return;
                }
            }
            if (z2) {
                lm1 lm1Var2 = (lm1) view;
                if (lm1Var2.getMessageObject() != null && (lm1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    bm.g3(new be(this, lm1Var2.getMessageObject().O1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.Y7()) {
                if ((view instanceof yd2) && (messageObject = (yd2Var = (yd2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.c6();
                    messageObject.M1 = true;
                    yd2Var.I1();
                    view.requestLayout();
                    if (i >= 0) {
                        gw1Var.D0.g(i);
                        return;
                    }
                    return;
                }
                gw1Var.X5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof yd2) {
                vu1 vu1Var = gw1Var.w9;
                yd2 yd2Var2 = (yd2) view;
                if (vu1Var.y(yd2Var2.getMessageObject())) {
                    return;
                }
                z3 = !yd2Var2.E2(f);
            }
            gw1Var.Oa(view, f, f2, z3);
        }
    }

    @Override
    public final void l(View view, float f, float f2) {
        bb7 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null && !gw1Var.z() && !gw1Var.T7() && !gw1Var.isInPreviewMode() && !gw1Var.X7()) {
            if (view instanceof yd2) {
                messageObject = ((yd2) view).getPrimaryMessageObject();
            } else if (view instanceof lm1) {
                messageObject = ((lm1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            bb7 bb7Var = messageObject;
            if (!(bb7Var.k instanceof TLRPC.TL_message_secret) && bb7Var.z() && !bb7Var.i3() && bb7Var.D != 27) {
                TLRPC.Chat chat = gw1Var.e;
                if (chat == null || bf2.V(chat) || bf2.w(26, gw1Var.e)) {
                    boolean z = false;
                    ud9.b(false);
                    String S = gw1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (gw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = gw1Var.s8) != null) {
                            z = bf2.w0(chatFull2, S);
                        }
                        if (z) {
                            gw1Var.tb(view, bb7Var, null, null, f, f2, yd9.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !bb7Var.s4()) {
                        if (gw1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = gw1Var.s8) != null) {
                            z = bf2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            gw1Var.tb(view, bb7Var, null, null, f, f2, yd9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean z(View view) {
        boolean z;
        bb7 b;
        a aVar;
        TLRPC.ChatFull chatFull;
        gw1 gw1Var = this.a;
        if (!gw1Var.X7() && (!(view instanceof yd2) || !((yd2) view).T2())) {
            String S = gw1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (gw1Var.l6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (chatFull = gw1Var.s8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z = bf2.w0(chatFull, S);
                }
                if (z && (b = d7e.b(view)) != null && !b.l0 && !b.p4() && b.z() && !b.a3()) {
                    aVar = ((e) gw1Var).actionBar;
                    if (!aVar.C() && !gw1Var.z() && !gw1Var.T7() && !b.s4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
