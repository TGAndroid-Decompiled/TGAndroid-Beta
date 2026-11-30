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
public final class vf7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public vf7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        af8 af8Var;
        String str;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        pqc pqcVar;
        int i3 = -1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((en1) this.c).a(this.b);
                return;
            case 1:
                ((zn7) this.c).F0(this.b);
                return;
            case 2:
                int i5 = this.b;
                zn7 zn7Var = (zn7) ((bn0) this.c).c;
                zn7Var.B0(i5, true);
                if (i5 == 0) {
                    zn7Var.A0();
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
                ((ms7) this.c).a(Integer.valueOf(this.b));
                return;
            case 5:
                ((kv7) this.c).G0(this.b);
                return;
            case 6:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", pdc.h(i7).n);
                ((vl5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.d9;
                int i9 = i8 + 1;
                if (i9 < 6 && (af8Var = photoViewer.f0) != null) {
                    af8Var.invalidate();
                    gl.e3(new vf7(photoViewer, i9, (byte) 7), 100L);
                    return;
                }
                return;
            case 8:
                pf8 pf8Var = (pf8) this.c;
                int i10 = this.b;
                ne8 ne8Var = pf8Var.a;
                TextView textView = ne8Var.e;
                sb sbVar = ne8Var.h;
                RadialProgressView radialProgressView = ne8Var.n;
                TextView textView2 = ne8Var.d;
                textView.setVisibility(8);
                ne8Var.f.setVisibility(8);
                LinearLayout linearLayout = ne8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new of8(pf8Var, (byte) 0));
                }
                if (sbVar.getAlpha() == 1.0f) {
                    sbVar.animate().cancel();
                    sbVar.animate().alpha(0.0f).setDuration(150L).setListener(new of8(pf8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(sc6.M0(2131742454, null));
                                return;
                            }
                        }
                        textView2.setText(sc6.M0(2131742455, null));
                        textView.setText(sc6.M0(2131742453, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new ls7(pf8Var, (byte) 17));
                        return;
                    }
                    textView2.setText(sc6.M0(2131742457, null));
                    return;
                }
                textView2.setText(sc6.M0(2131742456, null));
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131746366, null);
                alertDialog$Builder.a.U = sc6.M0(2131746367, null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new vg(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                bu8 bu8Var = (bu8) this.c;
                int i12 = this.b;
                bu8Var.h.e.getNotificationCenter().n(bu8Var.h.e, 108);
                ProfileActivity profileActivity2 = bu8Var.h.e;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    n01.u(bu8Var.getContext(), bu8Var.h.e.getMessagesController().l4.w2.f);
                } else {
                    ce7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.v4(0L, str);
                }
                bu8Var.h.e.getNotificationCenter().b(bu8Var.h.e, 108);
                bu8Var.h.e.Y3(false, false);
                return;
            case 11:
                vz8 vz8Var = (vz8) this.c;
                int i13 = this.b;
                gl.u1(vz8Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = vz8Var.a;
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
                i49 i49Var = (i49) this.c;
                int i14 = this.b;
                i49Var.W0 = false;
                if (i49Var.X0) {
                    i49Var.x(true);
                    return;
                }
                i49Var.b1 = i14;
                i49Var.D();
                i49Var.s();
                return;
            case 14:
                int i15 = this.b;
                s76 s76Var = ((q79) this.c).e;
                try {
                    if (s76Var.getLayout().getLineForOffset(i15) == 0) {
                        s76Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 15:
                mh9 mh9Var = (mh9) this.c;
                int i16 = this.b;
                ph9 ph9Var = mh9Var.f;
                if (mh9Var.c && ph9Var.F != null && ph9Var.a != null) {
                    mh9Var.d = true;
                    mh9Var.a.m(false);
                    try {
                        mh9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    nh9 nh9Var = ph9Var.F;
                    mk0 mk0Var = ph9Var.a;
                    xk9 xk9Var = ((pk9) nh9Var).a;
                    xk9Var.n3(false);
                    xk9Var.p3.S(new uk9(xk9Var, mk0Var, i16), mh9Var);
                    return;
                }
                return;
            case 16:
                int i17 = this.b;
                rq9 rq9Var = ((hq9) this.c).N;
                if (rq9Var != null && rq9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    rq9Var.s = i;
                    rq9Var.v();
                    return;
                }
                return;
            case 17:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        ep7.e().k(296, 1, sc6.M0(2131743480, null));
                    } else if (i18 == 2) {
                        ep7.f(k5Var.a).k(315, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 18:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.p0();
                kda kdaVar = sessionsActivity.a;
                if (kdaVar != null) {
                    kdaVar.f();
                    return;
                }
                return;
            case 19:
                ConnectionsManager.getInstance(((wza) this.c).a).cancelRequest(this.b, true);
                return;
            case 20:
                ep7.f(this.b).k(218, Boolean.FALSE);
                ((a6b) this.c).i();
                return;
            case 21:
                s8b s8bVar = (s8b) this.c;
                int i19 = this.b;
                ArrayList arrayList3 = s8bVar.g;
                s8bVar.u(arrayList3);
                kz0 kz0Var = s8bVar.J;
                Collections.sort(arrayList3, kz0Var);
                ArrayList arrayList4 = s8bVar.h;
                s8bVar.u(arrayList4);
                Collections.sort(arrayList4, kz0Var);
                ep7.f(i19).k(328, new Object[0]);
                return;
            case 22:
                jeb jebVar = (jeb) this.c;
                int i20 = this.b;
                int i21 = jebVar.c;
                jebVar.k();
                jebVar.Y1 = false;
                rab rabVar = jebVar.L1;
                File file = rabVar.O0;
                if (file != null) {
                    file.delete();
                    rabVar = jebVar.L1;
                    rabVar.O0 = null;
                }
                jebVar.W(rabVar, true);
                CharSequence[] charSequenceArr = {jebVar.d1.getText()};
                if (ce7.s1(i21).l5()) {
                    arrayList = ot6.d0(i21).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {jebVar.L1.C0};
                if (ce7.s1(i21).l5()) {
                    arrayList2 = ot6.d0(i21).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                rab rabVar2 = jebVar.L1;
                if (TextUtils.equals(rabVar2.C0, charSequenceArr[0]) && ot6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                rabVar2.k = z;
                jebVar.L1.C0 = new SpannableString(jebVar.d1.getText());
                jebVar.y();
                jebVar.x();
                rab rabVar3 = jebVar.L1;
                if (rabVar3 != null && rabVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jebVar.P1 = i2;
                jebVar.L1 = (rab) jebVar.I1.get(i20);
                jebVar.N(0, 1);
                jebVar.M(0, 1);
                jebVar.e1.b.g3.O(false);
                jebVar.d1.setText(jebVar.L1.C0);
                return;
            case 23:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 24:
                s6c s6cVar = (s6c) this.c;
                int i22 = this.b;
                s6cVar.a1();
                s6cVar.b2 = i22;
                i6c.P0(s6cVar.a2);
                s6cVar.b1();
                return;
            case 25:
                Utilities.u(this.b + 1, (gfc[]) this.c);
                return;
            case 26:
                ((llc) this.c).w.B0(this.b);
                return;
            case 27:
                enc encVar = (enc) this.c;
                int i23 = this.b;
                encVar.G.setSignalBarCount(i23);
                ppc ppcVar = encVar.w;
                if (i23 <= 1) {
                    if (ppcVar.W != 3) {
                        ppcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(ppcVar.I, 255);
                        ppcVar.P = ofInt;
                        ofInt.addUpdateListener(new npc(ppcVar, (byte) 2));
                        ppcVar.P.setDuration(500L);
                        ppcVar.P.start();
                    }
                    encVar.G.c(true);
                    return;
                }
                if (ppcVar.W != 2) {
                    ppcVar.W = 2;
                    ppcVar.c();
                    ValueAnimator valueAnimator = ppcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        ppcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(ppcVar.I, 0);
                    ppcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new npc(ppcVar, (byte) 0));
                    ppcVar.P.setDuration(500L);
                    ppcVar.P.start();
                }
                encVar.G.c(false);
                return;
            case 28:
                pqc pqcVar2 = (pqc) this.c;
                int i24 = this.b;
                mqc mqcVar = pqcVar2.a;
                if (pqcVar2.q0) {
                    if (i24 == 0) {
                        String trim = mqcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = mqcVar.b;
                            mqcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i25 = ChatActivityEnterView.X7;
                            chatActivityEnterView.N2(trim, null);
                            return;
                        }
                        return;
                    } else if (i24 == 1) {
                        String trim2 = mqcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = mqcVar.b;
                            mqcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i26 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.N2(trim2, new pv1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i24 == 3) {
                        if (mqcVar.c == 3 && mqcVar.h != null && mqcVar.H != null) {
                            Log.d("VoiceLive", "review: back to the text before the style");
                            mqcVar.n = mqcVar.H;
                            mqcVar.H = null;
                            mqcVar.h.setStyleIcon(null);
                            mqcVar.h.setStyleLabel(null);
                            mqcVar.h.r(mqcVar.n);
                            return;
                        }
                        return;
                    } else if (i24 == 4) {
                        if (mqcVar.h != null && mqcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(sc6.M0(2131744982, null));
                            boolean y = DictationAsr.y();
                            if (y) {
                                i3 = 0;
                            }
                            int i27 = i3;
                            for (int i28 = 0; i28 < I.length; i28++) {
                                arrayList5.add(ln3.t(I[i28]));
                                if (!y && i27 < 0 && DictationAsr.A(I[i28])) {
                                    i27 = i28 + 1;
                                }
                            }
                            hqc hqcVar = new hqc(mqcVar, I, (byte) 1);
                            c cVar3 = mqcVar.b;
                            pqc pqcVar3 = mqcVar.h;
                            ArrayList x = mqc.x(I, y, hqcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF2 = new RectF();
                                rectF2.set(pqcVar3.R);
                                if (!rectF2.isEmpty()) {
                                    nqc nqcVar = new nqc(pqcVar3, pqcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF2.left + pqcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF2.top + pqcVar3.getTop());
                                    nqcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(nqcVar, layoutParams);
                                    nqcVar.post(new rt(cVar3, nqcVar, new t05(pqcVar3), arrayList5, x, i27, hqcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i24 == 5) {
                        c cVar4 = mqcVar.b;
                        if (mqcVar.c == 2) {
                            cVar4.e();
                            cv1 cv1Var = cVar4.a.E3;
                            if (cv1Var != null) {
                                cv1Var.presentFragment(new ira());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF3 = pqcVar2.g1;
                        float f = rectF3.left;
                        float f2 = rectF3.top;
                        float f3 = pqcVar2.k1;
                        new RectF(f, f2 + f3, rectF3.right, rectF3.bottom + f3);
                        if (!mqcVar.n.trim().isEmpty() && (pqcVar = mqcVar.h) != null) {
                            c cVar5 = mqcVar.b;
                            gqc gqcVar = new gqc(mqcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                pqcVar.l(rectF4);
                                nqc nqcVar2 = new nqc(pqcVar, pqcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF4.left + pqcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF4.top + pqcVar.getTop());
                                nqcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(nqcVar2, layoutParams2);
                                nqcVar2.post(new tb7(cVar5, nqcVar2, new kp9(pqcVar, (byte) 18), gqcVar, pqcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                qtc qtcVar = (qtc) this.c;
                int i29 = this.b;
                gl.d3(new gsc(qtcVar, i29, qtc.k(qtcVar.R, i29), (byte) 2));
                return;
        }
    }

    public vf7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
