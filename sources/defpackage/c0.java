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
        wc1 wc1Var;
        String G;
        he heVar;
        x22 x22Var;
        boolean R0;
        v97 v97Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        int i = 4;
        long j = 0;
        ly0 ly0Var = null;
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
                b61 b61Var = f0Var.W1;
                if (b61Var.e0 && !b61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        return;
                    }
                    b61Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new qc((byte) 0), new p(f0Var, stbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new tz((Context) obj2, null, null, (uy4) obj).show();
                ((j9) obj3).dismiss();
                return;
            case 2:
                mka.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = ah7.e1().edit();
                edit.putInt("mapPreviewType", mka.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((pj) obj2).y(-1, 0, true);
                ((ly0) ((rfd) obj).a).w0.run();
                return;
            case 4:
                cd cdVar = (cd) obj2;
                nj njVar = (nj) obj;
                qd qdVar = ((qd[]) obj3)[0];
                if (qdVar != null) {
                    qdVar.setOnDismissListener(null);
                }
                cdVar.run();
                njVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                t29 t29Var = (t29) obj3;
                yx0 yx0Var = (yx0) obj;
                SharedPreferences.Editor edit2 = ah7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                t29Var.i(edit2);
                edit2.commit();
                mka.w1 = mka.a(new lka(t29Var));
                ConnectionsManager.setProxySettings(true, t29Var);
                es7.e().k(281, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof cw1) {
                    cw1 cw1Var = (cw1) lastFragment;
                    cw1Var.i6();
                    UndoView undoView = cw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        yx0Var.run();
                        return;
                    }
                }
                es7.e().k(296, 6, qf6.M0(2131746324, null));
                yx0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                pl.v1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                pl.g(str);
                new c41(mVar.f, null).k(false).k(true);
                return;
            case 7:
                tz tzVar = (tz) obj3;
                boolean[] zArr = (boolean[]) obj2;
                stb stbVar2 = (stb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    yy4.c(tzVar.a).e(tzVar.O1, new tt(tzVar, zArr, stbVar2, (byte) 2));
                    return;
                }
                return;
            case 8:
                e00 e00Var = (e00) obj3;
                int i2 = e00Var.a;
                uy4 uy4Var = e00Var.d2;
                new ywa((Context) obj2, (stb) obj, i2, uy4Var.d.title, uy4Var.h, false).show();
                e00Var.dismiss();
                return;
            case 9:
                e00 e00Var2 = (e00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                stb stbVar3 = (stb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    yy4.c(e00Var2.a).e(e00Var2.P1, new tt(e00Var2, zArr2, stbVar3, (byte) 3));
                    return;
                }
                return;
            case 10:
                ((f30) obj3).n.M0((h30) obj2, (u87) obj);
                return;
            case 11:
                w41 w41Var = (w41) obj3;
                dy5 I = dy5.I(((cw1) obj2).getLayoutContainer(), (stb) obj, w41Var.n);
                I.b(2131232095, qf6.M0(2131753687, null), new v41(w41Var, (byte) 1), true);
                I.H();
                if (w41Var.y != null) {
                    I.b(2131232368, qf6.M0(2131753688, null), new v41(w41Var, (byte) 2), false);
                }
                I.d0(pl.M(10.0f), pl.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                g81 g81Var = (g81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                b81 b81Var = ((o81) obj2).d;
                long j2 = b81Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", b81Var.g);
                eVar.presentFragment(new cw1(bundle));
                g81Var.f.G.dismiss();
                m8 m8Var = g81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            case 13:
                ehb ehbVar = (ehb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                x73 x73Var = (x73) obj;
                dy5 dy5Var = ehbVar.V0;
                if (dy5Var == null || !dy5Var.G()) {
                    wc1 wc1Var2 = new wc1(ehbVar, (byte) 0);
                    boolean p = ygc.h(ehbVar.V).p();
                    if (p) {
                        wc1Var = null;
                    } else {
                        wc1Var = new wc1(ehbVar, (byte) 1);
                    }
                    dy5 I2 = dy5.I(frameLayout, x73Var, ehbVar.T0);
                    ehbVar.V0 = I2;
                    I2.p(13, pl.M(200.0f), qf6.N0("StoryPeriodHint"));
                    ehbVar.V0.k();
                    int i3 = 0;
                    while (true) {
                        int[] iArr = zc1.Q1;
                        if (i3 < i) {
                            int i4 = iArr[i3];
                            dy5 dy5Var2 = ehbVar.V0;
                            if (i4 == Integer.MAX_VALUE) {
                                G = qf6.N0("StoryPeriodKeep");
                            } else {
                                G = qf6.G(i4 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i5 = wtb.E8;
                            dy5Var2.a(0, null, str2, null, i5, i5, new he(wc1Var2, i4, (byte) 11));
                            if (!p && i4 != 86400 && i4 != Integer.MAX_VALUE) {
                                heVar = new he(wc1Var, i4, (byte) 12);
                            } else {
                                heVar = null;
                            }
                            dy5Var2.P(heVar);
                            if (ehbVar.X0 == i3) {
                                ehbVar.V0.O();
                            }
                            i3++;
                            i = 4;
                        } else {
                            dy5 dy5Var3 = ehbVar.V0;
                            dy5Var3.s = (short) 0;
                            dy5Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                cw1 cw1Var2 = (cw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                u87 u87Var = (u87) obj;
                if (cw1Var2.getParentActivity() != null) {
                    if (cw1Var2.d1.getVisibility() != 0 || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        cw1Var2.a0.u0(keyboardInlineButton, u87Var, u87Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((cw1) obj3).Ma((hg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((cw1) obj3).K8((boolean[]) obj2, (Context) obj);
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
                ((cw1) obj3).M8((qs1) obj2, (boolean[]) obj);
                return;
            case 19:
                mv1 mv1Var = (mv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                md2 md2Var = (md2) obj;
                e eVar2 = mv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (md2Var.w != null) {
                    eVar2.getNotificationCenter().k(203, Long.valueOf(md2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new yu1(mv1Var, chat, (byte) 0), null);
                return;
            case 20:
                x22 x22Var2 = (x22) obj3;
                e eVar3 = (e) obj2;
                stb stbVar4 = (stb) obj;
                e eVar4 = x22Var2.k1;
                int i6 = x22Var2.N2;
                z12 z12Var = x22Var2.R1;
                ry1 ry1Var = x22Var2.m1;
                if (ry1Var != null) {
                    j = ry1Var.i();
                }
                long j3 = j;
                x22Var2.W1 = j3;
                z12Var.setEffect(j3);
                if (x22Var2.L0 - x22Var2.M0 < 0) {
                    pl.B3(x22Var2.A0);
                    pl.B3(x22Var2.B0);
                    try {
                        z12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!ah7.s1(i6).N3() && ah7.s1(i6).n4.r1.f() > x22Var2.M0) {
                        x22Var2.b1(eVar3);
                    }
                    ry1 ry1Var2 = x22Var2.m1;
                    if (ry1Var2 != null) {
                        ry1Var2.f(false);
                        x22Var2.m1 = null;
                        return;
                    }
                    return;
                }
                if (x22Var2.L2 == null && (eVar4 instanceof cw1)) {
                    cw1 cw1Var3 = (cw1) eVar4;
                    if (cw1Var3.W7()) {
                        rfd I3 = rj.I(x22Var2.getContext(), cw1Var3.a(), new i12(x22Var2, j3, (byte) 0), stbVar4);
                        if (I3 != null) {
                            ly0Var = (ly0) I3.a;
                        }
                        x22Var2.n1 = ly0Var;
                        x22Var = x22Var2;
                        x22Var.T0(false, false);
                        return;
                    }
                }
                l22 l22Var = x22Var2.H1;
                if (l22Var != x22Var2.p1 && l22Var != x22Var2.w1) {
                    if (!l22Var.W(true, 0, 0, j3, x22Var2.w0())) {
                        x22Var2.F4 = true;
                        x22Var2.dismiss();
                    }
                    x22Var = x22Var2;
                    R0 = false;
                } else {
                    x22Var = x22Var2;
                    R0 = x22Var.R0(true, 0, 0, j3, x22Var2.w0());
                }
                ry1 ry1Var3 = x22Var.m1;
                if (ry1Var3 != null) {
                    ry1Var3.f(!R0);
                    x22Var.m1 = null;
                }
                x22Var.T0(false, false);
                return;
            case 21:
                x22 x22Var3 = (x22) obj3;
                u87 u87Var2 = (u87) obj2;
                x22Var3.T0(!x22Var3.h1, true);
                TLRPC.Message message = u87Var2.k;
                boolean z5 = x22Var3.h1;
                message.invert_media = z5;
                ((v97) obj).a(!z5, true);
                x22Var3.m1.d(u87Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (v97Var = chatAttachAlertPhotoLayout.s1) != null) {
                    v97Var.a(!x22Var3.h1, true);
                }
                x22Var3.m1.n(!x22Var3.h1);
                return;
            case 22:
                va2 va2Var = (va2) obj3;
                r79[] r79VarArr = (r79[]) obj2;
                rfd rfdVar = (rfd) obj;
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
                va2Var.K0 = z3;
                ((ly0) rfdVar.a).w0.run();
                va2Var.u0(true, true);
                return;
            case 23:
                uh2 uh2Var = (uh2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                oi7 oi7Var = (oi7) obj;
                b61 b61Var2 = uh2Var.T1;
                if (!b61Var2.R) {
                    b61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ah7.s1(uh2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(uh2Var.a).sendRequest(updateconnectedbot, new yl(uh2Var, oi7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                u87 u87Var3 = (u87) obj2;
                PhotoViewer photoViewer = ((ti2) obj3).c.a;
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
                        MediaController.g0(L.toString(), photoViewer.E, 1, null, null, new ff8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        u87Var3.f3 = document;
                        arrayList2.add(u87Var3);
                        MediaController.i0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new bg1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                ap2 ap2Var = (ap2) obj3;
                qic qicVar = (qic) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = ap2Var.P1;
                if (chat2 != null && !oe2.w(27, chat2)) {
                    z3 = true;
                }
                ap2Var.T0(qicVar, z6, z3);
                return;
            case 26:
                zv2 zv2Var = (zv2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                rj.L((Context) obj2, qf6.M0(2131745798, null), qf6.a0(null, null, 2131745799, user.first_name), qf6.M0(2131745830, null), new pv2(zv2Var, user, (byte) 1), zv2Var.r).o();
                return;
            case 27:
                aw3 aw3Var = (aw3) obj3;
                wt0 wt0Var = (wt0) obj2;
                af7 af7Var = (af7) obj;
                try {
                    charSequence = ((ClipboardManager) aw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(aw3Var.getContext());
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (charSequence != null) {
                    wt0Var.setText(charSequence);
                    wt0Var.setSelection(0, wt0Var.getText().length());
                }
                af7Var.run();
                return;
            case 28:
                ow3 ow3Var = (ow3) obj3;
                psa psaVar = (psa) obj2;
                stb stbVar5 = (stb) obj;
                hw3 hw3Var = ow3Var.a;
                c51 c51Var = ow3Var.b;
                if (c51Var.isEnabled() && c51Var.getAlpha() >= 0.5f) {
                    if (ow3Var.n) {
                        hw3Var.m();
                        dy5 dy5Var4 = new dy5(psaVar, stbVar5, c51Var, false, false, true);
                        dy5Var4.i0 = pl.M(280.0f);
                        hw3Var.o(null, new z67(dy5Var4, hw3Var));
                        dy5Var4.f0 = true;
                        dy5Var4.c0();
                        return;
                    } else if (!ow3Var.e) {
                        ow3Var.B(1);
                        boolean isFocused = hw3Var.isFocused();
                        iw3 iw3Var = ow3Var.d;
                        if (hw3Var.length() <= 0) {
                            z4 = false;
                        }
                        iw3Var.A(z4, false);
                        hw3Var.requestFocus();
                        if (!isFocused) {
                            hw3Var.setSelection(hw3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (ow3Var.y) {
                            ow3Var.m(true);
                            ow3Var.y = false;
                            ow3Var.r();
                        }
                        ow3Var.z();
                        return;
                    }
                }
                return;
            default:
                ms6 ms6Var = (ms6) obj2;
                pw4 pw4Var = (pw4) obj;
                tw4 tw4Var = ((nw4) obj3).c;
                ArrayList arrayList3 = tw4Var.k0;
                if (arrayList3.contains(ms6Var)) {
                    arrayList3.remove(ms6Var);
                } else if (arrayList3.size() + 1 > tw4Var.S) {
                    int i9 = -tw4Var.O;
                    tw4Var.O = i9;
                    pl.C3(i9, pw4Var, null);
                    wx0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(ms6Var);
                }
                pl.X3(tw4Var.d);
                tw4Var.k();
                return;
        }
    }
}
