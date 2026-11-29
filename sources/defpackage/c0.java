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
public final class c0 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public c0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        xc1 xc1Var;
        String G;
        ze zeVar;
        o22 o22Var;
        boolean q1;
        s77 s77Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        int i = 4;
        long j = 0;
        CharSequence charSequence = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                f0 f0Var = (f0) obj3;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj2;
                wqb wqbVar = (wqb) obj;
                c61 c61Var = f0Var.a2;
                if (c61Var.e0 && !c61Var.R) {
                    if (f0Var.Z0()) {
                        f0Var.dismiss();
                        return;
                    }
                    c61Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new lc((byte) 0), new p(f0Var, wqbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new tz((Context) obj2, null, null, (cx4) obj).show();
                ((j9) obj3).dismiss();
                return;
            case 2:
                rha.l0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putInt("mapPreviewType", rha.l0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((hk) obj2).y(-1, 0, true);
                ((my0) ((jcd) obj).b).y0.run();
                return;
            case 4:
                ud udVar = (ud) obj2;
                fk fkVar = (fk) obj;
                ie ieVar = ((ie[]) obj3)[0];
                if (ieVar != null) {
                    ieVar.setOnDismissListener(null);
                }
                udVar.run();
                fkVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                yz8 yz8Var = (yz8) obj3;
                zx0 zx0Var = (zx0) obj;
                SharedPreferences.Editor edit2 = ye7.f1().edit();
                edit2.putBoolean("proxy_enabled", true);
                yz8Var.i(edit2);
                edit2.commit();
                rha.x1 = rha.a(new qha(yz8Var));
                ConnectionsManager.setProxySettings(true, yz8Var);
                op7.e().k(281, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof zv1) {
                    zv1 zv1Var = (zv1) lastFragment;
                    zv1Var.i6();
                    UndoView undoView = zv1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        zx0Var.run();
                        return;
                    }
                }
                op7.e().k(296, 6, nd6.M0(2131746305, null));
                zx0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                hm.t1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                hm.g(str);
                new d41(mVar.f, null).k(false).k(true);
                return;
            case 7:
                tz tzVar = (tz) obj3;
                boolean[] zArr = (boolean[]) obj2;
                wqb wqbVar2 = (wqb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    gx4.c(tzVar.a).e(tzVar.S1, new gu(tzVar, zArr, wqbVar2, (byte) 2));
                    return;
                }
                return;
            case 8:
                e00 e00Var = (e00) obj3;
                int i2 = e00Var.a;
                cx4 cx4Var = e00Var.h2;
                new bua((Context) obj2, (wqb) obj, i2, cx4Var.d.title, cx4Var.h, false).show();
                e00Var.dismiss();
                return;
            case 9:
                e00 e00Var2 = (e00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                wqb wqbVar3 = (wqb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gx4.c(e00Var2.a).e(e00Var2.T1, new gu(e00Var2, zArr2, wqbVar3, (byte) 3));
                    return;
                }
                return;
            case 10:
                ((h30) obj3).n.S0((j30) obj2, (s67) obj);
                return;
            case 11:
                x41 x41Var = (x41) obj3;
                bw5 G2 = bw5.G(((zv1) obj2).getLayoutContainer(), (wqb) obj, x41Var.n);
                G2.b(2131232093, nd6.M0(2131753663, null), new w41(x41Var, (byte) 1), true);
                G2.F();
                if (x41Var.y != null) {
                    G2.b(2131232366, nd6.M0(2131753664, null), new w41(x41Var, (byte) 2), false);
                }
                G2.b0(hm.L(10.0f), hm.L(7.0f));
                G2.s = (short) 0;
                G2.a0();
                return;
            case 12:
                h81 h81Var = (h81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                c81 c81Var = ((q81) obj2).d;
                long j2 = c81Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", c81Var.g);
                eVar.presentFragment(new zv1(bundle));
                h81Var.f.G.dismiss();
                m8 m8Var = h81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            case 13:
                ieb iebVar = (ieb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                f73 f73Var = (f73) obj;
                bw5 bw5Var = iebVar.V0;
                if (bw5Var == null || !bw5Var.E()) {
                    xc1 xc1Var2 = new xc1(iebVar, (byte) 0);
                    boolean p = aec.h(iebVar.V).p();
                    if (p) {
                        xc1Var = null;
                    } else {
                        xc1Var = new xc1(iebVar, (byte) 1);
                    }
                    bw5 G3 = bw5.G(frameLayout, f73Var, iebVar.T0);
                    iebVar.V0 = G3;
                    G3.o(13, hm.L(200.0f), nd6.N0("StoryPeriodHint"));
                    iebVar.V0.j();
                    int i3 = 0;
                    while (true) {
                        int[] iArr = bd1.Q1;
                        if (i3 < i) {
                            int i4 = iArr[i3];
                            bw5 bw5Var2 = iebVar.V0;
                            if (i4 == Integer.MAX_VALUE) {
                                G = nd6.N0("StoryPeriodKeep");
                            } else {
                                G = nd6.G(i4 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i5 = brb.E8;
                            bw5Var2.a(0, null, str2, null, i5, i5, new ze(xc1Var2, i4, (byte) 11));
                            if (!p && i4 != 86400 && i4 != Integer.MAX_VALUE) {
                                zeVar = new ze(xc1Var, i4, (byte) 12);
                            } else {
                                zeVar = null;
                            }
                            bw5Var2.N(zeVar);
                            if (iebVar.X0 == i3) {
                                iebVar.V0.M();
                            }
                            i3++;
                            i = 4;
                        } else {
                            bw5 bw5Var3 = iebVar.V0;
                            bw5Var3.s = (short) 0;
                            bw5Var3.a0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                zv1 zv1Var2 = (zv1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                s67 s67Var = (s67) obj;
                if (zv1Var2.getParentActivity() != null) {
                    if (zv1Var2.d1.getVisibility() != 0 || ekb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ekb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || ekb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || ekb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || ekb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || ekb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ekb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        zv1Var2.a0.v0(keyboardInlineButton, s67Var, s67Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((zv1) obj3).Na((jg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((zv1) obj3).L8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                e69 e69Var = (e69) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (e69Var == null || e69Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((zv1) obj3).N8((ps1) obj2, (boolean[]) obj);
                return;
            case 19:
                jv1 jv1Var = (jv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                bd2 bd2Var = (bd2) obj;
                e eVar2 = jv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (bd2Var.w != null) {
                    eVar2.getNotificationCenter().k(203, Long.valueOf(bd2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new vu1(jv1Var, chat, (byte) 0), null);
                return;
            case 20:
                o22 o22Var2 = (o22) obj3;
                e eVar3 = (e) obj2;
                wqb wqbVar4 = (wqb) obj;
                e eVar4 = o22Var2.Z1;
                int i6 = o22Var2.G3;
                v12 v12Var = o22Var2.F2;
                py1 py1Var = o22Var2.b2;
                if (py1Var != null) {
                    j = py1Var.i();
                }
                long j3 = j;
                o22Var2.K2 = j3;
                v12Var.setEffect(j3);
                o22Var2.f1 = true;
                if (o22Var2.E1 - o22Var2.F1 < 0) {
                    hm.z3(o22Var2.t1);
                    hm.z3(o22Var2.u1);
                    try {
                        v12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!ye7.t1(i6).N3() && ye7.t1(i6).m4.p1.f() > o22Var2.F1) {
                        o22Var2.z1(eVar3);
                    }
                    py1 py1Var2 = o22Var2.b2;
                    if (py1Var2 != null) {
                        py1Var2.f(false);
                        o22Var2.b2 = null;
                        return;
                    }
                    return;
                }
                if (o22Var2.E3 == null && (eVar4 instanceof zv1)) {
                    zv1 zv1Var3 = (zv1) eVar4;
                    if (zv1Var3.X7()) {
                        jk.J(o22Var2.getContext(), zv1Var3.a(), new h12(o22Var2, j3, (byte) 0), wqbVar4);
                        o22Var = o22Var2;
                        o22Var.r1(false, false);
                        return;
                    }
                }
                g22 g22Var = o22Var2.v2;
                if (g22Var != o22Var2.d2 && g22Var != o22Var2.k2) {
                    if (!g22Var.K(true, 0, 0, j3, o22Var2.b1())) {
                        o22Var2.A4 = true;
                        o22Var2.dismiss();
                    }
                    o22Var = o22Var2;
                    q1 = false;
                } else {
                    o22Var = o22Var2;
                    q1 = o22Var.q1(true, 0, 0, j3, o22Var2.b1());
                }
                py1 py1Var3 = o22Var.b2;
                if (py1Var3 != null) {
                    py1Var3.f(!q1);
                    o22Var.b2 = null;
                }
                o22Var.r1(false, false);
                return;
            case 21:
                o22 o22Var3 = (o22) obj3;
                s67 s67Var2 = (s67) obj2;
                o22Var3.r1(!o22Var3.W1, true);
                TLRPC.Message message = s67Var2.k;
                boolean z5 = o22Var3.W1;
                message.invert_media = z5;
                ((s77) obj).a(!z5, true);
                o22Var3.b2.d(s67Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var3.d2;
                if (chatAttachAlertPhotoLayout != null && (s77Var = chatAttachAlertPhotoLayout.i1) != null) {
                    s77Var.a(!o22Var3.W1, true);
                }
                o22Var3.b2.n(!o22Var3.W1);
                return;
            case 22:
                ja2 ja2Var = (ja2) obj3;
                w49[] w49VarArr = (w49[]) obj2;
                jcd jcdVar = (jcd) obj;
                Integer num = (Integer) view.getTag();
                w49 w49Var = w49VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                w49Var.a(z);
                w49 w49Var2 = w49VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                w49Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                ja2Var.K0 = z3;
                ((my0) jcdVar.b).y0.run();
                ja2Var.u0(true, true);
                return;
            case 23:
                jh2 jh2Var = (jh2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                rg7 rg7Var = (rg7) obj;
                c61 c61Var2 = jh2Var.X1;
                if (!c61Var2.R) {
                    c61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ye7.t1(jh2Var.a).p1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(jh2Var.a).sendRequest(updateconnectedbot, new qm(jh2Var, rg7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                s67 s67Var3 = (s67) obj2;
                PhotoViewer photoViewer = ((ki2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                ArrayList arrayList = ((jic) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            lic licVar = (lic) obj4;
                            if (licVar.b()) {
                                document = licVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            lic licVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                lic licVar3 = (lic) arrayList.get(i8);
                                if (licVar3.k < j4 && mic.C0(licVar3.m)) {
                                    j4 = licVar3.k;
                                    licVar2 = licVar3;
                                }
                            }
                            if (licVar2 != null) {
                                document = licVar2.g;
                            } else {
                                document = ((lic) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    ad4.G(photoViewer.U);
                    File J = ad4.J(document, null, false, true);
                    if (J == null || !J.exists()) {
                        ad4.G(photoViewer.U);
                        J = ad4.J(document, null, true, true);
                    }
                    if (J != null && J.exists()) {
                        MediaController.g0(J.toString(), photoViewer.E, 1, null, null, new nc8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        s67Var3.f3 = document;
                        arrayList2.add(s67Var3);
                        MediaController.i0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new zf1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                qo2 qo2Var = (qo2) obj3;
                rfc rfcVar = (rfc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = qo2Var.T1;
                if (chat2 != null && !de2.w(27, chat2)) {
                    z3 = true;
                }
                qo2Var.Z0(rfcVar, z6, z3);
                return;
            case 26:
                hv2 hv2Var = (hv2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                jk.L((Context) obj2, nd6.M0(2131745781, null), nd6.a0(null, null, 2131745782, user.first_name), nd6.M0(2131745813, null), new xu2(hv2Var, user, (byte) 1), hv2Var.r).o();
                return;
            case 27:
                gv3 gv3Var = (gv3) obj3;
                wc wcVar = (wc) obj2;
                zc7 zc7Var = (zc7) obj;
                try {
                    charSequence = ((ClipboardManager) gv3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(gv3Var.getContext());
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (charSequence != null) {
                    wcVar.setText(charSequence);
                    wcVar.setSelection(0, wcVar.getText().length());
                }
                zc7Var.run();
                return;
            case 28:
                qv3 qv3Var = (qv3) obj3;
                rpa rpaVar = (rpa) obj2;
                wqb wqbVar5 = (wqb) obj;
                lv3 lv3Var = qv3Var.a;
                d51 d51Var = qv3Var.b;
                if (d51Var.isEnabled() && d51Var.getAlpha() >= 0.5f) {
                    hb hbVar = qv3Var.L;
                    if (hbVar == null || !hbVar.f) {
                        if (qv3Var.n) {
                            lv3Var.m();
                            bw5 bw5Var4 = new bw5(rpaVar, wqbVar5, d51Var, false, false, true);
                            bw5Var4.d0 = hm.L(280.0f);
                            lv3Var.o(null, new y47(bw5Var4, lv3Var));
                            bw5Var4.a0 = true;
                            bw5Var4.a0();
                            return;
                        } else if (!qv3Var.e) {
                            qv3Var.x(1);
                            boolean isFocused = lv3Var.isFocused();
                            mv3 mv3Var = qv3Var.d;
                            if (lv3Var.length() <= 0) {
                                z4 = false;
                            }
                            mv3Var.A(z4, false);
                            lv3Var.requestFocus();
                            if (!isFocused) {
                                lv3Var.setSelection(lv3Var.length());
                                return;
                            }
                            return;
                        } else {
                            if (qv3Var.y) {
                                qv3Var.k(true);
                                qv3Var.y = false;
                                qv3Var.p();
                            }
                            qv3Var.v();
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                lq6 lq6Var = (lq6) obj2;
                yu4 yu4Var = (yu4) obj;
                cv4 cv4Var = ((wu4) obj3).c;
                ArrayList arrayList3 = cv4Var.k0;
                if (arrayList3.contains(lq6Var)) {
                    arrayList3.remove(lq6Var);
                } else if (arrayList3.size() + 1 > cv4Var.S) {
                    int i9 = -cv4Var.O;
                    cv4Var.O = i9;
                    hm.A3(i9, yu4Var, null);
                    xx0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(lq6Var);
                }
                hm.V3(cv4Var.d);
                cv4Var.k();
                return;
        }
    }
}
