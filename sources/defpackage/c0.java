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
        yb1 yb1Var;
        String G;
        zd zdVar;
        s12 s12Var;
        boolean q1;
        a87 a87Var;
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
                trb trbVar = (trb) obj;
                d51 d51Var = f0Var.a2;
                if (d51Var.e0 && !d51Var.R) {
                    if (f0Var.Z0()) {
                        f0Var.dismiss();
                        return;
                    }
                    d51Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new ic((byte) 0), new p(f0Var, trbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new ty((Context) obj2, null, null, (cx4) obj).show();
                ((j9) obj3).dismiss();
                return;
            case 2:
                qia.l0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putInt("mapPreviewType", qia.l0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((hj) obj2).y(-1, 0, true);
                ((nx0) ((pdd) obj).b).y0.run();
                return;
            case 4:
                uc ucVar = (uc) obj2;
                fj fjVar = (fj) obj;
                id idVar = ((id[]) obj3)[0];
                if (idVar != null) {
                    idVar.setOnDismissListener(null);
                }
                ucVar.run();
                fjVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                y09 y09Var = (y09) obj3;
                ax0 ax0Var = (ax0) obj;
                SharedPreferences.Editor edit2 = ef7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                y09Var.i(edit2);
                edit2.commit();
                qia.x1 = qia.a(new pia(y09Var));
                ConnectionsManager.setProxySettings(true, y09Var);
                lq7.e().k(281, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof cv1) {
                    cv1 cv1Var = (cv1) lastFragment;
                    cv1Var.h6();
                    UndoView undoView = cv1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        ax0Var.run();
                        return;
                    }
                }
                lq7.e().k(296, 6, xd6.M0(2131746329, null));
                ax0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                hl.u1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                hl.g(str);
                new e31(mVar.f, null).k(false).k(true);
                return;
            case 7:
                ty tyVar = (ty) obj3;
                boolean[] zArr = (boolean[]) obj2;
                trb trbVar2 = (trb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    gx4.c(tyVar.a).e(tyVar.S1, new ft(tyVar, zArr, trbVar2, (byte) 2));
                    return;
                }
                return;
            case 8:
                ez ezVar = (ez) obj3;
                int i2 = ezVar.a;
                cx4 cx4Var = ezVar.h2;
                new ava((Context) obj2, (trb) obj, i2, cx4Var.d.title, cx4Var.h, false).show();
                ezVar.dismiss();
                return;
            case 9:
                ez ezVar2 = (ez) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                trb trbVar3 = (trb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gx4.c(ezVar2.a).e(ezVar2.T1, new ft(ezVar2, zArr2, trbVar3, (byte) 3));
                    return;
                }
                return;
            case 10:
                ((h20) obj3).n.S0((j20) obj2, (a77) obj);
                return;
            case 11:
                y31 y31Var = (y31) obj3;
                jw5 I = jw5.I(((cv1) obj2).getLayoutContainer(), (trb) obj, y31Var.n);
                I.b(2131232095, xd6.M0(2131753687, null), new x31(y31Var, (byte) 1), true);
                I.H();
                if (y31Var.y != null) {
                    I.b(2131232368, xd6.M0(2131753688, null), new x31(y31Var, (byte) 2), false);
                }
                I.d0(hl.M(10.0f), hl.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                i71 i71Var = (i71) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                d71 d71Var = ((q71) obj2).d;
                long j2 = d71Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", d71Var.g);
                eVar.presentFragment(new cv1(bundle));
                i71Var.f.G.dismiss();
                m8 m8Var = i71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            case 13:
                gfb gfbVar = (gfb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                j63 j63Var = (j63) obj;
                jw5 jw5Var = gfbVar.V0;
                if (jw5Var == null || !jw5Var.G()) {
                    yb1 yb1Var2 = new yb1(gfbVar, (byte) 0);
                    boolean p = wec.h(gfbVar.V).p();
                    if (p) {
                        yb1Var = null;
                    } else {
                        yb1Var = new yb1(gfbVar, (byte) 1);
                    }
                    jw5 I2 = jw5.I(frameLayout, j63Var, gfbVar.T0);
                    gfbVar.V0 = I2;
                    I2.p(13, hl.M(200.0f), xd6.N0("StoryPeriodHint"));
                    gfbVar.V0.k();
                    int i3 = 0;
                    while (true) {
                        int[] iArr = bc1.Q1;
                        if (i3 < i) {
                            int i4 = iArr[i3];
                            jw5 jw5Var2 = gfbVar.V0;
                            if (i4 == Integer.MAX_VALUE) {
                                G = xd6.N0("StoryPeriodKeep");
                            } else {
                                G = xd6.G(i4 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i5 = xrb.E8;
                            jw5Var2.a(0, null, str2, null, i5, i5, new zd(yb1Var2, i4, (byte) 11));
                            if (!p && i4 != 86400 && i4 != Integer.MAX_VALUE) {
                                zdVar = new zd(yb1Var, i4, (byte) 12);
                            } else {
                                zdVar = null;
                            }
                            jw5Var2.P(zdVar);
                            if (gfbVar.X0 == i3) {
                                gfbVar.V0.O();
                            }
                            i3++;
                            i = 4;
                        } else {
                            jw5 jw5Var3 = gfbVar.V0;
                            jw5Var3.s = (short) 0;
                            jw5Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                cv1 cv1Var2 = (cv1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                a77 a77Var = (a77) obj;
                if (cv1Var2.getParentActivity() != null) {
                    if (cv1Var2.d1.getVisibility() != 0 || blb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || blb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || blb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || blb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || blb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || blb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || blb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        cv1Var2.a0.v0(keyboardInlineButton, a77Var, a77Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((cv1) obj3).La((jf0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((cv1) obj3).J8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                c79 c79Var = (c79) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (c79Var == null || c79Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((cv1) obj3).L8((rr1) obj2, (boolean[]) obj);
                return;
            case 19:
                mu1 mu1Var = (mu1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                fc2 fc2Var = (fc2) obj;
                e eVar2 = mu1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (fc2Var.w != null) {
                    eVar2.getNotificationCenter().k(203, Long.valueOf(fc2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new yt1(mu1Var, chat, (byte) 0), null);
                return;
            case 20:
                s12 s12Var2 = (s12) obj3;
                e eVar3 = (e) obj2;
                trb trbVar4 = (trb) obj;
                e eVar4 = s12Var2.Z1;
                int i6 = s12Var2.G3;
                z02 z02Var = s12Var2.F2;
                rx1 rx1Var = s12Var2.b2;
                if (rx1Var != null) {
                    j = rx1Var.i();
                }
                long j3 = j;
                s12Var2.K2 = j3;
                z02Var.setEffect(j3);
                s12Var2.f1 = true;
                if (s12Var2.E1 - s12Var2.F1 < 0) {
                    hl.A3(s12Var2.t1);
                    hl.A3(s12Var2.u1);
                    try {
                        z02Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!ef7.s1(i6).M3() && ef7.s1(i6).l4.q1.f() > s12Var2.F1) {
                        s12Var2.z1(eVar3);
                    }
                    rx1 rx1Var2 = s12Var2.b2;
                    if (rx1Var2 != null) {
                        rx1Var2.f(false);
                        s12Var2.b2 = null;
                        return;
                    }
                    return;
                }
                if (s12Var2.E3 == null && (eVar4 instanceof cv1)) {
                    cv1 cv1Var3 = (cv1) eVar4;
                    if (cv1Var3.V7()) {
                        jj.J(s12Var2.getContext(), cv1Var3.a(), new l02(s12Var2, j3, (byte) 0), trbVar4);
                        s12Var = s12Var2;
                        s12Var.r1(false, false);
                        return;
                    }
                }
                k12 k12Var = s12Var2.v2;
                if (k12Var != s12Var2.d2 && k12Var != s12Var2.k2) {
                    if (!k12Var.L(true, 0, 0, j3, s12Var2.b1())) {
                        s12Var2.A4 = true;
                        s12Var2.dismiss();
                    }
                    s12Var = s12Var2;
                    q1 = false;
                } else {
                    s12Var = s12Var2;
                    q1 = s12Var.q1(true, 0, 0, j3, s12Var2.b1());
                }
                rx1 rx1Var3 = s12Var.b2;
                if (rx1Var3 != null) {
                    rx1Var3.f(!q1);
                    s12Var.b2 = null;
                }
                s12Var.r1(false, false);
                return;
            case 21:
                s12 s12Var3 = (s12) obj3;
                a77 a77Var2 = (a77) obj2;
                s12Var3.r1(!s12Var3.W1, true);
                TLRPC.Message message = a77Var2.k;
                boolean z5 = s12Var3.W1;
                message.invert_media = z5;
                ((a87) obj).a(!z5, true);
                s12Var3.b2.d(a77Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var3.d2;
                if (chatAttachAlertPhotoLayout != null && (a87Var = chatAttachAlertPhotoLayout.i1) != null) {
                    a87Var.a(!s12Var3.W1, true);
                }
                s12Var3.b2.n(!s12Var3.W1);
                return;
            case 22:
                n92 n92Var = (n92) obj3;
                v59[] v59VarArr = (v59[]) obj2;
                pdd pddVar = (pdd) obj;
                Integer num = (Integer) view.getTag();
                v59 v59Var = v59VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                v59Var.a(z);
                v59 v59Var2 = v59VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v59Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                n92Var.K0 = z3;
                ((nx0) pddVar.b).y0.run();
                n92Var.t0(true, true);
                return;
            case 23:
                ng2 ng2Var = (ng2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                yg7 yg7Var = (yg7) obj;
                d51 d51Var2 = ng2Var.X1;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ef7.s1(ng2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(ng2Var.a).sendRequest(updateconnectedbot, new ql(ng2Var, yg7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                a77 a77Var3 = (a77) obj2;
                PhotoViewer photoViewer = ((mh2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                ArrayList arrayList = ((gjc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            ijc ijcVar = (ijc) obj4;
                            if (ijcVar.b()) {
                                document = ijcVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            ijc ijcVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                ijc ijcVar3 = (ijc) arrayList.get(i8);
                                if (ijcVar3.k < j4 && jjc.C0(ijcVar3.m)) {
                                    j4 = ijcVar3.k;
                                    ijcVar2 = ijcVar3;
                                }
                            }
                            if (ijcVar2 != null) {
                                document = ijcVar2.g;
                            } else {
                                document = ((ijc) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    zc4.H(photoViewer.U);
                    File K = zc4.K(document, null, false, true);
                    if (K == null || !K.exists()) {
                        zc4.H(photoViewer.U);
                        K = zc4.K(document, null, true, true);
                    }
                    if (K != null && K.exists()) {
                        MediaController.g0(K.toString(), photoViewer.E, 1, null, null, new ld8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        a77Var3.f3 = document;
                        arrayList2.add(a77Var3);
                        MediaController.i0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new bf1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                un2 un2Var = (un2) obj3;
                ngc ngcVar = (ngc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = un2Var.T1;
                if (chat2 != null && !gd2.w(27, chat2)) {
                    z3 = true;
                }
                un2Var.Z0(ngcVar, z6, z3);
                return;
            case 26:
                mu2 mu2Var = (mu2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                jj.L((Context) obj2, xd6.M0(2131745805, null), xd6.a0(null, null, 2131745806, user.first_name), xd6.M0(2131745837, null), new bu2(mu2Var, user, (byte) 1), mu2Var.r).o();
                return;
            case 27:
                lu3 lu3Var = (lu3) obj3;
                xs0 xs0Var = (xs0) obj2;
                fd7 fd7Var = (fd7) obj;
                try {
                    charSequence = ((ClipboardManager) lu3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(lu3Var.getContext());
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                if (charSequence != null) {
                    xs0Var.setText(charSequence);
                    xs0Var.setSelection(0, xs0Var.getText().length());
                }
                fd7Var.run();
                return;
            case 28:
                vu3 vu3Var = (vu3) obj3;
                rqa rqaVar = (rqa) obj2;
                trb trbVar5 = (trb) obj;
                qu3 qu3Var = vu3Var.a;
                e41 e41Var = vu3Var.b;
                if (e41Var.isEnabled() && e41Var.getAlpha() >= 0.5f) {
                    hb hbVar = vu3Var.L;
                    if (hbVar == null || !hbVar.f) {
                        if (vu3Var.n) {
                            qu3Var.m();
                            jw5 jw5Var4 = new jw5(rqaVar, trbVar5, e41Var, false, false, true);
                            jw5Var4.i0 = hl.M(280.0f);
                            qu3Var.o(null, new g57(jw5Var4, qu3Var));
                            jw5Var4.f0 = true;
                            jw5Var4.c0();
                            return;
                        } else if (!vu3Var.e) {
                            vu3Var.x(1);
                            boolean isFocused = qu3Var.isFocused();
                            ru3 ru3Var = vu3Var.d;
                            if (qu3Var.length() <= 0) {
                                z4 = false;
                            }
                            ru3Var.A(z4, false);
                            qu3Var.requestFocus();
                            if (!isFocused) {
                                qu3Var.setSelection(qu3Var.length());
                                return;
                            }
                            return;
                        } else {
                            if (vu3Var.y) {
                                vu3Var.k(true);
                                vu3Var.y = false;
                                vu3Var.p();
                            }
                            vu3Var.v();
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                uq6 uq6Var = (uq6) obj2;
                yu4 yu4Var = (yu4) obj;
                cv4 cv4Var = ((wu4) obj3).c;
                ArrayList arrayList3 = cv4Var.k0;
                if (arrayList3.contains(uq6Var)) {
                    arrayList3.remove(uq6Var);
                } else if (arrayList3.size() + 1 > cv4Var.S) {
                    int i9 = -cv4Var.O;
                    cv4Var.O = i9;
                    hl.B3(i9, yu4Var, null);
                    yw0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(uq6Var);
                }
                hl.W3(cv4Var.d);
                cv4Var.k();
                return;
        }
    }
}
