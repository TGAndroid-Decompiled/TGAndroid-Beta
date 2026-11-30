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
        yd ydVar;
        s12 s12Var;
        boolean q1;
        y67 y67Var;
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
                kqb kqbVar = (kqb) obj;
                d51 d51Var = f0Var.a2;
                if (d51Var.e0 && !d51Var.R) {
                    if (f0Var.Z0()) {
                        f0Var.dismiss();
                        return;
                    }
                    d51Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new hc((byte) 0), new p(f0Var, kqbVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new ty((Context) obj2, null, null, (hw4) obj).show();
                ((j9) obj3).dismiss();
                return;
            case 2:
                kha.l0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putInt("mapPreviewType", kha.l0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((gj) obj2).y(-1, 0, true);
                ((nx0) ((wbd) obj).b).y0.run();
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
                pz8 pz8Var = (pz8) obj3;
                ax0 ax0Var = (ax0) obj;
                SharedPreferences.Editor edit2 = ce7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                pz8Var.i(edit2);
                edit2.commit();
                kha.x1 = kha.a(new jha(pz8Var));
                ConnectionsManager.setProxySettings(true, pz8Var);
                ep7.e().k(281, new Object[0]);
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
                ep7.e().k(296, 6, sc6.M0(2131746329, null));
                ax0Var.run();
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
                new e31(mVar.f, null).k(false).k(true);
                return;
            case 7:
                ty tyVar = (ty) obj3;
                boolean[] zArr = (boolean[]) obj2;
                kqb kqbVar2 = (kqb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    lw4.c(tyVar.a).e(tyVar.S1, new ft(tyVar, zArr, kqbVar2, (byte) 2));
                    return;
                }
                return;
            case 8:
                ez ezVar = (ez) obj3;
                int i2 = ezVar.a;
                hw4 hw4Var = ezVar.h2;
                new sta((Context) obj2, (kqb) obj, i2, hw4Var.d.title, hw4Var.h, false).show();
                ezVar.dismiss();
                return;
            case 9:
                ez ezVar2 = (ez) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                kqb kqbVar3 = (kqb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    lw4.c(ezVar2.a).e(ezVar2.T1, new ft(ezVar2, zArr2, kqbVar3, (byte) 3));
                    return;
                }
                return;
            case 10:
                ((h20) obj3).n.S0((j20) obj2, (y57) obj);
                return;
            case 11:
                y31 y31Var = (y31) obj3;
                gv5 I = gv5.I(((cv1) obj2).getLayoutContainer(), (kqb) obj, y31Var.n);
                I.b(2131232095, sc6.M0(2131753687, null), new x31(y31Var, (byte) 1), true);
                I.H();
                if (y31Var.y != null) {
                    I.b(2131232368, sc6.M0(2131753688, null), new x31(y31Var, (byte) 2), false);
                }
                I.d0(gl.M(10.0f), gl.M(7.0f));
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
                zdb zdbVar = (zdb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                g63 g63Var = (g63) obj;
                gv5 gv5Var = zdbVar.V0;
                if (gv5Var == null || !gv5Var.G()) {
                    yb1 yb1Var2 = new yb1(zdbVar, (byte) 0);
                    boolean p = pdc.h(zdbVar.V).p();
                    if (p) {
                        yb1Var = null;
                    } else {
                        yb1Var = new yb1(zdbVar, (byte) 1);
                    }
                    gv5 I2 = gv5.I(frameLayout, g63Var, zdbVar.T0);
                    zdbVar.V0 = I2;
                    I2.p(13, gl.M(200.0f), sc6.N0("StoryPeriodHint"));
                    zdbVar.V0.k();
                    int i3 = 0;
                    while (true) {
                        int[] iArr = bc1.Q1;
                        if (i3 < i) {
                            int i4 = iArr[i3];
                            gv5 gv5Var2 = zdbVar.V0;
                            if (i4 == Integer.MAX_VALUE) {
                                G = sc6.N0("StoryPeriodKeep");
                            } else {
                                G = sc6.G(i4 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i5 = pqb.E8;
                            gv5Var2.a(0, null, str2, null, i5, i5, new yd(yb1Var2, i4, (byte) 11));
                            if (!p && i4 != 86400 && i4 != Integer.MAX_VALUE) {
                                ydVar = new yd(yb1Var, i4, (byte) 12);
                            } else {
                                ydVar = null;
                            }
                            gv5Var2.P(ydVar);
                            if (zdbVar.X0 == i3) {
                                zdbVar.V0.O();
                            }
                            i3++;
                            i = 4;
                        } else {
                            gv5 gv5Var3 = zdbVar.V0;
                            gv5Var3.s = (short) 0;
                            gv5Var3.c0();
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
                y57 y57Var = (y57) obj;
                if (cv1Var2.getParentActivity() != null) {
                    if (cv1Var2.d1.getVisibility() != 0 || ujb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ujb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || ujb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || ujb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || ujb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || ujb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ujb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        cv1Var2.a0.u0(keyboardInlineButton, y57Var, y57Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((cv1) obj3).Ma((jf0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((cv1) obj3).K8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                w59 w59Var = (w59) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (w59Var == null || w59Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((cv1) obj3).M8((rr1) obj2, (boolean[]) obj);
                return;
            case 19:
                mu1 mu1Var = (mu1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                ec2 ec2Var = (ec2) obj;
                e eVar2 = mu1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (ec2Var.w != null) {
                    eVar2.getNotificationCenter().k(204, Long.valueOf(ec2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new yt1(mu1Var, chat, (byte) 0), null);
                return;
            case 20:
                s12 s12Var2 = (s12) obj3;
                e eVar3 = (e) obj2;
                kqb kqbVar4 = (kqb) obj;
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
                    gl.A3(s12Var2.t1);
                    gl.A3(s12Var2.u1);
                    try {
                        z02Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!ce7.s1(i6).M3() && ce7.s1(i6).l4.p1.f() > s12Var2.F1) {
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
                    if (cv1Var3.W7()) {
                        ij.J(s12Var2.getContext(), cv1Var3.a(), new l02(s12Var2, j3, (byte) 0), kqbVar4);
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
                y57 y57Var2 = (y57) obj2;
                s12Var3.r1(!s12Var3.W1, true);
                TLRPC.Message message = y57Var2.k;
                boolean z5 = s12Var3.W1;
                message.invert_media = z5;
                ((y67) obj).a(!z5, true);
                s12Var3.b2.d(y57Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var3.d2;
                if (chatAttachAlertPhotoLayout != null && (y67Var = chatAttachAlertPhotoLayout.e1) != null) {
                    y67Var.a(!s12Var3.W1, true);
                }
                s12Var3.b2.n(!s12Var3.W1);
                return;
            case 22:
                m92 m92Var = (m92) obj3;
                p49[] p49VarArr = (p49[]) obj2;
                wbd wbdVar = (wbd) obj;
                Integer num = (Integer) view.getTag();
                p49 p49Var = p49VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                p49Var.a(z);
                p49 p49Var2 = p49VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p49Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                m92Var.K0 = z3;
                ((nx0) wbdVar.b).y0.run();
                m92Var.s0(true, true);
                return;
            case 23:
                mg2 mg2Var = (mg2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                vf7 vf7Var = (vf7) obj;
                d51 d51Var2 = mg2Var.X1;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ce7.s1(mg2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(mg2Var.a).sendRequest(updateconnectedbot, new pl(mg2Var, vf7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                y57 y57Var3 = (y57) obj2;
                PhotoViewer photoViewer = ((lh2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.d9;
                ArrayList arrayList = ((yhc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            aic aicVar = (aic) obj4;
                            if (aicVar.b()) {
                                document = aicVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            aic aicVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                aic aicVar3 = (aic) arrayList.get(i8);
                                if (aicVar3.k < j4 && bic.C0(aicVar3.m)) {
                                    j4 = aicVar3.k;
                                    aicVar2 = aicVar3;
                                }
                            }
                            if (aicVar2 != null) {
                                document = aicVar2.g;
                            } else {
                                document = ((aic) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    tc4.H(photoViewer.U);
                    File K = tc4.K(document, null, false, true);
                    if (K == null || !K.exists()) {
                        tc4.H(photoViewer.U);
                        K = tc4.K(document, null, true, true);
                    }
                    if (K != null && K.exists()) {
                        MediaController.h0(K.toString(), photoViewer.E, 1, null, null, new ec8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        y57Var3.f3 = document;
                        arrayList2.add(y57Var3);
                        MediaController.j0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new bf1(photoViewer, (byte) 4));
                    }
                    photoViewer.p0.U(null, null);
                    return;
                }
                return;
            case 25:
                tn2 tn2Var = (tn2) obj3;
                gfc gfcVar = (gfc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = tn2Var.T1;
                if (chat2 != null && !fd2.w(27, chat2)) {
                    z3 = true;
                }
                tn2Var.Z0(gfcVar, z6, z3);
                return;
            case 26:
                lu2 lu2Var = (lu2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ij.L((Context) obj2, sc6.M0(2131745805, null), sc6.a0(null, null, 2131745806, user.first_name), sc6.M0(2131745837, null), new bu2(lu2Var, user, (byte) 1), lu2Var.r).o();
                return;
            case 27:
                hu3 hu3Var = (hu3) obj3;
                xs0 xs0Var = (xs0) obj2;
                dc7 dc7Var = (dc7) obj;
                try {
                    charSequence = ((ClipboardManager) hu3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(hu3Var.getContext());
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (charSequence != null) {
                    xs0Var.setText(charSequence);
                    xs0Var.setSelection(0, xs0Var.getText().length());
                }
                dc7Var.run();
                return;
            case 28:
                su3 su3Var = (su3) obj3;
                jpa jpaVar = (jpa) obj2;
                kqb kqbVar5 = (kqb) obj;
                mu3 mu3Var = su3Var.a;
                e41 e41Var = su3Var.b;
                if (e41Var.isEnabled() && e41Var.getAlpha() >= 0.5f) {
                    gb gbVar = su3Var.L;
                    if (gbVar == null || !gbVar.f) {
                        if (su3Var.n) {
                            mu3Var.m();
                            gv5 gv5Var4 = new gv5(jpaVar, kqbVar5, e41Var, false, false, true);
                            gv5Var4.i0 = gl.M(280.0f);
                            mu3Var.o(null, new e47(gv5Var4, mu3Var));
                            gv5Var4.f0 = true;
                            gv5Var4.c0();
                            return;
                        } else if (!su3Var.e) {
                            su3Var.x(1);
                            boolean isFocused = mu3Var.isFocused();
                            nu3 nu3Var = su3Var.d;
                            if (mu3Var.length() <= 0) {
                                z4 = false;
                            }
                            nu3Var.B(z4, false);
                            mu3Var.requestFocus();
                            if (!isFocused) {
                                mu3Var.setSelection(mu3Var.length());
                                return;
                            }
                            return;
                        } else {
                            if (su3Var.y) {
                                su3Var.k(true);
                                su3Var.y = false;
                                su3Var.p();
                            }
                            su3Var.v();
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                rp6 rp6Var = (rp6) obj2;
                pu4 pu4Var = (pu4) obj;
                tu4 tu4Var = ((nu4) obj3).c;
                ArrayList arrayList3 = tu4Var.i0;
                if (arrayList3.contains(rp6Var)) {
                    arrayList3.remove(rp6Var);
                } else if (arrayList3.size() + 1 > tu4Var.S) {
                    int i9 = -tu4Var.O;
                    tu4Var.O = i9;
                    gl.B3(i9, pu4Var, null);
                    yw0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(rp6Var);
                }
                gl.W3(tu4Var.d);
                tu4Var.j();
                return;
        }
    }
}
