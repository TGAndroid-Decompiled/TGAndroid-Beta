package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class tr1 implements rg9 {
    public final yv1 a;

    public tr1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        pd2 pd2Var;
        dc7 messageObject;
        dc7 messageObject2;
        int i2;
        ule uleVar;
        yv1 yv1Var = this.a;
        z = ((e) yv1Var).inPreviewMode;
        if (!z) {
            yv1Var.W4 = true;
            boolean z2 = view instanceof pm1;
            if (z2 && (messageObject2 = ((pm1) view).getMessageObject()) != null) {
                aec aecVar = messageObject2.k.action;
                if (aecVar instanceof thc) {
                    thc thcVar = (thc) aecVar;
                    if (thcVar.expires > yv1Var.getConnectionsManager().getCurrentTime() && !messageObject2.b4() && dc7.E0(messageObject2.k) == 777000) {
                        Activity parentActivity = yv1Var.getParentActivity();
                        i2 = ((e) yv1Var).currentAccount;
                        long j = thcVar.session_id;
                        int j1 = messageObject2.j1();
                        uleVar = ((e) yv1Var).resourceProvider;
                        uc5.q(parentActivity, i2, j, j1, uleVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                pm1 pm1Var = (pm1) view;
                if (pm1Var.getMessageObject().l0) {
                    if (!yv1Var.yb) {
                        Bundle bundle = new Bundle();
                        int i3 = pm1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", yv1Var.q6);
                        bundle.putLong("topic_id", yv1Var.b());
                        bundle.putInt("type", 0);
                        ea1 ea1Var = new ea1(0, i3, bundle);
                        ea1Var.R = yv1Var;
                        yv1Var.presentFragment(ea1Var);
                        return;
                    }
                    return;
                } else if (pm1Var.getMessageObject() != null && (pm1Var.getMessageObject().k.action instanceof bec)) {
                    yv1Var.getNotificationCenter().k(ex7.t3, Long.valueOf(yv1Var.q6));
                    return;
                }
            }
            if (z2) {
                pm1 pm1Var2 = (pm1) view;
                if (pm1Var2.getMessageObject() != null && (pm1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    nm.i3(new xe(this, pm1Var2.getMessageObject().S1(), (byte) 17), 16L);
                    return;
                }
            }
            aVar = ((e) yv1Var).actionBar;
            if (!aVar.D() && !yv1Var.m8()) {
                if ((view instanceof pd2) && (messageObject = (pd2Var = (pd2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.o6();
                    messageObject.M1 = true;
                    pd2Var.P1();
                    view.requestLayout();
                    if (i >= 0) {
                        yv1Var.H0.g(i);
                        return;
                    }
                    return;
                }
                yv1Var.f6(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof pd2) {
                ru1 ru1Var = yv1Var.D9;
                pd2 pd2Var2 = (pd2) view;
                if (ru1Var.y(pd2Var2.getMessageObject())) {
                    return;
                }
                z3 = !pd2Var2.Q2(f);
            }
            yv1Var.cb(view, f, f2, z3);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        dc7 messageObject;
        dxb dxbVar;
        dxb dxbVar2;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null && !yv1Var.C() && !yv1Var.f8() && !yv1Var.isInPreviewMode() && !yv1Var.l8()) {
            if (view instanceof pd2) {
                messageObject = ((pd2) view).getPrimaryMessageObject();
            } else if (view instanceof pm1) {
                messageObject = ((pm1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            dc7 dc7Var = messageObject;
            if (!(dc7Var.k instanceof TLRPC.TL_message_secret) && dc7Var.z() && !dc7Var.u3() && dc7Var.D != 27) {
                bxb bxbVar = yv1Var.e;
                if (bxbVar == null || qe2.V(bxbVar) || qe2.w(26, yv1Var.e)) {
                    boolean z = false;
                    we9.b(false);
                    String T = yv1Var.getMediaDataController().T();
                    if (T.startsWith("animated_")) {
                        if (yv1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (dxbVar2 = yv1Var.y8) != null) {
                            z = qe2.w0(dxbVar2, T);
                        }
                        if (z) {
                            yv1Var.Hb(view, dc7Var, null, null, f, f2, af9.c(T), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    lsb lsbVar = (lsb) yv1Var.getMediaDataController().r.get(T);
                    if (lsbVar != null && !dc7Var.E4()) {
                        if (yv1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (dxbVar = yv1Var.y8) != null) {
                            z = qe2.w0(dxbVar, lsbVar.reaction);
                        }
                        if (z) {
                            yv1Var.Hb(view, dc7Var, null, null, f, f2, af9.b(lsbVar), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean z(View view) {
        boolean z;
        dc7 b;
        a aVar;
        dxb dxbVar;
        yv1 yv1Var = this.a;
        if (!yv1Var.l8() && (!(view instanceof pd2) || !((pd2) view).f3())) {
            String T = yv1Var.getMediaDataController().T();
            lsb lsbVar = (lsb) yv1Var.getMediaDataController().r.get(T);
            if (lsbVar != null || (T != null && T.startsWith("animated_"))) {
                if (yv1Var.q6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (dxbVar = yv1Var.y8) != null) {
                    if (lsbVar != null) {
                        T = lsbVar.reaction;
                    }
                    z = qe2.w0(dxbVar, T);
                }
                if (z && (b = vzg.b(view)) != null && !b.l0 && !b.B4() && b.z() && !b.m3()) {
                    aVar = ((e) yv1Var).actionBar;
                    if (!aVar.D() && !yv1Var.C() && !yv1Var.f8() && !b.E4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
