package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class lq1 implements a99 {
    public final cv1 a;

    public lq1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final boolean C(View view) {
        boolean z;
        boolean z2;
        y57 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        cv1 cv1Var = this.a;
        if (!cv1Var.a8() && (!((z = view instanceof ec2)) || !((ec2) view).S2())) {
            String S = cv1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) cv1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (cv1Var.l6 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && (chatFull = cv1Var.r8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = fd2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((ec2) view).getPrimaryMessageObject();
                    } else if (view instanceof fl1) {
                        messageObject = ((fl1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.n4() && messageObject.z() && !messageObject.Y2()) {
                        aVar = ((e) cv1Var).actionBar;
                        if (!aVar.z() && !cv1Var.y() && !cv1Var.W7() && !messageObject.q4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        ec2 ec2Var;
        y57 messageObject;
        y57 messageObject2;
        int i2;
        kqb kqbVar;
        cv1 cv1Var = this.a;
        z = ((e) cv1Var).inPreviewMode;
        if (!z) {
            cv1Var.R4 = true;
            boolean z2 = view instanceof fl1;
            if (z2 && (messageObject2 = ((fl1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > cv1Var.getConnectionsManager().getCurrentTime() && !messageObject2.N3() && y57.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = cv1Var.getParentActivity();
                        i2 = ((e) cv1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int e1 = messageObject2.e1();
                        kqbVar = ((e) cv1Var).resourceProvider;
                        x55.q(parentActivity, i2, j, e1, kqbVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                fl1 fl1Var = (fl1) view;
                if (fl1Var.getMessageObject().l0) {
                    if (!cv1Var.nb) {
                        Bundle bundle = new Bundle();
                        int i3 = fl1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", cv1Var.l6);
                        bundle.putLong("topic_id", cv1Var.c());
                        bundle.putInt("type", 0);
                        l81 l81Var = new l81(0, i3, bundle);
                        l81Var.O = cv1Var;
                        cv1Var.presentFragment(l81Var);
                        return;
                    }
                    return;
                } else if (fl1Var.getMessageObject() != null && (fl1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    cv1Var.getNotificationCenter().k(ep7.p3, Long.valueOf(cv1Var.l6));
                    return;
                }
            }
            if (z2) {
                fl1 fl1Var2 = (fl1) view;
                if (fl1Var2.getMessageObject() != null && (fl1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    gl.e3(new yd(this, fl1Var2.getMessageObject().N1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) cv1Var).actionBar;
            if (!aVar.z() && !cv1Var.b8()) {
                if ((view instanceof ec2) && (messageObject = (ec2Var = (ec2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.X5();
                    messageObject.M1 = true;
                    ec2Var.J1();
                    view.requestLayout();
                    if (i >= 0) {
                        cv1Var.D0.g(i);
                        return;
                    }
                    return;
                }
                cv1Var.X5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof ec2) {
                rt1 rt1Var = cv1Var.v9;
                ec2 ec2Var2 = (ec2) view;
                if (rt1Var.y(ec2Var2.getMessageObject())) {
                    return;
                }
                z3 = !ec2Var2.E2(f);
            }
            cv1Var.Ra(view, f, f2, z3);
        }
    }

    @Override
    public final void u(View view, float f, float f2) {
        y57 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() != null && !cv1Var.y() && !cv1Var.W7() && !cv1Var.isInPreviewMode() && !cv1Var.a8()) {
            if (view instanceof ec2) {
                messageObject = ((ec2) view).getPrimaryMessageObject();
            } else if (view instanceof fl1) {
                messageObject = ((fl1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            y57 y57Var = messageObject;
            if (!(y57Var.k instanceof TLRPC.TL_message_secret) && y57Var.z() && !y57Var.g3() && y57Var.D != 27) {
                TLRPC.Chat chat = cv1Var.e;
                if (chat == null || fd2.V(chat) || fd2.w(26, cv1Var.e)) {
                    boolean z = false;
                    a79.b(false);
                    String S = cv1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (cv1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = cv1Var.r8) != null) {
                            z = fd2.w0(chatFull2, S);
                        }
                        if (z) {
                            cv1Var.vb(view, y57Var, null, null, f, f2, e79.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) cv1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !y57Var.q4()) {
                        if (cv1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = cv1Var.r8) != null) {
                            z = fd2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            cv1Var.vb(view, y57Var, null, null, f, f2, e79.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }
}
