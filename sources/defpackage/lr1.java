package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lr1 implements qh9 {
    public final zv1 a;

    public lr1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        yd2 yd2Var;
        fc7 messageObject;
        fc7 messageObject2;
        int i2;
        k0c k0cVar;
        zv1 zv1Var = this.a;
        z = ((e) zv1Var).inPreviewMode;
        if (!z) {
            zv1Var.S4 = true;
            boolean z2 = view instanceof im1;
            if (z2 && (messageObject2 = ((im1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > zv1Var.getConnectionsManager().getCurrentTime() && !messageObject2.X3() && fc7.E0(messageObject2.k) == 777000) {
                        Activity parentActivity = zv1Var.getParentActivity();
                        i2 = ((e) zv1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int i1 = messageObject2.i1();
                        k0cVar = ((e) zv1Var).resourceProvider;
                        pb5.q(parentActivity, i2, j, i1, k0cVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                im1 im1Var = (im1) view;
                if (im1Var.getMessageObject().l0) {
                    if (!zv1Var.tb) {
                        Bundle bundle = new Bundle();
                        int i3 = im1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", zv1Var.m6);
                        bundle.putLong("topic_id", zv1Var.c());
                        bundle.putInt("type", 0);
                        v91 v91Var = new v91(0, i3, bundle);
                        v91Var.O = zv1Var;
                        zv1Var.presentFragment(v91Var);
                        return;
                    }
                    return;
                } else if (im1Var.getMessageObject() != null && (im1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    zv1Var.getNotificationCenter().k(xw7.t3, Long.valueOf(zv1Var.m6));
                    return;
                }
            }
            if (z2) {
                im1 im1Var2 = (im1) view;
                if (im1Var2.getMessageObject() != null && (im1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    bm.h3(new be(this, im1Var2.getMessageObject().R1(), (byte) 17), 16L);
                    return;
                }
            }
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.C() && !zv1Var.a8()) {
                if ((view instanceof yd2) && (messageObject = (yd2Var = (yd2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.k6();
                    messageObject.M1 = true;
                    yd2Var.K1();
                    view.requestLayout();
                    if (i >= 0) {
                        zv1Var.E0.g(i);
                        return;
                    }
                    return;
                }
                zv1Var.X5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof yd2) {
                ou1 ou1Var = zv1Var.y9;
                yd2 yd2Var2 = (yd2) view;
                if (ou1Var.y(yd2Var2.getMessageObject())) {
                    return;
                }
                z3 = !yd2Var2.N2(f);
            }
            zv1Var.Qa(view, f, f2, z3);
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        fc7 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null && !zv1Var.z() && !zv1Var.U7() && !zv1Var.isInPreviewMode() && !zv1Var.Z7()) {
            if (view instanceof yd2) {
                messageObject = ((yd2) view).getPrimaryMessageObject();
            } else if (view instanceof im1) {
                messageObject = ((im1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            fc7 fc7Var = messageObject;
            if (!(fc7Var.k instanceof TLRPC.TL_message_secret) && fc7Var.z() && !fc7Var.q3() && fc7Var.D != 27) {
                TLRPC.Chat chat = zv1Var.e;
                if (chat == null || bf2.V(chat) || bf2.w(26, zv1Var.e)) {
                    boolean z = false;
                    rf9.b(false);
                    String T = zv1Var.getMediaDataController().T();
                    if (T.startsWith("animated_")) {
                        if (zv1Var.m6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = zv1Var.u8) != null) {
                            z = bf2.w0(chatFull2, T);
                        }
                        if (z) {
                            zv1Var.vb(view, fc7Var, null, null, f, f2, vf9.b(T), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) zv1Var.getMediaDataController().r.get(T);
                    if (tL_availableReaction != null && !fc7Var.A4()) {
                        if (zv1Var.m6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = zv1Var.u8) != null) {
                            z = bf2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            zv1Var.vb(view, fc7Var, null, null, f, f2, vf9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean v(View view) {
        boolean z;
        fc7 b;
        a aVar;
        TLRPC.ChatFull chatFull;
        zv1 zv1Var = this.a;
        if (!zv1Var.Z7() && (!(view instanceof yd2) || !((yd2) view).c3())) {
            String T = zv1Var.getMediaDataController().T();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) zv1Var.getMediaDataController().r.get(T);
            if (tL_availableReaction != null || (T != null && T.startsWith("animated_"))) {
                if (zv1Var.m6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (chatFull = zv1Var.u8) != null) {
                    if (tL_availableReaction != null) {
                        T = tL_availableReaction.reaction;
                    }
                    z = bf2.w0(chatFull, T);
                }
                if (z && (b = hae.b(view)) != null && !b.l0 && !b.x4() && b.z() && !b.i3()) {
                    aVar = ((e) zv1Var).actionBar;
                    if (!aVar.C() && !zv1Var.z() && !zv1Var.U7() && !b.A4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
