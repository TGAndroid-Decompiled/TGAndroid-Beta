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
public final class mi7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public mi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        ci8 ci8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        ytc ytcVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((sa) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((do1) this.c).a(this.b);
                return;
            case 2:
                int i5 = this.b;
                wq7 wq7Var = (wq7) ((yn0) this.c).c;
                wq7Var.S0(i5, true);
                if (i5 == 0) {
                    wq7Var.R0();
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
                ((ov7) this.c).a(Integer.valueOf(this.b));
                return;
            case 5:
                ((ly7) this.c).A0(this.b);
                return;
            case 6:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", xgc.h(i7).n);
                ((qo5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i9 = i8 + 1;
                if (i9 < 6 && (ci8Var = photoViewer.f0) != null) {
                    ci8Var.invalidate();
                    ol.e3(new mi7(photoViewer, i9, (byte) 7), 100L);
                    return;
                }
                return;
            case 8:
                ri8 ri8Var = (ri8) this.c;
                int i10 = this.b;
                ph8 ph8Var = ri8Var.a;
                TextView textView = ph8Var.e;
                tb tbVar = ph8Var.h;
                RadialProgressView radialProgressView = ph8Var.n;
                TextView textView2 = ph8Var.d;
                textView.setVisibility(8);
                ph8Var.f.setVisibility(8);
                LinearLayout linearLayout = ph8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new qi8(ri8Var, (byte) 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new qi8(ri8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(of6.M0(2131742375, null));
                                return;
                            }
                        }
                        textView2.setText(of6.M0(2131742376, null));
                        textView.setText(of6.M0(2131742374, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new nv7(ri8Var, (byte) 17));
                        return;
                    }
                    textView2.setText(of6.M0(2131742378, null));
                    return;
                }
                textView2.setText(of6.M0(2131742377, null));
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = of6.M0(2131746361, null);
                alertDialog$Builder.a.U = of6.M0(2131746362, null);
                alertDialog$Builder.j(of6.M0(2131751555, null), new dh(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                ex8 ex8Var = (ex8) this.c;
                int i12 = this.b;
                ex8Var.h.e.getNotificationCenter().n(ex8Var.h.e, 108);
                ProfileActivity profileActivity2 = ex8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().u4(0L, "PREMIUM_GRACE");
                    k11.u(ex8Var.getContext(), ex8Var.h.e.getMessagesController().l4.y2.f);
                } else {
                    yg7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.u4(0L, str);
                }
                ex8Var.h.e.getNotificationCenter().b(ex8Var.h.e, 108);
                ex8Var.h.e.Z3(false, false);
                return;
            case 11:
                y29 y29Var = (y29) this.c;
                int i13 = this.b;
                ol.u1(y29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = y29Var.a;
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
                j79 j79Var = (j79) this.c;
                int i14 = this.b;
                j79Var.W0 = false;
                if (j79Var.X0) {
                    j79Var.y(true);
                    return;
                }
                j79Var.b1 = i14;
                j79Var.E();
                j79Var.t();
                return;
            case 14:
                int i15 = this.b;
                ma6 ma6Var = ((qa9) this.c).e;
                try {
                    if (ma6Var.getLayout().getLineForOffset(i15) == 0) {
                        ma6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 15:
                mk9 mk9Var = (mk9) this.c;
                int i16 = this.b;
                pk9 pk9Var = mk9Var.f;
                if (mk9Var.c && pk9Var.F != null && pk9Var.a != null) {
                    mk9Var.d = true;
                    mk9Var.a.m(false);
                    try {
                        mk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    nk9 nk9Var = pk9Var.F;
                    jl0 jl0Var = pk9Var.a;
                    xn9 xn9Var = ((pn9) nk9Var).a;
                    xn9Var.r3(false);
                    xn9Var.p3.U(new un9(xn9Var, jl0Var, i16), mk9Var);
                    return;
                }
                return;
            case 16:
                int i17 = this.b;
                st9 st9Var = ((it9) this.c).N;
                if (st9Var != null && st9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    st9Var.s = i;
                    st9Var.v();
                    return;
                }
                return;
            case 17:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        ds7.e().k(296, 1, of6.M0(2131743474, null));
                    } else if (i18 == 2) {
                        ds7.f(k5Var.a).k(315, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 18:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                jga jgaVar = sessionsActivity.a;
                if (jgaVar != null) {
                    jgaVar.f();
                    return;
                }
                return;
            case 19:
                nua nuaVar = (nua) this.c;
                int i19 = this.b;
                wa waVar = nuaVar.a;
                if (waVar != null) {
                    waVar.j1(new dh(nuaVar, i19, (byte) 20));
                    return;
                }
                return;
            case 20:
                ConnectionsManager.getInstance(((b3b) this.c).a).cancelRequest(this.b, true);
                return;
            case 21:
                ds7.f(this.b).k(217, Boolean.FALSE);
                ((e9b) this.c).i();
                return;
            case 22:
                wbb wbbVar = (wbb) this.c;
                int i20 = this.b;
                ArrayList arrayList3 = wbbVar.g;
                wbbVar.u(arrayList3);
                h01 h01Var = wbbVar.J;
                Collections.sort(arrayList3, h01Var);
                ArrayList arrayList4 = wbbVar.h;
                wbbVar.u(arrayList4);
                Collections.sort(arrayList4, h01Var);
                ds7.f(i20).k(328, new Object[0]);
                return;
            case 23:
                nhb nhbVar = (nhb) this.c;
                int i21 = this.b;
                int i22 = nhbVar.c;
                nhbVar.k();
                nhbVar.Y1 = false;
                vdb vdbVar = nhbVar.L1;
                File file = vdbVar.O0;
                if (file != null) {
                    file.delete();
                    vdbVar = nhbVar.L1;
                    vdbVar.O0 = null;
                }
                nhbVar.W(vdbVar, true);
                CharSequence[] charSequenceArr = {nhbVar.d1.getText()};
                if (yg7.s1(i22).k5()) {
                    arrayList = gw6.d0(i22).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {nhbVar.L1.C0};
                if (yg7.s1(i22).k5()) {
                    arrayList2 = gw6.d0(i22).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                vdb vdbVar2 = nhbVar.L1;
                if (TextUtils.equals(vdbVar2.C0, charSequenceArr[0]) && gw6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                vdbVar2.k = z;
                nhbVar.L1.C0 = new SpannableString(nhbVar.d1.getText());
                nhbVar.y();
                nhbVar.x();
                vdb vdbVar3 = nhbVar.L1;
                if (vdbVar3 != null && vdbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                nhbVar.P1 = i2;
                nhbVar.L1 = (vdb) nhbVar.I1.get(i21);
                nhbVar.N(0, 1);
                nhbVar.M(0, 1);
                nhbVar.e1.b.g3.O(false);
                nhbVar.d1.setText(nhbVar.L1.C0);
                return;
            case 24:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 25:
                y9c y9cVar = (y9c) this.c;
                int i23 = this.b;
                y9cVar.U0();
                y9cVar.X1 = i23;
                o9c.J0(y9cVar.W1);
                y9cVar.V0();
                return;
            case 26:
                Utilities.u(this.b + 1, (pic[]) this.c);
                return;
            case 27:
                ((uoc) this.c).w.C0(this.b);
                return;
            case 28:
                pqc pqcVar = (pqc) this.c;
                int i24 = this.b;
                pqcVar.G.setSignalBarCount(i24);
                ysc yscVar = pqcVar.w;
                if (i24 <= 1) {
                    if (yscVar.W != 3) {
                        yscVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(yscVar.I, 255);
                        yscVar.P = ofInt;
                        ofInt.addUpdateListener(new wsc(yscVar, (byte) 2));
                        yscVar.P.setDuration(500L);
                        yscVar.P.start();
                    }
                    pqcVar.G.c(true);
                    return;
                }
                if (yscVar.W != 2) {
                    yscVar.W = 2;
                    yscVar.c();
                    ValueAnimator valueAnimator = yscVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        yscVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(yscVar.I, 0);
                    yscVar.P = ofInt2;
                    ofInt2.addUpdateListener(new wsc(yscVar, (byte) 0));
                    yscVar.P.setDuration(500L);
                    yscVar.P.start();
                }
                pqcVar.G.c(false);
                return;
            default:
                ytc ytcVar2 = (ytc) this.c;
                int i25 = this.b;
                vtc vtcVar = ytcVar2.a;
                if (ytcVar2.s0) {
                    if (i25 == 0) {
                        String trim = vtcVar.n.trim();
                        if (!trim.isEmpty()) {
                            ue4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = vtcVar.b;
                            vtcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i26 = ChatActivityEnterView.Y7;
                            chatActivityEnterView.M2(trim, null);
                            return;
                        }
                        return;
                    } else if (i25 == 1) {
                        String trim2 = vtcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            ue4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = vtcVar.b;
                            vtcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i27 = ChatActivityEnterView.Y7;
                            chatActivityEnterView2.M2(trim2, new ow1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i25 == 3) {
                        if (vtcVar.c == 3 && vtcVar.h != null && vtcVar.H != null) {
                            ue4.b("VoiceLive: review: back to the text before the style");
                            vtcVar.n = vtcVar.H;
                            vtcVar.H = null;
                            vtcVar.h.setStyleIcon(null);
                            vtcVar.h.setStyleLabel(null);
                            vtcVar.h.r(vtcVar.n);
                            return;
                        }
                        return;
                    } else if (i25 == 4) {
                        if (vtcVar.h != null && vtcVar.c == 2) {
                            String[] L = DictationAsr.L();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(of6.M0(2131744977, null));
                            boolean y = DictationAsr.y();
                            if (y) {
                                i3 = 0;
                            }
                            int i28 = i3;
                            for (int i29 = 0; i29 < L.length; i29++) {
                                arrayList5.add(cp3.t(L[i29]));
                                if (!y && i28 < 0 && DictationAsr.C(L[i29])) {
                                    i28 = i29 + 1;
                                }
                            }
                            qtc qtcVar = new qtc(vtcVar, L, (byte) 1);
                            c cVar3 = vtcVar.b;
                            ytc ytcVar3 = vtcVar.h;
                            ArrayList w = vtc.w(L, y, qtcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(ytcVar3.T);
                                if (!rectF2.isEmpty()) {
                                    wtc wtcVar = new wtc(ytcVar3, ytcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + ytcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + ytcVar3.getTop());
                                    wtcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(wtcVar, layoutParams);
                                    wtcVar.post(new du(cVar3, wtcVar, new uu2(ytcVar3), arrayList5, w, i28, qtcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i25 == 5) {
                        c cVar4 = vtcVar.b;
                        if (vtcVar.c == 2) {
                            cVar4.e();
                            bw1 bw1Var = cVar4.a.E3;
                            if (bw1Var != null) {
                                bw1Var.presentFragment(new nua());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = ytcVar2.i1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = ytcVar2.m1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!vtcVar.n.trim().isEmpty() && (ytcVar = vtcVar.h) != null) {
                            c cVar5 = vtcVar.b;
                            ptc ptcVar = new ptc(vtcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                ytcVar.l(rectF4);
                                wtc wtcVar2 = new wtc(ytcVar, ytcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + ytcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + ytcVar.getTop());
                                wtcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(wtcVar2, layoutParams2);
                                wtcVar2.post(new oe7(cVar5, wtcVar2, new ks9(ytcVar, (byte) 18), ptcVar, ytcVar, (byte) 21));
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

    public mi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
