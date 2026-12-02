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
        vc1 vc1Var;
        String G;
        ge geVar;
        w22 w22Var;
        boolean R0;
        u97 u97Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        int i = 4;
        long j = 0;
        ky0 ky0Var = null;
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
                stb stbVar = (stb) obj;
                a61 a61Var = f0Var.W1;
                if (a61Var.e0 && !a61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        return;
                    }
                    a61Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new pc((byte) 0), new p(f0Var, stbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new sz((Context) obj2, null, null, (ty4) obj).show();
                ((j9) obj3).dismiss();
                return;
            case 2:
                mka.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = zg7.e1().edit();
                edit.putInt("mapPreviewType", mka.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((oj) obj2).y(-1, 0, true);
                ((ky0) ((sfd) obj).a).w0.run();
                return;
            case 4:
                bd bdVar = (bd) obj2;
                mj mjVar = (mj) obj;
                pd pdVar = ((pd[]) obj3)[0];
                if (pdVar != null) {
                    pdVar.setOnDismissListener(null);
                }
                bdVar.run();
                mjVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                t29 t29Var = (t29) obj3;
                xx0 xx0Var = (xx0) obj;
                SharedPreferences.Editor edit2 = zg7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                t29Var.i(edit2);
                edit2.commit();
                mka.w1 = mka.a(new lka(t29Var));
                ConnectionsManager.setProxySettings(true, t29Var);
                es7.e().k(281, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof bw1) {
                    bw1 bw1Var = (bw1) lastFragment;
                    bw1Var.i6();
                    UndoView undoView = bw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        xx0Var.run();
                        return;
                    }
                }
                es7.e().k(296, 6, pf6.M0(2131746324, null));
                xx0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                ol.u1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                ol.g(str);
                new b41(mVar.f, null).k(false).k(true);
                return;
            case 7:
                sz szVar = (sz) obj3;
                boolean[] zArr = (boolean[]) obj2;
                stb stbVar2 = (stb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    xy4.c(szVar.a).e(szVar.O1, new st(szVar, zArr, stbVar2, (byte) 2));
                    return;
                }
                return;
            case 8:
                d00 d00Var = (d00) obj3;
                int i2 = d00Var.a;
                ty4 ty4Var = d00Var.d2;
                new ywa((Context) obj2, (stb) obj, i2, ty4Var.d.title, ty4Var.h, false).show();
                d00Var.dismiss();
                return;
            case 9:
                d00 d00Var2 = (d00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                stb stbVar3 = (stb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    xy4.c(d00Var2.a).e(d00Var2.P1, new st(d00Var2, zArr2, stbVar3, (byte) 3));
                    return;
                }
                return;
            case 10:
                ((e30) obj3).n.M0((g30) obj2, (t87) obj);
                return;
            case 11:
                v41 v41Var = (v41) obj3;
                cy5 I = cy5.I(((bw1) obj2).getLayoutContainer(), (stb) obj, v41Var.n);
                I.b(2131232095, pf6.M0(2131753687, null), new u41(v41Var, (byte) 1), true);
                I.H();
                if (v41Var.y != null) {
                    I.b(2131232368, pf6.M0(2131753688, null), new u41(v41Var, (byte) 2), false);
                }
                I.d0(ol.M(10.0f), ol.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                f81 f81Var = (f81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                a81 a81Var = ((n81) obj2).d;
                long j2 = a81Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", a81Var.g);
                eVar.presentFragment(new bw1(bundle));
                f81Var.f.G.dismiss();
                m8 m8Var = f81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            case 13:
                ehb ehbVar = (ehb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                w73 w73Var = (w73) obj;
                cy5 cy5Var = ehbVar.V0;
                if (cy5Var == null || !cy5Var.G()) {
                    vc1 vc1Var2 = new vc1(ehbVar, (byte) 0);
                    boolean p = ygc.h(ehbVar.V).p();
                    if (p) {
                        vc1Var = null;
                    } else {
                        vc1Var = new vc1(ehbVar, (byte) 1);
                    }
                    cy5 I2 = cy5.I(frameLayout, w73Var, ehbVar.T0);
                    ehbVar.V0 = I2;
                    I2.p(13, ol.M(200.0f), pf6.N0("StoryPeriodHint"));
                    ehbVar.V0.k();
                    int i3 = 0;
                    while (true) {
                        int[] iArr = yc1.Q1;
                        if (i3 < i) {
                            int i4 = iArr[i3];
                            cy5 cy5Var2 = ehbVar.V0;
                            if (i4 == Integer.MAX_VALUE) {
                                G = pf6.N0("StoryPeriodKeep");
                            } else {
                                G = pf6.G(i4 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i5 = xtb.E8;
                            cy5Var2.a(0, null, str2, null, i5, i5, new ge(vc1Var2, i4, (byte) 11));
                            if (!p && i4 != 86400 && i4 != Integer.MAX_VALUE) {
                                geVar = new ge(vc1Var, i4, (byte) 12);
                            } else {
                                geVar = null;
                            }
                            cy5Var2.P(geVar);
                            if (ehbVar.X0 == i3) {
                                ehbVar.V0.O();
                            }
                            i3++;
                            i = 4;
                        } else {
                            cy5 cy5Var3 = ehbVar.V0;
                            cy5Var3.s = (short) 0;
                            cy5Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                bw1 bw1Var2 = (bw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                t87 t87Var = (t87) obj;
                if (bw1Var2.getParentActivity() != null) {
                    if (bw1Var2.d1.getVisibility() != 0 || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        bw1Var2.a0.v0(keyboardInlineButton, t87Var, t87Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((bw1) obj3).Ma((gg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((bw1) obj3).K8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                y89 y89Var = (y89) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (y89Var == null || y89Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((bw1) obj3).M8((ps1) obj2, (boolean[]) obj);
                return;
            case 19:
                lv1 lv1Var = (lv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                ld2 ld2Var = (ld2) obj;
                e eVar2 = lv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (ld2Var.w != null) {
                    eVar2.getNotificationCenter().k(203, Long.valueOf(ld2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new xu1(lv1Var, chat, (byte) 0), null);
                return;
            case 20:
                w22 w22Var2 = (w22) obj3;
                e eVar3 = (e) obj2;
                stb stbVar4 = (stb) obj;
                e eVar4 = w22Var2.k1;
                int i6 = w22Var2.N2;
                y12 y12Var = w22Var2.R1;
                qy1 qy1Var = w22Var2.m1;
                if (qy1Var != null) {
                    j = qy1Var.i();
                }
                long j3 = j;
                w22Var2.W1 = j3;
                y12Var.setEffect(j3);
                if (w22Var2.L0 - w22Var2.M0 < 0) {
                    ol.A3(w22Var2.A0);
                    ol.A3(w22Var2.B0);
                    try {
                        y12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!zg7.s1(i6).L3() && zg7.s1(i6).l4.q1.f() > w22Var2.M0) {
                        w22Var2.b1(eVar3);
                    }
                    qy1 qy1Var2 = w22Var2.m1;
                    if (qy1Var2 != null) {
                        qy1Var2.f(false);
                        w22Var2.m1 = null;
                        return;
                    }
                    return;
                }
                if (w22Var2.L2 == null && (eVar4 instanceof bw1)) {
                    bw1 bw1Var3 = (bw1) eVar4;
                    if (bw1Var3.W7()) {
                        sfd I3 = qj.I(w22Var2.getContext(), bw1Var3.a(), new h12(w22Var2, j3, (byte) 0), stbVar4);
                        if (I3 != null) {
                            ky0Var = (ky0) I3.a;
                        }
                        w22Var2.n1 = ky0Var;
                        w22Var = w22Var2;
                        w22Var.T0(false, false);
                        return;
                    }
                }
                k22 k22Var = w22Var2.H1;
                if (k22Var != w22Var2.p1 && k22Var != w22Var2.w1) {
                    if (!k22Var.W(true, 0, 0, j3, w22Var2.w0())) {
                        w22Var2.F4 = true;
                        w22Var2.dismiss();
                    }
                    w22Var = w22Var2;
                    R0 = false;
                } else {
                    w22Var = w22Var2;
                    R0 = w22Var.R0(true, 0, 0, j3, w22Var2.w0());
                }
                qy1 qy1Var3 = w22Var.m1;
                if (qy1Var3 != null) {
                    qy1Var3.f(!R0);
                    w22Var.m1 = null;
                }
                w22Var.T0(false, false);
                return;
            case 21:
                w22 w22Var3 = (w22) obj3;
                t87 t87Var2 = (t87) obj2;
                w22Var3.T0(!w22Var3.h1, true);
                TLRPC.Message message = t87Var2.k;
                boolean z5 = w22Var3.h1;
                message.invert_media = z5;
                ((u97) obj).a(!z5, true);
                w22Var3.m1.d(t87Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (u97Var = chatAttachAlertPhotoLayout.s1) != null) {
                    u97Var.a(!w22Var3.h1, true);
                }
                w22Var3.m1.n(!w22Var3.h1);
                return;
            case 22:
                ua2 ua2Var = (ua2) obj3;
                r79[] r79VarArr = (r79[]) obj2;
                sfd sfdVar = (sfd) obj;
                Integer num = (Integer) view.getTag();
                r79 r79Var = r79VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                r79Var.a(z);
                r79 r79Var2 = r79VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r79Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                ua2Var.K0 = z3;
                ((ky0) sfdVar.a).w0.run();
                ua2Var.u0(true, true);
                return;
            case 23:
                th2 th2Var = (th2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                ni7 ni7Var = (ni7) obj;
                a61 a61Var2 = th2Var.T1;
                if (!a61Var2.R) {
                    a61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = zg7.s1(th2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(th2Var.a).sendRequest(updateconnectedbot, new xl(th2Var, ni7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                t87 t87Var3 = (t87) obj2;
                PhotoViewer photoViewer = ((si2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                ArrayList arrayList = ((jlc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            llc llcVar = (llc) obj4;
                            if (llcVar.b()) {
                                document = llcVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            llc llcVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                llc llcVar3 = (llc) arrayList.get(i8);
                                if (llcVar3.k < j4 && mlc.C0(llcVar3.m)) {
                                    j4 = llcVar3.k;
                                    llcVar2 = llcVar3;
                                }
                            }
                            if (llcVar2 != null) {
                                document = llcVar2.g;
                            } else {
                                document = ((llc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    qe4.H(photoViewer.U);
                    File L = qe4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        qe4.H(photoViewer.U);
                        L = qe4.L(document, null, true, true);
                    }
                    if (L != null && L.exists()) {
                        MediaController.f0(L.toString(), photoViewer.E, 1, null, null, new ff8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        t87Var3.f3 = document;
                        arrayList2.add(t87Var3);
                        MediaController.h0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new ag1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                zo2 zo2Var = (zo2) obj3;
                qic qicVar = (qic) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = zo2Var.P1;
                if (chat2 != null && !ne2.w(27, chat2)) {
                    z3 = true;
                }
                zo2Var.T0(qicVar, z6, z3);
                return;
            case 26:
                yv2 yv2Var = (yv2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                qj.L((Context) obj2, pf6.M0(2131745800, null), pf6.a0(null, null, 2131745801, user.first_name), pf6.M0(2131745832, null), new ov2(yv2Var, user, (byte) 1), yv2Var.r).o();
                return;
            case 27:
                zv3 zv3Var = (zv3) obj3;
                vt0 vt0Var = (vt0) obj2;
                ze7 ze7Var = (ze7) obj;
                try {
                    charSequence = ((ClipboardManager) zv3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(zv3Var.getContext());
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (charSequence != null) {
                    vt0Var.setText(charSequence);
                    vt0Var.setSelection(0, vt0Var.getText().length());
                }
                ze7Var.run();
                return;
            case 28:
                nw3 nw3Var = (nw3) obj3;
                psa psaVar = (psa) obj2;
                stb stbVar5 = (stb) obj;
                gw3 gw3Var = nw3Var.a;
                b51 b51Var = nw3Var.b;
                if (b51Var.isEnabled() && b51Var.getAlpha() >= 0.5f) {
                    if (nw3Var.n) {
                        gw3Var.m();
                        cy5 cy5Var4 = new cy5(psaVar, stbVar5, b51Var, false, false, true);
                        cy5Var4.i0 = ol.M(280.0f);
                        gw3Var.o(null, new y67(cy5Var4, gw3Var));
                        cy5Var4.f0 = true;
                        cy5Var4.c0();
                        return;
                    } else if (!nw3Var.e) {
                        nw3Var.B(1);
                        boolean isFocused = gw3Var.isFocused();
                        hw3 hw3Var = nw3Var.d;
                        if (gw3Var.length() <= 0) {
                            z4 = false;
                        }
                        hw3Var.A(z4, false);
                        gw3Var.requestFocus();
                        if (!isFocused) {
                            gw3Var.setSelection(gw3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (nw3Var.y) {
                            nw3Var.m(true);
                            nw3Var.y = false;
                            nw3Var.r();
                        }
                        nw3Var.z();
                        return;
                    }
                }
                return;
            default:
                ls6 ls6Var = (ls6) obj2;
                ow4 ow4Var = (ow4) obj;
                sw4 sw4Var = ((mw4) obj3).c;
                ArrayList arrayList3 = sw4Var.k0;
                if (arrayList3.contains(ls6Var)) {
                    arrayList3.remove(ls6Var);
                } else if (arrayList3.size() + 1 > sw4Var.S) {
                    int i9 = -sw4Var.O;
                    sw4Var.O = i9;
                    ol.B3(i9, ow4Var, null);
                    vx0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(ls6Var);
                }
                ol.W3(sw4Var.d);
                sw4Var.k();
                return;
        }
    }
}
