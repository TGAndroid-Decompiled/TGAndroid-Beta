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
        jc1 jc1Var;
        String G;
        yd ydVar;
        j22 j22Var;
        boolean R0;
        b97 b97Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        int i = 4;
        long j = 0;
        yx0 yx0Var = null;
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
                ysb ysbVar = (ysb) obj;
                o51 o51Var = f0Var.W1;
                if (o51Var.e0 && !o51Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        return;
                    }
                    o51Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new hc((byte) 0), new p(f0Var, ysbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new fz((Context) obj2, null, null, (zx4) obj).show();
                ((j9) obj3).dismiss();
                return;
            case 2:
                vja.l0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putInt("mapPreviewType", vja.l0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((gj) obj2).y(-1, 0, true);
                ((yx0) ((red) obj).a).w0.run();
                return;
            case 4:
                tc tcVar = (tc) obj2;
                ej ejVar = (ej) obj;
                hd hdVar = ((hd[]) obj3)[0];
                if (hdVar != null) {
                    hdVar.setOnDismissListener(null);
                }
                tcVar.run();
                ejVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                b29 b29Var = (b29) obj3;
                lx0 lx0Var = (lx0) obj;
                SharedPreferences.Editor edit2 = fg7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                b29Var.i(edit2);
                edit2.commit();
                vja.x1 = vja.a(new uja(b29Var));
                ConnectionsManager.setProxySettings(true, b29Var);
                nr7.e().k(281, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof ov1) {
                    ov1 ov1Var = (ov1) lastFragment;
                    ov1Var.h6();
                    UndoView undoView = ov1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        lx0Var.run();
                        return;
                    }
                }
                nr7.e().k(296, 6, ve6.M0(2131746329, null));
                lx0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                gl.u1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                gl.g(str);
                new p31(mVar.f, null).k(false).k(true);
                return;
            case 7:
                fz fzVar = (fz) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ysb ysbVar2 = (ysb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    dy4.c(fzVar.a).e(fzVar.O1, new et(fzVar, zArr, ysbVar2, (byte) 2));
                    return;
                }
                return;
            case 8:
                qz qzVar = (qz) obj3;
                int i2 = qzVar.a;
                zx4 zx4Var = qzVar.d2;
                new ewa((Context) obj2, (ysb) obj, i2, zx4Var.d.title, zx4Var.h, false).show();
                qzVar.dismiss();
                return;
            case 9:
                qz qzVar2 = (qz) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                ysb ysbVar3 = (ysb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    dy4.c(qzVar2.a).e(qzVar2.P1, new et(qzVar2, zArr2, ysbVar3, (byte) 3));
                    return;
                }
                return;
            case 10:
                ((r20) obj3).n.M0((t20) obj2, (a87) obj);
                return;
            case 11:
                j41 j41Var = (j41) obj3;
                ix5 I = ix5.I(((ov1) obj2).getLayoutContainer(), (ysb) obj, j41Var.n);
                I.b(2131232095, ve6.M0(2131753687, null), new i41(j41Var, (byte) 1), true);
                I.H();
                if (j41Var.y != null) {
                    I.b(2131232368, ve6.M0(2131753688, null), new i41(j41Var, (byte) 2), false);
                }
                I.d0(gl.M(10.0f), gl.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                t71 t71Var = (t71) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                o71 o71Var = ((b81) obj2).d;
                long j2 = o71Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", o71Var.g);
                eVar.presentFragment(new ov1(bundle));
                t71Var.f.G.dismiss();
                m8 m8Var = t71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            case 13:
                kgb kgbVar = (kgb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                d73 d73Var = (d73) obj;
                ix5 ix5Var = kgbVar.V0;
                if (ix5Var == null || !ix5Var.G()) {
                    jc1 jc1Var2 = new jc1(kgbVar, (byte) 0);
                    boolean p = bgc.h(kgbVar.V).p();
                    if (p) {
                        jc1Var = null;
                    } else {
                        jc1Var = new jc1(kgbVar, (byte) 1);
                    }
                    ix5 I2 = ix5.I(frameLayout, d73Var, kgbVar.T0);
                    kgbVar.V0 = I2;
                    I2.p(13, gl.M(200.0f), ve6.N0("StoryPeriodHint"));
                    kgbVar.V0.k();
                    int i3 = 0;
                    while (true) {
                        int[] iArr = mc1.Q1;
                        if (i3 < i) {
                            int i4 = iArr[i3];
                            ix5 ix5Var2 = kgbVar.V0;
                            if (i4 == Integer.MAX_VALUE) {
                                G = ve6.N0("StoryPeriodKeep");
                            } else {
                                G = ve6.G(i4 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i5 = ctb.E8;
                            ix5Var2.a(0, null, str2, null, i5, i5, new yd(jc1Var2, i4, (byte) 11));
                            if (!p && i4 != 86400 && i4 != Integer.MAX_VALUE) {
                                ydVar = new yd(jc1Var, i4, (byte) 12);
                            } else {
                                ydVar = null;
                            }
                            ix5Var2.P(ydVar);
                            if (kgbVar.X0 == i3) {
                                kgbVar.V0.O();
                            }
                            i3++;
                            i = 4;
                        } else {
                            ix5 ix5Var3 = kgbVar.V0;
                            ix5Var3.s = (short) 0;
                            ix5Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                ov1 ov1Var2 = (ov1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                a87 a87Var = (a87) obj;
                if (ov1Var2.getParentActivity() != null) {
                    if (ov1Var2.d1.getVisibility() != 0 || gmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || gmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || gmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || gmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || gmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || gmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || gmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        ov1Var2.a0.v0(keyboardInlineButton, a87Var, a87Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((ov1) obj3).La((tf0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((ov1) obj3).J8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                f89 f89Var = (f89) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (f89Var == null || f89Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((ov1) obj3).L8((cs1) obj2, (boolean[]) obj);
                return;
            case 19:
                yu1 yu1Var = (yu1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                yc2 yc2Var = (yc2) obj;
                e eVar2 = yu1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (yc2Var.w != null) {
                    eVar2.getNotificationCenter().k(203, Long.valueOf(yc2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new ku1(yu1Var, chat, (byte) 0), null);
                return;
            case 20:
                j22 j22Var2 = (j22) obj3;
                e eVar3 = (e) obj2;
                ysb ysbVar4 = (ysb) obj;
                e eVar4 = j22Var2.k1;
                int i6 = j22Var2.N2;
                l12 l12Var = j22Var2.R1;
                dy1 dy1Var = j22Var2.m1;
                if (dy1Var != null) {
                    j = dy1Var.i();
                }
                long j3 = j;
                j22Var2.W1 = j3;
                l12Var.setEffect(j3);
                if (j22Var2.L0 - j22Var2.M0 < 0) {
                    gl.A3(j22Var2.A0);
                    gl.A3(j22Var2.B0);
                    try {
                        l12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!fg7.s1(i6).M3() && fg7.s1(i6).l4.q1.f() > j22Var2.M0) {
                        j22Var2.b1(eVar3);
                    }
                    dy1 dy1Var2 = j22Var2.m1;
                    if (dy1Var2 != null) {
                        dy1Var2.f(false);
                        j22Var2.m1 = null;
                        return;
                    }
                    return;
                }
                if (j22Var2.L2 == null && (eVar4 instanceof ov1)) {
                    ov1 ov1Var3 = (ov1) eVar4;
                    if (ov1Var3.V7()) {
                        red I3 = ij.I(j22Var2.getContext(), ov1Var3.a(), new u02(j22Var2, j3, (byte) 0), ysbVar4);
                        if (I3 != null) {
                            yx0Var = (yx0) I3.a;
                        }
                        j22Var2.n1 = yx0Var;
                        j22Var = j22Var2;
                        j22Var.T0(false, false);
                        return;
                    }
                }
                x12 x12Var = j22Var2.H1;
                if (x12Var != j22Var2.p1 && x12Var != j22Var2.w1) {
                    if (!x12Var.W(true, 0, 0, j3, j22Var2.w0())) {
                        j22Var2.F4 = true;
                        j22Var2.dismiss();
                    }
                    j22Var = j22Var2;
                    R0 = false;
                } else {
                    j22Var = j22Var2;
                    R0 = j22Var.R0(true, 0, 0, j3, j22Var2.w0());
                }
                dy1 dy1Var3 = j22Var.m1;
                if (dy1Var3 != null) {
                    dy1Var3.f(!R0);
                    j22Var.m1 = null;
                }
                j22Var.T0(false, false);
                return;
            case 21:
                j22 j22Var3 = (j22) obj3;
                a87 a87Var2 = (a87) obj2;
                j22Var3.T0(!j22Var3.h1, true);
                TLRPC.Message message = a87Var2.k;
                boolean z5 = j22Var3.h1;
                message.invert_media = z5;
                ((b97) obj).a(!z5, true);
                j22Var3.m1.d(a87Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (b97Var = chatAttachAlertPhotoLayout.s1) != null) {
                    b97Var.a(!j22Var3.h1, true);
                }
                j22Var3.m1.n(!j22Var3.h1);
                return;
            case 22:
                ha2 ha2Var = (ha2) obj3;
                x69[] x69VarArr = (x69[]) obj2;
                red redVar = (red) obj;
                Integer num = (Integer) view.getTag();
                x69 x69Var = x69VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                x69Var.a(z);
                x69 x69Var2 = x69VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x69Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                ha2Var.K0 = z3;
                ((yx0) redVar.a).w0.run();
                ha2Var.t0(true, true);
                return;
            case 23:
                gh2 gh2Var = (gh2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                zh7 zh7Var = (zh7) obj;
                o51 o51Var2 = gh2Var.T1;
                if (!o51Var2.R) {
                    o51Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = fg7.s1(gh2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(gh2Var.a).sendRequest(updateconnectedbot, new pl(gh2Var, zh7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                a87 a87Var3 = (a87) obj2;
                PhotoViewer photoViewer = ((fi2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                ArrayList arrayList = ((lkc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            nkc nkcVar = (nkc) obj4;
                            if (nkcVar.b()) {
                                document = nkcVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            nkc nkcVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                nkc nkcVar3 = (nkc) arrayList.get(i8);
                                if (nkcVar3.k < j4 && okc.C0(nkcVar3.m)) {
                                    j4 = nkcVar3.k;
                                    nkcVar2 = nkcVar3;
                                }
                            }
                            if (nkcVar2 != null) {
                                document = nkcVar2.g;
                            } else {
                                document = ((nkc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    vd4.H(photoViewer.U);
                    File L = vd4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        vd4.H(photoViewer.U);
                        L = vd4.L(document, null, true, true);
                    }
                    if (L != null && L.exists()) {
                        MediaController.g0(L.toString(), photoViewer.E, 1, null, null, new oe8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        a87Var3.f3 = document;
                        arrayList2.add(a87Var3);
                        MediaController.i0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new nf1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                mo2 mo2Var = (mo2) obj3;
                shc shcVar = (shc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = mo2Var.P1;
                if (chat2 != null && !ae2.w(27, chat2)) {
                    z3 = true;
                }
                mo2Var.T0(shcVar, z6, z3);
                return;
            case 26:
                fv2 fv2Var = (fv2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ij.L((Context) obj2, ve6.M0(2131745805, null), ve6.a0(null, null, 2131745806, user.first_name), ve6.M0(2131745837, null), new vu2(fv2Var, user, (byte) 1), fv2Var.r).o();
                return;
            case 27:
                gv3 gv3Var = (gv3) obj3;
                jt0 jt0Var = (jt0) obj2;
                ge7 ge7Var = (ge7) obj;
                try {
                    charSequence = ((ClipboardManager) gv3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(gv3Var.getContext());
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                if (charSequence != null) {
                    jt0Var.setText(charSequence);
                    jt0Var.setSelection(0, jt0Var.getText().length());
                }
                ge7Var.run();
                return;
            case 28:
                uv3 uv3Var = (uv3) obj3;
                vra vraVar = (vra) obj2;
                ysb ysbVar5 = (ysb) obj;
                nv3 nv3Var = uv3Var.a;
                p41 p41Var = uv3Var.b;
                if (p41Var.isEnabled() && p41Var.getAlpha() >= 0.5f) {
                    if (uv3Var.n) {
                        nv3Var.m();
                        ix5 ix5Var4 = new ix5(vraVar, ysbVar5, p41Var, false, false, true);
                        ix5Var4.i0 = gl.M(280.0f);
                        nv3Var.o(null, new f67(ix5Var4, nv3Var));
                        ix5Var4.f0 = true;
                        ix5Var4.c0();
                        return;
                    } else if (!uv3Var.e) {
                        uv3Var.B(1);
                        boolean isFocused = nv3Var.isFocused();
                        ov3 ov3Var = uv3Var.d;
                        if (nv3Var.length() <= 0) {
                            z4 = false;
                        }
                        ov3Var.B(z4, false);
                        nv3Var.requestFocus();
                        if (!isFocused) {
                            nv3Var.setSelection(nv3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (uv3Var.y) {
                            uv3Var.m(true);
                            uv3Var.y = false;
                            uv3Var.r();
                        }
                        uv3Var.z();
                        return;
                    }
                }
                return;
            default:
                sr6 sr6Var = (sr6) obj2;
                vv4 vv4Var = (vv4) obj;
                zv4 zv4Var = ((tv4) obj3).c;
                ArrayList arrayList3 = zv4Var.k0;
                if (arrayList3.contains(sr6Var)) {
                    arrayList3.remove(sr6Var);
                } else if (arrayList3.size() + 1 > zv4Var.S) {
                    int i9 = -zv4Var.O;
                    zv4Var.O = i9;
                    gl.B3(i9, vv4Var, null);
                    jx0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(sr6Var);
                }
                gl.W3(zv4Var.d);
                zv4Var.k();
                return;
        }
    }
}
