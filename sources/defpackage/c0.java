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
        gd1 gd1Var;
        String G;
        be beVar;
        f32 f32Var;
        boolean R0;
        qb7 qb7Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        long j = 0;
        vy0 vy0Var = null;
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
                iwb iwbVar = (iwb) obj;
                l61 l61Var = f0Var.W1;
                if (l61Var.e0 && !l61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        return;
                    }
                    l61Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new tc((byte) 0), new p(f0Var, iwbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new e00((Context) obj2, null, null, (mz4) obj).show();
                ((l9) obj3).dismiss();
                return;
            case 2:
                bna.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = xi7.e1().edit();
                edit.putInt("mapPreviewType", bna.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((bk) obj2).A(-1, 0, true);
                ((vy0) ((oo6) obj).a).w0.run();
                return;
            case 4:
                fd fdVar = (fd) obj2;
                zj zjVar = (zj) obj;
                de deVar = ((de[]) obj3)[0];
                if (deVar != null) {
                    deVar.setOnDismissListener(null);
                }
                fdVar.run();
                zjVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                u59 u59Var = (u59) obj3;
                iy0 iy0Var = (iy0) obj;
                SharedPreferences.Editor edit2 = xi7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                u59Var.i(edit2);
                edit2.commit();
                bna.w1 = bna.a(new ana(u59Var));
                ConnectionsManager.setProxySettings(true, u59Var);
                dv7.e().k(283, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof kw1) {
                    kw1 kw1Var = (kw1) lastFragment;
                    kw1Var.i6();
                    UndoView undoView = kw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        iy0Var.run();
                        return;
                    }
                }
                dv7.e().k(298, 6, kh6.M0(2131746276, null));
                iy0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                bm.w1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                bm.g(str);
                new m41(mVar.f, null).k(false).k(true);
                return;
            case 7:
                e00 e00Var = (e00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                iwb iwbVar2 = (iwb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    qz4.c(e00Var.a).e(e00Var.O1, new rd(e00Var, zArr, iwbVar2, (byte) 3));
                    return;
                }
                return;
            case 8:
                p00 p00Var = (p00) obj3;
                int i = p00Var.a;
                mz4 mz4Var = p00Var.d2;
                new qza((Context) obj2, (iwb) obj, i, mz4Var.d.title, mz4Var.h, false).show();
                p00Var.dismiss();
                return;
            case 9:
                p00 p00Var2 = (p00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                iwb iwbVar3 = (iwb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    qz4.c(p00Var2.a).e(p00Var2.P1, new rd(p00Var2, zArr2, iwbVar3, (byte) 4));
                    return;
                }
                return;
            case 10:
                ((p30) obj3).n.M0((r30) obj2, (pa7) obj);
                return;
            case 11:
                g51 g51Var = (g51) obj3;
                wz5 I = wz5.I(((kw1) obj2).getLayoutContainer(), (iwb) obj, g51Var.n);
                I.b(2131232097, kh6.M0(2131753687, null), new f51(g51Var, (byte) 1), true);
                I.H();
                if (g51Var.y != null) {
                    I.b(2131232370, kh6.M0(2131753688, null), new f51(g51Var, (byte) 2), false);
                }
                I.d0(bm.M(10.0f), bm.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                q81 q81Var = (q81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                l81 l81Var = ((z81) obj2).d;
                long j2 = l81Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", l81Var.g);
                eVar.presentFragment(new kw1(bundle));
                q81Var.f.G.dismiss();
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            case 13:
                wjb wjbVar = (wjb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                g83 g83Var = (g83) obj;
                wz5 wz5Var = wjbVar.V0;
                if (wz5Var == null || !wz5Var.G()) {
                    gd1 gd1Var2 = new gd1(wjbVar, (byte) 0);
                    boolean p = njc.h(wjbVar.V).p();
                    if (p) {
                        gd1Var = null;
                    } else {
                        gd1Var = new gd1(wjbVar, (byte) 1);
                    }
                    wz5 I2 = wz5.I(frameLayout, g83Var, wjbVar.T0);
                    wjbVar.V0 = I2;
                    I2.p(13, bm.M(200.0f), kh6.N0("StoryPeriodHint"));
                    wjbVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = jd1.Q1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            wz5 wz5Var2 = wjbVar.V0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = kh6.N0("StoryPeriodKeep");
                            } else {
                                G = kh6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = nwb.E8;
                            wz5Var2.a(0, null, str2, null, i4, i4, new be(gd1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                beVar = new be(gd1Var, i3, (byte) 13);
                            } else {
                                beVar = null;
                            }
                            wz5Var2.P(beVar);
                            if (wjbVar.X0 == i2) {
                                wjbVar.V0.O();
                            }
                            i2++;
                        } else {
                            wz5 wz5Var3 = wjbVar.V0;
                            wz5Var3.s = (short) 0;
                            wz5Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                kw1 kw1Var2 = (kw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                pa7 pa7Var = (pa7) obj;
                if (kw1Var2.getParentActivity() != null) {
                    if (kw1Var2.d1.getVisibility() != 0 || rpb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rpb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || rpb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || rpb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || rpb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || rpb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rpb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        kw1Var2.a0.u0(keyboardInlineButton, pa7Var, pa7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((kw1) obj3).Ma((rg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((kw1) obj3).K8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                vb9 vb9Var = (vb9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (vb9Var == null || vb9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((kw1) obj3).M8((at1) obj2, (boolean[]) obj);
                return;
            case 19:
                uv1 uv1Var = (uv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                vd2 vd2Var = (vd2) obj;
                e eVar2 = uv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (vd2Var.s != null) {
                    eVar2.getNotificationCenter().k(205, Long.valueOf(vd2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new gv1(uv1Var, chat, (byte) 0), null);
                return;
            case 20:
                f32 f32Var2 = (f32) obj3;
                e eVar3 = (e) obj2;
                iwb iwbVar4 = (iwb) obj;
                e eVar4 = f32Var2.k1;
                int i5 = f32Var2.N2;
                h22 h22Var = f32Var2.R1;
                az1 az1Var = f32Var2.m1;
                if (az1Var != null) {
                    j = az1Var.i();
                }
                long j3 = j;
                f32Var2.W1 = j3;
                h22Var.setEffect(j3);
                if (f32Var2.L0 - f32Var2.M0 < 0) {
                    bm.C3(f32Var2.A0);
                    bm.C3(f32Var2.B0);
                    try {
                        h22Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!xi7.s1(i5).N3() && xi7.s1(i5).n4.s1.f() > f32Var2.M0) {
                        f32Var2.b1(eVar3);
                    }
                    az1 az1Var2 = f32Var2.m1;
                    if (az1Var2 != null) {
                        az1Var2.f(false);
                        f32Var2.m1 = null;
                        return;
                    }
                    return;
                }
                if (f32Var2.L2 == null && (eVar4 instanceof kw1)) {
                    kw1 kw1Var3 = (kw1) eVar4;
                    if (kw1Var3.W7()) {
                        oo6 I3 = dk.I(f32Var2.getContext(), kw1Var3.a(), new q12(f32Var2, j3, (byte) 0), iwbVar4);
                        if (I3 != null) {
                            vy0Var = (vy0) I3.a;
                        }
                        f32Var2.n1 = vy0Var;
                        f32Var = f32Var2;
                        f32Var.T0(false, false);
                        return;
                    }
                }
                t22 t22Var = f32Var2.H1;
                if (t22Var != f32Var2.p1 && t22Var != f32Var2.w1) {
                    if (!t22Var.W(true, 0, 0, j3, f32Var2.w0())) {
                        f32Var2.F4 = true;
                        f32Var2.dismiss();
                    }
                    f32Var = f32Var2;
                    R0 = false;
                } else {
                    f32Var = f32Var2;
                    R0 = f32Var.R0(true, 0, 0, j3, f32Var2.w0());
                }
                az1 az1Var3 = f32Var.m1;
                if (az1Var3 != null) {
                    az1Var3.f(!R0);
                    f32Var.m1 = null;
                }
                f32Var.T0(false, false);
                return;
            case 21:
                f32 f32Var3 = (f32) obj3;
                pa7 pa7Var2 = (pa7) obj2;
                f32Var3.T0(!f32Var3.h1, true);
                TLRPC.Message message = pa7Var2.k;
                boolean z5 = f32Var3.h1;
                message.invert_media = z5;
                ((qb7) obj).a(!z5, true);
                f32Var3.m1.d(pa7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (qb7Var = chatAttachAlertPhotoLayout.s1) != null) {
                    qb7Var.a(!f32Var3.h1, true);
                }
                f32Var3.m1.n(!f32Var3.h1);
                return;
            case 22:
                eb2 eb2Var = (eb2) obj3;
                oa9[] oa9VarArr = (oa9[]) obj2;
                oo6 oo6Var = (oo6) obj;
                Integer num = (Integer) view.getTag();
                oa9 oa9Var = oa9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                oa9Var.a(z);
                oa9 oa9Var2 = oa9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                oa9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                eb2Var.K0 = z3;
                ((vy0) oo6Var.a).w0.run();
                eb2Var.u0(true, true);
                return;
            case 23:
                ci2 ci2Var = (ci2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                xh7 xh7Var = (xh7) obj;
                l61 l61Var2 = ci2Var.T1;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = xi7.s1(ci2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(ci2Var.a).sendRequest(updateconnectedbot, new km(ci2Var, xh7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                pa7 pa7Var3 = (pa7) obj2;
                PhotoViewer photoViewer = ((bj2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                ArrayList arrayList = ((aoc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            coc cocVar = (coc) obj4;
                            if (cocVar.b()) {
                                document = cocVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            coc cocVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                coc cocVar3 = (coc) arrayList.get(i7);
                                if (cocVar3.k < j4 && doc.C0(cocVar3.m)) {
                                    j4 = cocVar3.k;
                                    cocVar2 = cocVar3;
                                }
                            }
                            if (cocVar2 != null) {
                                document = cocVar2.g;
                            } else {
                                document = ((coc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    hf4.H(photoViewer.U);
                    File L = hf4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        hf4.H(photoViewer.U);
                        L = hf4.L(document, null, true, true);
                    }
                    if (L != null && L.exists()) {
                        MediaController.g0(L.toString(), photoViewer.E, 1, null, null, new zh8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        pa7Var3.f3 = document;
                        arrayList2.add(pa7Var3);
                        MediaController.i0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new kg1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                jp2 jp2Var = (jp2) obj3;
                glc glcVar = (glc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = jp2Var.P1;
                if (chat2 != null && !we2.w(27, chat2)) {
                    z3 = true;
                }
                jp2Var.T0(glcVar, z6, z3);
                return;
            case 26:
                iw2 iw2Var = (iw2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                dk.L((Context) obj2, kh6.M0(2131745749, null), kh6.a0(null, null, 2131745750, user.first_name), kh6.M0(2131745781, null), new yv2(iw2Var, user, (byte) 1), iw2Var.r).o();
                return;
            case 27:
                jw3 jw3Var = (jw3) obj3;
                gu0 gu0Var = (gu0) obj2;
                vg7 vg7Var = (vg7) obj;
                try {
                    charSequence = ((ClipboardManager) jw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(jw3Var.getContext());
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (charSequence != null) {
                    gu0Var.setText(charSequence);
                    gu0Var.setSelection(0, gu0Var.getText().length());
                }
                vg7Var.run();
                return;
            case 28:
                xw3 xw3Var = (xw3) obj3;
                hva hvaVar = (hva) obj2;
                iwb iwbVar5 = (iwb) obj;
                rw3 rw3Var = xw3Var.a;
                m51 m51Var = xw3Var.b;
                if (m51Var.isEnabled() && m51Var.getAlpha() >= 0.5f) {
                    if (xw3Var.n) {
                        rw3Var.m();
                        wz5 wz5Var4 = new wz5(hvaVar, iwbVar5, m51Var, false, false, true);
                        wz5Var4.p0 = bm.M(280.0f);
                        rw3Var.o(null, new t87(wz5Var4, rw3Var));
                        wz5Var4.l0 = true;
                        wz5Var4.c0();
                        return;
                    } else if (!xw3Var.e) {
                        xw3Var.B(1);
                        boolean isFocused = rw3Var.isFocused();
                        sw3 sw3Var = xw3Var.d;
                        if (rw3Var.length() <= 0) {
                            z4 = false;
                        }
                        sw3Var.B(z4, false);
                        rw3Var.requestFocus();
                        if (!isFocused) {
                            rw3Var.setSelection(rw3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (xw3Var.y) {
                            xw3Var.m(true);
                            xw3Var.y = false;
                            xw3Var.r();
                        }
                        xw3Var.z();
                        return;
                    }
                }
                return;
            default:
                hu6 hu6Var = (hu6) obj2;
                ix4 ix4Var = (ix4) obj;
                mx4 mx4Var = ((gx4) obj3).c;
                ArrayList arrayList3 = mx4Var.k0;
                if (arrayList3.contains(hu6Var)) {
                    arrayList3.remove(hu6Var);
                } else if (arrayList3.size() + 1 > mx4Var.S) {
                    int i8 = -mx4Var.O;
                    mx4Var.O = i8;
                    bm.D3(i8, ix4Var, null);
                    gy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(hu6Var);
                }
                bm.Y3(mx4Var.d);
                mx4Var.k();
                return;
        }
    }
}
