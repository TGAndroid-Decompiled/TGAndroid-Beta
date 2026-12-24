package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
public final class an1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public an1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        ps1 ps1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                if (zv1Var.getUserConfig().p()) {
                    zv1Var.Qc = null;
                    zv1Var.Ed(true);
                    j41.b0(zv1Var).c(wi6.M0(2131754481, null)).j();
                    zv1Var.getMessagesController().n0(true);
                    return;
                }
                zv1Var.showDialog(new lv8((e) zv1Var, 3, true));
                return;
            case 1:
                zv1Var.b0.o1();
                return;
            case 2:
                ArrayList arrayList = zv1Var.N6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((fc7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                zv1Var.E6 = 0;
                zv1Var.getMessagesController().y3(zv1Var.m6, zv1Var.c());
                zv1Var.F6 = true;
                zv1Var.oc(false);
                o8 o8Var = zv1Var.k9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = zv1Var.N6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((fc7) arrayList2.get(i2)).t5();
                }
                zv1Var.B1 = 0;
                zv1Var.od(true);
                zv1Var.getMessagesController().D3(zv1Var.m6, zv1Var.c());
                o8 o8Var2 = zv1Var.k9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList3 = zv1Var.N6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((fc7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                zv1Var.C1 = 0;
                zv1Var.nd(true);
                zv1Var.getMessagesController().C3(zv1Var.m6, zv1Var.c());
                o8 o8Var3 = zv1Var.k9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    return;
                }
                return;
            case 5:
                zv1Var.d5();
                return;
            case 6:
                ss1 ss1Var = zv1Var.M8;
                if (ss1Var != null && ss1Var.getParent() != null) {
                    zv1Var.B0.n1();
                    zv1Var.O8.setDrawingReady(false);
                    zv1Var.M8.setTag(null);
                    zv1Var.n1.removeView(zv1Var.M8);
                    return;
                }
                return;
            case 7:
                zv1Var.O4(false, false, false);
                return;
            case 8:
                zv1Var.O4(false, true, false);
                return;
            case 9:
                zv1Var.O4(true, false, false);
                return;
            case 10:
                zv1Var.resumeDelayedFragmentAnimation();
                hq1 hq1Var = zv1Var.Aa;
                bm.r(hq1Var);
                hq1Var.run();
                zv1Var.getNotificationCenter().o();
                return;
            case 11:
                int childCount = zv1Var.B0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = zv1Var.B0.getChildAt(i4);
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        if (yd2Var.getMessageObject().D == 4) {
                            yd2Var.K1();
                        }
                    }
                }
                return;
            case 12:
                TLRPC.UserFull userFull = zv1Var.v8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                zv1Var.Hb(chatTheme);
                return;
            case 13:
                if (zv1Var.getParentActivity() != null && zv1Var.fragmentView != null && (ps1Var = zv1Var.b0) != null && (sendButton = ps1Var.getSendButton()) != null && zv1Var.b0.getEditField() != null && zv1Var.b0.getEditField().getText().length() >= 5) {
                    boolean z3 = hqa.a;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    hqa.J = System.currentTimeMillis();
                    int i5 = hqa.I + 1;
                    hqa.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", hqa.J);
                    edit.apply();
                    if (zv1Var.w2 == null) {
                        in5 w4 = zv1Var.w4(280.0f, 3, -1, true);
                        zv1Var.w2 = w4;
                        w4.v0 = 0.0f;
                        w4.w0 = bm.M(56.0f) / 2.0f;
                        zv1Var.w2.u(wi6.M0(2131745437, null));
                    }
                    zv1Var.w2.z(sendButton, true);
                    zv1Var.x2 = true;
                    return;
                }
                return;
            case 14:
                zv1Var.R4 = null;
                zv1Var.L7();
                zv1Var.N7();
                return;
            case 15:
                zv1Var.P9 = false;
                zv1Var.B7(true);
                return;
            case 16:
                zv1Var.J7 = null;
                r rVar = zv1Var.r3;
                if (rVar != null) {
                    wx5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(zv1Var.r3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(zv1Var.r3.getPaint(), to.b, 0), ObjectAnimator.ofFloat(zv1Var.r3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new gq1(zv1Var, (byte) 1));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (zv1Var.getParentActivity() != null && zv1Var.fragmentView != null && zv1Var.b0 != null && zv1Var.jb == null && zv1Var.getMessagesController().O1(zv1Var.a()) <= 0 && (sendButton2 = zv1Var.b0.getSendButton()) != null && zv1Var.b0.getEditField() != null && zv1Var.b0.getEditField().getText().length() != 0) {
                    boolean z4 = hqa.a;
                    SharedPreferences.Editor edit2 = pk7.e1().edit();
                    hqa.L = System.currentTimeMillis();
                    int i6 = hqa.K + 1;
                    hqa.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", hqa.L);
                    edit2.apply();
                    if (zv1Var.y2 == null) {
                        in5 w42 = zv1Var.w4(280.0f, 3, -1, true);
                        zv1Var.y2 = w42;
                        w42.v0 = 0.0f;
                        w42.u(wi6.M0(2131745439, null));
                    }
                    zv1Var.y2.z(sendButton2, true);
                    zv1Var.z2 = true;
                    return;
                }
                return;
            case 18:
                if (zv1Var.Ab) {
                    zv1Var.Ab = false;
                    if (zv1Var.F0 != null && !zv1Var.isFinishing()) {
                        zv1Var.Sc(true);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ArrayList arrayList4 = zv1Var.N6;
                zv1Var.Lc = System.currentTimeMillis();
                if (zv1Var.B0 != null && zv1Var.E0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < zv1Var.B0.getChildCount(); i9++) {
                        View childAt2 = zv1Var.B0.getChildAt(i9);
                        if (childAt2 instanceof yd2) {
                            yd2 yd2Var2 = (yd2) childAt2;
                            if (yd2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < yd2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int i1 = ((fc7) yd2Var2.getCurrentMessagesGroup().d.get(i10)).i1();
                                    i7 = Math.min(i7, i1);
                                    i8 = Math.max(i8, i1);
                                }
                            } else if (yd2Var2.getMessageObject() != null) {
                                int i12 = yd2Var2.getMessageObject().i1();
                                i7 = Math.min(i7, i12);
                                i8 = Math.max(i8, i12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            fc7 fc7Var = (fc7) arrayList4.get(i11);
                            ac7 ac7Var = (ac7) zv1Var.Q6.f(fc7Var.g1());
                            if (ac7Var != null) {
                                ArrayList arrayList6 = ac7Var.d;
                                if (!arrayList5.contains(Long.valueOf(ac7Var.a))) {
                                    for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                        fc7 fc7Var2 = (fc7) arrayList6.get(i13);
                                        if (fc7Var2 != null) {
                                            int i14 = fc7Var2.i1();
                                            bic bicVar = zv1Var.getMessagesController().l4;
                                            if (i14 >= i7 - 7 && i14 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            bicVar.h(fc7Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(ac7Var.a));
                                }
                            } else {
                                int i15 = fc7Var.i1();
                                bic bicVar2 = zv1Var.getMessagesController().l4;
                                if (i15 >= i7 - 7 && i15 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                bicVar2.h(fc7Var, z, false);
                            }
                        }
                    }
                }
                if (zv1Var.a5 > 0 && zv1Var.Y4 != null) {
                    zv1Var.getMessagesController().l4.h((fc7) zv1Var.Y4.get(Integer.valueOf(zv1Var.a5)), true, false);
                }
                zv1Var.Jd();
                return;
            case 20:
                bm.F2(zv1Var.Z0);
                return;
            case 21:
                zv1Var.z7();
                zv1Var.ld(0, true);
                return;
            case 22:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 23:
                zv1Var.ga();
                return;
            case 24:
                ps1 ps1Var2 = zv1Var.b0;
                if (ps1Var2 != null) {
                    ps1Var2.R0(true);
                    return;
                }
                return;
            case 25:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 26:
                zv1Var.v9();
                return;
            case 27:
                zv1Var.x6(false, true, 0.0f);
                return;
            case 28:
                zv1Var.finishFragment();
                return;
            default:
                bm.F2(zv1Var.b1);
                return;
        }
    }
}
