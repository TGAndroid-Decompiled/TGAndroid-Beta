package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;
public final class rg7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public rg7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        kf8 kf8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        zqc zqcVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((co1) this.c).a(this.b);
                return;
            case 1:
                int i5 = this.b;
                qo7 qo7Var = (qo7) ((bo0) this.c).c;
                qo7Var.w0(i5, true);
                if (i5 == 0) {
                    qo7Var.v0();
                    return;
                }
                return;
            case 2:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i6 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i6);
                return;
            case 3:
                ((ws7) this.c).a(Integer.valueOf(this.b));
                return;
            case 4:
                ((tv7) this.c).G0(this.b);
                return;
            case 5:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aec.h(i7).n);
                ((qm5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i9 = i8 + 1;
                if (i9 < 6 && (kf8Var = photoViewer.f0) != null) {
                    kf8Var.invalidate();
                    hm.d3(new rg7(photoViewer, i9, (byte) 6), 100L);
                    return;
                }
                return;
            case 7:
                zf8 zf8Var = (zf8) this.c;
                int i10 = this.b;
                xe8 xe8Var = zf8Var.a;
                TextView textView = xe8Var.e;
                tb tbVar = xe8Var.h;
                RadialProgressView radialProgressView = xe8Var.n;
                TextView textView2 = xe8Var.d;
                textView.setVisibility(8);
                xe8Var.f.setVisibility(8);
                LinearLayout linearLayout = xe8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new yf8(zf8Var, (byte) 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new yf8(zf8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(nd6.M0(2131742430, null));
                                return;
                            }
                        }
                        textView2.setText(nd6.M0(2131742431, null));
                        textView.setText(nd6.M0(2131742429, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new b97(zf8Var, (byte) 19));
                        return;
                    }
                    textView2.setText(nd6.M0(2131742433, null));
                    return;
                }
                textView2.setText(nd6.M0(2131742432, null));
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.e7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131746342, null);
                alertDialog$Builder.a.U = nd6.M0(2131746343, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new wh(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 9:
                ku8 ku8Var = (ku8) this.c;
                int i12 = this.b;
                ku8Var.h.e.getNotificationCenter().n(ku8Var.h.e, 108);
                ProfileActivity profileActivity2 = ku8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    m11.u(ku8Var.getContext(), ku8Var.h.e.getMessagesController().m4.w2.f);
                } else {
                    ye7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                ku8Var.h.e.getNotificationCenter().b(ku8Var.h.e, 108);
                ku8Var.h.e.c4(false, false);
                return;
            case 10:
                d09 d09Var = (d09) this.c;
                int i13 = this.b;
                hm.t1(d09Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = d09Var.a;
                    if (i4 < editTextBoldCursorArr.length) {
                        if (i4 != 0 && ((i13 != 3 || i4 != 4) && ((i13 != 2 || (i4 != 4 && i4 != 1)) && (i13 != 1 || (i4 != 1 && i4 != 2 && i4 != 3))))) {
                            editTextBoldCursorArr[i4].setText((CharSequence) null);
                        }
                        i4++;
                    } else {
                        return;
                    }
                }
                break;
            case 11:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 12:
                p49 p49Var = (p49) this.c;
                int i14 = this.b;
                p49Var.W0 = false;
                if (p49Var.X0) {
                    p49Var.x(true);
                    return;
                }
                p49Var.b1 = i14;
                p49Var.D();
                p49Var.s();
                return;
            case 13:
                int i15 = this.b;
                n86 n86Var = ((x79) this.c).e;
                try {
                    if (n86Var.getLayout().getLineForOffset(i15) == 0) {
                        n86Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 14:
                uh9 uh9Var = (uh9) this.c;
                int i16 = this.b;
                xh9 xh9Var = uh9Var.f;
                if (uh9Var.c && xh9Var.F != null && xh9Var.a != null) {
                    uh9Var.d = true;
                    uh9Var.a.n(false);
                    try {
                        uh9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    vh9 vh9Var = xh9Var.F;
                    ml0 ml0Var = xh9Var.a;
                    hl9 hl9Var = ((zk9) vh9Var).a;
                    hl9Var.m3(false);
                    hl9Var.p3.R(new el9(hl9Var, ml0Var, i16), uh9Var);
                    return;
                }
                return;
            case 15:
                int i17 = this.b;
                br9 br9Var = ((rq9) this.c).N;
                if (br9Var != null && br9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    br9Var.s = i;
                    br9Var.v();
                    return;
                }
                return;
            case 16:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        op7.e().k(296, 1, nd6.M0(2131743456, null));
                    } else if (i18 == 2) {
                        op7.f(k5Var.a).k(315, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                qda qdaVar = sessionsActivity.a;
                if (qdaVar != null) {
                    qdaVar.f();
                    return;
                }
                return;
            case 18:
                ConnectionsManager.getInstance(((e0b) this.c).a).cancelRequest(this.b, true);
                return;
            case 19:
                op7.f(this.b).k(217, Boolean.FALSE);
                ((h6b) this.c).i();
                return;
            case 20:
                z8b z8bVar = (z8b) this.c;
                int i19 = this.b;
                ArrayList arrayList3 = z8bVar.g;
                z8bVar.u(arrayList3);
                j01 j01Var = z8bVar.J;
                Collections.sort(arrayList3, j01Var);
                ArrayList arrayList4 = z8bVar.h;
                z8bVar.u(arrayList4);
                Collections.sort(arrayList4, j01Var);
                op7.f(i19).k(328, new Object[0]);
                return;
            case 21:
                seb sebVar = (seb) this.c;
                int i20 = this.b;
                int i21 = sebVar.c;
                sebVar.k();
                sebVar.Y1 = false;
                zab zabVar = sebVar.L1;
                File file = zabVar.O0;
                if (file != null) {
                    file.delete();
                    zabVar = sebVar.L1;
                    zabVar.O0 = null;
                }
                sebVar.W(zabVar, true);
                CharSequence[] charSequenceArr = {sebVar.d1.getText()};
                if (ye7.t1(i21).m5()) {
                    arrayList = iu6.d0(i21).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {sebVar.L1.C0};
                if (ye7.t1(i21).m5()) {
                    arrayList2 = iu6.d0(i21).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                zab zabVar2 = sebVar.L1;
                if (TextUtils.equals(zabVar2.C0, charSequenceArr[0]) && iu6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                zabVar2.k = z;
                sebVar.L1.C0 = new SpannableString(sebVar.d1.getText());
                sebVar.y();
                sebVar.x();
                zab zabVar3 = sebVar.L1;
                if (zabVar3 != null && zabVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                sebVar.P1 = i2;
                sebVar.L1 = (zab) sebVar.I1.get(i20);
                sebVar.N(0, 1);
                sebVar.M(0, 1);
                sebVar.e1.b.g3.O(false);
                sebVar.d1.setText(sebVar.L1.C0);
                return;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 23:
                c7c c7cVar = (c7c) this.c;
                int i22 = this.b;
                c7cVar.a1();
                c7cVar.b2 = i22;
                s6c.P0(c7cVar.a2);
                c7cVar.b1();
                return;
            case 24:
                Utilities.u(this.b + 1, (rfc[]) this.c);
                return;
            case 25:
                ((wlc) this.c).w.A0(this.b);
                return;
            case 26:
                pnc pncVar = (pnc) this.c;
                int i23 = this.b;
                pncVar.G.setSignalBarCount(i23);
                zpc zpcVar = pncVar.w;
                if (i23 <= 1) {
                    if (zpcVar.W != 3) {
                        zpcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(zpcVar.I, 255);
                        zpcVar.P = ofInt;
                        ofInt.addUpdateListener(new xpc(zpcVar, (byte) 2));
                        zpcVar.P.setDuration(500L);
                        zpcVar.P.start();
                    }
                    pncVar.G.c(true);
                    return;
                }
                if (zpcVar.W != 2) {
                    zpcVar.W = 2;
                    zpcVar.c();
                    ValueAnimator valueAnimator = zpcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        zpcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(zpcVar.I, 0);
                    zpcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new xpc(zpcVar, (byte) 0));
                    zpcVar.P.setDuration(500L);
                    zpcVar.P.start();
                }
                pncVar.G.c(false);
                return;
            case 27:
                zqc zqcVar2 = (zqc) this.c;
                int i24 = this.b;
                wqc wqcVar = zqcVar2.a;
                if (zqcVar2.q0) {
                    if (i24 == 0) {
                        String trim = wqcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = wqcVar.b;
                            wqcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i25 = ChatActivityEnterView.f8;
                            chatActivityEnterView.R2(trim, null);
                            return;
                        }
                        return;
                    } else if (i24 == 1) {
                        String trim2 = wqcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = wqcVar.b;
                            wqcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i26 = ChatActivityEnterView.f8;
                            chatActivityEnterView2.R2(trim2, new ow1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i24 == 3) {
                        if (wqcVar.c == 3 && wqcVar.h != null && wqcVar.H != null) {
                            Log.d("VoiceLive", "review: back to the text before the style");
                            wqcVar.n = wqcVar.H;
                            wqcVar.H = null;
                            wqcVar.h.setStyleIcon(null);
                            wqcVar.h.setStyleLabel(null);
                            wqcVar.h.r(wqcVar.n);
                            return;
                        }
                        return;
                    } else if (i24 == 4) {
                        if (wqcVar.h != null && wqcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(nd6.M0(2131744958, null));
                            boolean y = DictationAsr.y();
                            if (y) {
                                i3 = 0;
                            }
                            int i27 = i3;
                            for (int i28 = 0; i28 < I.length; i28++) {
                                arrayList5.add(io3.t(I[i28]));
                                if (!y && i27 < 0 && DictationAsr.A(I[i28])) {
                                    i27 = i28 + 1;
                                }
                            }
                            rqc rqcVar = new rqc(wqcVar, I, (byte) 1);
                            c cVar3 = wqcVar.b;
                            zqc zqcVar3 = wqcVar.h;
                            ArrayList x = wqc.x(I, y, rqcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(zqcVar3.R);
                                if (!rectF2.isEmpty()) {
                                    xqc xqcVar = new xqc(zqcVar3, zqcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + zqcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + zqcVar3.getTop());
                                    xqcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(xqcVar, layoutParams);
                                    xqcVar.post(new ru(cVar3, xqcVar, new p15(zqcVar3), arrayList5, x, i27, rqcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i24 == 5) {
                        c cVar4 = wqcVar.b;
                        if (wqcVar.c == 2) {
                            cVar4.e();
                            zv1 zv1Var = cVar4.a.E3;
                            if (zv1Var != null) {
                                zv1Var.presentFragment(new rra());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = zqcVar2.g1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = zqcVar2.k1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!wqcVar.n.trim().isEmpty() && (zqcVar = wqcVar.h) != null) {
                            c cVar5 = wqcVar.b;
                            qqc qqcVar = new qqc(wqcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                zqcVar.l(rectF4);
                                xqc xqcVar2 = new xqc(zqcVar, zqcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + zqcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + zqcVar.getTop());
                                xqcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(xqcVar2, layoutParams2);
                                xqcVar2.post(new pc7(cVar5, xqcVar2, new tp9(zqcVar, (byte) 19), qqcVar, zqcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 28:
                auc aucVar = (auc) this.c;
                int i29 = this.b;
                hm.c3(new qsc(aucVar, i29, auc.k(aucVar.R, i29), (byte) 2));
                return;
            default:
                evc evcVar = (evc) this.c;
                int i30 = this.b;
                if (evcVar.r && !evcVar.y && i30 == evcVar.l0) {
                    evcVar.postDelayed(evcVar.m0, 500L);
                    return;
                }
                return;
        }
    }

    public rg7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
