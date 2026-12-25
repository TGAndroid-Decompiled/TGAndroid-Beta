package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
public final class vo1 implements Runnable {
    public final byte a;
    public final wx1 b;

    public vo1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void run() {
        ju1 ju1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                if (wx1Var.getUserConfig().p()) {
                    wx1Var.Vc = null;
                    wx1Var.Od(true);
                    b61.b0(wx1Var).c(uo6.M0(2131754481, null)).j();
                    wx1Var.getMessagesController().o0(true);
                    return;
                }
                wx1Var.showDialog(new a19((e) wx1Var, 3, true));
                return;
            case 1:
                wx1Var.e0.u1();
                return;
            case 2:
                ArrayList arrayList = wx1Var.Q6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((qh7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                wx1Var.H6 = 0;
                wx1Var.getMessagesController().B3(wx1Var.p6, wx1Var.c());
                wx1Var.I6 = true;
                wx1Var.yc(false);
                o8 o8Var = wx1Var.o9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = wx1Var.Q6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((qh7) arrayList2.get(i2)).v5();
                }
                wx1Var.E1 = 0;
                wx1Var.yd(true);
                wx1Var.getMessagesController().G3(wx1Var.p6, wx1Var.c());
                o8 o8Var2 = wx1Var.o9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList3 = wx1Var.Q6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((qh7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                wx1Var.F1 = 0;
                wx1Var.xd(true);
                wx1Var.getMessagesController().F3(wx1Var.p6, wx1Var.c());
                o8 o8Var3 = wx1Var.o9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    return;
                }
                return;
            case 5:
                wx1Var.k5();
                return;
            case 6:
                mu1 mu1Var = wx1Var.P8;
                if (mu1Var != null && mu1Var.getParent() != null) {
                    wx1Var.E0.n1();
                    wx1Var.R8.setDrawingReady(false);
                    wx1Var.P8.setTag(null);
                    wx1Var.q1.removeView(wx1Var.P8);
                    return;
                }
                return;
            case 7:
                wx1Var.V4(false, false, false);
                return;
            case 8:
                wx1Var.V4(false, true, false);
                return;
            case 9:
                wx1Var.V4(true, false, false);
                return;
            case 10:
                wx1Var.resumeDelayedFragmentAnimation();
                ds1 ds1Var = wx1Var.Ea;
                cn.r(ds1Var);
                ds1Var.run();
                wx1Var.getNotificationCenter().o();
                return;
            case 11:
                int childCount = wx1Var.E0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = wx1Var.E0.getChildAt(i4);
                    if (childAt instanceof dg2) {
                        dg2 dg2Var = (dg2) childAt;
                        if (dg2Var.getMessageObject().D == 4) {
                            dg2Var.M1();
                        }
                    }
                }
                return;
            case 12:
                TLRPC.UserFull userFull = wx1Var.y8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                wx1Var.Qb(chatTheme);
                return;
            case 13:
                if (wx1Var.getParentActivity() != null && wx1Var.fragmentView != null && (ju1Var = wx1Var.e0) != null && (sendButton = ju1Var.getSendButton()) != null && wx1Var.e0.getEditField() != null && wx1Var.e0.getEditField().getText().length() >= 5) {
                    boolean z3 = xwa.a;
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    xwa.J = System.currentTimeMillis();
                    int i5 = xwa.I + 1;
                    xwa.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", xwa.J);
                    edit.apply();
                    if (wx1Var.z2 == null) {
                        ss5 D4 = wx1Var.D4(280.0f, 3, -1, true);
                        wx1Var.z2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = cn.M(56.0f) / 2.0f;
                        wx1Var.z2.v(uo6.M0(2131745409, null));
                    }
                    wx1Var.z2.A(sendButton, true);
                    wx1Var.A2 = true;
                    return;
                }
                return;
            case 14:
                wx1Var.U4 = null;
                wx1Var.T7();
                wx1Var.V7();
                return;
            case 15:
                wx1Var.T9 = false;
                wx1Var.J7(true);
                return;
            case 16:
                wx1Var.M7 = null;
                s sVar = wx1Var.u3;
                if (sVar != null) {
                    s36 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(wx1Var.u3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(wx1Var.u3.getPaint(), up.b, 0), ObjectAnimator.ofFloat(wx1Var.u3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new cs1(wx1Var, (byte) 1));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (wx1Var.getParentActivity() != null && wx1Var.fragmentView != null && wx1Var.e0 != null && wx1Var.nb == null && wx1Var.getMessagesController().Q1(wx1Var.a()) <= 0 && (sendButton2 = wx1Var.e0.getSendButton()) != null && wx1Var.e0.getEditField() != null && wx1Var.e0.getEditField().getText().length() != 0) {
                    boolean z4 = xwa.a;
                    SharedPreferences.Editor edit2 = cq7.g1().edit();
                    xwa.L = System.currentTimeMillis();
                    int i6 = xwa.K + 1;
                    xwa.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", xwa.L);
                    edit2.apply();
                    if (wx1Var.B2 == null) {
                        ss5 D42 = wx1Var.D4(280.0f, 3, -1, true);
                        wx1Var.B2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(uo6.M0(2131745411, null));
                    }
                    wx1Var.B2.A(sendButton2, true);
                    wx1Var.C2 = true;
                    return;
                }
                return;
            case 18:
                if (wx1Var.Eb) {
                    wx1Var.Eb = false;
                    if (wx1Var.I0 != null && !wx1Var.isFinishing()) {
                        wx1Var.cd(true);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ArrayList arrayList4 = wx1Var.Q6;
                wx1Var.Qc = System.currentTimeMillis();
                if (wx1Var.E0 != null && wx1Var.H0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < wx1Var.E0.getChildCount(); i9++) {
                        View childAt2 = wx1Var.E0.getChildAt(i9);
                        if (childAt2 instanceof dg2) {
                            dg2 dg2Var2 = (dg2) childAt2;
                            if (dg2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < dg2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int i1 = ((qh7) dg2Var2.getCurrentMessagesGroup().d.get(i10)).i1();
                                    i7 = Math.min(i7, i1);
                                    i8 = Math.max(i8, i1);
                                }
                            } else if (dg2Var2.getMessageObject() != null) {
                                int i12 = dg2Var2.getMessageObject().i1();
                                i7 = Math.min(i7, i12);
                                i8 = Math.max(i8, i12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            qh7 qh7Var = (qh7) arrayList4.get(i11);
                            lh7 lh7Var = (lh7) wx1Var.T6.f(qh7Var.g1());
                            if (lh7Var != null) {
                                ArrayList arrayList6 = lh7Var.d;
                                if (!arrayList5.contains(Long.valueOf(lh7Var.a))) {
                                    for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                        qh7 qh7Var2 = (qh7) arrayList6.get(i13);
                                        if (qh7Var2 != null) {
                                            int i14 = qh7Var2.i1();
                                            yoc yocVar = wx1Var.getMessagesController().o4;
                                            if (i14 >= i7 - 7 && i14 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            yocVar.h(qh7Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(lh7Var.a));
                                }
                            } else {
                                int i15 = qh7Var.i1();
                                yoc yocVar2 = wx1Var.getMessagesController().o4;
                                if (i15 >= i7 - 7 && i15 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                yocVar2.h(qh7Var, z, false);
                            }
                        }
                    }
                }
                if (wx1Var.d5 > 0 && wx1Var.b5 != null) {
                    wx1Var.getMessagesController().o4.h((qh7) wx1Var.b5.get(Integer.valueOf(wx1Var.d5)), true, false);
                }
                wx1Var.Td();
                return;
            case 20:
                cn.F2(wx1Var.c1);
                return;
            case 21:
                wx1Var.H7();
                wx1Var.vd(0, true);
                return;
            case 22:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 23:
                wx1Var.pa();
                return;
            case 24:
                ju1 ju1Var2 = wx1Var.e0;
                if (ju1Var2 != null) {
                    ju1Var2.U0(true);
                    return;
                }
                return;
            case 25:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 26:
                wx1Var.E9();
                return;
            case 27:
                wx1Var.E6(false, true, 0.0f);
                return;
            case 28:
                wx1Var.finishFragment();
                return;
            default:
                cn.F2(wx1Var.e1);
                return;
        }
    }
}
