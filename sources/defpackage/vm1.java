package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;
public final class vm1 implements Runnable {
    public final byte a;
    public final ov1 b;

    public vm1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void run() {
        as1 as1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ov1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((z77) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                ov1Var.D6 = 0;
                ov1Var.getMessagesController().w3(ov1Var.l6, ov1Var.c());
                ov1Var.E6 = true;
                ov1Var.lc(false);
                m8 m8Var = ov1Var.i9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = ov1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((z77) arrayList2.get(i2)).g5();
                }
                ov1Var.A1 = 0;
                ov1Var.id(true);
                ov1Var.getMessagesController().B3(ov1Var.l6, ov1Var.c());
                m8 m8Var2 = ov1Var.i9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList3 = ov1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((z77) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                ov1Var.B1 = 0;
                ov1Var.hd(true);
                ov1Var.getMessagesController().A3(ov1Var.l6, ov1Var.c());
                m8 m8Var3 = ov1Var.i9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    return;
                }
                return;
            case 3:
                ov1Var.a0.o1();
                return;
            case 4:
                ov1Var.e5();
                return;
            case 5:
                ov1Var.P4(false, false, false);
                return;
            case 6:
                ov1Var.P4(false, true, false);
                return;
            case 7:
                ov1Var.P4(true, false, false);
                return;
            case 8:
                int childCount = ov1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = ov1Var.A0.getChildAt(i4);
                    if (childAt instanceof yc2) {
                        yc2 yc2Var = (yc2) childAt;
                        if (yc2Var.getMessageObject().D == 4) {
                            yc2Var.J1();
                        }
                    }
                }
                return;
            case 9:
                ds1 ds1Var = ov1Var.K8;
                if (ds1Var != null && ds1Var.getParent() != null) {
                    ov1Var.A0.l1();
                    ov1Var.M8.setDrawingReady(false);
                    ov1Var.K8.setTag(null);
                    ov1Var.m1.removeView(ov1Var.K8);
                    return;
                }
                return;
            case 10:
                gl.C2(ov1Var.Y0);
                return;
            case 11:
                TLRPC.UserFull userFull = ov1Var.t8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                ov1Var.Hb(chatTheme);
                return;
            case 12:
                ov1Var.Q4 = null;
                ov1Var.N7();
                ov1Var.P7();
                return;
            case 13:
                ov1Var.resumeDelayedFragmentAnimation();
                is1 is1Var = ov1Var.va;
                gl.r(is1Var);
                is1Var.run();
                ov1Var.getNotificationCenter().o();
                return;
            case 14:
                if (ov1Var.getParentActivity() != null && ov1Var.fragmentView != null && (as1Var = ov1Var.a0) != null && (sendButton = as1Var.getSendButton()) != null && ov1Var.a0.getEditField() != null && ov1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z3 = wja.a;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    wja.K = System.currentTimeMillis();
                    int i5 = wja.J + 1;
                    wja.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", wja.K);
                    edit.apply();
                    if (ov1Var.v2 == null) {
                        kj5 x4 = ov1Var.x4(280.0f, 3, -1, true);
                        ov1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = gl.M(56.0f) / 2.0f;
                        ov1Var.v2.u(ue6.M0(2131745565, null));
                    }
                    ov1Var.v2.y(sendButton, true);
                    ov1Var.w2 = true;
                    return;
                }
                return;
            case 15:
                ov1Var.N9 = false;
                ov1Var.D7(true);
                return;
            case 16:
                ov1Var.I7 = null;
                r rVar = ov1Var.q3;
                if (rVar != null) {
                    zt5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(ov1Var.q3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(ov1Var.q3.getPaint(), rn.b, 0), ObjectAnimator.ofFloat(ov1Var.q3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new nq1(ov1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (ov1Var.getParentActivity() != null && ov1Var.fragmentView != null && ov1Var.a0 != null && ov1Var.eb == null && ov1Var.getMessagesController().M1(ov1Var.a()) <= 0 && (sendButton2 = ov1Var.a0.getSendButton()) != null && ov1Var.a0.getEditField() != null && ov1Var.a0.getEditField().getText().length() != 0) {
                    boolean z4 = wja.a;
                    SharedPreferences.Editor edit2 = fg7.e1().edit();
                    wja.M = System.currentTimeMillis();
                    int i6 = wja.L + 1;
                    wja.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", wja.M);
                    edit2.apply();
                    if (ov1Var.x2 == null) {
                        kj5 x42 = ov1Var.x4(280.0f, 3, -1, true);
                        ov1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(ue6.M0(2131745567, null));
                    }
                    ov1Var.x2.y(sendButton2, true);
                    ov1Var.y2 = true;
                    return;
                }
                return;
            case 18:
                ArrayList arrayList4 = ov1Var.M6;
                ov1Var.Ac = System.currentTimeMillis();
                if (ov1Var.A0 != null && ov1Var.D0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < ov1Var.A0.getChildCount(); i9++) {
                        View childAt2 = ov1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof yc2) {
                            yc2 yc2Var2 = (yc2) childAt2;
                            if (yc2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < yc2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int e1 = ((z77) yc2Var2.getCurrentMessagesGroup().d.get(i10)).e1();
                                    i7 = Math.min(i7, e1);
                                    i8 = Math.max(i8, e1);
                                }
                            } else if (yc2Var2.getMessageObject() != null) {
                                int e12 = yc2Var2.getMessageObject().e1();
                                i7 = Math.min(i7, e12);
                                i8 = Math.max(i8, e12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            z77 z77Var = (z77) arrayList4.get(i11);
                            u77 u77Var = (u77) ov1Var.P6.f(z77Var.c1());
                            if (u77Var != null) {
                                ArrayList arrayList6 = u77Var.d;
                                if (!arrayList5.contains(Long.valueOf(u77Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        z77 z77Var2 = (z77) arrayList6.get(i12);
                                        if (z77Var2 != null) {
                                            int e13 = z77Var2.e1();
                                            gac gacVar = ov1Var.getMessagesController().j4;
                                            if (e13 >= i7 - 7 && e13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            gacVar.g(z77Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(u77Var.a));
                                }
                            } else {
                                int e14 = z77Var.e1();
                                gac gacVar2 = ov1Var.getMessagesController().j4;
                                if (e14 >= i7 - 7 && e14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                gacVar2.g(z77Var, z, false);
                            }
                        }
                    }
                }
                if (ov1Var.Z4 > 0 && ov1Var.X4 != null) {
                    ov1Var.getMessagesController().j4.g((z77) ov1Var.X4.get(Integer.valueOf(ov1Var.Z4)), true, false);
                }
                ov1Var.Dd();
                return;
            case 19:
                ov1Var.B7();
                ov1Var.fd(0, true);
                return;
            case 20:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 21:
                ov1Var.ha();
                return;
            case 22:
                as1 as1Var2 = ov1Var.a0;
                if (as1Var2 != null) {
                    as1Var2.R0(true);
                    return;
                }
                return;
            case 23:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 24:
                ov1Var.w9();
                return;
            case 25:
                ov1Var.y6(false, true, 0.0f);
                return;
            case 26:
                gl.C2(ov1Var.a1);
                return;
            case 27:
                ov1Var.Pa = null;
                ov1Var.Oa = -1;
                View view = ov1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 28:
                ov1Var.z9();
                return;
            default:
                ov1Var.y1.d(true);
                return;
        }
    }
}
