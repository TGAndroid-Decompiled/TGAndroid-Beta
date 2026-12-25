package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ht1 implements jn9 {
    public final wx1 a;

    public ht1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override
    public final boolean G(View view) {
        boolean z;
        qh7 b;
        a aVar;
        TLRPC.ChatFull chatFull;
        wx1 wx1Var = this.a;
        if (!wx1Var.i8() && (!(view instanceof dg2) || !((dg2) view).c3())) {
            String T = wx1Var.getMediaDataController().T();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) wx1Var.getMediaDataController().r.get(T);
            if (tL_availableReaction != null || (T != null && T.startsWith("animated_"))) {
                if (wx1Var.p6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (chatFull = wx1Var.x8) != null) {
                    if (tL_availableReaction != null) {
                        T = tL_availableReaction.reaction;
                    }
                    z = fh2.w0(chatFull, T);
                }
                if (z && (b = lje.b(view)) != null && !b.l0 && !b.z4() && b.z() && !b.k3()) {
                    aVar = ((e) wx1Var).actionBar;
                    if (!aVar.E() && !wx1Var.B() && !wx1Var.c8() && !b.C4()) {
                        return true;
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
        dg2 dg2Var;
        qh7 messageObject;
        qh7 messageObject2;
        int i2;
        z6c z6cVar;
        wx1 wx1Var = this.a;
        z = ((e) wx1Var).inPreviewMode;
        if (!z) {
            wx1Var.V4 = true;
            boolean z2 = view instanceof do1;
            if (z2 && (messageObject2 = ((do1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > wx1Var.getConnectionsManager().getCurrentTime() && !messageObject2.Z3() && qh7.E0(messageObject2.k) == 777000) {
                        Activity parentActivity = wx1Var.getParentActivity();
                        i2 = ((e) wx1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int i1 = messageObject2.i1();
                        z6cVar = ((e) wx1Var).resourceProvider;
                        bh5.q(parentActivity, i2, j, i1, z6cVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                do1 do1Var = (do1) view;
                if (do1Var.getMessageObject().l0) {
                    if (!wx1Var.xb) {
                        Bundle bundle = new Bundle();
                        int i3 = do1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", wx1Var.p6);
                        bundle.putLong("topic_id", wx1Var.c());
                        bundle.putInt("type", 0);
                        mb1 mb1Var = new mb1(0, i3, bundle);
                        mb1Var.R = wx1Var;
                        wx1Var.presentFragment(mb1Var);
                        return;
                    }
                    return;
                } else if (do1Var.getMessageObject() != null && (do1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    wx1Var.getNotificationCenter().k(v28.t3, Long.valueOf(wx1Var.p6));
                    return;
                }
            }
            if (z2) {
                do1 do1Var2 = (do1) view;
                if (do1Var2.getMessageObject() != null && (do1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    cn.h3(new cf(this, do1Var2.getMessageObject().R1(), (byte) 17), 16L);
                    return;
                }
            }
            aVar = ((e) wx1Var).actionBar;
            if (!aVar.E() && !wx1Var.j8()) {
                if ((view instanceof dg2) && (messageObject = (dg2Var = (dg2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.m6();
                    messageObject.M1 = true;
                    dg2Var.M1();
                    view.requestLayout();
                    if (i >= 0) {
                        wx1Var.H0.g(i);
                        return;
                    }
                    return;
                }
                wx1Var.e6(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof dg2) {
                kw1 kw1Var = wx1Var.C9;
                dg2 dg2Var2 = (dg2) view;
                if (kw1Var.y(dg2Var2.getMessageObject())) {
                    return;
                }
                z3 = !dg2Var2.N2(f);
            }
            wx1Var.Za(view, f, f2, z3);
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
        qh7 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() != null && !wx1Var.B() && !wx1Var.c8() && !wx1Var.isInPreviewMode() && !wx1Var.i8()) {
            if (view instanceof dg2) {
                messageObject = ((dg2) view).getPrimaryMessageObject();
            } else if (view instanceof do1) {
                messageObject = ((do1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            qh7 qh7Var = messageObject;
            if (!(qh7Var.k instanceof TLRPC.TL_message_secret) && qh7Var.z() && !qh7Var.s3() && qh7Var.D != 27) {
                TLRPC.Chat chat = wx1Var.e;
                if (chat == null || fh2.V(chat) || fh2.w(26, wx1Var.e)) {
                    boolean z = false;
                    ll9.b(false);
                    String T = wx1Var.getMediaDataController().T();
                    if (T.startsWith("animated_")) {
                        if (wx1Var.p6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = wx1Var.x8) != null) {
                            z = fh2.w0(chatFull2, T);
                        }
                        if (z) {
                            wx1Var.Eb(view, qh7Var, null, null, f, f2, pl9.b(T), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) wx1Var.getMediaDataController().r.get(T);
                    if (tL_availableReaction != null && !qh7Var.C4()) {
                        if (wx1Var.p6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = wx1Var.x8) != null) {
                            z = fh2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            wx1Var.Eb(view, qh7Var, null, null, f, f2, pl9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }
}
