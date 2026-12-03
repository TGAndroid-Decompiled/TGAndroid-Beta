package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;
public final class jn1 implements Runnable {
    public final byte a;
    public final cw1 b;

    public jn1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void run() {
        os1 os1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = cw1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((u87) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                cw1Var.D6 = 0;
                cw1Var.getMessagesController().w3(cw1Var.l6, cw1Var.c());
                cw1Var.E6 = true;
                cw1Var.lc(false);
                m8 m8Var = cw1Var.i9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = cw1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((u87) arrayList2.get(i2)).i5();
                }
                cw1Var.A1 = 0;
                cw1Var.jd(true);
                cw1Var.getMessagesController().B3(cw1Var.l6, cw1Var.c());
                m8 m8Var2 = cw1Var.i9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList3 = cw1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((u87) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                cw1Var.B1 = 0;
                cw1Var.id(true);
                cw1Var.getMessagesController().A3(cw1Var.l6, cw1Var.c());
                m8 m8Var3 = cw1Var.i9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    return;
                }
                return;
            case 3:
                cw1Var.a0.n1();
                return;
            case 4:
                cw1Var.e5();
                return;
            case 5:
                cw1Var.P4(false, false, false);
                return;
            case 6:
                cw1Var.P4(false, true, false);
                return;
            case 7:
                cw1Var.P4(true, false, false);
                return;
            case 8:
                int childCount = cw1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = cw1Var.A0.getChildAt(i4);
                    if (childAt instanceof md2) {
                        md2 md2Var = (md2) childAt;
                        if (md2Var.getMessageObject().D == 4) {
                            md2Var.J1();
                        }
                    }
                }
                return;
            case 9:
                rs1 rs1Var = cw1Var.K8;
                if (rs1Var != null && rs1Var.getParent() != null) {
                    cw1Var.A0.m1();
                    cw1Var.M8.setDrawingReady(false);
                    cw1Var.K8.setTag(null);
                    cw1Var.m1.removeView(cw1Var.K8);
                    return;
                }
                return;
            case 10:
                TLRPC.UserFull userFull = cw1Var.t8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                cw1Var.Hb(chatTheme);
                return;
            case 11:
                pl.D2(cw1Var.a1);
                return;
            case 12:
                cw1Var.Q4 = null;
                cw1Var.N7();
                cw1Var.P7();
                return;
            case 13:
                if (cw1Var.getParentActivity() != null && cw1Var.fragmentView != null && (os1Var = cw1Var.a0) != null && (sendButton = os1Var.getSendButton()) != null && cw1Var.a0.getEditField() != null && cw1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z3 = mka.a;
                    SharedPreferences.Editor edit = ah7.e1().edit();
                    mka.J = System.currentTimeMillis();
                    int i5 = mka.I + 1;
                    mka.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", mka.J);
                    edit.apply();
                    if (cw1Var.v2 == null) {
                        gk5 x4 = cw1Var.x4(280.0f, 3, -1, true);
                        cw1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = pl.M(56.0f) / 2.0f;
                        cw1Var.v2.u(qf6.M0(2131745559, null));
                    }
                    cw1Var.v2.y(sendButton, true);
                    cw1Var.w2 = true;
                    return;
                }
                return;
            case 14:
                cw1Var.N9 = false;
                cw1Var.D7(true);
                return;
            case 15:
                cw1Var.I7 = null;
                r rVar = cw1Var.q3;
                if (rVar != null) {
                    vu5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(cw1Var.q3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(cw1Var.q3.getPaint(), go.b, 0), ObjectAnimator.ofFloat(cw1Var.q3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new br1(cw1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 16:
                if (cw1Var.getParentActivity() != null && cw1Var.fragmentView != null && cw1Var.a0 != null && cw1Var.eb == null && cw1Var.getMessagesController().M1(cw1Var.a()) <= 0 && (sendButton2 = cw1Var.a0.getSendButton()) != null && cw1Var.a0.getEditField() != null && cw1Var.a0.getEditField().getText().length() != 0) {
                    boolean z4 = mka.a;
                    SharedPreferences.Editor edit2 = ah7.e1().edit();
                    mka.L = System.currentTimeMillis();
                    int i6 = mka.K + 1;
                    mka.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", mka.L);
                    edit2.apply();
                    if (cw1Var.x2 == null) {
                        gk5 x42 = cw1Var.x4(280.0f, 3, -1, true);
                        cw1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(qf6.M0(2131745561, null));
                    }
                    cw1Var.x2.y(sendButton2, true);
                    cw1Var.y2 = true;
                    return;
                }
                return;
            case 17:
                cw1Var.resumeDelayedFragmentAnimation();
                ws1 ws1Var = cw1Var.va;
                pl.r(ws1Var);
                ws1Var.run();
                cw1Var.getNotificationCenter().o();
                return;
            case 18:
                pl.D2(cw1Var.Y0);
                return;
            case 19:
                ArrayList arrayList4 = cw1Var.M6;
                cw1Var.Ac = System.currentTimeMillis();
                if (cw1Var.A0 != null && cw1Var.D0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < cw1Var.A0.getChildCount(); i9++) {
                        View childAt2 = cw1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof md2) {
                            md2 md2Var2 = (md2) childAt2;
                            if (md2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < md2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int f1 = ((u87) md2Var2.getCurrentMessagesGroup().d.get(i10)).f1();
                                    i7 = Math.min(i7, f1);
                                    i8 = Math.max(i8, f1);
                                }
                            } else if (md2Var2.getMessageObject() != null) {
                                int f12 = md2Var2.getMessageObject().f1();
                                i7 = Math.min(i7, f12);
                                i8 = Math.max(i8, f12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            u87 u87Var = (u87) arrayList4.get(i11);
                            p87 p87Var = (p87) cw1Var.P6.f(u87Var.d1());
                            if (p87Var != null) {
                                ArrayList arrayList6 = p87Var.d;
                                if (!arrayList5.contains(Long.valueOf(p87Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        u87 u87Var2 = (u87) arrayList6.get(i12);
                                        if (u87Var2 != null) {
                                            int f13 = u87Var2.f1();
                                            zac zacVar = cw1Var.getMessagesController().l4;
                                            if (f13 >= i7 - 7 && f13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            zacVar.g(u87Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(p87Var.a));
                                }
                            } else {
                                int f14 = u87Var.f1();
                                zac zacVar2 = cw1Var.getMessagesController().l4;
                                if (f14 >= i7 - 7 && f14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                zacVar2.g(u87Var, z, false);
                            }
                        }
                    }
                }
                if (cw1Var.Z4 > 0 && cw1Var.X4 != null) {
                    cw1Var.getMessagesController().l4.g((u87) cw1Var.X4.get(Integer.valueOf(cw1Var.Z4)), true, false);
                }
                cw1Var.Ed();
                return;
            case 20:
                cw1Var.B7();
                cw1Var.gd(0, true);
                return;
            case 21:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 22:
                cw1Var.ha();
                return;
            case 23:
                os1 os1Var2 = cw1Var.a0;
                if (os1Var2 != null) {
                    os1Var2.Q0(true);
                    return;
                }
                return;
            case 24:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 25:
                cw1Var.w9();
                return;
            case 26:
                cw1Var.y6(false, true, 0.0f);
                return;
            case 27:
                cw1Var.Pa = null;
                cw1Var.Oa = -1;
                View view = cw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 28:
                cw1Var.z9();
                return;
            default:
                cw1Var.y1.d(true);
                return;
        }
    }
}
