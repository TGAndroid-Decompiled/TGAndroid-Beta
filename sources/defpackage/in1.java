package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.r;
public final class in1 implements Runnable {
    public final byte a;
    public final bw1 b;

    public in1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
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
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bw1Var.M6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((t87) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                bw1Var.D6 = 0;
                bw1Var.getMessagesController().v3(bw1Var.l6, bw1Var.c());
                bw1Var.E6 = true;
                bw1Var.mc(false);
                m8 m8Var = bw1Var.i9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = bw1Var.M6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((t87) arrayList2.get(i2)).h5();
                }
                bw1Var.A1 = 0;
                bw1Var.jd(true);
                bw1Var.getMessagesController().A3(bw1Var.l6, bw1Var.c());
                m8 m8Var2 = bw1Var.i9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList3 = bw1Var.M6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((t87) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                bw1Var.B1 = 0;
                bw1Var.id(true);
                bw1Var.getMessagesController().z3(bw1Var.l6, bw1Var.c());
                m8 m8Var3 = bw1Var.i9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    return;
                }
                return;
            case 3:
                bw1Var.a0.o1();
                return;
            case 4:
                bw1Var.e5();
                return;
            case 5:
                bw1Var.P4(false, false, false);
                return;
            case 6:
                bw1Var.P4(false, true, false);
                return;
            case 7:
                bw1Var.P4(true, false, false);
                return;
            case 8:
                int childCount = bw1Var.A0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = bw1Var.A0.getChildAt(i4);
                    if (childAt instanceof ld2) {
                        ld2 ld2Var = (ld2) childAt;
                        if (ld2Var.getMessageObject().D == 4) {
                            ld2Var.J1();
                        }
                    }
                }
                return;
            case 9:
                qs1 qs1Var = bw1Var.K8;
                if (qs1Var != null && qs1Var.getParent() != null) {
                    bw1Var.A0.m1();
                    bw1Var.M8.setDrawingReady(false);
                    bw1Var.K8.setTag(null);
                    bw1Var.m1.removeView(bw1Var.K8);
                    return;
                }
                return;
            case 10:
                ol.C2(bw1Var.Y0);
                return;
            case 11:
                TLRPC.UserFull userFull = bw1Var.t8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                bw1Var.Hb(chatTheme);
                return;
            case 12:
                bw1Var.Q4 = null;
                bw1Var.N7();
                bw1Var.P7();
                return;
            case 13:
                bw1Var.resumeDelayedFragmentAnimation();
                vs1 vs1Var = bw1Var.va;
                ol.r(vs1Var);
                vs1Var.run();
                bw1Var.getNotificationCenter().o();
                return;
            case 14:
                if (bw1Var.getParentActivity() != null && bw1Var.fragmentView != null && (ns1Var = bw1Var.a0) != null && (sendButton = ns1Var.getSendButton()) != null && bw1Var.a0.getEditField() != null && bw1Var.a0.getEditField().getText().length() >= 5) {
                    boolean z3 = mka.a;
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    mka.J = System.currentTimeMillis();
                    int i5 = mka.I + 1;
                    mka.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", mka.J);
                    edit.apply();
                    if (bw1Var.v2 == null) {
                        fk5 x4 = bw1Var.x4(280.0f, 3, -1, true);
                        bw1Var.v2 = x4;
                        x4.v0 = 0.0f;
                        x4.w0 = ol.M(56.0f) / 2.0f;
                        bw1Var.v2.u(pf6.M0(2131745562, null));
                    }
                    bw1Var.v2.y(sendButton, true);
                    bw1Var.w2 = true;
                    return;
                }
                return;
            case 15:
                bw1Var.N9 = false;
                bw1Var.D7(true);
                return;
            case 16:
                bw1Var.I7 = null;
                r rVar = bw1Var.q3;
                if (rVar != null) {
                    uu5 cameraContainer = rVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(bw1Var.q3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(bw1Var.q3.getPaint(), fo.b, 0), ObjectAnimator.ofFloat(bw1Var.q3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new ar1(bw1Var, (byte) 0));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (bw1Var.getParentActivity() != null && bw1Var.fragmentView != null && bw1Var.a0 != null && bw1Var.eb == null && bw1Var.getMessagesController().M1(bw1Var.a()) <= 0 && (sendButton2 = bw1Var.a0.getSendButton()) != null && bw1Var.a0.getEditField() != null && bw1Var.a0.getEditField().getText().length() != 0) {
                    boolean z4 = mka.a;
                    SharedPreferences.Editor edit2 = zg7.e1().edit();
                    mka.L = System.currentTimeMillis();
                    int i6 = mka.K + 1;
                    mka.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", mka.L);
                    edit2.apply();
                    if (bw1Var.x2 == null) {
                        fk5 x42 = bw1Var.x4(280.0f, 3, -1, true);
                        bw1Var.x2 = x42;
                        x42.v0 = 0.0f;
                        x42.u(pf6.M0(2131745564, null));
                    }
                    bw1Var.x2.y(sendButton2, true);
                    bw1Var.y2 = true;
                    return;
                }
                return;
            case 18:
                ArrayList arrayList4 = bw1Var.M6;
                bw1Var.Ac = System.currentTimeMillis();
                if (bw1Var.A0 != null && bw1Var.D0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < bw1Var.A0.getChildCount(); i9++) {
                        View childAt2 = bw1Var.A0.getChildAt(i9);
                        if (childAt2 instanceof ld2) {
                            ld2 ld2Var2 = (ld2) childAt2;
                            if (ld2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < ld2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int e1 = ((t87) ld2Var2.getCurrentMessagesGroup().d.get(i10)).e1();
                                    i7 = Math.min(i7, e1);
                                    i8 = Math.max(i8, e1);
                                }
                            } else if (ld2Var2.getMessageObject() != null) {
                                int e12 = ld2Var2.getMessageObject().e1();
                                i7 = Math.min(i7, e12);
                                i8 = Math.max(i8, e12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            t87 t87Var = (t87) arrayList4.get(i11);
                            o87 o87Var = (o87) bw1Var.P6.f(t87Var.c1());
                            if (o87Var != null) {
                                ArrayList arrayList6 = o87Var.d;
                                if (!arrayList5.contains(Long.valueOf(o87Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        t87 t87Var2 = (t87) arrayList6.get(i12);
                                        if (t87Var2 != null) {
                                            int e13 = t87Var2.e1();
                                            zac zacVar = bw1Var.getMessagesController().j4;
                                            if (e13 >= i7 - 7 && e13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            zacVar.g(t87Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(o87Var.a));
                                }
                            } else {
                                int e14 = t87Var.e1();
                                zac zacVar2 = bw1Var.getMessagesController().j4;
                                if (e14 >= i7 - 7 && e14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                zacVar2.g(t87Var, z, false);
                            }
                        }
                    }
                }
                if (bw1Var.Z4 > 0 && bw1Var.X4 != null) {
                    bw1Var.getMessagesController().j4.g((t87) bw1Var.X4.get(Integer.valueOf(bw1Var.Z4)), true, false);
                }
                bw1Var.Ed();
                return;
            case 19:
                bw1Var.B7();
                bw1Var.gd(0, true);
                return;
            case 20:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 21:
                bw1Var.ha();
                return;
            case 22:
                ns1 ns1Var2 = bw1Var.a0;
                if (ns1Var2 != null) {
                    ns1Var2.R0(true);
                    return;
                }
                return;
            case 23:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 24:
                bw1Var.w9();
                return;
            case 25:
                bw1Var.y6(false, true, 0.0f);
                return;
            case 26:
                ol.C2(bw1Var.a1);
                return;
            case 27:
                bw1Var.Pa = null;
                bw1Var.Oa = -1;
                View view = bw1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 28:
                bw1Var.z9();
                return;
            default:
                bw1Var.y1.d(true);
                return;
        }
    }
}
