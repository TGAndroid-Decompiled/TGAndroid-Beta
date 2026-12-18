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
        ae1 ae1Var;
        String G;
        ce ceVar;
        d42 d42Var;
        boolean R0;
        uh7 uh7Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        long j = 0;
        jz0 jz0Var = null;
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
                f6c f6cVar = (f6c) obj;
                f71 f71Var = e0Var.Z1;
                if (f71Var.h0 && !f71Var.U) {
                    if (e0Var.T0()) {
                        e0Var.dismiss();
                        return;
                    }
                    f71Var.setLoading(true);
                    TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                    savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                    ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(savetone, new tc((byte) 0), new o(e0Var, f6cVar, aiComposeTone, (byte) 1));
                    return;
                }
                return;
            case 1:
                new k00((Context) obj2, null, null, (e45) obj).show();
                ((m9) obj3).dismiss();
                return;
            case 2:
                hwa.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putInt("mapPreviewType", hwa.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((ck) obj2).B(-1, 0, true);
                ((jz0) ((sud) obj).b).z0.run();
                return;
            case 4:
                fd fdVar = (fd) obj2;
                ak akVar = (ak) obj;
                ee eeVar = ((ee[]) obj3)[0];
                if (eeVar != null) {
                    eeVar.setOnDismissListener(null);
                }
                fdVar.run();
                akVar.a(((l5) view).getAccountNumber());
                return;
            case 5:
                jd9 jd9Var = (jd9) obj3;
                wy0 wy0Var = (wy0) obj;
                SharedPreferences.Editor edit2 = ep7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                jd9Var.i(edit2);
                edit2.commit();
                hwa.x1 = hwa.a(new gwa(jd9Var));
                ConnectionsManager.setProxySettings(true, jd9Var);
                v18.e().k(283, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof zw1) {
                    zw1 zw1Var = (zw1) lastFragment;
                    zw1Var.o6();
                    UndoView undoView = zw1Var.Q3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        wy0Var.run();
                        return;
                    }
                }
                v18.e().k(298, 6, on6.M0(2131746216, null));
                wy0Var.run();
                return;
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.l0.k(false);
                cm.w1(oVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                cm.g(str);
                new d51(mVar.f, null).k(false).k(true);
                return;
            case 7:
                k00 k00Var = (k00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                f6c f6cVar2 = (f6c) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    i45.c(k00Var.a).e(k00Var.R1, new sd(k00Var, zArr, f6cVar2, (byte) 3));
                    return;
                }
                return;
            case 8:
                v00 v00Var = (v00) obj3;
                int i = v00Var.a;
                e45 e45Var = v00Var.g2;
                new t8b((Context) obj2, (f6c) obj, i, e45Var.d.title, e45Var.h, false).show();
                v00Var.dismiss();
                return;
            case 9:
                v00 v00Var2 = (v00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                f6c f6cVar3 = (f6c) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    i45.c(v00Var2.a).e(v00Var2.S1, new sd(v00Var2, zArr2, f6cVar3, (byte) 4));
                    return;
                }
                return;
            case 10:
                ((y30) obj3).n.M0((a40) obj2, (ug7) obj);
                return;
            case 11:
                x51 x51Var = (x51) obj3;
                y56 I = y56.I(((zw1) obj2).getLayoutContainer(), (f6c) obj, x51Var.n);
                I.b(2131232101, on6.M0(2131753688, null), new w51(x51Var, (byte) 1), true);
                I.H();
                if (x51Var.y != null) {
                    I.b(2131232374, on6.M0(2131753689, null), new w51(x51Var, (byte) 2), false);
                }
                I.d0(cm.M(10.0f), cm.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                k91 k91Var = (k91) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                f91 f91Var = ((t91) obj2).d;
                long j2 = f91Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", f91Var.g);
                eVar.presentFragment(new zw1(bundle));
                k91Var.f.J.dismiss();
                o8 o8Var = k91Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    return;
                }
                return;
            case 13:
                htb htbVar = (htb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                y93 y93Var = (y93) obj;
                y56 y56Var = htbVar.Y0;
                if (y56Var == null || !y56Var.G()) {
                    ae1 ae1Var2 = new ae1(htbVar, (byte) 0);
                    boolean p = ztc.h(htbVar.b0).p();
                    if (p) {
                        ae1Var = null;
                    } else {
                        ae1Var = new ae1(htbVar, (byte) 1);
                    }
                    y56 I2 = y56.I(frameLayout, y93Var, htbVar.W0);
                    htbVar.Y0 = I2;
                    I2.p(13, cm.M(200.0f), on6.N0("StoryPeriodHint"));
                    htbVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = de1.T1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            y56 y56Var2 = htbVar.Y0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = on6.N0("StoryPeriodKeep");
                            } else {
                                G = on6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = j6c.y8;
                            y56Var2.a(0, null, str2, null, i4, i4, new ce(ae1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                ceVar = new ce(ae1Var, i3, (byte) 13);
                            } else {
                                ceVar = null;
                            }
                            y56Var2.P(ceVar);
                            if (htbVar.a1 == i2) {
                                htbVar.Y0.O();
                            }
                            i2++;
                        } else {
                            y56 y56Var3 = htbVar.Y0;
                            y56Var3.s = (short) 0;
                            y56Var3.c0();
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 14:
                zw1 zw1Var2 = (zw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                ug7 ug7Var = (ug7) obj;
                if (zw1Var2.getParentActivity() != null) {
                    if (zw1Var2.g1.getVisibility() != 0 || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        zw1Var2.d0.u0(keyboardInlineButton, ug7Var, ug7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((zw1) obj3).Qa((ch0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((zw1) obj3).O8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                pj9 pj9Var = (pj9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (pj9Var == null || pj9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((zw1) obj3).Q8((qt1) obj2, (boolean[]) obj);
                return;
            case 19:
                jw1 jw1Var = (jw1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                bf2 bf2Var = (bf2) obj;
                e eVar2 = jw1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (bf2Var.s != null) {
                    eVar2.getNotificationCenter().k(205, Long.valueOf(bf2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new vv1(jw1Var, chat, (byte) 0), null);
                return;
            case 20:
                d42 d42Var2 = (d42) obj3;
                e eVar3 = (e) obj2;
                f6c f6cVar4 = (f6c) obj;
                e eVar4 = d42Var2.n1;
                int i5 = d42Var2.Q2;
                f32 f32Var = d42Var2.U1;
                vz1 vz1Var = d42Var2.p1;
                if (vz1Var != null) {
                    j = vz1Var.i();
                }
                long j3 = j;
                d42Var2.Z1 = j3;
                f32Var.setEffect(j3);
                if (d42Var2.O0 - d42Var2.P0 < 0) {
                    cm.C3(d42Var2.D0);
                    cm.C3(d42Var2.E0);
                    try {
                        f32Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!ep7.s1(i5).N3() && ep7.s1(i5).q4.r1.f() > d42Var2.P0) {
                        d42Var2.b1(eVar3);
                    }
                    vz1 vz1Var2 = d42Var2.p1;
                    if (vz1Var2 != null) {
                        vz1Var2.f(false);
                        d42Var2.p1 = null;
                        return;
                    }
                    return;
                }
                if (d42Var2.O2 == null && (eVar4 instanceof zw1)) {
                    zw1 zw1Var3 = (zw1) eVar4;
                    if (zw1Var3.a8()) {
                        sud I3 = ek.I(d42Var2.getContext(), zw1Var3.a(), new o22(d42Var2, j3, (byte) 0), f6cVar4);
                        if (I3 != null) {
                            jz0Var = (jz0) I3.b;
                        }
                        d42Var2.q1 = jz0Var;
                        d42Var = d42Var2;
                        d42Var.T0(false, false);
                        return;
                    }
                }
                r32 r32Var = d42Var2.K1;
                if (r32Var != d42Var2.s1 && r32Var != d42Var2.z1) {
                    if (!r32Var.W(true, 0, 0, j3, d42Var2.v0())) {
                        d42Var2.I4 = true;
                        d42Var2.dismiss();
                    }
                    d42Var = d42Var2;
                    R0 = false;
                } else {
                    d42Var = d42Var2;
                    R0 = d42Var.R0(true, 0, 0, j3, d42Var2.v0());
                }
                vz1 vz1Var3 = d42Var.p1;
                if (vz1Var3 != null) {
                    vz1Var3.f(!R0);
                    d42Var.p1 = null;
                }
                d42Var.T0(false, false);
                return;
            case 21:
                d42 d42Var3 = (d42) obj3;
                ug7 ug7Var2 = (ug7) obj2;
                d42Var3.T0(!d42Var3.k1, true);
                TLRPC.Message message = ug7Var2.k;
                boolean z5 = d42Var3.k1;
                message.invert_media = z5;
                ((uh7) obj).a(!z5, true);
                d42Var3.p1.d(ug7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (uh7Var = chatAttachAlertPhotoLayout.B1) != null) {
                    uh7Var.a(!d42Var3.k1, true);
                }
                d42Var3.p1.n(!d42Var3.k1);
                return;
            case 22:
                ic2 ic2Var = (ic2) obj3;
                hi9[] hi9VarArr = (hi9[]) obj2;
                sud sudVar = (sud) obj;
                Integer num = (Integer) view.getTag();
                hi9 hi9Var = hi9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                hi9Var.a(z);
                hi9 hi9Var2 = hi9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hi9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                ic2Var.N0 = z3;
                ((jz0) sudVar.b).z0.run();
                ic2Var.C0(true, true);
                return;
            case 23:
                qj2 qj2Var = (qj2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                do7 do7Var = (do7) obj;
                f71 f71Var2 = qj2Var.W1;
                if (!f71Var2.U) {
                    f71Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = ep7.s1(qj2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(qj2Var.a).sendRequest(updateconnectedbot, new lm(qj2Var, do7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                ug7 ug7Var3 = (ug7) obj2;
                PhotoViewer photoViewer = ((qk2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                ArrayList arrayList = ((yzc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            a0d a0dVar = (a0d) obj4;
                            if (a0dVar.b()) {
                                document = a0dVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            a0d a0dVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                a0d a0dVar3 = (a0d) arrayList.get(i7);
                                if (a0dVar3.k < j4 && b0d.D0(a0dVar3.m)) {
                                    j4 = a0dVar3.k;
                                    a0dVar2 = a0dVar3;
                                }
                            }
                            if (a0dVar2 != null) {
                                document = a0dVar2.g;
                            } else {
                                document = ((a0d) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    kj4.H(photoViewer.X);
                    File L = kj4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        kj4.H(photoViewer.X);
                        L = kj4.L(document, null, true, true);
                    }
                    if (L != null && L.exists()) {
                        MediaController.b0(L.toString(), photoViewer.H, 1, null, null, new np8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ug7Var3.j3 = document;
                        arrayList2.add(ug7Var3);
                        MediaController.d0(photoViewer.H, k5.a(photoViewer.X), arrayList2, new gh1(photoViewer, (byte) 4));
                    }
                    photoViewer.s0.U(null, null);
                    return;
                }
                return;
            case 25:
                zq2 zq2Var = (zq2) obj3;
                yvc yvcVar = (yvc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z6 = zq2Var.S1;
                if (chat2 != null && !dg2.w(27, chat2)) {
                    z3 = true;
                }
                zq2Var.T0(yvcVar, z6, z3);
                return;
            case 26:
                yx2 yx2Var = (yx2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                ek.L((Context) obj2, on6.M0(2131745689, null), on6.a0(null, null, 2131745690, user.first_name), on6.M0(2131745721, null), new ox2(yx2Var, user, (byte) 1), yx2Var.r).o();
                return;
            case 27:
                lz3 lz3Var = (lz3) obj3;
                uu0 uu0Var = (uu0) obj2;
                bn7 bn7Var = (bn7) obj;
                try {
                    charSequence = ((ClipboardManager) lz3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(lz3Var.getContext());
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (charSequence != null) {
                    uu0Var.setText(charSequence);
                    uu0Var.setSelection(0, uu0Var.getText().length());
                }
                bn7Var.run();
                return;
            case 28:
                yz3 yz3Var = (yz3) obj3;
                l4b l4bVar = (l4b) obj2;
                f6c f6cVar5 = (f6c) obj;
                sz3 sz3Var = yz3Var.a;
                d61 d61Var = yz3Var.b;
                if (d61Var.isEnabled() && d61Var.getAlpha() >= 0.5f) {
                    if (yz3Var.n) {
                        sz3Var.m();
                        y56 y56Var4 = new y56(l4bVar, f6cVar5, d61Var, false, false, true);
                        y56Var4.p0 = cm.M(280.0f);
                        sz3Var.o(null, new ye7(y56Var4, sz3Var));
                        y56Var4.l0 = true;
                        y56Var4.c0();
                        return;
                    } else if (!yz3Var.e) {
                        yz3Var.B(1);
                        boolean isFocused = sz3Var.isFocused();
                        tz3 tz3Var = yz3Var.d;
                        if (sz3Var.length() <= 0) {
                            z4 = false;
                        }
                        tz3Var.A(z4, false);
                        sz3Var.requestFocus();
                        if (!isFocused) {
                            sz3Var.setSelection(sz3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (yz3Var.y) {
                            yz3Var.m(true);
                            yz3Var.y = false;
                            yz3Var.r();
                        }
                        yz3Var.z();
                        return;
                    }
                }
                return;
            default:
                p07 p07Var = (p07) obj2;
                a25 a25Var = (a25) obj;
                e25 e25Var = ((y15) obj3).c;
                ArrayList arrayList3 = e25Var.n0;
                if (arrayList3.contains(p07Var)) {
                    arrayList3.remove(p07Var);
                } else if (arrayList3.size() + 1 > e25Var.V) {
                    int i8 = -e25Var.R;
                    e25Var.R = i8;
                    cm.D3(i8, a25Var, null);
                    uy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(p07Var);
                }
                cm.Y3(e25Var.d);
                e25Var.k();
                return;
        }
    }
}
