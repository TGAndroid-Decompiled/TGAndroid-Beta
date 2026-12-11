package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;
public final class pn1 implements Runnable {
    public final byte a;
    public final hw1 b;

    public pn1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void run() {
        ws1 ws1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.a0.n1();
                return;
            case 1:
                ArrayList arrayList = hw1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((ca7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                hw1Var.D6 = 0;
                hw1Var.getMessagesController().w3(hw1Var.l6, hw1Var.c());
                hw1Var.E6 = true;
                hw1Var.oc(false);
                o8 o8Var = hw1Var.i9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList2 = hw1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((ca7) arrayList2.get(i2)).j5();
                }
                hw1Var.A1 = 0;
                hw1Var.md(true);
                hw1Var.getMessagesController().B3(hw1Var.l6, hw1Var.c());
                o8 o8Var2 = hw1Var.i9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList3 = hw1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((ca7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                hw1Var.B1 = 0;
                hw1Var.ld(true);
                hw1Var.getMessagesController().A3(hw1Var.l6, hw1Var.c());
                o8 o8Var3 = hw1Var.i9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    return;
                }
                return;
            case 4:
                hw1Var.f5();
                return;
            case 5:
                zs1 zs1Var = hw1Var.K8;
                if (zs1Var != null && zs1Var.getParent() != null) {
                    hw1Var.A0.m1();
                    hw1Var.M8.setDrawingReady(false);
                    hw1Var.K8.setTag(null);
                    hw1Var.m1.removeView(hw1Var.K8);
                    return;
                }
                return;
            case 6:
                hw1Var.Q4(false, false, false);
                return;
            case 7:
                hw1Var.Q4(false, true, false);
                return;
            case 8:
                hw1Var.Q4(true, false, false);
                return;
            case 9:
                hw1Var.resumeDelayedFragmentAnimation();
                lq1 lq1Var = hw1Var.za;
                am.r(lq1Var);
                lq1Var.run();
                hw1Var.getNotificationCenter().o();
                return;
            case 10:
                int childCount = hw1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = hw1Var.A0.getChildAt(i4);
                    if (childAt instanceof td2) {
                        td2 td2Var = (td2) childAt;
                        if (td2Var.getMessageObject().D == 4) {
                            td2Var.L1();
                        }
                    }
                }
                return;
            case 11:
                TLRPC.UserFull userFull = hw1Var.t8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                hw1Var.Jb(chatTheme);
                return;
            case 12:
                if (hw1Var.getParentActivity() != null && hw1Var.fragmentView != null && (ws1Var = hw1Var.a0) != null && (sendButton = ws1Var.getSendButton()) != null && hw1Var.a0.getEditField() != null && hw1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z3 = uma.a;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    uma.K = System.currentTimeMillis();
                    int i5 = uma.J + 1;
                    uma.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", uma.K);
                    edit.apply();
                    if (hw1Var.v2 == null) {
                        xl5 y4 = hw1Var.y4(280.0f, 3, -1, true);
                        hw1Var.v2 = y4;
                        y4.v0 = 0.0f;
                        y4.w0 = am.M(56.0f) / 2.0f;
                        hw1Var.v2.u(jh6.M0(2131745503, null));
                    }
                    hw1Var.v2.y(sendButton, true);
                    hw1Var.w2 = true;
                    return;
                }
                return;
            case 13:
                hw1Var.Q4 = null;
                hw1Var.O7();
                hw1Var.Q7();
                return;
            case 14:
                hw1Var.N9 = false;
                hw1Var.E7(true);
                return;
            case 15:
                if (hw1Var.getParentActivity() != null && hw1Var.fragmentView != null && hw1Var.a0 != null && hw1Var.ib == null && hw1Var.getMessagesController().M1(hw1Var.a()) <= 0 && (sendButton2 = hw1Var.a0.getSendButton()) != null && hw1Var.a0.getEditField() != null && hw1Var.a0.getEditField().getText().length() != 0) {
                    boolean z4 = uma.a;
                    SharedPreferences.Editor edit2 = li7.e1().edit();
                    uma.M = System.currentTimeMillis();
                    int i6 = uma.L + 1;
                    uma.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", uma.M);
                    edit2.apply();
                    if (hw1Var.x2 == null) {
                        xl5 y42 = hw1Var.y4(280.0f, 3, -1, true);
                        hw1Var.x2 = y42;
                        y42.v0 = 0.0f;
                        y42.u(jh6.M0(2131745505, null));
                    }
                    hw1Var.x2.y(sendButton2, true);
                    hw1Var.y2 = true;
                    return;
                }
                return;
            case 16:
                hw1Var.I7 = null;
                r rVar = hw1Var.q3;
                if (rVar != null) {
                    kw5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(hw1Var.q3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(hw1Var.q3.getPaint(), so.b, 0), ObjectAnimator.ofFloat(hw1Var.q3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new jr1(hw1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (hw1Var.zb) {
                    hw1Var.zb = false;
                    if (hw1Var.E0 != null && !hw1Var.isFinishing()) {
                        hw1Var.Rc(true);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ArrayList arrayList4 = hw1Var.M6;
                hw1Var.Jc = System.currentTimeMillis();
                if (hw1Var.A0 != null && hw1Var.D0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < hw1Var.A0.getChildCount(); i9++) {
                        View childAt2 = hw1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof td2) {
                            td2 td2Var2 = (td2) childAt2;
                            if (td2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < td2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int f1 = ((ca7) td2Var2.getCurrentMessagesGroup().d.get(i10)).f1();
                                    i7 = Math.min(i7, f1);
                                    i8 = Math.max(i8, f1);
                                }
                            } else if (td2Var2.getMessageObject() != null) {
                                int f12 = td2Var2.getMessageObject().f1();
                                i7 = Math.min(i7, f12);
                                i8 = Math.max(i8, f12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            ca7 ca7Var = (ca7) arrayList4.get(i11);
                            x97 x97Var = (x97) hw1Var.P6.f(ca7Var.d1());
                            if (x97Var != null) {
                                ArrayList arrayList6 = x97Var.d;
                                if (!arrayList5.contains(Long.valueOf(x97Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        ca7 ca7Var2 = (ca7) arrayList6.get(i12);
                                        if (ca7Var2 != null) {
                                            int f13 = ca7Var2.f1();
                                            hdc hdcVar = hw1Var.getMessagesController().l4;
                                            if (f13 >= i7 - 7 && f13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            hdcVar.h(ca7Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(x97Var.a));
                                }
                            } else {
                                int f14 = ca7Var.f1();
                                hdc hdcVar2 = hw1Var.getMessagesController().l4;
                                if (f14 >= i7 - 7 && f14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                hdcVar2.h(ca7Var, z, false);
                            }
                        }
                    }
                }
                if (hw1Var.Z4 > 0 && hw1Var.X4 != null) {
                    hw1Var.getMessagesController().l4.h((ca7) hw1Var.X4.get(Integer.valueOf(hw1Var.Z4)), true, false);
                }
                hw1Var.Hd();
                return;
            case 19:
                am.E2(hw1Var.Y0);
                return;
            case 20:
                hw1Var.C7();
                hw1Var.jd(0, true);
                return;
            case 21:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 22:
                hw1Var.ia();
                return;
            case 23:
                ws1 ws1Var2 = hw1Var.a0;
                if (ws1Var2 != null) {
                    ws1Var2.Q0(true);
                    return;
                }
                return;
            case 24:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 25:
                hw1Var.x9();
                return;
            case 26:
                hw1Var.z6(false, true, 0.0f);
                return;
            case 27:
                hw1Var.finishFragment();
                return;
            case 28:
                am.E2(hw1Var.a1);
                return;
            default:
                hw1Var.Ta = null;
                hw1Var.Sa = -1;
                View view = hw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
        }
    }
}
