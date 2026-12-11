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
        ae aeVar;
        b32 b32Var;
        boolean R0;
        db7 db7Var;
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
                ewb ewbVar = (ewb) obj;
                l61 l61Var = f0Var.W1;
                if (l61Var.e0 && !l61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        return;
                    }
                    l61Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new sc((byte) 0), new p(f0Var, ewbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new d00((Context) obj2, null, null, (kz4) obj).show();
                ((l9) obj3).dismiss();
                return;
            case 2:
                uma.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = li7.e1().edit();
                edit.putInt("mapPreviewType", uma.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((ak) obj2).s(-1, 0, true);
                ((vy0) ((xhd) obj).a).w0.run();
                return;
            case 4:
                ed edVar = (ed) obj2;
                yj yjVar = (yj) obj;
                ce ceVar = ((ce[]) obj3)[0];
                if (ceVar != null) {
                    ceVar.setOnDismissListener(null);
                }
                edVar.run();
                yjVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                k59 k59Var = (k59) obj3;
                iy0 iy0Var = (iy0) obj;
                SharedPreferences.Editor edit2 = li7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                k59Var.i(edit2);
                edit2.commit();
                uma.w1 = uma.a(new tma(k59Var));
                ConnectionsManager.setProxySettings(true, k59Var);
                ru7.e().k(283, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof hw1) {
                    hw1 hw1Var = (hw1) lastFragment;
                    hw1Var.j6();
                    UndoView undoView = hw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        iy0Var.run();
                        return;
                    }
                }
                ru7.e().k(298, 6, jh6.M0(2131746268, null));
                iy0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                am.w1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                am.g(str);
                new m41(mVar.f, null).k(false).k(true);
                return;
            case 7:
                d00 d00Var = (d00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ewb ewbVar2 = (ewb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    oz4.c(d00Var.a).e(d00Var.O1, new qd(d00Var, zArr, ewbVar2, (byte) 3));
                    return;
                }
                return;
            case 8:
                o00 o00Var = (o00) obj3;
                int i = o00Var.a;
                kz4 kz4Var = o00Var.d2;
                new kza((Context) obj2, (ewb) obj, i, kz4Var.d.title, kz4Var.h, false).show();
                o00Var.dismiss();
                return;
            case 9:
                o00 o00Var2 = (o00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ewb ewbVar3 = (ewb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    oz4.c(o00Var2.a).e(o00Var2.P1, new qd(o00Var2, zArr2, ewbVar3, (byte) 4));
                    return;
                }
                return;
            case 10:
                ((o30) obj3).n.M0((q30) obj2, (ca7) obj);
                return;
            case 11:
                g51 g51Var = (g51) obj3;
                uz5 I = uz5.I(((hw1) obj2).getLayoutContainer(), (ewb) obj, g51Var.n);
                I.b(2131232097, jh6.M0(2131753688, null), new f51(g51Var, (byte) 1), true);
                I.H();
                if (g51Var.y != null) {
                    I.b(2131232370, jh6.M0(2131753689, null), new f51(g51Var, (byte) 2), false);
                }
                I.d0(am.M(10.0f), am.M(7.0f));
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
                eVar.presentFragment(new hw1(bundle));
                q81Var.f.G.dismiss();
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            case 13:
                rjb rjbVar = (rjb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                e83 e83Var = (e83) obj;
                uz5 uz5Var = rjbVar.V0;
                if (uz5Var == null || !uz5Var.G()) {
                    gd1 gd1Var2 = new gd1(rjbVar, (byte) 0);
                    boolean p = djc.h(rjbVar.V).p();
                    if (p) {
                        gd1Var = null;
                    } else {
                        gd1Var = new gd1(rjbVar, (byte) 1);
                    }
                    uz5 I2 = uz5.I(frameLayout, e83Var, rjbVar.T0);
                    rjbVar.V0 = I2;
                    I2.p(13, am.M(200.0f), jh6.N0("StoryPeriodHint"));
                    rjbVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = jd1.Q1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            uz5 uz5Var2 = rjbVar.V0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = jh6.N0("StoryPeriodKeep");
                            } else {
                                G = jh6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = jwb.E8;
                            uz5Var2.a(0, null, str2, null, i4, i4, new ae(gd1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                aeVar = new ae(gd1Var, i3, (byte) 13);
                            } else {
                                aeVar = null;
                            }
                            uz5Var2.P(aeVar);
                            if (rjbVar.X0 == i2) {
                                rjbVar.V0.O();
                            }
                            i2++;
                        } else {
                            uz5 uz5Var3 = rjbVar.V0;
                            uz5Var3.s = (short) 0;
                            uz5Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                hw1 hw1Var2 = (hw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                ca7 ca7Var = (ca7) obj;
                if (hw1Var2.getParentActivity() != null) {
                    if (hw1Var2.d1.getVisibility() != 0 || npb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || npb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || npb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || npb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || npb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || npb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || npb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        hw1Var2.a0.u0(keyboardInlineButton, ca7Var, ca7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((hw1) obj3).Na((rg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((hw1) obj3).L8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                mb9 mb9Var = (mb9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (mb9Var == null || mb9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((hw1) obj3).N8((ys1) obj2, (boolean[]) obj);
                return;
            case 19:
                rv1 rv1Var = (rv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                td2 td2Var = (td2) obj;
                e eVar2 = rv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (td2Var.s != null) {
                    eVar2.getNotificationCenter().k(205, Long.valueOf(td2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new dv1(rv1Var, chat, (byte) 0), null);
                return;
            case 20:
                b32 b32Var2 = (b32) obj3;
                e eVar3 = (e) obj2;
                ewb ewbVar4 = (ewb) obj;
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
                    am.C3(b32Var2.A0);
                    am.C3(b32Var2.B0);
                    try {
                        d22Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!li7.s1(i5).N3() && li7.s1(i5).n4.r1.f() > b32Var2.M0) {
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
                if (b32Var2.L2 == null && (eVar4 instanceof hw1)) {
                    hw1 hw1Var3 = (hw1) eVar4;
                    if (hw1Var3.X7()) {
                        xhd I3 = ck.I(b32Var2.getContext(), hw1Var3.a(), new m12(b32Var2, j3, (byte) 0), ewbVar4);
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
                    if (!p22Var.W(true, 0, 0, j3, b32Var2.w0())) {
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
                ca7 ca7Var2 = (ca7) obj2;
                b32Var3.T0(!b32Var3.h1, true);
                TLRPC.Message message = ca7Var2.k;
                boolean z5 = b32Var3.h1;
                message.invert_media = z5;
                ((db7) obj).a(!z5, true);
                b32Var3.m1.d(ca7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (db7Var = chatAttachAlertPhotoLayout.s1) != null) {
                    db7Var.a(!b32Var3.h1, true);
                }
                b32Var3.m1.n(!b32Var3.h1);
                return;
            case 22:
                cb2 cb2Var = (cb2) obj3;
                fa9[] fa9VarArr = (fa9[]) obj2;
                xhd xhdVar = (xhd) obj;
                Integer num = (Integer) view.getTag();
                fa9 fa9Var = fa9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                fa9Var.a(z);
                fa9 fa9Var2 = fa9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fa9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                cb2Var.K0 = z3;
                ((vy0) xhdVar.a).w0.run();
                cb2Var.v0(true, true);
                return;
            case 23:
                bi2 bi2Var = (bi2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                jh7 jh7Var = (jh7) obj;
                l61 l61Var2 = bi2Var.T1;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = li7.s1(bi2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(bi2Var.a).sendRequest(updateconnectedbot, new jm(bi2Var, jh7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                ca7 ca7Var3 = (ca7) obj2;
                PhotoViewer photoViewer = ((bj2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                ArrayList arrayList = ((qnc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            snc sncVar = (snc) obj4;
                            if (sncVar.b()) {
                                document = sncVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            snc sncVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                snc sncVar3 = (snc) arrayList.get(i7);
                                if (sncVar3.k < j4 && tnc.C0(sncVar3.m)) {
                                    j4 = sncVar3.k;
                                    sncVar2 = sncVar3;
                                }
                            }
                            if (sncVar2 != null) {
                                document = sncVar2.g;
                            } else {
                                document = ((snc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    gf4.H(photoViewer.U);
                    File L = gf4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        gf4.H(photoViewer.U);
                        L = gf4.L(document, null, true, true);
                    }
                    if (L != null && L.exists()) {
                        MediaController.c0(L.toString(), photoViewer.E, 1, null, null, new qh8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ca7Var3.f3 = document;
                        arrayList2.add(ca7Var3);
                        MediaController.e0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new ig1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                jp2 jp2Var = (jp2) obj3;
                xkc xkcVar = (xkc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = jp2Var.P1;
                if (chat2 != null && !ve2.w(27, chat2)) {
                    z3 = true;
                }
                jp2Var.T0(xkcVar, z6, z3);
                return;
            case 26:
                gw2 gw2Var = (gw2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ck.L((Context) obj2, jh6.M0(2131745741, null), jh6.a0(null, null, 2131745742, user.first_name), jh6.M0(2131745773, null), new wv2(gw2Var, user, (byte) 1), gw2Var.r).o();
                return;
            case 27:
                hw3 hw3Var = (hw3) obj3;
                gu0 gu0Var = (gu0) obj2;
                ig7 ig7Var = (ig7) obj;
                try {
                    charSequence = ((ClipboardManager) hw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(hw3Var.getContext());
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (charSequence != null) {
                    gu0Var.setText(charSequence);
                    gu0Var.setSelection(0, gu0Var.getText().length());
                }
                ig7Var.run();
                return;
            case 28:
                vw3 vw3Var = (vw3) obj3;
                bva bvaVar = (bva) obj2;
                ewb ewbVar5 = (ewb) obj;
                pw3 pw3Var = vw3Var.a;
                m51 m51Var = vw3Var.b;
                if (m51Var.isEnabled() && m51Var.getAlpha() >= 0.5f) {
                    if (vw3Var.n) {
                        pw3Var.m();
                        uz5 uz5Var4 = new uz5(bvaVar, ewbVar5, m51Var, false, false, true);
                        uz5Var4.p0 = am.M(280.0f);
                        pw3Var.o(null, new h87(uz5Var4, pw3Var));
                        uz5Var4.l0 = true;
                        uz5Var4.c0();
                        return;
                    } else if (!vw3Var.e) {
                        vw3Var.B(1);
                        boolean isFocused = pw3Var.isFocused();
                        qw3 qw3Var = vw3Var.d;
                        if (pw3Var.length() <= 0) {
                            z4 = false;
                        }
                        qw3Var.B(z4, false);
                        pw3Var.requestFocus();
                        if (!isFocused) {
                            pw3Var.setSelection(pw3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (vw3Var.y) {
                            vw3Var.m(true);
                            vw3Var.y = false;
                            vw3Var.r();
                        }
                        vw3Var.z();
                        return;
                    }
                }
                return;
            default:
                vt6 vt6Var = (vt6) obj2;
                gx4 gx4Var = (gx4) obj;
                kx4 kx4Var = ((ex4) obj3).c;
                ArrayList arrayList3 = kx4Var.k0;
                if (arrayList3.contains(vt6Var)) {
                    arrayList3.remove(vt6Var);
                } else if (arrayList3.size() + 1 > kx4Var.S) {
                    int i8 = -kx4Var.O;
                    kx4Var.O = i8;
                    am.D3(i8, gx4Var, null);
                    gy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(vt6Var);
                }
                am.Y3(kx4Var.d);
                kx4Var.k();
                return;
        }
    }
}
