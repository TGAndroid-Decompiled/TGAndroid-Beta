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
        jd1 jd1Var;
        String G;
        be beVar;
        b32 b32Var;
        boolean R0;
        ec7 ec7Var;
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
                cyb cybVar = (cyb) obj;
                o61 o61Var = f0Var.W1;
                if (o61Var.e0 && !o61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        return;
                    }
                    o61Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new tc((byte) 0), new p(f0Var, cybVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new e00((Context) obj2, null, null, (d05) obj).show();
                ((m9) obj3).dismiss();
                return;
            case 2:
                joa.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = oj7.e1().edit();
                edit.putInt("mapPreviewType", joa.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((bk) obj2).H(-1, 0, true);
                ((vy0) ((ekd) obj).a).w0.run();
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
                r69 r69Var = (r69) obj3;
                iy0 iy0Var = (iy0) obj;
                SharedPreferences.Editor edit2 = oj7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                r69Var.i(edit2);
                edit2.commit();
                joa.x1 = joa.a(new ioa(r69Var));
                ConnectionsManager.setProxySettings(true, r69Var);
                uv7.e().k(283, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof gw1) {
                    gw1 gw1Var = (gw1) lastFragment;
                    gw1Var.h6();
                    UndoView undoView = gw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        iy0Var.run();
                        return;
                    }
                }
                uv7.e().k(298, 6, ki6.M0(2131746252, null));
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
                cyb cybVar2 = (cyb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    h05.c(e00Var.a).e(e00Var.O1, new rd(e00Var, zArr, cybVar2, (byte) 3));
                    return;
                }
                return;
            case 8:
                p00 p00Var = (p00) obj3;
                int i = p00Var.a;
                d05 d05Var = p00Var.d2;
                new a1b((Context) obj2, (cyb) obj, i, d05Var.d.title, d05Var.h, false).show();
                p00Var.dismiss();
                return;
            case 9:
                p00 p00Var2 = (p00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                cyb cybVar3 = (cyb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    h05.c(p00Var2.a).e(p00Var2.P1, new rd(p00Var2, zArr2, cybVar3, (byte) 4));
                    return;
                }
                return;
            case 10:
                ((o30) obj3).n.M0((q30) obj2, (db7) obj);
                return;
            case 11:
                g51 g51Var = (g51) obj3;
                v06 I = v06.I(((gw1) obj2).getLayoutContainer(), (cyb) obj, g51Var.n);
                I.b(2131232097, ki6.M0(2131753688, null), new f51(g51Var, (byte) 1), true);
                I.H();
                if (g51Var.y != null) {
                    I.b(2131232370, ki6.M0(2131753689, null), new f51(g51Var, (byte) 2), false);
                }
                I.d0(bm.M(10.0f), bm.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                t81 t81Var = (t81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                o81 o81Var = ((c91) obj2).d;
                long j2 = o81Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", o81Var.g);
                eVar.presentFragment(new gw1(bundle));
                t81Var.f.G.dismiss();
                o8 o8Var = t81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            case 13:
                plb plbVar = (plb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                s83 s83Var = (s83) obj;
                v06 v06Var = plbVar.V0;
                if (v06Var == null || !v06Var.G()) {
                    jd1 jd1Var2 = new jd1(plbVar, (byte) 0);
                    boolean p = ilc.h(plbVar.V).p();
                    if (p) {
                        jd1Var = null;
                    } else {
                        jd1Var = new jd1(plbVar, (byte) 1);
                    }
                    v06 I2 = v06.I(frameLayout, s83Var, plbVar.T0);
                    plbVar.V0 = I2;
                    I2.p(13, bm.M(200.0f), ki6.N0("StoryPeriodHint"));
                    plbVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = md1.Q1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            v06 v06Var2 = plbVar.V0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = ki6.N0("StoryPeriodKeep");
                            } else {
                                G = ki6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = gyb.y8;
                            v06Var2.a(0, null, str2, null, i4, i4, new be(jd1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                beVar = new be(jd1Var, i3, (byte) 13);
                            } else {
                                beVar = null;
                            }
                            v06Var2.P(beVar);
                            if (plbVar.X0 == i2) {
                                plbVar.V0.O();
                            }
                            i2++;
                        } else {
                            v06 v06Var3 = plbVar.V0;
                            v06Var3.s = (short) 0;
                            v06Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                gw1 gw1Var2 = (gw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                db7 db7Var = (db7) obj;
                if (gw1Var2.getParentActivity() != null) {
                    if (gw1Var2.d1.getVisibility() != 0 || lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        gw1Var2.a0.u0(keyboardInlineButton, db7Var, db7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((gw1) obj3).Ja((rg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((gw1) obj3).H8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                tc9 tc9Var = (tc9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (tc9Var == null || tc9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((gw1) obj3).J8((ys1) obj2, (boolean[]) obj);
                return;
            case 19:
                qv1 qv1Var = (qv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                yd2 yd2Var = (yd2) obj;
                e eVar2 = qv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (yd2Var.s != null) {
                    eVar2.getNotificationCenter().k(205, Long.valueOf(yd2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new cv1(qv1Var, chat, (byte) 0), null);
                return;
            case 20:
                b32 b32Var2 = (b32) obj3;
                e eVar3 = (e) obj2;
                cyb cybVar4 = (cyb) obj;
                e eVar4 = b32Var2.k1;
                int i5 = b32Var2.N2;
                d22 d22Var = b32Var2.R1;
                wy1 wy1Var = b32Var2.m1;
                if (wy1Var != null) {
                    j = wy1Var.i();
                }
                long j3 = j;
                b32Var2.W1 = j3;
                d22Var.setEffect(j3);
                if (b32Var2.L0 - b32Var2.M0 < 0) {
                    bm.C3(b32Var2.A0);
                    bm.C3(b32Var2.B0);
                    try {
                        d22Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!oj7.s1(i5).N3() && oj7.s1(i5).n4.q1.f() > b32Var2.M0) {
                        b32Var2.b1(eVar3);
                    }
                    wy1 wy1Var2 = b32Var2.m1;
                    if (wy1Var2 != null) {
                        wy1Var2.f(false);
                        b32Var2.m1 = null;
                        return;
                    }
                    return;
                }
                if (b32Var2.L2 == null && (eVar4 instanceof gw1)) {
                    gw1 gw1Var3 = (gw1) eVar4;
                    if (gw1Var3.T7()) {
                        ekd I3 = dk.I(b32Var2.getContext(), gw1Var3.a(), new m12(b32Var2, j3, (byte) 0), cybVar4);
                        if (I3 != null) {
                            vy0Var = (vy0) I3.a;
                        }
                        b32Var2.n1 = vy0Var;
                        b32Var = b32Var2;
                        b32Var.T0(false, false);
                        return;
                    }
                }
                p22 p22Var = b32Var2.H1;
                if (p22Var != b32Var2.p1 && p22Var != b32Var2.w1) {
                    if (!p22Var.X(true, 0, 0, j3, b32Var2.w0())) {
                        b32Var2.F4 = true;
                        b32Var2.dismiss();
                    }
                    b32Var = b32Var2;
                    R0 = false;
                } else {
                    b32Var = b32Var2;
                    R0 = b32Var.R0(true, 0, 0, j3, b32Var2.w0());
                }
                wy1 wy1Var3 = b32Var.m1;
                if (wy1Var3 != null) {
                    wy1Var3.f(!R0);
                    b32Var.m1 = null;
                }
                b32Var.T0(false, false);
                return;
            case 21:
                b32 b32Var3 = (b32) obj3;
                db7 db7Var2 = (db7) obj2;
                b32Var3.T0(!b32Var3.h1, true);
                TLRPC.Message message = db7Var2.k;
                boolean z5 = b32Var3.h1;
                message.invert_media = z5;
                ((ec7) obj).a(!z5, true);
                b32Var3.m1.d(db7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (ec7Var = chatAttachAlertPhotoLayout.E1) != null) {
                    ec7Var.a(!b32Var3.h1, true);
                }
                b32Var3.m1.n(!b32Var3.h1);
                return;
            case 22:
                fb2 fb2Var = (fb2) obj3;
                mb9[] mb9VarArr = (mb9[]) obj2;
                ekd ekdVar = (ekd) obj;
                Integer num = (Integer) view.getTag();
                mb9 mb9Var = mb9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mb9Var.a(z);
                mb9 mb9Var2 = mb9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mb9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                fb2Var.K0 = z3;
                ((vy0) ekdVar.a).w0.run();
                fb2Var.v0(true, true);
                return;
            case 23:
                ni2 ni2Var = (ni2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                mi7 mi7Var = (mi7) obj;
                o61 o61Var2 = ni2Var.T1;
                if (!o61Var2.R) {
                    o61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = oj7.s1(ni2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(ni2Var.a).sendRequest(updateconnectedbot, new km(ni2Var, mi7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                db7 db7Var3 = (db7) obj2;
                PhotoViewer photoViewer = ((nj2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                ArrayList arrayList = ((upc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            wpc wpcVar = (wpc) obj4;
                            if (wpcVar.b()) {
                                document = wpcVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            wpc wpcVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                wpc wpcVar3 = (wpc) arrayList.get(i7);
                                if (wpcVar3.k < j4 && xpc.C0(wpcVar3.m)) {
                                    j4 = wpcVar3.k;
                                    wpcVar2 = wpcVar3;
                                }
                            }
                            if (wpcVar2 != null) {
                                document = wpcVar2.g;
                            } else {
                                document = ((wpc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    xf4.H(photoViewer.U);
                    File L = xf4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        xf4.H(photoViewer.U);
                        L = xf4.L(document, null, true, true);
                    }
                    if (L != null && L.exists()) {
                        MediaController.b0(L.toString(), photoViewer.E, 1, null, null, new xi8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        db7Var3.g3 = document;
                        arrayList2.add(db7Var3);
                        MediaController.d0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new mg1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                vp2 vp2Var = (vp2) obj3;
                cnc cncVar = (cnc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = vp2Var.P1;
                if (chat2 != null && !bf2.w(27, chat2)) {
                    z3 = true;
                }
                vp2Var.T0(cncVar, z6, z3);
                return;
            case 26:
                tw2 tw2Var = (tw2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                dk.L((Context) obj2, ki6.M0(2131745725, null), ki6.a0(null, null, 2131745726, user.first_name), ki6.M0(2131745757, null), new iw2(tw2Var, user, (byte) 1), tw2Var.r).o();
                return;
            case 27:
                yw3 yw3Var = (yw3) obj3;
                gu0 gu0Var = (gu0) obj2;
                lh7 lh7Var = (lh7) obj;
                try {
                    charSequence = ((ClipboardManager) yw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(yw3Var.getContext());
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (charSequence != null) {
                    gu0Var.setText(charSequence);
                    gu0Var.setSelection(0, gu0Var.getText().length());
                }
                lh7Var.run();
                return;
            case 28:
                mx3 mx3Var = (mx3) obj3;
                pwa pwaVar = (pwa) obj2;
                cyb cybVar5 = (cyb) obj;
                fx3 fx3Var = mx3Var.a;
                m51 m51Var = mx3Var.b;
                if (m51Var.isEnabled() && m51Var.getAlpha() >= 0.5f) {
                    if (mx3Var.n) {
                        fx3Var.m();
                        v06 v06Var4 = new v06(pwaVar, cybVar5, m51Var, false, false, true);
                        v06Var4.p0 = bm.M(280.0f);
                        fx3Var.o(null, new i97(v06Var4, fx3Var));
                        v06Var4.l0 = true;
                        v06Var4.c0();
                        return;
                    } else if (!mx3Var.e) {
                        mx3Var.B(1);
                        boolean isFocused = fx3Var.isFocused();
                        gx3 gx3Var = mx3Var.d;
                        if (fx3Var.length() <= 0) {
                            z4 = false;
                        }
                        gx3Var.B(z4, false);
                        fx3Var.requestFocus();
                        if (!isFocused) {
                            fx3Var.setSelection(fx3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (mx3Var.y) {
                            mx3Var.m(true);
                            mx3Var.y = false;
                            mx3Var.r();
                        }
                        mx3Var.z();
                        return;
                    }
                }
                return;
            default:
                bm.g((String) obj3);
                new m41(((vy0) obj2).c, (cyb) obj).k(false).j();
                return;
        }
    }
}
