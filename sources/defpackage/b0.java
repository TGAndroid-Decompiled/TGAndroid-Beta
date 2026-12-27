package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class b0 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public b0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        te1 te1Var;
        String G;
        bf bfVar;
        t42 t42Var;
        boolean R0;
        wi7 wi7Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        long j = 0;
        d01 d01Var = null;
        CharSequence charSequence = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj2;
                krd krdVar = (krd) obj;
                z71 z71Var = e0Var.Z1;
                if (z71Var.h0 && !z71Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        return;
                    }
                    z71Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod, new oc((byte) 0), new o(e0Var, krdVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new i10((Context) obj2, null, null, (d55) obj).show();
                ((m9) obj3).dismiss();
                return;
            case 2:
                pxa.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = kq7.g1().edit();
                edit.putInt("mapPreviewType", pxa.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((bl) obj2).D(-1, 0, true);
                ((d01) ((mgf) obj).b).z0.run();
                return;
            case 4:
                ge geVar = (ge) obj2;
                zk zkVar = (zk) obj;
                df dfVar = ((df[]) obj3)[0];
                if (dfVar != null) {
                    dfVar.setOnDismissListener(null);
                }
                geVar.run();
                zkVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                ye9 ye9Var = (ye9) obj3;
                qz0 qz0Var = (qz0) obj;
                SharedPreferences.Editor edit2 = kq7.g1().edit();
                edit2.putBoolean("proxy_enabled", true);
                ye9Var.i(edit2);
                edit2.commit();
                pxa.x1 = pxa.a(new oxa(ye9Var));
                ConnectionsManager.setProxySettings(true, ye9Var);
                e38.e().k(287, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof rx1) {
                    rx1 rx1Var = (rx1) lastFragment;
                    rx1Var.o6();
                    UndoView undoView = rx1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        qz0Var.run();
                        return;
                    }
                }
                e38.e().k(302, 6, qo6.M0(2131746174, null));
                qz0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.l0.k(false);
                an.x1(oVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                an.g(str);
                new x51(mVar.f, null).k(false).k(true);
                return;
            case 7:
                i10 i10Var = (i10) obj3;
                boolean[] zArr = (boolean[]) obj2;
                krd krdVar2 = (krd) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    h55.c(i10Var.a).e(i10Var.R1, new vo7(i10Var, zArr, krdVar2, (byte) 4));
                    return;
                }
                return;
            case 8:
                t10 t10Var = (t10) obj3;
                int i = t10Var.a;
                d55 d55Var = t10Var.g2;
                new iab((Context) obj2, (krd) obj, i, d55Var.d.title, d55Var.h, false).show();
                t10Var.dismiss();
                return;
            case 9:
                t10 t10Var2 = (t10) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                krd krdVar3 = (krd) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    h55.c(t10Var2.a).e(t10Var2.S1, new vo7(t10Var2, zArr2, krdVar3, (byte) 5));
                    return;
                }
                return;
            case 10:
                ((x40) obj3).n.N0((z40) obj2, (vh7) obj);
                return;
            case 11:
                r61 r61Var = (r61) obj3;
                y66 I = y66.I(((rx1) obj2).getLayoutContainer(), (krd) obj, r61Var.n);
                I.b(2131232102, qo6.M0(2131753656, null), new q61(r61Var, (byte) 1), true);
                I.H();
                if (r61Var.y != null) {
                    I.b(2131232375, qo6.M0(2131753657, null), new q61(r61Var, (byte) 2), false);
                }
                I.d0(an.M(10.0f), an.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                fa1 fa1Var = (fa1) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                aa1 aa1Var = ((na1) obj2).d;
                long j2 = aa1Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", aa1Var.g);
                eVar.presentFragment(new rx1(bundle));
                fa1Var.f.J.dismiss();
                o8 o8Var = fa1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            case 13:
                cvb cvbVar = (cvb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                ua3 ua3Var = (ua3) obj;
                y66 y66Var = cvbVar.Y0;
                if (y66Var == null || !y66Var.G()) {
                    te1 te1Var2 = new te1(cvbVar, (byte) 0);
                    boolean p = mfe.h(cvbVar.b0).p();
                    if (p) {
                        te1Var = null;
                    } else {
                        te1Var = new te1(cvbVar, (byte) 1);
                    }
                    y66 I2 = y66.I(frameLayout, ua3Var, cvbVar.W0);
                    cvbVar.Y0 = I2;
                    I2.p(13, an.M(200.0f), qo6.N0("StoryPeriodHint"));
                    cvbVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = xe1.T1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            y66 y66Var2 = cvbVar.Y0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = qo6.N0("StoryPeriodKeep");
                            } else {
                                G = qo6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = ord.y8;
                            y66Var2.a(0, null, str2, null, i4, i4, new bf(te1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                bfVar = new bf(te1Var, i3, (byte) 13);
                            } else {
                                bfVar = null;
                            }
                            y66Var2.P(bfVar);
                            if (cvbVar.a1 == i2) {
                                cvbVar.Y0.O();
                            }
                            i2++;
                        } else {
                            y66 y66Var3 = cvbVar.Y0;
                            y66Var3.s = (short) 0;
                            y66Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                rx1 rx1Var2 = (rx1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                vh7 vh7Var = (vh7) obj;
                if (rx1Var2.getParentActivity() != null) {
                    if (rx1Var2.h1.getVisibility() != 0 || erc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || erc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || erc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || erc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || erc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || erc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || erc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        rx1Var2.e0.w0(keyboardInlineButton, vh7Var, vh7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((rx1) obj3).Xa((ai0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((rx1) obj3).V8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                dl9 dl9Var = (dl9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (dl9Var == null || dl9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((rx1) obj3).X8((gu1) obj2, (boolean[]) obj);
                return;
            case 19:
                bx1 bx1Var = (bx1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                wf2 wf2Var = (wf2) obj;
                e eVar2 = bx1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (wf2Var.s != null) {
                    eVar2.getNotificationCenter().k(208, Long.valueOf(wf2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new mw1(bx1Var, chat, (byte) 0), null);
                return;
            case 20:
                t42 t42Var2 = (t42) obj3;
                e eVar3 = (e) obj2;
                krd krdVar4 = (krd) obj;
                e eVar4 = t42Var2.n1;
                int i5 = t42Var2.Q2;
                v32 v32Var = t42Var2.U1;
                m02 m02Var = t42Var2.p1;
                if (m02Var != null) {
                    j = m02Var.i();
                }
                long j3 = j;
                t42Var2.Z1 = j3;
                v32Var.setEffect(j3);
                if (t42Var2.O0 - t42Var2.P0 < 0) {
                    an.E3(t42Var2.D0);
                    an.E3(t42Var2.E0);
                    try {
                        v32Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!kq7.w1(i5).T3() && kq7.w1(i5).r4.y1.f() > t42Var2.P0) {
                        t42Var2.b1(eVar3);
                    }
                    m02 m02Var2 = t42Var2.p1;
                    if (m02Var2 != null) {
                        m02Var2.f(false);
                        t42Var2.p1 = null;
                        return;
                    }
                    return;
                }
                if (t42Var2.O2 == null && (eVar4 instanceof rx1)) {
                    rx1 rx1Var3 = (rx1) eVar4;
                    if (rx1Var3.f8()) {
                        mgf I3 = dl.I(t42Var2.getContext(), rx1Var3.a(), new e32(t42Var2, j3, (byte) 0), krdVar4);
                        if (I3 != null) {
                            d01Var = (d01) I3.b;
                        }
                        t42Var2.q1 = d01Var;
                        t42Var = t42Var2;
                        t42Var.T0(false, false);
                        return;
                    }
                }
                h42 h42Var = t42Var2.K1;
                if (h42Var != t42Var2.s1 && h42Var != t42Var2.z1) {
                    if (!h42Var.W(true, 0, 0, j3, t42Var2.w0())) {
                        t42Var2.I4 = true;
                        t42Var2.dismiss();
                    }
                    t42Var = t42Var2;
                    R0 = false;
                } else {
                    t42Var = t42Var2;
                    R0 = t42Var.R0(true, 0, 0, j3, t42Var2.w0());
                }
                m02 m02Var3 = t42Var.p1;
                if (m02Var3 != null) {
                    m02Var3.f(!R0);
                    t42Var.p1 = null;
                }
                t42Var.T0(false, false);
                return;
            case 21:
                t42 t42Var3 = (t42) obj3;
                vh7 vh7Var2 = (vh7) obj2;
                t42Var3.T0(!t42Var3.k1, true);
                TLRPC.Message message = vh7Var2.k;
                boolean z5 = t42Var3.k1;
                message.invert_media = z5;
                ((wi7) obj).a(!z5, true);
                t42Var3.p1.d(vh7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (wi7Var = chatAttachAlertPhotoLayout.B1) != null) {
                    wi7Var.a(!t42Var3.k1, true);
                }
                t42Var3.p1.n(!t42Var3.k1);
                return;
            case 22:
                cd2 cd2Var = (cd2) obj3;
                wj9[] wj9VarArr = (wj9[]) obj2;
                mgf mgfVar = (mgf) obj;
                Integer num = (Integer) view.getTag();
                wj9 wj9Var = wj9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                wj9Var.a(z);
                wj9 wj9Var2 = wj9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wj9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                cd2Var.O0 = z3;
                ((d01) mgfVar.b).z0.run();
                cd2Var.C0(true, true);
                return;
            case 23:
                lk2 lk2Var = (lk2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                xr7 xr7Var = (xr7) obj;
                z71 z71Var2 = lk2Var.W1;
                if (!z71Var2.U) {
                    z71Var2.setLoading(true);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.deleted = true;
                    tLMethod2.bot = kq7.w1(lk2Var.a).s1(tL_connectedBot.bot_id);
                    tLMethod2.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(lk2Var.a).sendRequest(tLMethod2, new jn(lk2Var, xr7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                vh7 vh7Var3 = (vh7) obj2;
                PhotoViewer photoViewer = ((kl2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                ArrayList arrayList = ((ole) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            qle qleVar = (qle) obj4;
                            if (qleVar.b()) {
                                document = qleVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            qle qleVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                qle qleVar3 = (qle) arrayList.get(i7);
                                if (qleVar3.k < j4 && rle.D0(qleVar3.m)) {
                                    j4 = qleVar3.k;
                                    qleVar2 = qleVar3;
                                }
                            }
                            if (qleVar2 != null) {
                                document = qleVar2.g;
                            } else {
                                document = ((qle) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    hk4.I(photoViewer.X);
                    File M = hk4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        hk4.I(photoViewer.X);
                        M = hk4.M(document, null, true, true);
                    }
                    if (M != null && M.exists()) {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new wq8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        vh7Var3.n3 = document;
                        arrayList2.add(vh7Var3);
                        MediaController.d0(photoViewer.H, k5.a(photoViewer.X), arrayList2, new yh1(photoViewer, (byte) 4));
                    }
                    photoViewer.s0.U(null, null);
                    return;
                }
                return;
            case 25:
                ur2 ur2Var = (ur2) obj3;
                qhe qheVar = (qhe) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = ur2Var.S1;
                if (chat2 != null && !yg2.w(27, chat2)) {
                    z3 = true;
                }
                ur2Var.U0(qheVar, z6, z3);
                return;
            case 26:
                ty2 ty2Var = (ty2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                dl.L((Context) obj2, qo6.M0(2131745647, null), qo6.a0(null, null, 2131745648, user.first_name), qo6.M0(2131745679, null), new jy2(ty2Var, user, (byte) 1), ty2Var.r).o();
                return;
            case 27:
                o04 o04Var = (o04) obj3;
                ad adVar = (ad) obj2;
                io7 io7Var = (io7) obj;
                try {
                    charSequence = ((ClipboardManager) o04Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(o04Var.getContext());
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (charSequence != null) {
                    adVar.setText(charSequence);
                    adVar.setSelection(0, adVar.getText().length());
                }
                io7Var.run();
                return;
            case 28:
                b14 b14Var = (b14) obj3;
                b6b b6bVar = (b6b) obj2;
                krd krdVar5 = (krd) obj;
                v04 v04Var = b14Var.a;
                x61 x61Var = b14Var.b;
                if (x61Var.isEnabled() && x61Var.getAlpha() >= 0.5f) {
                    if (b14Var.n) {
                        v04Var.m();
                        y66 y66Var4 = new y66(b6bVar, krdVar5, x61Var, false, false, true);
                        y66Var4.p0 = an.M(280.0f);
                        v04Var.o(null, new cg7(y66Var4, v04Var));
                        y66Var4.l0 = true;
                        y66Var4.c0();
                        return;
                    } else if (!b14Var.e) {
                        b14Var.B(1);
                        boolean isFocused = v04Var.isFocused();
                        w04 w04Var = b14Var.d;
                        if (v04Var.length() <= 0) {
                            z4 = false;
                        }
                        w04Var.A(z4, false);
                        v04Var.requestFocus();
                        if (!isFocused) {
                            v04Var.setSelection(v04Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (b14Var.y) {
                            b14Var.m(true);
                            b14Var.y = false;
                            b14Var.r();
                        }
                        b14Var.z();
                        return;
                    }
                }
                return;
            default:
                t17 t17Var = (t17) obj2;
                y25 y25Var = (y25) obj;
                c35 c35Var = ((w25) obj3).c;
                ArrayList arrayList3 = c35Var.n0;
                if (arrayList3.contains(t17Var)) {
                    arrayList3.remove(t17Var);
                } else if (arrayList3.size() + 1 > c35Var.V) {
                    int i8 = -c35Var.R;
                    c35Var.R = i8;
                    an.F3(i8, y25Var, null);
                    oz0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(t17Var);
                }
                an.a4(c35Var.d);
                c35Var.k();
                return;
        }
    }
}
