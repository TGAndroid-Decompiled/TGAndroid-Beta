package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;
public final class nn1 implements Runnable {
    public final byte a;
    public final gw1 b;

    public nn1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        ts1 ts1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.a0.n1();
                return;
            case 1:
                ArrayList arrayList = gw1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((k97) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                gw1Var.D6 = 0;
                gw1Var.getMessagesController().w3(gw1Var.l6, gw1Var.c());
                gw1Var.E6 = true;
                gw1Var.nc(false);
                o8 o8Var = gw1Var.i9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList2 = gw1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((k97) arrayList2.get(i2)).i5();
                }
                gw1Var.A1 = 0;
                gw1Var.ld(true);
                gw1Var.getMessagesController().B3(gw1Var.l6, gw1Var.c());
                o8 o8Var2 = gw1Var.i9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList3 = gw1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((k97) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                gw1Var.B1 = 0;
                gw1Var.kd(true);
                gw1Var.getMessagesController().A3(gw1Var.l6, gw1Var.c());
                o8 o8Var3 = gw1Var.i9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    return;
                }
                return;
            case 4:
                gw1Var.e5();
                return;
            case 5:
                ws1 ws1Var = gw1Var.K8;
                if (ws1Var != null && ws1Var.getParent() != null) {
                    gw1Var.A0.m1();
                    gw1Var.M8.setDrawingReady(false);
                    gw1Var.K8.setTag(null);
                    gw1Var.m1.removeView(gw1Var.K8);
                    return;
                }
                return;
            case 6:
                gw1Var.P4(false, false, false);
                return;
            case 7:
                gw1Var.P4(false, true, false);
                return;
            case 8:
                gw1Var.P4(true, false, false);
                return;
            case 9:
                gw1Var.resumeDelayedFragmentAnimation();
                bt1 bt1Var = gw1Var.va;
                ul.r(bt1Var);
                bt1Var.run();
                gw1Var.getNotificationCenter().o();
                return;
            case 10:
                int childCount = gw1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = gw1Var.A0.getChildAt(i4);
                    if (childAt instanceof qd2) {
                        qd2 qd2Var = (qd2) childAt;
                        if (qd2Var.getMessageObject().D == 4) {
                            qd2Var.I1();
                        }
                    }
                }
                return;
            case 11:
                TLRPC.UserFull userFull = gw1Var.t8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                gw1Var.Ib(chatTheme);
                return;
            case 12:
                if (gw1Var.getParentActivity() != null && gw1Var.fragmentView != null && (ts1Var = gw1Var.a0) != null && (sendButton = ts1Var.getSendButton()) != null && gw1Var.a0.getEditField() != null && gw1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z3 = fma.a;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    fma.K = System.currentTimeMillis();
                    int i5 = fma.J + 1;
                    fma.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", fma.K);
                    edit.apply();
                    if (gw1Var.v2 == null) {
                        uk5 x4 = gw1Var.x4(280.0f, 3, -1, true);
                        gw1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = ul.M(56.0f) / 2.0f;
                        gw1Var.v2.u(fg6.M0(2131745520, null));
                    }
                    gw1Var.v2.y(sendButton, true);
                    gw1Var.w2 = true;
                    return;
                }
                return;
            case 13:
                gw1Var.Q4 = null;
                gw1Var.N7();
                gw1Var.P7();
                return;
            case 14:
                gw1Var.N9 = false;
                gw1Var.D7(true);
                return;
            case 15:
                if (gw1Var.getParentActivity() != null && gw1Var.fragmentView != null && gw1Var.a0 != null && gw1Var.eb == null && gw1Var.getMessagesController().M1(gw1Var.a()) <= 0 && (sendButton2 = gw1Var.a0.getSendButton()) != null && gw1Var.a0.getEditField() != null && gw1Var.a0.getEditField().getText().length() != 0) {
                    boolean z4 = fma.a;
                    SharedPreferences.Editor edit2 = qh7.e1().edit();
                    fma.M = System.currentTimeMillis();
                    int i6 = fma.L + 1;
                    fma.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", fma.M);
                    edit2.apply();
                    if (gw1Var.x2 == null) {
                        uk5 x42 = gw1Var.x4(280.0f, 3, -1, true);
                        gw1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(fg6.M0(2131745522, null));
                    }
                    gw1Var.x2.y(sendButton2, true);
                    gw1Var.y2 = true;
                    return;
                }
                return;
            case 16:
                gw1Var.I7 = null;
                r rVar = gw1Var.q3;
                if (rVar != null) {
                    iv5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(gw1Var.q3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(gw1Var.q3.getPaint(), lo.b, 0), ObjectAnimator.ofFloat(gw1Var.q3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new gr1(gw1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (gw1Var.vb) {
                    gw1Var.vb = false;
                    if (gw1Var.E0 != null && !gw1Var.isFinishing()) {
                        gw1Var.Qc(true);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ArrayList arrayList4 = gw1Var.M6;
                gw1Var.Fc = System.currentTimeMillis();
                if (gw1Var.A0 != null && gw1Var.D0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < gw1Var.A0.getChildCount(); i9++) {
                        View childAt2 = gw1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof qd2) {
                            qd2 qd2Var2 = (qd2) childAt2;
                            if (qd2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < qd2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int f1 = ((k97) qd2Var2.getCurrentMessagesGroup().d.get(i10)).f1();
                                    i7 = Math.min(i7, f1);
                                    i8 = Math.max(i8, f1);
                                }
                            } else if (qd2Var2.getMessageObject() != null) {
                                int f12 = qd2Var2.getMessageObject().f1();
                                i7 = Math.min(i7, f12);
                                i8 = Math.max(i8, f12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            k97 k97Var = (k97) arrayList4.get(i11);
                            f97 f97Var = (f97) gw1Var.P6.f(k97Var.d1());
                            if (f97Var != null) {
                                ArrayList arrayList6 = f97Var.d;
                                if (!arrayList5.contains(Long.valueOf(f97Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        k97 k97Var2 = (k97) arrayList6.get(i12);
                                        if (k97Var2 != null) {
                                            int f13 = k97Var2.f1();
                                            tcc tccVar = gw1Var.getMessagesController().l4;
                                            if (f13 >= i7 - 7 && f13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            tccVar.h(k97Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(f97Var.a));
                                }
                            } else {
                                int f14 = k97Var.f1();
                                tcc tccVar2 = gw1Var.getMessagesController().l4;
                                if (f14 >= i7 - 7 && f14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                tccVar2.h(k97Var, z, false);
                            }
                        }
                    }
                }
                if (gw1Var.Z4 > 0 && gw1Var.X4 != null) {
                    gw1Var.getMessagesController().l4.h((k97) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4)), true, false);
                }
                gw1Var.Gd();
                return;
            case 19:
                ul.D2(gw1Var.Y0);
                return;
            case 20:
                gw1Var.B7();
                gw1Var.id(0, true);
                return;
            case 21:
                gw1Var.y6(false, true, 0.0f);
                return;
            case 22:
                gw1Var.ha();
                return;
            case 23:
                ts1 ts1Var2 = gw1Var.a0;
                if (ts1Var2 != null) {
                    ts1Var2.Q0(true);
                    return;
                }
                return;
            case 24:
                gw1Var.y6(false, true, 0.0f);
                return;
            case 25:
                gw1Var.w9();
                return;
            case 26:
                gw1Var.y6(false, true, 0.0f);
                return;
            case 27:
                gw1Var.finishFragment();
                return;
            case 28:
                ul.D2(gw1Var.a1);
                return;
            default:
                gw1Var.Pa = null;
                gw1Var.Oa = -1;
                View view = gw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
        }
    }
}
