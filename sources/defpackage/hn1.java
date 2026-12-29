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
public final class hn1 implements Runnable {
    public final byte a;
    public final yv1 b;

    public hn1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void run() {
        ts1 ts1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        czb czbVar = null;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                if (yv1Var.getUserConfig().p()) {
                    yv1Var.Wc = null;
                    yv1Var.Ud(true);
                    v41.b0(yv1Var).c(fj6.M0(2131754481, null)).j();
                    yv1Var.getMessagesController().o0(true);
                    return;
                }
                yv1Var.showDialog(new dv8((e) yv1Var, 3, true));
                return;
            case 1:
                yv1Var.e0.u1();
                return;
            case 2:
                ArrayList arrayList = yv1Var.R6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((dc7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                yv1Var.I6 = 0;
                yv1Var.getMessagesController().z3(yv1Var.q6, yv1Var.b());
                yv1Var.J6 = true;
                yv1Var.Dc(false);
                m8 m8Var = yv1Var.p9;
                if (m8Var != null) {
                    m8Var.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = yv1Var.R6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((dc7) arrayList2.get(i2)).x5();
                }
                yv1Var.E1 = 0;
                yv1Var.Ed(true);
                yv1Var.getMessagesController().E3(yv1Var.q6, yv1Var.b());
                m8 m8Var2 = yv1Var.p9;
                if (m8Var2 != null) {
                    m8Var2.dismiss();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList3 = yv1Var.R6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((dc7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                yv1Var.F1 = 0;
                yv1Var.Dd(true);
                yv1Var.getMessagesController().D3(yv1Var.q6, yv1Var.b());
                m8 m8Var3 = yv1Var.p9;
                if (m8Var3 != null) {
                    m8Var3.dismiss();
                    return;
                }
                return;
            case 5:
                yv1Var.l5();
                return;
            case 6:
                ws1 ws1Var = yv1Var.Q8;
                if (ws1Var != null && ws1Var.getParent() != null) {
                    yv1Var.E0.n1();
                    yv1Var.S8.setDrawingReady(false);
                    yv1Var.Q8.setTag(null);
                    yv1Var.q1.removeView(yv1Var.Q8);
                    return;
                }
                return;
            case 7:
                yv1Var.W4(false, false, false);
                return;
            case 8:
                yv1Var.W4(false, true, false);
                return;
            case 9:
                yv1Var.W4(true, false, false);
                return;
            case 10:
                yv1Var.resumeDelayedFragmentAnimation();
                qq1 qq1Var = yv1Var.Fa;
                nm.r(qq1Var);
                qq1Var.run();
                yv1Var.getNotificationCenter().o();
                return;
            case 11:
                int childCount = yv1Var.E0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = yv1Var.E0.getChildAt(i4);
                    if (childAt instanceof pd2) {
                        pd2 pd2Var = (pd2) childAt;
                        if (pd2Var.getMessageObject().D == 4) {
                            pd2Var.P1();
                        }
                    }
                }
                return;
            case 12:
                l2d l2dVar = yv1Var.z8;
                if (l2dVar != null) {
                    czbVar = l2dVar.theme;
                }
                yv1Var.Tb(czbVar);
                return;
            case 13:
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null && (ts1Var = yv1Var.e0) != null && (sendButton = ts1Var.getSendButton()) != null && yv1Var.e0.getEditField() != null && yv1Var.e0.getEditField().getText().length() >= 5) {
                    boolean z3 = apa.a;
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    apa.J = System.currentTimeMillis();
                    int i5 = apa.I + 1;
                    apa.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", apa.J);
                    edit.apply();
                    if (yv1Var.z2 == null) {
                        an5 D4 = yv1Var.D4(280.0f, 3, -1, true);
                        yv1Var.z2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = nm.M(56.0f) / 2.0f;
                        yv1Var.z2.v(fj6.M0(2131745376, null));
                    }
                    yv1Var.z2.A(sendButton, true);
                    yv1Var.A2 = true;
                    return;
                }
                return;
            case 14:
                yv1Var.V4 = null;
                yv1Var.W7();
                yv1Var.Y7();
                return;
            case 15:
                yv1Var.U9 = false;
                yv1Var.M7(true);
                return;
            case 16:
                if (yv1Var.getParentActivity() != null && yv1Var.fragmentView != null && yv1Var.e0 != null && yv1Var.ob == null && yv1Var.getMessagesController().Q1(yv1Var.a()) <= 0 && (sendButton2 = yv1Var.e0.getSendButton()) != null && yv1Var.e0.getEditField() != null && yv1Var.e0.getEditField().getText().length() != 0) {
                    boolean z4 = apa.a;
                    SharedPreferences.Editor edit2 = mk7.g1().edit();
                    apa.L = System.currentTimeMillis();
                    int i6 = apa.K + 1;
                    apa.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", apa.L);
                    edit2.apply();
                    if (yv1Var.B2 == null) {
                        an5 D42 = yv1Var.D4(280.0f, 3, -1, true);
                        yv1Var.B2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(fj6.M0(2131745378, null));
                    }
                    yv1Var.B2.A(sendButton2, true);
                    yv1Var.C2 = true;
                    return;
                }
                return;
            case 17:
                yv1Var.N7 = null;
                s sVar = yv1Var.u3;
                if (sVar != null) {
                    ay5 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(yv1Var.u3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(yv1Var.u3.getPaint(), fp.b, 0), ObjectAnimator.ofFloat(yv1Var.u3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new pq1(yv1Var, (byte) 1));
                    animatorSet.start();
                    return;
                }
                return;
            case 18:
                if (yv1Var.Fb) {
                    yv1Var.Fb = false;
                    if (yv1Var.I0 != null && !yv1Var.isFinishing()) {
                        yv1Var.hd(true);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ArrayList arrayList4 = yv1Var.R6;
                yv1Var.Rc = System.currentTimeMillis();
                if (yv1Var.E0 != null && yv1Var.H0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < yv1Var.E0.getChildCount(); i9++) {
                        View childAt2 = yv1Var.E0.getChildAt(i9);
                        if (childAt2 instanceof pd2) {
                            pd2 pd2Var2 = (pd2) childAt2;
                            if (pd2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < pd2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int j1 = ((dc7) pd2Var2.getCurrentMessagesGroup().d.get(i10)).j1();
                                    i7 = Math.min(i7, j1);
                                    i8 = Math.max(i8, j1);
                                }
                            } else if (pd2Var2.getMessageObject() != null) {
                                int j12 = pd2Var2.getMessageObject().j1();
                                i7 = Math.min(i7, j12);
                                i8 = Math.max(i8, j12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            dc7 dc7Var = (dc7) arrayList4.get(i11);
                            xb7 xb7Var = (xb7) yv1Var.U6.f(dc7Var.h1());
                            if (xb7Var != null) {
                                ArrayList arrayList6 = xb7Var.d;
                                if (!arrayList5.contains(Long.valueOf(xb7Var.a))) {
                                    for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                                        dc7 dc7Var2 = (dc7) arrayList6.get(i12);
                                        if (dc7Var2 != null) {
                                            int j13 = dc7Var2.j1();
                                            x3f x3fVar = yv1Var.getMessagesController().o4;
                                            if (j13 >= i7 - 7 && j13 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            x3fVar.j(dc7Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(xb7Var.a));
                                }
                            } else {
                                int j14 = dc7Var.j1();
                                x3f x3fVar2 = yv1Var.getMessagesController().o4;
                                if (j14 >= i7 - 7 && j14 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                x3fVar2.j(dc7Var, z, false);
                            }
                        }
                    }
                }
                if (yv1Var.e5 > 0 && yv1Var.c5 != null) {
                    yv1Var.getMessagesController().o4.j((dc7) yv1Var.c5.get(Integer.valueOf(yv1Var.e5)), true, false);
                }
                yv1Var.Zd();
                return;
            case 20:
                nm.F2(yv1Var.c1);
                return;
            case 21:
                yv1Var.K7();
                yv1Var.Bd(0, true);
                return;
            case 22:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 23:
                yv1Var.sa();
                return;
            case 24:
                ts1 ts1Var2 = yv1Var.e0;
                if (ts1Var2 != null) {
                    ts1Var2.U0(true);
                    return;
                }
                return;
            case 25:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 26:
                yv1Var.H9();
                return;
            case 27:
                yv1Var.F6(false, true, 0.0f);
                return;
            case 28:
                yv1Var.finishFragment();
                return;
            default:
                nm.F2(yv1Var.e1);
                return;
        }
    }
}
