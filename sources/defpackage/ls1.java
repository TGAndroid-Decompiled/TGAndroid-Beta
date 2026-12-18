package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ls1 implements qm9 {
    public final zw1 a;

    public ls1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final boolean J(View view) {
        boolean z;
        ug7 b;
        a aVar;
        TLRPC.ChatFull chatFull;
        zw1 zw1Var = this.a;
        if (!zw1Var.e8() && (!(view instanceof bf2) || !((bf2) view).U2())) {
            String S = zw1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) zw1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (zw1Var.o6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (chatFull = zw1Var.v8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z = dg2.w0(chatFull, S);
                }
                if (z && (b = bie.b(view)) != null && !b.l0 && !b.s4() && b.z() && !b.d3()) {
                    aVar = ((e) zw1Var).actionBar;
                    if (!aVar.B() && !zw1Var.B() && !zw1Var.a8() && !b.v4()) {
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
        bf2 bf2Var;
        ug7 messageObject;
        ug7 messageObject2;
        int i2;
        f6c f6cVar;
        zw1 zw1Var = this.a;
        z = ((e) zw1Var).inPreviewMode;
        if (!z) {
            zw1Var.U4 = true;
            boolean z2 = view instanceof hn1;
            if (z2 && (messageObject2 = ((hn1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > zw1Var.getConnectionsManager().getCurrentTime() && !messageObject2.S3() && ug7.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = zw1Var.getParentActivity();
                        i2 = ((e) zw1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int f1 = messageObject2.f1();
                        f6cVar = ((e) zw1Var).resourceProvider;
                        wf5.q(parentActivity, i2, j, f1, f6cVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                hn1 hn1Var = (hn1) view;
                if (hn1Var.getMessageObject().l0) {
                    if (!zw1Var.vb) {
                        Bundle bundle = new Bundle();
                        int i3 = hn1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", zw1Var.o6);
                        bundle.putLong("topic_id", zw1Var.c());
                        bundle.putInt("type", 0);
                        pa1 pa1Var = new pa1(0, i3, bundle);
                        pa1Var.R = zw1Var;
                        zw1Var.presentFragment(pa1Var);
                        return;
                    }
                    return;
                } else if (hn1Var.getMessageObject() != null && (hn1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    zw1Var.getNotificationCenter().k(v18.q3, Long.valueOf(zw1Var.o6));
                    return;
                }
            }
            if (z2) {
                hn1 hn1Var2 = (hn1) view;
                if (hn1Var2.getMessageObject() != null && (hn1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    cm.g3(new ce(this, hn1Var2.getMessageObject().O1(), (byte) 18), 16L);
                    return;
                }
            }
            aVar = ((e) zw1Var).actionBar;
            if (!aVar.B() && !zw1Var.f8()) {
                if ((view instanceof bf2) && (messageObject = (bf2Var = (bf2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.f6();
                    messageObject.M1 = true;
                    bf2Var.J1();
                    view.requestLayout();
                    if (i >= 0) {
                        zw1Var.G0.g(i);
                        return;
                    }
                    return;
                }
                zw1Var.e6(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof bf2) {
                ov1 ov1Var = zw1Var.A9;
                bf2 bf2Var2 = (bf2) view;
                if (ov1Var.y(bf2Var2.getMessageObject())) {
                    return;
                }
                z3 = !bf2Var2.F2(f);
            }
            zw1Var.Va(view, f, f2, z3);
        }
    }

    @Override
    public final void y(View view, float f, float f2) {
        ug7 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() != null && !zw1Var.B() && !zw1Var.a8() && !zw1Var.isInPreviewMode() && !zw1Var.e8()) {
            if (view instanceof bf2) {
                messageObject = ((bf2) view).getPrimaryMessageObject();
            } else if (view instanceof hn1) {
                messageObject = ((hn1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            ug7 ug7Var = messageObject;
            if (!(ug7Var.k instanceof TLRPC.TL_message_secret) && ug7Var.z() && !ug7Var.l3() && ug7Var.D != 27) {
                TLRPC.Chat chat = zw1Var.e;
                if (chat == null || dg2.V(chat) || dg2.w(26, zw1Var.e)) {
                    boolean z = false;
                    rk9.b(false);
                    String S = zw1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (zw1Var.o6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = zw1Var.v8) != null) {
                            z = dg2.w0(chatFull2, S);
                        }
                        if (z) {
                            zw1Var.Ab(view, ug7Var, null, null, f, f2, vk9.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) zw1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !ug7Var.v4()) {
                        if (zw1Var.o6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = zw1Var.v8) != null) {
                            z = dg2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            zw1Var.Ab(view, ug7Var, null, null, f, f2, vk9.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }
}
