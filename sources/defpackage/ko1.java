package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.s;
public final class ko1 implements Runnable {
    public final byte a;
    public final zw1 b;

    public ko1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void run() {
        ot1 ot1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.d0.q1();
                return;
            case 1:
                ArrayList arrayList = zw1Var.P6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((ug7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                zw1Var.G6 = 0;
                zw1Var.getMessagesController().w3(zw1Var.o6, zw1Var.c());
                zw1Var.H6 = true;
                zw1Var.sc(false);
                o8 o8Var = zw1Var.m9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList2 = zw1Var.P6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((ug7) arrayList2.get(i2)).o5();
                }
                zw1Var.D1 = 0;
                zw1Var.rd(true);
                zw1Var.getMessagesController().B3(zw1Var.o6, zw1Var.c());
                o8 o8Var2 = zw1Var.m9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList3 = zw1Var.P6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((ug7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                zw1Var.E1 = 0;
                zw1Var.qd(true);
                zw1Var.getMessagesController().A3(zw1Var.o6, zw1Var.c());
                o8 o8Var3 = zw1Var.m9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    return;
                }
                return;
            case 4:
                zw1Var.k5();
                return;
            case 5:
                rt1 rt1Var = zw1Var.N8;
                if (rt1Var != null && rt1Var.getParent() != null) {
                    zw1Var.D0.m1();
                    zw1Var.P8.setDrawingReady(false);
                    zw1Var.N8.setTag(null);
                    zw1Var.p1.removeView(zw1Var.N8);
                    return;
                }
                return;
            case 6:
                zw1Var.V4(false, false, false);
                return;
            case 7:
                zw1Var.V4(false, true, false);
                return;
            case 8:
                zw1Var.V4(true, false, false);
                return;
            case 9:
                zw1Var.resumeDelayedFragmentAnimation();
                gr1 gr1Var = zw1Var.Ca;
                cm.r(gr1Var);
                gr1Var.run();
                zw1Var.getNotificationCenter().o();
                return;
            case 10:
                int childCount = zw1Var.D0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = zw1Var.D0.getChildAt(i4);
                    if (childAt instanceof bf2) {
                        bf2 bf2Var = (bf2) childAt;
                        if (bf2Var.getMessageObject().D == 4) {
                            bf2Var.J1();
                        }
                    }
                }
                return;
            case 11:
                TLRPC.UserFull userFull = zw1Var.w8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                zw1Var.Mb(chatTheme);
                return;
            case 12:
                if (zw1Var.getParentActivity() != null && zw1Var.fragmentView != null && (ot1Var = zw1Var.d0) != null && (sendButton = ot1Var.getSendButton()) != null && zw1Var.d0.getEditField() != null && zw1Var.d0.getEditField().getText().length() >= 5) {
                    boolean z3 = hwa.a;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    hwa.K = System.currentTimeMillis();
                    int i5 = hwa.J + 1;
                    hwa.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", hwa.K);
                    edit.apply();
                    if (zw1Var.y2 == null) {
                        pr5 D4 = zw1Var.D4(280.0f, 3, -1, true);
                        zw1Var.y2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = cm.M(56.0f) / 2.0f;
                        zw1Var.y2.v(on6.M0(2131745451, null));
                    }
                    zw1Var.y2.z(sendButton, true);
                    zw1Var.z2 = true;
                    return;
                }
                return;
            case 13:
                zw1Var.T4 = null;
                zw1Var.R7();
                zw1Var.T7();
                return;
            case 14:
                zw1Var.R9 = false;
                zw1Var.H7(true);
                return;
            case 15:
                zw1Var.L7 = null;
                s sVar = zw1Var.t3;
                if (sVar != null) {
                    o26 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(zw1Var.t3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(zw1Var.t3.getPaint(), uo.b, 0), ObjectAnimator.ofFloat(zw1Var.t3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new bs1(zw1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 16:
                if (zw1Var.getParentActivity() != null && zw1Var.fragmentView != null && zw1Var.d0 != null && zw1Var.lb == null && zw1Var.getMessagesController().M1(zw1Var.a()) <= 0 && (sendButton2 = zw1Var.d0.getSendButton()) != null && zw1Var.d0.getEditField() != null && zw1Var.d0.getEditField().getText().length() != 0) {
                    boolean z4 = hwa.a;
                    SharedPreferences.Editor edit2 = ep7.e1().edit();
                    hwa.M = System.currentTimeMillis();
                    int i6 = hwa.L + 1;
                    hwa.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", hwa.M);
                    edit2.apply();
                    if (zw1Var.A2 == null) {
                        pr5 D42 = zw1Var.D4(280.0f, 3, -1, true);
                        zw1Var.A2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(on6.M0(2131745453, null));
                    }
                    zw1Var.A2.z(sendButton2, true);
                    zw1Var.B2 = true;
                    return;
                }
                return;
            case 17:
                if (zw1Var.Cb) {
                    zw1Var.Cb = false;
                    if (zw1Var.H0 != null && !zw1Var.isFinishing()) {
                        zw1Var.Vc(true);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ArrayList arrayList4 = zw1Var.P6;
                zw1Var.Mc = System.currentTimeMillis();
                if (zw1Var.D0 != null && zw1Var.G0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < zw1Var.D0.getChildCount(); i9++) {
                        View childAt2 = zw1Var.D0.getChildAt(i9);
                        if (childAt2 instanceof bf2) {
                            bf2 bf2Var2 = (bf2) childAt2;
                            if (bf2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < bf2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int f1 = ((ug7) bf2Var2.getCurrentMessagesGroup().d.get(i10)).f1();
                                    i7 = Math.min(i7, f1);
                                    i8 = Math.max(i8, f1);
                                }
                            } else if (bf2Var2.getMessageObject() != null) {
                                int f12 = bf2Var2.getMessageObject().f1();
                                i7 = Math.min(i7, f12);
                                i8 = Math.max(i8, f12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            ug7 ug7Var = (ug7) arrayList4.get(i11);
                            pg7 pg7Var = (pg7) zw1Var.S6.f(ug7Var.d1());
                            if (pg7Var != null) {
                                ArrayList arrayList6 = pg7Var.d;
                                if (!arrayList5.contains(Long.valueOf(pg7Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        ug7 ug7Var2 = (ug7) arrayList6.get(i12);
                                        if (ug7Var2 != null) {
                                            int f13 = ug7Var2.f1();
                                            boc bocVar = zw1Var.getMessagesController().o4;
                                            if (f13 >= i7 - 7 && f13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            bocVar.h(ug7Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(pg7Var.a));
                                }
                            } else {
                                int f14 = ug7Var.f1();
                                boc bocVar2 = zw1Var.getMessagesController().o4;
                                if (f14 >= i7 - 7 && f14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                bocVar2.h(ug7Var, z, false);
                            }
                        }
                    }
                }
                if (zw1Var.c5 > 0 && zw1Var.a5 != null) {
                    zw1Var.getMessagesController().o4.h((ug7) zw1Var.a5.get(Integer.valueOf(zw1Var.c5)), true, false);
                }
                zw1Var.Md();
                return;
            case 19:
                cm.E2(zw1Var.b1);
                return;
            case 20:
                zw1Var.F7();
                zw1Var.od(0, true);
                return;
            case 21:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 22:
                zw1Var.la();
                return;
            case 23:
                ot1 ot1Var2 = zw1Var.d0;
                if (ot1Var2 != null) {
                    ot1Var2.T0(true);
                    return;
                }
                return;
            case 24:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 25:
                zw1Var.A9();
                return;
            case 26:
                zw1Var.E6(false, true, 0.0f);
                return;
            case 27:
                zw1Var.finishFragment();
                return;
            case 28:
                cm.E2(zw1Var.d1);
                return;
            default:
                zw1Var.Wa = null;
                zw1Var.Va = -1;
                View view = zw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
        }
    }
}
