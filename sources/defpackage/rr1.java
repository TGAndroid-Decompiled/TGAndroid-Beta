package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class rr1 implements ze9 {
    public final yv1 a;

    public rr1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        od2 od2Var;
        xa7 messageObject;
        xa7 messageObject2;
        int i2;
        wie wieVar;
        yv1 yv1Var = this.a;
        z = ((e) yv1Var).inPreviewMode;
        if (!z) {
            yv1Var.W4 = true;
            boolean z2 = view instanceof om1;
            if (z2 && (messageObject2 = ((om1) view).getMessageObject()) != null) {
                ibc ibcVar = messageObject2.k.action;
                if (ibcVar instanceof bfc) {
                    bfc bfcVar = (bfc) ibcVar;
                    if (bfcVar.expires > yv1Var.getConnectionsManager().getCurrentTime() && !messageObject2.a4() && xa7.E0(messageObject2.k) == 777000) {
                        Activity parentActivity = yv1Var.getParentActivity();
                        i2 = ((e) yv1Var).currentAccount;
                        long j = bfcVar.session_id;
                        int j1 = messageObject2.j1();
                        wieVar = ((e) yv1Var).resourceProvider;
                        sc5.q(parentActivity, i2, j, j1, wieVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                om1 om1Var = (om1) view;
                if (om1Var.getMessageObject().l0) {
                    if (!yv1Var.yb) {
                        Bundle bundle = new Bundle();
                        int i3 = om1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", yv1Var.q6);
                        bundle.putLong("topic_id", yv1Var.b());
                        bundle.putInt("type", 0);
                        da1 da1Var = new da1(0, i3, bundle);
                        da1Var.R = yv1Var;
                        yv1Var.presentFragment(da1Var);
                        return;
                    }
                    return;
                } else if (om1Var.getMessageObject() != null && (om1Var.getMessageObject().k.action instanceof jbc)) {
                    yv1Var.getNotificationCenter().k(yv7.t3, Long.valueOf(yv1Var.q6));
                    return;
                }
            }
            if (z2) {
                om1 om1Var2 = (om1) view;
                if (om1Var2.getMessageObject() != null && (om1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    nm.i3(new xe(this, om1Var2.getMessageObject().S1(), (byte) 17), 16L);
                    return;
                }
            }
            aVar = ((e) yv1Var).actionBar;
            if (!aVar.D() && !yv1Var.m8()) {
                if ((view instanceof od2) && (messageObject = (od2Var = (od2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.n6();
                    messageObject.M1 = true;
                    od2Var.N1();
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
            if (view instanceof od2) {
                qu1 qu1Var = yv1Var.D9;
                od2 od2Var2 = (od2) view;
                if (qu1Var.y(od2Var2.getMessageObject())) {
                    return;
                }
                z3 = !od2Var2.O2(f);
            }
            yv1Var.cb(view, f, f2, z3);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        xa7 messageObject;
        vub vubVar;
        vub vubVar2;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null && !yv1Var.C() && !yv1Var.f8() && !yv1Var.isInPreviewMode() && !yv1Var.l8()) {
            if (view instanceof od2) {
                messageObject = ((od2) view).getPrimaryMessageObject();
            } else if (view instanceof om1) {
                messageObject = ((om1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            xa7 xa7Var = messageObject;
            if (!(xa7Var.k instanceof TLRPC.TL_message_secret) && xa7Var.z() && !xa7Var.t3() && xa7Var.D != 27) {
                tub tubVar = yv1Var.e;
                if (tubVar == null || pe2.V(tubVar) || pe2.w(26, yv1Var.e)) {
                    boolean z = false;
                    ed9.b(false);
                    String T = yv1Var.getMediaDataController().T();
                    if (T.startsWith("animated_")) {
                        if (yv1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (vubVar2 = yv1Var.y8) != null) {
                            z = pe2.w0(vubVar2, T);
                        }
                        if (z) {
                            yv1Var.Hb(view, xa7Var, null, null, f, f2, id9.c(T), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    dqb dqbVar = (dqb) yv1Var.getMediaDataController().r.get(T);
                    if (dqbVar != null && !xa7Var.D4()) {
                        if (yv1Var.q6 >= 0) {
                            z = true;
                        }
                        if (!z && (vubVar = yv1Var.y8) != null) {
                            z = pe2.w0(vubVar, dqbVar.reaction);
                        }
                        if (z) {
                            yv1Var.Hb(view, xa7Var, null, null, f, f2, id9.b(dqbVar), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean z(View view) {
        boolean z;
        xa7 b;
        a aVar;
        vub vubVar;
        yv1 yv1Var = this.a;
        if (!yv1Var.l8() && (!(view instanceof od2) || !((od2) view).d3())) {
            String T = yv1Var.getMediaDataController().T();
            dqb dqbVar = (dqb) yv1Var.getMediaDataController().r.get(T);
            if (dqbVar != null || (T != null && T.startsWith("animated_"))) {
                if (yv1Var.q6 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && (vubVar = yv1Var.y8) != null) {
                    if (dqbVar != null) {
                        T = dqbVar.reaction;
                    }
                    z = pe2.w0(vubVar, T);
                }
                if (z && (b = hwg.b(view)) != null && !b.l0 && !b.A4() && b.z() && !b.l3()) {
                    aVar = ((e) yv1Var).actionBar;
                    if (!aVar.D() && !yv1Var.C() && !yv1Var.f8() && !b.D4()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
