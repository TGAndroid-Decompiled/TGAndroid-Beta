package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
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
public final class oi7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public oi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        di8 di8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        ztc ztcVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((sa) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((fo1) this.c).a(this.b);
                return;
            case 2:
                int i5 = this.b;
                xq7 xq7Var = (xq7) ((zn0) this.c).c;
                xq7Var.S0(i5, true);
                if (i5 == 0) {
                    xq7Var.R0();
                    return;
                }
                return;
            case 3:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i6 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i6);
                return;
            case 4:
                ((pv7) this.c).a(Integer.valueOf(this.b));
                return;
            case 5:
                ((my7) this.c).A0(this.b);
                return;
            case 6:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ygc.h(i7).n);
                ((so5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i9 = i8 + 1;
                if (i9 < 6 && (di8Var = photoViewer.f0) != null) {
                    di8Var.invalidate();
                    pl.f3(new oi7(photoViewer, i9, (byte) 7), 100L);
                    return;
                }
                return;
            case 8:
                si8 si8Var = (si8) this.c;
                int i10 = this.b;
                qh8 qh8Var = si8Var.a;
                TextView textView = qh8Var.e;
                tb tbVar = qh8Var.h;
                RadialProgressView radialProgressView = qh8Var.n;
                TextView textView2 = qh8Var.d;
                textView.setVisibility(8);
                qh8Var.f.setVisibility(8);
                LinearLayout linearLayout = qh8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new ri8(si8Var, (byte) 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new ri8(si8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(qf6.M0(2131742373, null));
                                return;
                            }
                        }
                        textView2.setText(qf6.M0(2131742374, null));
                        textView.setText(qf6.M0(2131742372, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new ov7(si8Var, (byte) 17));
                        return;
                    }
                    textView2.setText(qf6.M0(2131742376, null));
                    return;
                }
                textView2.setText(qf6.M0(2131742375, null));
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.a7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131746361, null);
                alertDialog$Builder.a.U = qf6.M0(2131746362, null);
                alertDialog$Builder.j(qf6.M0(2131751555, null), new eh(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                fx8 fx8Var = (fx8) this.c;
                int i12 = this.b;
                fx8Var.h.e.getNotificationCenter().n(fx8Var.h.e, 108);
                ProfileActivity profileActivity2 = fx8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    l11.u(fx8Var.getContext(), fx8Var.h.e.getMessagesController().n4.y2.f);
                } else {
                    ah7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                fx8Var.h.e.getNotificationCenter().b(fx8Var.h.e, 108);
                fx8Var.h.e.Z3(false, false);
                return;
            case 11:
                z29 z29Var = (z29) this.c;
                int i13 = this.b;
                pl.v1(z29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = z29Var.a;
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
            case 12:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 13:
                k79 k79Var = (k79) this.c;
                int i14 = this.b;
                k79Var.W0 = false;
                if (k79Var.X0) {
                    k79Var.y(true);
                    return;
                }
                k79Var.b1 = i14;
                k79Var.E();
                k79Var.t();
                return;
            case 14:
                int i15 = this.b;
                oa6 oa6Var = ((sa9) this.c).e;
                try {
                    if (oa6Var.getLayout().getLineForOffset(i15) == 0) {
                        oa6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 15:
                nk9 nk9Var = (nk9) this.c;
                int i16 = this.b;
                qk9 qk9Var = nk9Var.f;
                if (nk9Var.c && qk9Var.F != null && qk9Var.a != null) {
                    nk9Var.d = true;
                    nk9Var.a.m(false);
                    try {
                        nk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ok9 ok9Var = qk9Var.F;
                    kl0 kl0Var = qk9Var.a;
                    xn9 xn9Var = ((pn9) ok9Var).a;
                    xn9Var.r3(false);
                    xn9Var.p3.U(new un9(xn9Var, kl0Var, i16), nk9Var);
                    return;
                }
                return;
            case 16:
                int i17 = this.b;
                tt9 tt9Var = ((jt9) this.c).N;
                if (tt9Var != null && tt9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    tt9Var.s = i;
                    tt9Var.v();
                    return;
                }
                return;
            case 17:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        es7.e().k(296, 1, qf6.M0(2131743472, null));
                    } else if (i18 == 2) {
                        es7.f(k5Var.a).k(315, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 18:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                kga kgaVar = sessionsActivity.a;
                if (kgaVar != null) {
                    kgaVar.f();
                    return;
                }
                return;
            case 19:
                oua ouaVar = (oua) this.c;
                int i19 = this.b;
                wa waVar = ouaVar.a;
                if (waVar != null) {
                    waVar.j1(new eh(ouaVar, i19, (byte) 20));
                    return;
                }
                return;
            case 20:
                ConnectionsManager.getInstance(((c3b) this.c).a).cancelRequest(this.b, true);
                return;
            case 21:
                es7.f(this.b).k(217, Boolean.FALSE);
                ((f9b) this.c).i();
                return;
            case 22:
                xbb xbbVar = (xbb) this.c;
                int i20 = this.b;
                ArrayList arrayList3 = xbbVar.g;
                xbbVar.u(arrayList3);
                i01 i01Var = xbbVar.J;
                Collections.sort(arrayList3, i01Var);
                ArrayList arrayList4 = xbbVar.h;
                xbbVar.u(arrayList4);
                Collections.sort(arrayList4, i01Var);
                es7.f(i20).k(328, new Object[0]);
                return;
            case 23:
                ohb ohbVar = (ohb) this.c;
                int i21 = this.b;
                int i22 = ohbVar.c;
                ohbVar.k();
                ohbVar.Y1 = false;
                wdb wdbVar = ohbVar.L1;
                File file = wdbVar.O0;
                if (file != null) {
                    file.delete();
                    wdbVar = ohbVar.L1;
                    wdbVar.O0 = null;
                }
                ohbVar.W(wdbVar, true);
                CharSequence[] charSequenceArr = {ohbVar.d1.getText()};
                if (ah7.s1(i22).m5()) {
                    arrayList = iw6.d0(i22).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {ohbVar.L1.C0};
                if (ah7.s1(i22).m5()) {
                    arrayList2 = iw6.d0(i22).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                wdb wdbVar2 = ohbVar.L1;
                if (TextUtils.equals(wdbVar2.C0, charSequenceArr[0]) && iw6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                wdbVar2.k = z;
                ohbVar.L1.C0 = new SpannableString(ohbVar.d1.getText());
                ohbVar.y();
                ohbVar.x();
                wdb wdbVar3 = ohbVar.L1;
                if (wdbVar3 != null && wdbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                ohbVar.P1 = i2;
                ohbVar.L1 = (wdb) ohbVar.I1.get(i21);
                ohbVar.N(0, 1);
                ohbVar.M(0, 1);
                ohbVar.e1.b.g3.O(false);
                ohbVar.d1.setText(ohbVar.L1.C0);
                return;
            case 24:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 25:
                z9c z9cVar = (z9c) this.c;
                int i23 = this.b;
                z9cVar.U0();
                z9cVar.X1 = i23;
                p9c.J0(z9cVar.W1);
                z9cVar.V0();
                return;
            case 26:
                Utilities.u(this.b + 1, (qic[]) this.c);
                return;
            case 27:
                ((voc) this.c).w.C0(this.b);
                return;
            case 28:
                qqc qqcVar = (qqc) this.c;
                int i24 = this.b;
                qqcVar.G.setSignalBarCount(i24);
                zsc zscVar = qqcVar.w;
                if (i24 <= 1) {
                    if (zscVar.W != 3) {
                        zscVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(zscVar.I, 255);
                        zscVar.P = ofInt;
                        ofInt.addUpdateListener(new xsc(zscVar, (byte) 2));
                        zscVar.P.setDuration(500L);
                        zscVar.P.start();
                    }
                    qqcVar.G.c(true);
                    return;
                }
                if (zscVar.W != 2) {
                    zscVar.W = 2;
                    zscVar.c();
                    ValueAnimator valueAnimator = zscVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        zscVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(zscVar.I, 0);
                    zscVar.P = ofInt2;
                    ofInt2.addUpdateListener(new xsc(zscVar, (byte) 0));
                    zscVar.P.setDuration(500L);
                    zscVar.P.start();
                }
                qqcVar.G.c(false);
                return;
            default:
                ztc ztcVar2 = (ztc) this.c;
                int i25 = this.b;
                wtc wtcVar = ztcVar2.a;
                if (ztcVar2.s0) {
                    if (i25 == 0) {
                        String trim = wtcVar.n.trim();
                        if (!trim.isEmpty()) {
                            ve4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = wtcVar.b;
                            wtcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i26 = ChatActivityEnterView.Y7;
                            chatActivityEnterView.L2(trim, null);
                            return;
                        }
                        return;
                    } else if (i25 == 1) {
                        String trim2 = wtcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            ve4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = wtcVar.b;
                            wtcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i27 = ChatActivityEnterView.Y7;
                            chatActivityEnterView2.L2(trim2, new pw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i25 == 3) {
                        if (wtcVar.c == 3 && wtcVar.h != null && wtcVar.H != null) {
                            ve4.b("VoiceLive: review: back to the text before the style");
                            wtcVar.n = wtcVar.H;
                            wtcVar.H = null;
                            wtcVar.h.setStyleIcon(null);
                            wtcVar.h.setStyleLabel(null);
                            wtcVar.h.r(wtcVar.n);
                            return;
                        }
                        return;
                    } else if (i25 == 4) {
                        if (wtcVar.h != null && wtcVar.c == 2) {
                            String[] M = DictationAsr.M();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(qf6.M0(2131744975, null));
                            boolean y = DictationAsr.y();
                            if (y) {
                                i3 = 0;
                            }
                            int i28 = i3;
                            for (int i29 = 0; i29 < M.length; i29++) {
                                arrayList5.add(dp3.t(M[i29]));
                                if (!y && i28 < 0 && DictationAsr.C(M[i29])) {
                                    i28 = i29 + 1;
                                }
                            }
                            rtc rtcVar = new rtc(wtcVar, M, (byte) 1);
                            c cVar3 = wtcVar.b;
                            ztc ztcVar3 = wtcVar.h;
                            ArrayList w = wtc.w(M, y, rtcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(ztcVar3.T);
                                if (!rectF2.isEmpty()) {
                                    xtc xtcVar = new xtc(ztcVar3, ztcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + ztcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + ztcVar3.getTop());
                                    xtcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(xtcVar, layoutParams);
                                    xtcVar.post(new eu(cVar3, xtcVar, new vu2(ztcVar3), arrayList5, w, i28, rtcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i25 == 5) {
                        c cVar4 = wtcVar.b;
                        if (wtcVar.c == 2) {
                            cVar4.e();
                            cw1 cw1Var = cVar4.a.E3;
                            if (cw1Var != null) {
                                cw1Var.presentFragment(new oua());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = ztcVar2.i1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = ztcVar2.m1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!wtcVar.n.trim().isEmpty() && (ztcVar = wtcVar.h) != null) {
                            c cVar5 = wtcVar.b;
                            qtc qtcVar = new qtc(wtcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                ztcVar.l(rectF4);
                                xtc xtcVar2 = new xtc(ztcVar, ztcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + ztcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + ztcVar.getTop());
                                xtcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(xtcVar2, layoutParams2);
                                xtcVar2.post(new pe7(cVar5, xtcVar2, new ls9(ztcVar, (byte) 18), qtcVar, ztcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    public oi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
