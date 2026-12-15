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
        xb7 xb7Var;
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
                rxb rxbVar = (rxb) obj;
                o61 o61Var = f0Var.W1;
                if (o61Var.e0 && !o61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        return;
                    }
                    o61Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new tc((byte) 0), new p(f0Var, rxbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new e00((Context) obj2, null, null, (yz4) obj).show();
                ((m9) obj3).dismiss();
                return;
            case 2:
                doa.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = ij7.e1().edit();
                edit.putInt("mapPreviewType", doa.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.J0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((bk) obj2).H(-1, 0, true);
                ((vy0) ((rjd) obj).a).w0.run();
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
                l69 l69Var = (l69) obj3;
                iy0 iy0Var = (iy0) obj;
                SharedPreferences.Editor edit2 = ij7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                l69Var.i(edit2);
                edit2.commit();
                doa.x1 = doa.a(new coa(l69Var));
                ConnectionsManager.setProxySettings(true, l69Var);
                ov7.e().k(283, new Object[0]);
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
                ov7.e().k(298, 6, fi6.M0(2131746252, null));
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
                rxb rxbVar2 = (rxb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    c05.c(e00Var.a).e(e00Var.O1, new rd(e00Var, zArr, rxbVar2, (byte) 3));
                    return;
                }
                return;
            case 8:
                p00 p00Var = (p00) obj3;
                int i = p00Var.a;
                yz4 yz4Var = p00Var.d2;
                new u0b((Context) obj2, (rxb) obj, i, yz4Var.d.title, yz4Var.h, false).show();
                p00Var.dismiss();
                return;
            case 9:
                p00 p00Var2 = (p00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                rxb rxbVar3 = (rxb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    c05.c(p00Var2.a).e(p00Var2.P1, new rd(p00Var2, zArr2, rxbVar3, (byte) 4));
                    return;
                }
                return;
            case 10:
                ((o30) obj3).n.M0((q30) obj2, (xa7) obj);
                return;
            case 11:
                g51 g51Var = (g51) obj3;
                q06 I = q06.I(((gw1) obj2).getLayoutContainer(), (rxb) obj, g51Var.n);
                I.b(2131232097, fi6.M0(2131753688, null), new f51(g51Var, (byte) 1), true);
                I.H();
                if (g51Var.y != null) {
                    I.b(2131232370, fi6.M0(2131753689, null), new f51(g51Var, (byte) 2), false);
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
                dlb dlbVar = (dlb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                s83 s83Var = (s83) obj;
                q06 q06Var = dlbVar.V0;
                if (q06Var == null || !q06Var.G()) {
                    jd1 jd1Var2 = new jd1(dlbVar, (byte) 0);
                    boolean p = wkc.h(dlbVar.V).p();
                    if (p) {
                        jd1Var = null;
                    } else {
                        jd1Var = new jd1(dlbVar, (byte) 1);
                    }
                    q06 I2 = q06.I(frameLayout, s83Var, dlbVar.T0);
                    dlbVar.V0 = I2;
                    I2.p(13, bm.M(200.0f), fi6.N0("StoryPeriodHint"));
                    dlbVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = md1.Q1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            q06 q06Var2 = dlbVar.V0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = fi6.N0("StoryPeriodKeep");
                            } else {
                                G = fi6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = vxb.y8;
                            q06Var2.a(0, null, str2, null, i4, i4, new be(jd1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                beVar = new be(jd1Var, i3, (byte) 13);
                            } else {
                                beVar = null;
                            }
                            q06Var2.P(beVar);
                            if (dlbVar.X0 == i2) {
                                dlbVar.V0.O();
                            }
                            i2++;
                        } else {
                            q06 q06Var3 = dlbVar.V0;
                            q06Var3.s = (short) 0;
                            q06Var3.c0();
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
                xa7 xa7Var = (xa7) obj;
                if (gw1Var2.getParentActivity() != null) {
                    if (gw1Var2.d1.getVisibility() != 0 || yqb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || yqb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || yqb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || yqb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || yqb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || yqb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || yqb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        gw1Var2.a0.u0(keyboardInlineButton, xa7Var, xa7Var, null);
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
                nc9 nc9Var = (nc9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (nc9Var == null || nc9Var.x) {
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
                rxb rxbVar4 = (rxb) obj;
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
                    if (!ij7.s1(i5).N3() && ij7.s1(i5).n4.q1.f() > b32Var2.M0) {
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
                        rjd I3 = dk.I(b32Var2.getContext(), gw1Var3.a(), new m12(b32Var2, j3, (byte) 0), rxbVar4);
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
                xa7 xa7Var2 = (xa7) obj2;
                b32Var3.T0(!b32Var3.h1, true);
                TLRPC.Message message = xa7Var2.k;
                boolean z5 = b32Var3.h1;
                message.invert_media = z5;
                ((xb7) obj).a(!z5, true);
                b32Var3.m1.d(xa7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (xb7Var = chatAttachAlertPhotoLayout.E1) != null) {
                    xb7Var.a(!b32Var3.h1, true);
                }
                b32Var3.m1.n(!b32Var3.h1);
                return;
            case 22:
                fb2 fb2Var = (fb2) obj3;
                gb9[] gb9VarArr = (gb9[]) obj2;
                rjd rjdVar = (rjd) obj;
                Integer num = (Integer) view.getTag();
                gb9 gb9Var = gb9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                gb9Var.a(z);
                gb9 gb9Var2 = gb9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gb9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                fb2Var.K0 = z3;
                ((vy0) rjdVar.a).w0.run();
                fb2Var.v0(true, true);
                return;
            case 23:
                ni2 ni2Var = (ni2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                gi7 gi7Var = (gi7) obj;
                o61 o61Var2 = ni2Var.T1;
                if (!o61Var2.R) {
                    o61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ij7.s1(ni2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(ni2Var.a).sendRequest(updateconnectedbot, new km(ni2Var, gi7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                xa7 xa7Var3 = (xa7) obj2;
                PhotoViewer photoViewer = ((nj2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.f9;
                ArrayList arrayList = ((jpc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            lpc lpcVar = (lpc) obj4;
                            if (lpcVar.b()) {
                                document = lpcVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            lpc lpcVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                lpc lpcVar3 = (lpc) arrayList.get(i7);
                                if (lpcVar3.k < j4 && mpc.C0(lpcVar3.m)) {
                                    j4 = lpcVar3.k;
                                    lpcVar2 = lpcVar3;
                                }
                            }
                            if (lpcVar2 != null) {
                                document = lpcVar2.g;
                            } else {
                                document = ((lpc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    uf4.H(photoViewer.U);
                    File L = uf4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        uf4.H(photoViewer.U);
                        L = uf4.L(document, null, true, true);
                    }
                    if (L != null && L.exists()) {
                        MediaController.b0(L.toString(), photoViewer.E, 1, null, null, new ri8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        xa7Var3.g3 = document;
                        arrayList2.add(xa7Var3);
                        MediaController.d0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new mg1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                vp2 vp2Var = (vp2) obj3;
                qmc qmcVar = (qmc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = vp2Var.P1;
                if (chat2 != null && !bf2.w(27, chat2)) {
                    z3 = true;
                }
                vp2Var.T0(qmcVar, z6, z3);
                return;
            case 26:
                tw2 tw2Var = (tw2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                dk.L((Context) obj2, fi6.M0(2131745725, null), fi6.a0(null, null, 2131745726, user.first_name), fi6.M0(2131745757, null), new iw2(tw2Var, user, (byte) 1), tw2Var.r).o();
                return;
            case 27:
                vw3 vw3Var = (vw3) obj3;
                gu0 gu0Var = (gu0) obj2;
                fh7 fh7Var = (fh7) obj;
                try {
                    charSequence = ((ClipboardManager) vw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vw3Var.getContext());
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (charSequence != null) {
                    gu0Var.setText(charSequence);
                    gu0Var.setSelection(0, gu0Var.getText().length());
                }
                fh7Var.run();
                return;
            case 28:
                jx3 jx3Var = (jx3) obj3;
                jwa jwaVar = (jwa) obj2;
                rxb rxbVar5 = (rxb) obj;
                cx3 cx3Var = jx3Var.a;
                m51 m51Var = jx3Var.b;
                if (m51Var.isEnabled() && m51Var.getAlpha() >= 0.5f) {
                    if (jx3Var.n) {
                        cx3Var.m();
                        q06 q06Var4 = new q06(jwaVar, rxbVar5, m51Var, false, false, true);
                        q06Var4.p0 = bm.M(280.0f);
                        cx3Var.o(null, new c97(q06Var4, cx3Var));
                        q06Var4.l0 = true;
                        q06Var4.c0();
                        return;
                    } else if (!jx3Var.e) {
                        jx3Var.B(1);
                        boolean isFocused = cx3Var.isFocused();
                        dx3 dx3Var = jx3Var.d;
                        if (cx3Var.length() <= 0) {
                            z4 = false;
                        }
                        dx3Var.B(z4, false);
                        cx3Var.requestFocus();
                        if (!isFocused) {
                            cx3Var.setSelection(cx3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (jx3Var.y) {
                            jx3Var.m(true);
                            jx3Var.y = false;
                            jx3Var.r();
                        }
                        jx3Var.z();
                        return;
                    }
                }
                return;
            default:
                bm.g((String) obj3);
                new m41(((vy0) obj2).c, (rxb) obj).k(false).j();
                return;
        }
    }
}
