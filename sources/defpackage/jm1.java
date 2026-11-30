package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;
public final class jm1 implements Runnable {
    public final byte a;
    public final cv1 b;

    public jm1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void run() {
        pr1 pr1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = cv1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((a77) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                cv1Var.D6 = 0;
                cv1Var.getMessagesController().w3(cv1Var.l6, cv1Var.c());
                cv1Var.E6 = true;
                cv1Var.lc(false);
                m8 m8Var = cv1Var.i9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = cv1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((a77) arrayList2.get(i2)).g5();
                }
                cv1Var.A1 = 0;
                cv1Var.id(true);
                cv1Var.getMessagesController().B3(cv1Var.l6, cv1Var.c());
                m8 m8Var2 = cv1Var.i9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList3 = cv1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((a77) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                cv1Var.B1 = 0;
                cv1Var.hd(true);
                cv1Var.getMessagesController().A3(cv1Var.l6, cv1Var.c());
                m8 m8Var3 = cv1Var.i9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    return;
                }
                return;
            case 3:
                cv1Var.a0.o1();
                return;
            case 4:
                cv1Var.d5();
                return;
            case 5:
                cv1Var.O4(false, false, false);
                return;
            case 6:
                cv1Var.O4(false, true, false);
                return;
            case 7:
                cv1Var.O4(true, false, false);
                return;
            case 8:
                int childCount = cv1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = cv1Var.A0.getChildAt(i4);
                    if (childAt instanceof fc2) {
                        fc2 fc2Var = (fc2) childAt;
                        if (fc2Var.getMessageObject().D == 4) {
                            fc2Var.J1();
                        }
                    }
                }
                return;
            case 9:
                sr1 sr1Var = cv1Var.K8;
                if (sr1Var != null && sr1Var.getParent() != null) {
                    cv1Var.A0.k1();
                    cv1Var.M8.setDrawingReady(false);
                    cv1Var.K8.setTag(null);
                    cv1Var.m1.removeView(cv1Var.K8);
                    return;
                }
                return;
            case 10:
                hl.C2(cv1Var.Y0);
                return;
            case 11:
                TLRPC.UserFull userFull = cv1Var.t8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                cv1Var.Gb(chatTheme);
                return;
            case 12:
                cv1Var.Q4 = null;
                cv1Var.M7();
                cv1Var.O7();
                return;
            case 13:
                cv1Var.resumeDelayedFragmentAnimation();
                xr1 xr1Var = cv1Var.va;
                hl.r(xr1Var);
                xr1Var.run();
                cv1Var.getNotificationCenter().o();
                return;
            case 14:
                if (cv1Var.getParentActivity() != null && cv1Var.fragmentView != null && (pr1Var = cv1Var.a0) != null && (sendButton = pr1Var.getSendButton()) != null && cv1Var.a0.getEditField() != null && cv1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z3 = qia.a;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    qia.K = System.currentTimeMillis();
                    int i5 = qia.J + 1;
                    qia.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", qia.K);
                    edit.apply();
                    if (cv1Var.v2 == null) {
                        ni5 w4 = cv1Var.w4(280.0f, 3, -1, true);
                        cv1Var.v2 = w4;
                        w4.v0 = 0.0f;
                        w4.w0 = hl.M(56.0f) / 2.0f;
                        cv1Var.v2.u(xd6.M0(2131745567, null));
                    }
                    cv1Var.v2.y(sendButton, true);
                    cv1Var.w2 = true;
                    return;
                }
                return;
            case 15:
                cv1Var.N9 = false;
                cv1Var.C7(true);
                return;
            case 16:
                cv1Var.I7 = null;
                r rVar = cv1Var.q3;
                if (rVar != null) {
                    ct5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(cv1Var.q3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(cv1Var.q3.getPaint(), sn.b, 0), ObjectAnimator.ofFloat(cv1Var.q3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new bq1(cv1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (cv1Var.getParentActivity() != null && cv1Var.fragmentView != null && cv1Var.a0 != null && cv1Var.eb == null && cv1Var.getMessagesController().M1(cv1Var.a()) <= 0 && (sendButton2 = cv1Var.a0.getSendButton()) != null && cv1Var.a0.getEditField() != null && cv1Var.a0.getEditField().getText().length() != 0) {
                    boolean z4 = qia.a;
                    SharedPreferences.Editor edit2 = ef7.e1().edit();
                    qia.M = System.currentTimeMillis();
                    int i6 = qia.L + 1;
                    qia.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", qia.M);
                    edit2.apply();
                    if (cv1Var.x2 == null) {
                        ni5 w42 = cv1Var.w4(280.0f, 3, -1, true);
                        cv1Var.x2 = w42;
                        w42.v0 = 0.0f;
                        w42.u(xd6.M0(2131745569, null));
                    }
                    cv1Var.x2.y(sendButton2, true);
                    cv1Var.y2 = true;
                    return;
                }
                return;
            case 18:
                ArrayList arrayList4 = cv1Var.M6;
                cv1Var.Ac = System.currentTimeMillis();
                if (cv1Var.A0 != null && cv1Var.D0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < cv1Var.A0.getChildCount(); i9++) {
                        View childAt2 = cv1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof fc2) {
                            fc2 fc2Var2 = (fc2) childAt2;
                            if (fc2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < fc2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int e1 = ((a77) fc2Var2.getCurrentMessagesGroup().d.get(i10)).e1();
                                    i7 = Math.min(i7, e1);
                                    i8 = Math.max(i8, e1);
                                }
                            } else if (fc2Var2.getMessageObject() != null) {
                                int e12 = fc2Var2.getMessageObject().e1();
                                i7 = Math.min(i7, e12);
                                i8 = Math.max(i8, e12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            a77 a77Var = (a77) arrayList4.get(i11);
                            v67 v67Var = (v67) cv1Var.P6.f(a77Var.c1());
                            if (v67Var != null) {
                                ArrayList arrayList6 = v67Var.d;
                                if (!arrayList5.contains(Long.valueOf(v67Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        a77 a77Var2 = (a77) arrayList6.get(i12);
                                        if (a77Var2 != null) {
                                            int e13 = a77Var2.e1();
                                            y8c y8cVar = cv1Var.getMessagesController().j4;
                                            if (e13 >= i7 - 7 && e13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            y8cVar.g(a77Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(v67Var.a));
                                }
                            } else {
                                int e14 = a77Var.e1();
                                y8c y8cVar2 = cv1Var.getMessagesController().j4;
                                if (e14 >= i7 - 7 && e14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                y8cVar2.g(a77Var, z, false);
                            }
                        }
                    }
                }
                if (cv1Var.Z4 > 0 && cv1Var.X4 != null) {
                    cv1Var.getMessagesController().j4.g((a77) cv1Var.X4.get(Integer.valueOf(cv1Var.Z4)), true, false);
                }
                cv1Var.Dd();
                return;
            case 19:
                cv1Var.A7();
                cv1Var.fd(0, true);
                return;
            case 20:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 21:
                cv1Var.ga();
                return;
            case 22:
                pr1 pr1Var2 = cv1Var.a0;
                if (pr1Var2 != null) {
                    pr1Var2.R0(true);
                    return;
                }
                return;
            case 23:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 24:
                cv1Var.v9();
                return;
            case 25:
                cv1Var.x6(false, true, 0.0f);
                return;
            case 26:
                hl.C2(cv1Var.a1);
                return;
            case 27:
                cv1Var.Pa = null;
                cv1Var.Oa = -1;
                View view = cv1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 28:
                cv1Var.y9();
                return;
            default:
                cv1Var.y1.d(true);
                return;
        }
    }
}
