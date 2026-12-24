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
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.tlgen.TLMethod_aicompose_saveTone;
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
        u22 u22Var;
        boolean R0;
        gd7 gd7Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        long j = 0;
        ry0 ry0Var = null;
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
                k0c k0cVar = (k0c) obj;
                l61 l61Var = f0Var.W1;
                if (l61Var.e0 && !l61Var.R) {
                    if (f0Var.U0()) {
                        f0Var.dismiss();
                        return;
                    }
                    l61Var.setLoading(true);
                    TLMethod_aicompose_saveTone tLMethod_aicompose_saveTone = new TLMethod_aicompose_saveTone();
                    tLMethod_aicompose_saveTone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(tLMethod_aicompose_saveTone, new tc((byte) 0), new p(f0Var, k0cVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new f00((Context) obj2, null, null, (h05) obj).show();
                ((m9) obj3).dismiss();
                return;
            case 2:
                hqa.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putInt("mapPreviewType", hqa.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((bk) obj2).F(-1, 0, true);
                ((ry0) ((mnd) obj).b).w0.run();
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
                l89 l89Var = (l89) obj3;
                ey0 ey0Var = (ey0) obj;
                SharedPreferences.Editor edit2 = pk7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                l89Var.i(edit2);
                edit2.commit();
                hqa.y1 = hqa.a(new gqa(l89Var));
                ConnectionsManager.setProxySettings(true, l89Var);
                xw7.e().k(286, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof zv1) {
                    zv1 zv1Var = (zv1) lastFragment;
                    zv1Var.h6();
                    UndoView undoView = zv1Var.O3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        ey0Var.run();
                        return;
                    }
                }
                xw7.e().k(301, 6, wi6.M0(2131746202, null));
                ey0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                bm.x1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                bm.g(str);
                new j41(mVar.f, null).k(false).k(true);
                return;
            case 7:
                f00 f00Var = (f00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                k0c k0cVar2 = (k0c) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    l05.c(f00Var.a).e(f00Var.O1, new rd(f00Var, zArr, k0cVar2, (byte) 3));
                    return;
                }
                return;
            case 8:
                q00 q00Var = (q00) obj3;
                int i = q00Var.a;
                h05 h05Var = q00Var.d2;
                new u2b((Context) obj2, (k0c) obj, i, h05Var.d.title, h05Var.h, false).show();
                q00Var.dismiss();
                return;
            case 9:
                q00 q00Var2 = (q00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                k0c k0cVar3 = (k0c) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    l05.c(q00Var2.a).e(q00Var2.P1, new rd(q00Var2, zArr2, k0cVar3, (byte) 4));
                    return;
                }
                return;
            case 10:
                ((o30) obj3).n.N0((q30) obj2, (fc7) obj);
                return;
            case 11:
                d51 d51Var = (d51) obj3;
                g16 I = g16.I(((zv1) obj2).getLayoutContainer(), (k0c) obj, d51Var.n);
                I.b(2131232101, wi6.M0(2131753688, null), new c51(d51Var, (byte) 1), true);
                I.H();
                if (d51Var.y != null) {
                    I.b(2131232374, wi6.M0(2131753689, null), new c51(d51Var, (byte) 2), false);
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
                eVar.presentFragment(new zv1(bundle));
                q81Var.f.G.dismiss();
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            case 13:
                onb onbVar = (onb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                n83 n83Var = (n83) obj;
                g16 g16Var = onbVar.V0;
                if (g16Var == null || !g16Var.G()) {
                    gd1 gd1Var2 = new gd1(onbVar, (byte) 0);
                    boolean p = znc.h(onbVar.V).p();
                    if (p) {
                        gd1Var = null;
                    } else {
                        gd1Var = new gd1(onbVar, (byte) 1);
                    }
                    g16 I2 = g16.I(frameLayout, n83Var, onbVar.T0);
                    onbVar.V0 = I2;
                    I2.p(13, bm.M(200.0f), wi6.N0("StoryPeriodHint"));
                    onbVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = jd1.Q1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            g16 g16Var2 = onbVar.V0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = wi6.N0("StoryPeriodKeep");
                            } else {
                                G = wi6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = p0c.y8;
                            g16Var2.a(0, null, str2, null, i4, i4, new be(gd1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                beVar = new be(gd1Var, i3, (byte) 13);
                            } else {
                                beVar = null;
                            }
                            g16Var2.P(beVar);
                            if (onbVar.X0 == i2) {
                                onbVar.V0.O();
                            }
                            i2++;
                        } else {
                            g16 g16Var3 = onbVar.V0;
                            g16Var3.s = (short) 0;
                            g16Var3.c0();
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
                fc7 fc7Var = (fc7) obj;
                if (zv1Var2.getParentActivity() != null) {
                    if (zv1Var2.e1.getVisibility() != 0 || rtb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rtb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || rtb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || rtb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || rtb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || rtb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rtb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        zv1Var2.b0.v0(keyboardInlineButton, fc7Var, fc7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((zv1) obj3).La((rg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((zv1) obj3).J8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                pe9 pe9Var = (pe9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (pe9Var == null || pe9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((zv1) obj3).L8((rs1) obj2, (boolean[]) obj);
                return;
            case 19:
                jv1 jv1Var = (jv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                yd2 yd2Var = (yd2) obj;
                e eVar2 = jv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (yd2Var.s != null) {
                    eVar2.getNotificationCenter().k(208, Long.valueOf(yd2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new vu1(jv1Var, chat, (byte) 0), null);
                return;
            case 20:
                u22 u22Var2 = (u22) obj3;
                e eVar3 = (e) obj2;
                k0c k0cVar4 = (k0c) obj;
                e eVar4 = u22Var2.k1;
                int i5 = u22Var2.N2;
                w12 w12Var = u22Var2.R1;
                py1 py1Var = u22Var2.m1;
                if (py1Var != null) {
                    j = py1Var.i();
                }
                long j3 = j;
                u22Var2.W1 = j3;
                w12Var.setEffect(j3);
                if (u22Var2.L0 - u22Var2.M0 < 0) {
                    bm.D3(u22Var2.A0);
                    bm.D3(u22Var2.B0);
                    try {
                        w12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!pk7.u1(i5).P3() && pk7.u1(i5).n4.w1.f() > u22Var2.M0) {
                        u22Var2.b1(eVar3);
                    }
                    py1 py1Var2 = u22Var2.m1;
                    if (py1Var2 != null) {
                        py1Var2.f(false);
                        u22Var2.m1 = null;
                        return;
                    }
                    return;
                }
                if (u22Var2.L2 == null && (eVar4 instanceof zv1)) {
                    zv1 zv1Var3 = (zv1) eVar4;
                    if (zv1Var3.U7()) {
                        mnd I3 = dk.I(u22Var2.getContext(), zv1Var3.a(), new f12(u22Var2, j3, (byte) 0), k0cVar4);
                        if (I3 != null) {
                            ry0Var = (ry0) I3.b;
                        }
                        u22Var2.n1 = ry0Var;
                        u22Var = u22Var2;
                        u22Var.T0(false, false);
                        return;
                    }
                }
                i22 i22Var = u22Var2.H1;
                if (i22Var != u22Var2.p1 && i22Var != u22Var2.w1) {
                    if (!i22Var.W(true, 0, 0, j3, u22Var2.w0())) {
                        u22Var2.F4 = true;
                        u22Var2.dismiss();
                    }
                    u22Var = u22Var2;
                    R0 = false;
                } else {
                    u22Var = u22Var2;
                    R0 = u22Var.R0(true, 0, 0, j3, u22Var2.w0());
                }
                py1 py1Var3 = u22Var.m1;
                if (py1Var3 != null) {
                    py1Var3.f(!R0);
                    u22Var.m1 = null;
                }
                u22Var.T0(false, false);
                return;
            case 21:
                u22 u22Var3 = (u22) obj3;
                fc7 fc7Var2 = (fc7) obj2;
                u22Var3.T0(!u22Var3.h1, true);
                TLRPC.Message message = fc7Var2.k;
                boolean z5 = u22Var3.h1;
                message.invert_media = z5;
                ((gd7) obj).a(!z5, true);
                u22Var3.m1.d(fc7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (gd7Var = chatAttachAlertPhotoLayout.y1) != null) {
                    gd7Var.a(!u22Var3.h1, true);
                }
                u22Var3.m1.n(!u22Var3.h1);
                return;
            case 22:
                eb2 eb2Var = (eb2) obj3;
                id9[] id9VarArr = (id9[]) obj2;
                mnd mndVar = (mnd) obj;
                Integer num = (Integer) view.getTag();
                id9 id9Var = id9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                id9Var.a(z);
                id9 id9Var2 = id9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                id9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                eb2Var.L0 = z3;
                ((ry0) mndVar.b).w0.run();
                eb2Var.v0(true, true);
                return;
            case 23:
                ni2 ni2Var = (ni2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                cm7 cm7Var = (cm7) obj;
                l61 l61Var2 = ni2Var.T1;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.deleted = true;
                    tLMethod_account_updateConnectedBot.bot = pk7.u1(ni2Var.a).q1(tL_connectedBot.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(ni2Var.a).sendRequest(tLMethod_account_updateConnectedBot, new km(ni2Var, cm7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                fc7 fc7Var3 = (fc7) obj2;
                PhotoViewer photoViewer = ((nj2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                ArrayList arrayList = ((zsc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            btc btcVar = (btc) obj4;
                            if (btcVar.b()) {
                                document = btcVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            btc btcVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                btc btcVar3 = (btc) arrayList.get(i7);
                                if (btcVar3.k < j4 && ctc.C0(btcVar3.m)) {
                                    j4 = btcVar3.k;
                                    btcVar2 = btcVar3;
                                }
                            }
                            if (btcVar2 != null) {
                                document = btcVar2.g;
                            } else {
                                document = ((btc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    uf4.I(photoViewer.U);
                    File M = uf4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        uf4.I(photoViewer.U);
                        M = uf4.M(document, null, true, true);
                    }
                    if (M != null && M.exists()) {
                        MediaController.b0(M.toString(), photoViewer.E, 1, null, null, new mk8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        fc7Var3.m3 = document;
                        arrayList2.add(fc7Var3);
                        MediaController.d0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new jg1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                tp2 tp2Var = (tp2) obj3;
                cqc cqcVar = (cqc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = tp2Var.P1;
                if (chat2 != null && !bf2.w(27, chat2)) {
                    z3 = true;
                }
                tp2Var.U0(cqcVar, z6, z3);
                return;
            case 26:
                qw2 qw2Var = (qw2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                dk.L((Context) obj2, wi6.M0(2131745675, null), wi6.a0(null, null, 2131745676, user.first_name), wi6.M0(2131745707, null), new gw2(qw2Var, user, (byte) 1), qw2Var.r).o();
                return;
            case 27:
                zw3 zw3Var = (zw3) obj3;
                cu0 cu0Var = (cu0) obj2;
                oi7 oi7Var = (oi7) obj;
                try {
                    charSequence = ((ClipboardManager) zw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(zw3Var.getContext());
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (charSequence != null) {
                    cu0Var.setText(charSequence);
                    cu0Var.setSelection(0, cu0Var.getText().length());
                }
                oi7Var.run();
                return;
            case 28:
                nx3 nx3Var = (nx3) obj3;
                oya oyaVar = (oya) obj2;
                k0c k0cVar5 = (k0c) obj;
                hx3 hx3Var = nx3Var.a;
                j51 j51Var = nx3Var.b;
                if (j51Var.isEnabled() && j51Var.getAlpha() >= 0.5f) {
                    if (nx3Var.n) {
                        hx3Var.m();
                        g16 g16Var4 = new g16(oyaVar, k0cVar5, j51Var, false, false, true);
                        g16Var4.p0 = bm.M(280.0f);
                        hx3Var.o(null, new ka7(g16Var4, hx3Var));
                        g16Var4.l0 = true;
                        g16Var4.c0();
                        return;
                    } else if (!nx3Var.e) {
                        nx3Var.B(1);
                        boolean isFocused = hx3Var.isFocused();
                        ix3 ix3Var = nx3Var.d;
                        if (hx3Var.length() <= 0) {
                            z4 = false;
                        }
                        ix3Var.B(z4, false);
                        hx3Var.requestFocus();
                        if (!isFocused) {
                            hx3Var.setSelection(hx3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (nx3Var.y) {
                            nx3Var.m(true);
                            nx3Var.y = false;
                            nx3Var.r();
                        }
                        nx3Var.z();
                        return;
                    }
                }
                return;
            default:
                xv6 xv6Var = (xv6) obj2;
                dy4 dy4Var = (dy4) obj;
                hy4 hy4Var = ((by4) obj3).c;
                ArrayList arrayList3 = hy4Var.k0;
                if (arrayList3.contains(xv6Var)) {
                    arrayList3.remove(xv6Var);
                } else if (arrayList3.size() + 1 > hy4Var.S) {
                    int i8 = -hy4Var.O;
                    hy4Var.O = i8;
                    bm.E3(i8, dy4Var, null);
                    cy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(xv6Var);
                }
                bm.Z3(hy4Var.d);
                hy4Var.k();
                return;
        }
    }
}
