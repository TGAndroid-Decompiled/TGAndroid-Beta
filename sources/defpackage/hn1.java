package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;
public final class hn1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public hn1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        ns1 ns1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zv1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((s67) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                zv1Var.D6 = 0;
                zv1Var.getMessagesController().x3(zv1Var.l6, zv1Var.c());
                zv1Var.E6 = true;
                zv1Var.nc(false);
                m8 m8Var = zv1Var.h9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = zv1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((s67) arrayList2.get(i2)).g5();
                }
                zv1Var.A1 = 0;
                zv1Var.kd(true);
                zv1Var.getMessagesController().C3(zv1Var.l6, zv1Var.c());
                m8 m8Var2 = zv1Var.h9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList3 = zv1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((s67) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                zv1Var.B1 = 0;
                zv1Var.jd(true);
                zv1Var.getMessagesController().B3(zv1Var.l6, zv1Var.c());
                m8 m8Var3 = zv1Var.h9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    return;
                }
                return;
            case 3:
                zv1Var.a0.q1();
                return;
            case 4:
                zv1Var.e5();
                return;
            case 5:
                zv1Var.P4(false, false, false);
                return;
            case 6:
                zv1Var.P4(false, true, false);
                return;
            case 7:
                zv1Var.P4(true, false, false);
                return;
            case 8:
                int childCount = zv1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = zv1Var.A0.getChildAt(i4);
                    if (childAt instanceof bd2) {
                        bd2 bd2Var = (bd2) childAt;
                        if (bd2Var.getMessageObject().D == 4) {
                            bd2Var.J1();
                        }
                    }
                }
                return;
            case 9:
                qs1 qs1Var = zv1Var.J8;
                if (qs1Var != null && qs1Var.getParent() != null) {
                    zv1Var.A0.j1();
                    zv1Var.L8.setDrawingReady(false);
                    zv1Var.J8.setTag(null);
                    zv1Var.m1.removeView(zv1Var.J8);
                    return;
                }
                return;
            case 10:
                hm.B2(zv1Var.Y0);
                return;
            case 11:
                TLRPC.UserFull userFull = zv1Var.s8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                zv1Var.Hb(chatTheme);
                return;
            case 12:
                zv1Var.Q4 = null;
                zv1Var.O7();
                zv1Var.Q7();
                return;
            case 13:
                zv1Var.resumeDelayedFragmentAnimation();
                vs1 vs1Var = zv1Var.ua;
                hm.r(vs1Var);
                vs1Var.run();
                zv1Var.getNotificationCenter().o();
                return;
            case 14:
                if (zv1Var.getParentActivity() != null && zv1Var.fragmentView != null && (ns1Var = zv1Var.a0) != null && (sendButton = ns1Var.getSendButton()) != null && zv1Var.a0.getEditField() != null && zv1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z3 = rha.a;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    rha.K = System.currentTimeMillis();
                    int i5 = rha.J + 1;
                    rha.J = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", rha.K);
                    edit.apply();
                    if (zv1Var.v2 == null) {
                        ei5 x4 = zv1Var.x4(280.0f, 3, -1, true);
                        zv1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = hm.L(56.0f) / 2.0f;
                        zv1Var.v2.u(nd6.M0(2131745543, null));
                    }
                    zv1Var.v2.y(sendButton, true);
                    zv1Var.w2 = true;
                    return;
                }
                return;
            case 15:
                zv1Var.M9 = false;
                zv1Var.E7(true);
                return;
            case 16:
                zv1Var.I7 = null;
                r rVar = zv1Var.q3;
                if (rVar != null) {
                    us5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(zv1Var.q3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(zv1Var.q3.getPaint(), to.b, 0), ObjectAnimator.ofFloat(zv1Var.q3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new zq1(zv1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (zv1Var.getParentActivity() != null && zv1Var.fragmentView != null && zv1Var.a0 != null && zv1Var.db == null && zv1Var.getMessagesController().N1(zv1Var.a()) <= 0 && (sendButton2 = zv1Var.a0.getSendButton()) != null && zv1Var.a0.getEditField() != null && zv1Var.a0.getEditField().getText().length() != 0) {
                    boolean z4 = rha.a;
                    SharedPreferences.Editor edit2 = ye7.f1().edit();
                    rha.M = System.currentTimeMillis();
                    int i6 = rha.L + 1;
                    rha.L = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", rha.M);
                    edit2.apply();
                    if (zv1Var.x2 == null) {
                        ei5 x42 = zv1Var.x4(280.0f, 3, -1, true);
                        zv1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(nd6.M0(2131745545, null));
                    }
                    zv1Var.x2.y(sendButton2, true);
                    zv1Var.y2 = true;
                    return;
                }
                return;
            case 18:
                ArrayList arrayList4 = zv1Var.M6;
                zv1Var.zc = System.currentTimeMillis();
                if (zv1Var.A0 != null && zv1Var.D0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < zv1Var.A0.getChildCount(); i9++) {
                        View childAt2 = zv1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof bd2) {
                            bd2 bd2Var2 = (bd2) childAt2;
                            if (bd2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < bd2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int e1 = ((s67) bd2Var2.getCurrentMessagesGroup().d.get(i10)).e1();
                                    i7 = Math.min(i7, e1);
                                    i8 = Math.max(i8, e1);
                                }
                            } else if (bd2Var2.getMessageObject() != null) {
                                int e12 = bd2Var2.getMessageObject().e1();
                                i7 = Math.min(i7, e12);
                                i8 = Math.max(i8, e12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            s67 s67Var = (s67) arrayList4.get(i11);
                            n67 n67Var = (n67) zv1Var.P6.f(s67Var.c1());
                            if (n67Var != null) {
                                ArrayList arrayList6 = n67Var.d;
                                if (!arrayList5.contains(Long.valueOf(n67Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        s67 s67Var2 = (s67) arrayList6.get(i12);
                                        if (s67Var2 != null) {
                                            int e13 = s67Var2.e1();
                                            b8c b8cVar = zv1Var.getMessagesController().j4;
                                            if (e13 >= i7 - 7 && e13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            b8cVar.g(s67Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(n67Var.a));
                                }
                            } else {
                                int e14 = s67Var.e1();
                                b8c b8cVar2 = zv1Var.getMessagesController().j4;
                                if (e14 >= i7 - 7 && e14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                b8cVar2.g(s67Var, z, false);
                            }
                        }
                    }
                }
                if (zv1Var.Z4 > 0 && zv1Var.X4 != null) {
                    zv1Var.getMessagesController().j4.g((s67) zv1Var.X4.get(Integer.valueOf(zv1Var.Z4)), true, false);
                }
                zv1Var.Fd();
                return;
            case 19:
                zv1Var.C7();
                zv1Var.hd(0, true);
                return;
            case 20:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 21:
                zv1Var.ia();
                return;
            case 22:
                ns1 ns1Var2 = zv1Var.a0;
                if (ns1Var2 != null) {
                    ns1Var2.R0(true);
                    return;
                }
                return;
            case 23:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 24:
                zv1Var.x9();
                return;
            case 25:
                zv1Var.y6(false, true, 0.0f);
                return;
            case 26:
                hm.B2(zv1Var.a1);
                return;
            case 27:
                zv1Var.Oa = null;
                zv1Var.Na = -1;
                View view = zv1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 28:
                zv1Var.A9();
                return;
            default:
                zv1Var.y1.d(true);
                return;
        }
    }
}
