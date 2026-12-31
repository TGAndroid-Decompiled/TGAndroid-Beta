package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
public final class om1 implements Runnable {
    public final byte a;
    public final wu1 b;

    public om1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void run() {
        xr1 xr1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        dtb dtbVar = null;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                if (wu1Var.getUserConfig().p()) {
                    wu1Var.Wc = null;
                    wu1Var.Ud(true);
                    j41.b0(wu1Var).c(rf6.M0(2131754481, null)).j();
                    wu1Var.getMessagesController().o0(true);
                    return;
                }
                wu1Var.showDialog(new gq8((e) wu1Var, 3, true));
                return;
            case 1:
                wu1Var.e0.v1();
                return;
            case 2:
                ArrayList arrayList = wu1Var.R6;
                for (int i = 0; i < arrayList.size(); i++) {
                    fac facVar = ((z77) arrayList.get(i)).k;
                    if (facVar.mentioned && !facVar.media_unread) {
                        facVar.media_unread = false;
                    }
                }
                wu1Var.I6 = 0;
                wu1Var.getMessagesController().z3(wu1Var.q6, wu1Var.b());
                wu1Var.J6 = true;
                wu1Var.Dc(false);
                o8 o8Var = wu1Var.p9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = wu1Var.R6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((z77) arrayList2.get(i2)).x5();
                }
                wu1Var.E1 = 0;
                wu1Var.Ed(true);
                wu1Var.getMessagesController().E3(wu1Var.q6, wu1Var.b());
                o8 o8Var2 = wu1Var.p9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList3 = wu1Var.R6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    fac facVar2 = ((z77) arrayList3.get(i3)).k;
                    if (facVar2 != null) {
                        mfc mfcVar = facVar2.media;
                        if (mfcVar instanceof hgc) {
                            ((hgc) mfcVar).results.has_unread_votes = false;
                        }
                    }
                }
                wu1Var.F1 = 0;
                wu1Var.Dd(true);
                wu1Var.getMessagesController().D3(wu1Var.q6, wu1Var.b());
                o8 o8Var3 = wu1Var.p9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    return;
                }
                return;
            case 5:
                wu1Var.l5();
                return;
            case 6:
                wu1Var.W4(false, false, false);
                return;
            case 7:
                wu1Var.W4(false, true, false);
                return;
            case 8:
                wu1Var.W4(true, false, false);
                return;
            case 9:
                wu1Var.resumeDelayedFragmentAnimation();
                xp1 xp1Var = wu1Var.Fa;
                pm.r(xp1Var);
                xp1Var.run();
                wu1Var.getNotificationCenter().o();
                return;
            case 10:
                int childCount = wu1Var.E0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = wu1Var.E0.getChildAt(i4);
                    if (childAt instanceof hc2) {
                        hc2 hc2Var = (hc2) childAt;
                        if (hc2Var.getMessageObject().D == 4) {
                            hc2Var.P1();
                        }
                    }
                }
                return;
            case 11:
                xq1 xq1Var = wu1Var.Q8;
                if (xq1Var != null && xq1Var.getParent() != null) {
                    wu1Var.E0.n1();
                    wu1Var.S8.setDrawingReady(false);
                    wu1Var.Q8.setTag(null);
                    wu1Var.q1.removeView(wu1Var.Q8);
                    return;
                }
                return;
            case 12:
                t8d t8dVar = wu1Var.z8;
                if (t8dVar != null) {
                    dtbVar = t8dVar.theme;
                }
                wu1Var.Tb(dtbVar);
                return;
            case 13:
                if (wu1Var.getParentActivity() != null && wu1Var.fragmentView != null && (xr1Var = wu1Var.e0) != null && (sendButton = xr1Var.getSendButton()) != null && wu1Var.e0.getEditField() != null && wu1Var.e0.getEditField().getText().length() >= 5) {
                    boolean z3 = oia.a;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    oia.J = System.currentTimeMillis();
                    int i5 = oia.I + 1;
                    oia.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", oia.J);
                    edit.apply();
                    if (wu1Var.z2 == null) {
                        wj5 D4 = wu1Var.D4(280.0f, 3, -1, true);
                        wu1Var.z2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = pm.M(56.0f) / 2.0f;
                        wu1Var.z2.v(rf6.M0(2131745376, null));
                    }
                    wu1Var.z2.A(sendButton, true);
                    wu1Var.A2 = true;
                    return;
                }
                return;
            case 14:
                wu1Var.V4 = null;
                wu1Var.W7();
                wu1Var.Y7();
                return;
            case 15:
                wu1Var.U9 = false;
                wu1Var.M7(true);
                return;
            case 16:
                wu1Var.N7 = null;
                s sVar = wu1Var.u3;
                if (sVar != null) {
                    qu5 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(wu1Var.u3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(wu1Var.u3.getPaint(), hp.b, 0), ObjectAnimator.ofFloat(wu1Var.u3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new wp1(wu1Var, (byte) 1));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (wu1Var.getParentActivity() != null && wu1Var.fragmentView != null && wu1Var.e0 != null && wu1Var.ob == null && wu1Var.getMessagesController().Q1(wu1Var.a()) <= 0 && (sendButton2 = wu1Var.e0.getSendButton()) != null && wu1Var.e0.getEditField() != null && wu1Var.e0.getEditField().getText().length() != 0) {
                    boolean z4 = oia.a;
                    SharedPreferences.Editor edit2 = gg7.g1().edit();
                    oia.L = System.currentTimeMillis();
                    int i6 = oia.K + 1;
                    oia.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", oia.L);
                    edit2.apply();
                    if (wu1Var.B2 == null) {
                        wj5 D42 = wu1Var.D4(280.0f, 3, -1, true);
                        wu1Var.B2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(rf6.M0(2131745378, null));
                    }
                    wu1Var.B2.A(sendButton2, true);
                    wu1Var.C2 = true;
                    return;
                }
                return;
            case 18:
                if (wu1Var.Fb) {
                    wu1Var.Fb = false;
                    if (wu1Var.I0 != null && !wu1Var.isFinishing()) {
                        wu1Var.hd(true);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ArrayList arrayList4 = wu1Var.R6;
                wu1Var.Rc = System.currentTimeMillis();
                if (wu1Var.E0 != null && wu1Var.H0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < wu1Var.E0.getChildCount(); i9++) {
                        View childAt2 = wu1Var.E0.getChildAt(i9);
                        if (childAt2 instanceof hc2) {
                            hc2 hc2Var2 = (hc2) childAt2;
                            if (hc2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < hc2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int j1 = ((z77) hc2Var2.getCurrentMessagesGroup().d.get(i10)).j1();
                                    i7 = Math.min(i7, j1);
                                    i8 = Math.max(i8, j1);
                                }
                            } else if (hc2Var2.getMessageObject() != null) {
                                int j12 = hc2Var2.getMessageObject().j1();
                                i7 = Math.min(i7, j12);
                                i8 = Math.max(i8, j12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            z77 z77Var = (z77) arrayList4.get(i11);
                            u77 u77Var = (u77) wu1Var.U6.f(z77Var.h1());
                            if (u77Var != null) {
                                ArrayList arrayList6 = u77Var.d;
                                if (!arrayList5.contains(Long.valueOf(u77Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        z77 z77Var2 = (z77) arrayList6.get(i12);
                                        if (z77Var2 != null) {
                                            int j13 = z77Var2.j1();
                                            ecf ecfVar = wu1Var.getMessagesController().o4;
                                            if (j13 >= i7 - 7 && j13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            ecfVar.j(z77Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(u77Var.a));
                                }
                            } else {
                                int j14 = z77Var.j1();
                                ecf ecfVar2 = wu1Var.getMessagesController().o4;
                                if (j14 >= i7 - 7 && j14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ecfVar2.j(z77Var, z, false);
                            }
                        }
                    }
                }
                if (wu1Var.e5 > 0 && wu1Var.c5 != null) {
                    wu1Var.getMessagesController().o4.j((z77) wu1Var.c5.get(Integer.valueOf(wu1Var.e5)), true, false);
                }
                wu1Var.Zd();
                return;
            case 20:
                pm.F2(wu1Var.c1);
                return;
            case 21:
                wu1Var.K7();
                wu1Var.Bd(0, true);
                return;
            case 22:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 23:
                xr1 xr1Var2 = wu1Var.e0;
                if (xr1Var2 != null) {
                    xr1Var2.V0(true);
                    return;
                }
                return;
            case 24:
                wu1Var.sa();
                return;
            case 25:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 26:
                wu1Var.H9();
                return;
            case 27:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 28:
                wu1Var.finishFragment();
                return;
            default:
                pm.F2(wu1Var.e1);
                return;
        }
    }
}
