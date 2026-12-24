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
public final class b0 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public b0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        ze1 ze1Var;
        String G;
        cf cfVar;
        a52 a52Var;
        boolean R0;
        fj7 fj7Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        long j = 0;
        i01 i01Var = null;
        CharSequence charSequence = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj2;
                h8c h8cVar = (h8c) obj;
                f81 f81Var = e0Var.Z1;
                if (f81Var.h0 && !f81Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        return;
                    }
                    f81Var.setLoading(true);
                    TLMethod_aicompose_saveTone tLMethod_aicompose_saveTone = new TLMethod_aicompose_saveTone();
                    tLMethod_aicompose_saveTone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod_aicompose_saveTone, new oc((byte) 0), new o(e0Var, h8cVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new k10((Context) obj2, null, null, (i55) obj).show();
                ((m9) obj3).dismiss();
                return;
            case 2:
                yxa.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putInt("mapPreviewType", yxa.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((cl) obj2).B(-1, 0, true);
                ((i01) ((fxd) obj).b).z0.run();
                return;
            case 4:
                ge geVar = (ge) obj2;
                al alVar = (al) obj;
                ef efVar = ((ef[]) obj3)[0];
                if (efVar != null) {
                    efVar.setOnDismissListener(null);
                }
                geVar.run();
                alVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                bf9 bf9Var = (bf9) obj3;
                vz0 vz0Var = (vz0) obj;
                SharedPreferences.Editor edit2 = pq7.f1().edit();
                edit2.putBoolean("proxy_enabled", true);
                bf9Var.i(edit2);
                edit2.commit();
                yxa.x1 = yxa.a(new xxa(bf9Var));
                ConnectionsManager.setProxySettings(true, bf9Var);
                j38.e().k(287, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof yx1) {
                    yx1 yx1Var = (yx1) lastFragment;
                    yx1Var.o6();
                    UndoView undoView = yx1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        vz0Var.run();
                        return;
                    }
                }
                j38.e().k(302, 6, xo6.M0(2131746171, null));
                vz0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.l0.k(false);
                cn.x1(oVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                cn.g(str);
                new d61(mVar.f, null).k(false).k(true);
                return;
            case 7:
                k10 k10Var = (k10) obj3;
                boolean[] zArr = (boolean[]) obj2;
                h8c h8cVar2 = (h8c) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    m55.c(k10Var.a).e(k10Var.R1, new se(k10Var, zArr, h8cVar2, (byte) 3));
                    return;
                }
                return;
            case 8:
                v10 v10Var = (v10) obj3;
                int i = v10Var.a;
                i55 i55Var = v10Var.g2;
                new pab((Context) obj2, (h8c) obj, i, i55Var.d.title, i55Var.h, false).show();
                v10Var.dismiss();
                return;
            case 9:
                v10 v10Var2 = (v10) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                h8c h8cVar3 = (h8c) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    m55.c(v10Var2.a).e(v10Var2.S1, new se(v10Var2, zArr2, h8cVar3, (byte) 4));
                    return;
                }
                return;
            case 10:
                ((z40) obj3).n.N0((b50) obj2, (fi7) obj);
                return;
            case 11:
                x61 x61Var = (x61) obj3;
                g76 I = g76.I(((yx1) obj2).getLayoutContainer(), (h8c) obj, x61Var.n);
                I.b(2131232102, xo6.M0(2131753656, null), new w61(x61Var, (byte) 1), true);
                I.H();
                if (x61Var.y != null) {
                    I.b(2131232375, xo6.M0(2131753657, null), new w61(x61Var, (byte) 2), false);
                }
                I.d0(cn.M(10.0f), cn.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                la1 la1Var = (la1) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                ga1 ga1Var = ((ta1) obj2).d;
                long j2 = ga1Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", ga1Var.g);
                eVar.presentFragment(new yx1(bundle));
                la1Var.f.J.dismiss();
                o8 o8Var = la1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            case 13:
                jvb jvbVar = (jvb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                cb3 cb3Var = (cb3) obj;
                g76 g76Var = jvbVar.Y0;
                if (g76Var == null || !g76Var.G()) {
                    ze1 ze1Var2 = new ze1(jvbVar, (byte) 0);
                    boolean p = hwc.h(jvbVar.b0).p();
                    if (p) {
                        ze1Var = null;
                    } else {
                        ze1Var = new ze1(jvbVar, (byte) 1);
                    }
                    g76 I2 = g76.I(frameLayout, cb3Var, jvbVar.W0);
                    jvbVar.Y0 = I2;
                    I2.p(13, cn.M(200.0f), xo6.N0("StoryPeriodHint"));
                    jvbVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = df1.T1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            g76 g76Var2 = jvbVar.Y0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = xo6.N0("StoryPeriodKeep");
                            } else {
                                G = xo6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = l8c.y8;
                            g76Var2.a(0, null, str2, null, i4, i4, new cf(ze1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                cfVar = new cf(ze1Var, i3, (byte) 13);
                            } else {
                                cfVar = null;
                            }
                            g76Var2.P(cfVar);
                            if (jvbVar.a1 == i2) {
                                jvbVar.Y0.O();
                            }
                            i2++;
                        } else {
                            g76 g76Var3 = jvbVar.Y0;
                            g76Var3.s = (short) 0;
                            g76Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                yx1 yx1Var2 = (yx1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                fi7 fi7Var = (fi7) obj;
                if (yx1Var2.getParentActivity() != null) {
                    if (yx1Var2.h1.getVisibility() != 0 || p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        yx1Var2.e0.w0(keyboardInlineButton, fi7Var, fi7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((yx1) obj3).Ta((di0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((yx1) obj3).R8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                jl9 jl9Var = (jl9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (jl9Var == null || jl9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((yx1) obj3).T8((nu1) obj2, (boolean[]) obj);
                return;
            case 19:
                ix1 ix1Var = (ix1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                eg2 eg2Var = (eg2) obj;
                e eVar2 = ix1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (eg2Var.s != null) {
                    eVar2.getNotificationCenter().k(208, Long.valueOf(eg2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new tw1(ix1Var, chat, (byte) 0), null);
                return;
            case 20:
                a52 a52Var2 = (a52) obj3;
                e eVar3 = (e) obj2;
                h8c h8cVar4 = (h8c) obj;
                e eVar4 = a52Var2.n1;
                int i5 = a52Var2.Q2;
                c42 c42Var = a52Var2.U1;
                t02 t02Var = a52Var2.p1;
                if (t02Var != null) {
                    j = t02Var.i();
                }
                long j3 = j;
                a52Var2.Z1 = j3;
                c42Var.setEffect(j3);
                if (a52Var2.O0 - a52Var2.P0 < 0) {
                    cn.D3(a52Var2.D0);
                    cn.D3(a52Var2.E0);
                    try {
                        c42Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!pq7.v1(i5).R3() && pq7.v1(i5).r4.w1.f() > a52Var2.P0) {
                        a52Var2.b1(eVar3);
                    }
                    t02 t02Var2 = a52Var2.p1;
                    if (t02Var2 != null) {
                        t02Var2.f(false);
                        a52Var2.p1 = null;
                        return;
                    }
                    return;
                }
                if (a52Var2.O2 == null && (eVar4 instanceof yx1)) {
                    yx1 yx1Var3 = (yx1) eVar4;
                    if (yx1Var3.b8()) {
                        fxd I3 = el.I(a52Var2.getContext(), yx1Var3.a(), new l32(a52Var2, j3, (byte) 0), h8cVar4);
                        if (I3 != null) {
                            i01Var = (i01) I3.b;
                        }
                        a52Var2.q1 = i01Var;
                        a52Var = a52Var2;
                        a52Var.T0(false, false);
                        return;
                    }
                }
                o42 o42Var = a52Var2.K1;
                if (o42Var != a52Var2.s1 && o42Var != a52Var2.z1) {
                    if (!o42Var.W(true, 0, 0, j3, a52Var2.w0())) {
                        a52Var2.I4 = true;
                        a52Var2.dismiss();
                    }
                    a52Var = a52Var2;
                    R0 = false;
                } else {
                    a52Var = a52Var2;
                    R0 = a52Var.R0(true, 0, 0, j3, a52Var2.w0());
                }
                t02 t02Var3 = a52Var.p1;
                if (t02Var3 != null) {
                    t02Var3.f(!R0);
                    a52Var.p1 = null;
                }
                a52Var.T0(false, false);
                return;
            case 21:
                a52 a52Var3 = (a52) obj3;
                fi7 fi7Var2 = (fi7) obj2;
                a52Var3.T0(!a52Var3.k1, true);
                TLRPC.Message message = fi7Var2.k;
                boolean z5 = a52Var3.k1;
                message.invert_media = z5;
                ((fj7) obj).a(!z5, true);
                a52Var3.p1.d(fi7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (fj7Var = chatAttachAlertPhotoLayout.B1) != null) {
                    fj7Var.a(!a52Var3.k1, true);
                }
                a52Var3.p1.n(!a52Var3.k1);
                return;
            case 22:
                jd2 jd2Var = (jd2) obj3;
                bk9[] bk9VarArr = (bk9[]) obj2;
                fxd fxdVar = (fxd) obj;
                Integer num = (Integer) view.getTag();
                bk9 bk9Var = bk9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                bk9Var.a(z);
                bk9 bk9Var2 = bk9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bk9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                jd2Var.O0 = z3;
                ((i01) fxdVar.b).z0.run();
                jd2Var.C0(true, true);
                return;
            case 23:
                uk2 uk2Var = (uk2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                ds7 ds7Var = (ds7) obj;
                f81 f81Var2 = uk2Var.W1;
                if (!f81Var2.U) {
                    f81Var2.setLoading(true);
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.deleted = true;
                    tLMethod_account_updateConnectedBot.bot = pq7.v1(uk2Var.a).r1(tL_connectedBot.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(uk2Var.a).sendRequest(tLMethod_account_updateConnectedBot, new ln(uk2Var, ds7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                fi7 fi7Var3 = (fi7) obj2;
                PhotoViewer photoViewer = ((tl2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                ArrayList arrayList = ((j2d) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            l2d l2dVar = (l2d) obj4;
                            if (l2dVar.b()) {
                                document = l2dVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            l2d l2dVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                l2d l2dVar3 = (l2d) arrayList.get(i7);
                                if (l2dVar3.k < j4 && m2d.D0(l2dVar3.m)) {
                                    j4 = l2dVar3.k;
                                    l2dVar2 = l2dVar3;
                                }
                            }
                            if (l2dVar2 != null) {
                                document = l2dVar2.g;
                            } else {
                                document = ((l2d) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    ok4.I(photoViewer.X);
                    File M = ok4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        ok4.I(photoViewer.X);
                        M = ok4.M(document, null, true, true);
                    }
                    if (M != null && M.exists()) {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new br8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        fi7Var3.n3 = document;
                        arrayList2.add(fi7Var3);
                        MediaController.d0(photoViewer.H, k5.a(photoViewer.X), arrayList2, new ei1(photoViewer, (byte) 4));
                    }
                    photoViewer.s0.U(null, null);
                    return;
                }
                return;
            case 25:
                cs2 cs2Var = (cs2) obj3;
                kyc kycVar = (kyc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = cs2Var.S1;
                if (chat2 != null && !hh2.w(27, chat2)) {
                    z3 = true;
                }
                cs2Var.U0(kycVar, z6, z3);
                return;
            case 26:
                bz2 bz2Var = (bz2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                el.L((Context) obj2, xo6.M0(2131745644, null), xo6.a0(null, null, 2131745645, user.first_name), xo6.M0(2131745676, null), new ry2(bz2Var, user, (byte) 1), bz2Var.r).o();
                return;
            case 27:
                t04 t04Var = (t04) obj3;
                ad adVar = (ad) obj2;
                oo7 oo7Var = (oo7) obj;
                try {
                    charSequence = ((ClipboardManager) t04Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(t04Var.getContext());
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (charSequence != null) {
                    adVar.setText(charSequence);
                    adVar.setSelection(0, adVar.getText().length());
                }
                oo7Var.run();
                return;
            case 28:
                g14 g14Var = (g14) obj3;
                i6b i6bVar = (i6b) obj2;
                h8c h8cVar5 = (h8c) obj;
                a14 a14Var = g14Var.a;
                d71 d71Var = g14Var.b;
                if (d71Var.isEnabled() && d71Var.getAlpha() >= 0.5f) {
                    if (g14Var.n) {
                        a14Var.m();
                        g76 g76Var4 = new g76(i6bVar, h8cVar5, d71Var, false, false, true);
                        g76Var4.p0 = cn.M(280.0f);
                        a14Var.o(null, new lg7(g76Var4, a14Var));
                        g76Var4.l0 = true;
                        g76Var4.c0();
                        return;
                    } else if (!g14Var.e) {
                        g14Var.B(1);
                        boolean isFocused = a14Var.isFocused();
                        b14 b14Var = g14Var.d;
                        if (a14Var.length() <= 0) {
                            z4 = false;
                        }
                        b14Var.B(z4, false);
                        a14Var.requestFocus();
                        if (!isFocused) {
                            a14Var.setSelection(a14Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (g14Var.y) {
                            g14Var.m(true);
                            g14Var.y = false;
                            g14Var.r();
                        }
                        g14Var.z();
                        return;
                    }
                }
                return;
            default:
                a27 a27Var = (a27) obj2;
                e35 e35Var = (e35) obj;
                i35 i35Var = ((c35) obj3).c;
                ArrayList arrayList3 = i35Var.n0;
                if (arrayList3.contains(a27Var)) {
                    arrayList3.remove(a27Var);
                } else if (arrayList3.size() + 1 > i35Var.V) {
                    int i8 = -i35Var.R;
                    i35Var.R = i8;
                    cn.E3(i8, e35Var, null);
                    tz0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(a27Var);
                }
                cn.Z3(i35Var.d);
                i35Var.k();
                return;
        }
    }
}
