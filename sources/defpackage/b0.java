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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.k;
import org.telegram.ui.l;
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
        kd1 kd1Var;
        String G;
        xe xeVar;
        v22 v22Var;
        boolean R0;
        vb7 vb7Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        byte b = this.a;
        long j = 0;
        dz0 dz0Var = null;
        CharSequence charSequence = null;
        boolean z3 = false;
        boolean z4 = true;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                lpb lpbVar = (lpb) obj2;
                wie wieVar = (wie) obj;
                v61 v61Var = e0Var.Z1;
                if (v61Var.h0 && !v61Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        return;
                    }
                    v61Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.tone = ozh.b(lpbVar);
                    ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod, new lc((byte) 0), new p(e0Var, wieVar, lpbVar, (byte) 1));
                    return;
                }
                return;
            case 1:
                new t00((Context) obj2, null, null, (c15) obj).show();
                ((k9) obj3).dismiss();
                return;
            case 2:
                fna.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putInt("mapPreviewType", fna.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                return;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((ok) obj2).C(-1, 0, true);
                ((dz0) ((i75) obj).b).z0.run();
                return;
            case 4:
                ce ceVar = (ce) obj2;
                mk mkVar = (mk) obj;
                ze zeVar = ((ze[]) obj3)[0];
                if (zeVar != null) {
                    zeVar.setOnDismissListener(null);
                }
                ceVar.run();
                mkVar.a(((k5) view).getAccountNumber());
                return;
            case 5:
                y59 y59Var = (y59) obj3;
                qy0 qy0Var = (qy0) obj;
                SharedPreferences.Editor edit2 = gj7.g1().edit();
                edit2.putBoolean("proxy_enabled", true);
                y59Var.i(edit2);
                edit2.commit();
                fna.x1 = fna.a(new ena(y59Var));
                ConnectionsManager.setProxySettings(true, y59Var);
                yv7.e().k(287, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof yv1) {
                    yv1 yv1Var = (yv1) lastFragment;
                    yv1Var.o6();
                    UndoView undoView = yv1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        qy0Var.run();
                        return;
                    }
                }
                yv7.e().k(302, 6, ki6.M0(2131746174, null));
                qy0Var.run();
                return;
            case 6:
                l lVar = (l) obj3;
                String str = (String) obj2;
                k kVar = (k) obj;
                lVar.l0.k(false);
                nm.x1(lVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                nm.g(str);
                new u41(kVar.f, null).k(false).k(true);
                return;
            case 7:
                t00 t00Var = (t00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                wie wieVar2 = (wie) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    g15.c(t00Var.a).e(t00Var.R1, new sh7(t00Var, zArr, wieVar2, (byte) 4));
                    return;
                }
                return;
            case 8:
                e10 e10Var = (e10) obj3;
                int i = e10Var.a;
                c15 c15Var = e10Var.g2;
                new gza((Context) obj2, (wie) obj, i, c15Var.d.title, c15Var.h, false).show();
                e10Var.dismiss();
                return;
            case 9:
                e10 e10Var2 = (e10) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                wie wieVar3 = (wie) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    g15.c(e10Var2.a).e(e10Var2.S1, new sh7(e10Var2, zArr2, wieVar3, (byte) 5));
                    return;
                }
                return;
            case 10:
                ((i40) obj3).n.N0((k40) obj2, (xa7) obj);
                return;
            case 11:
                o51 o51Var = (o51) obj3;
                g16 I = g16.I(((yv1) obj2).getLayoutContainer(), (wie) obj, o51Var.n);
                I.b(2131232102, ki6.M0(2131753656, null), new n51(o51Var, (byte) 1), true);
                I.H();
                if (o51Var.y != null) {
                    I.b(2131232375, ki6.M0(2131753657, null), new n51(o51Var, (byte) 2), false);
                }
                I.d0(nm.M(10.0f), nm.M(7.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 12:
                a91 a91Var = (a91) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                v81 v81Var = ((i91) obj2).d;
                long j2 = v81Var.b;
                if (j2 > 0) {
                    bundle.putLong("user_id", j2);
                } else {
                    bundle.putLong("chat_id", -j2);
                }
                bundle.putInt("message_id", v81Var.g);
                eVar.presentFragment(new yv1(bundle));
                a91Var.f.J.dismiss();
                m8 m8Var = a91Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    return;
                }
                return;
            case 13:
                njb njbVar = (njb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                x73 x73Var = (x73) obj;
                g16 g16Var = njbVar.Y0;
                if (g16Var == null || !g16Var.G()) {
                    kd1 kd1Var2 = new kd1(njbVar, (byte) 0);
                    boolean p = b6f.h(njbVar.b0).p();
                    if (p) {
                        kd1Var = null;
                    } else {
                        kd1Var = new kd1(njbVar, (byte) 1);
                    }
                    g16 I2 = g16.I(frameLayout, x73Var, njbVar.W0);
                    njbVar.Y0 = I2;
                    I2.p(13, nm.M(200.0f), ki6.N0("StoryPeriodHint"));
                    njbVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = od1.T1;
                        if (i2 < 4) {
                            int i3 = iArr[i2];
                            g16 g16Var2 = njbVar.Y0;
                            if (i3 == Integer.MAX_VALUE) {
                                G = ki6.N0("StoryPeriodKeep");
                            } else {
                                G = ki6.G(i3 / 3600, "Hours", new Object[0]);
                            }
                            String str2 = G;
                            int i4 = aje.y8;
                            g16Var2.a(0, null, str2, null, i4, i4, new xe(kd1Var2, i3, (byte) 12));
                            if (!p && i3 != 86400 && i3 != Integer.MAX_VALUE) {
                                xeVar = new xe(kd1Var, i3, (byte) 13);
                            } else {
                                xeVar = null;
                            }
                            g16Var2.P(xeVar);
                            if (njbVar.a1 == i2) {
                                njbVar.Y0.O();
                            }
                            i2++;
                        } else {
                            g16 g16Var3 = njbVar.Y0;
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
                yv1 yv1Var2 = (yv1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                xa7 xa7Var = (xa7) obj;
                if (yv1Var2.getParentActivity() != null) {
                    if (yv1Var2.h1.getVisibility() != 0 || njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        yv1Var2.e0.w0(keyboardInlineButton, xa7Var, xa7Var, null);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ((yv1) obj3).Xa((hh0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                return;
            case 16:
                ((yv1) obj3).V8((boolean[]) obj2, (Context) obj);
                return;
            case 17:
                dc9 dc9Var = (dc9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (dc9Var == null || dc9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    return;
                }
                return;
            case 18:
                ((yv1) obj3).X8((ts1) obj2, (boolean[]) obj);
                return;
            case 19:
                kv1 kv1Var = (kv1) obj3;
                tub tubVar = (tub) obj2;
                od2 od2Var = (od2) obj;
                e eVar2 = kv1Var.a;
                eVar2.finishPreviewFragment();
                tubVar.left = false;
                if (od2Var.s != null) {
                    eVar2.getNotificationCenter().k(208, Long.valueOf(od2Var.s.e));
                }
                eVar2.getMessagesController().k(tubVar.id, eVar2.getUserConfig().f(), null, eVar2, false, new yu1(kv1Var, tubVar, (byte) 0), null);
                return;
            case 20:
                v22 v22Var2 = (v22) obj3;
                e eVar3 = (e) obj2;
                wie wieVar4 = (wie) obj;
                e eVar4 = v22Var2.n1;
                int i5 = v22Var2.Q2;
                z12 z12Var = v22Var2.U1;
                ry1 ry1Var = v22Var2.p1;
                if (ry1Var != null) {
                    j = ry1Var.i();
                }
                long j3 = j;
                v22Var2.Z1 = j3;
                z12Var.setEffect(j3);
                if (v22Var2.O0 - v22Var2.P0 < 0) {
                    nm.E3(v22Var2.D0);
                    nm.E3(v22Var2.E0);
                    try {
                        z12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!gj7.w1(i5).T3() && gj7.w1(i5).r4.x1.f() > v22Var2.P0) {
                        v22Var2.b1(eVar3);
                    }
                    ry1 ry1Var2 = v22Var2.p1;
                    if (ry1Var2 != null) {
                        ry1Var2.f(false);
                        v22Var2.p1 = null;
                        return;
                    }
                    return;
                }
                if (v22Var2.O2 == null && (eVar4 instanceof yv1)) {
                    yv1 yv1Var3 = (yv1) eVar4;
                    if (yv1Var3.f8()) {
                        i75 I3 = qk.I(v22Var2.getContext(), yv1Var3.a(), new j12(v22Var2, j3, (byte) 0), wieVar4);
                        if (I3 != null) {
                            dz0Var = (dz0) I3.b;
                        }
                        v22Var2.q1 = dz0Var;
                        v22Var = v22Var2;
                        v22Var.T0(false, false);
                        return;
                    }
                }
                j22 j22Var = v22Var2.K1;
                if (j22Var != v22Var2.s1 && j22Var != v22Var2.z1) {
                    if (!j22Var.W(true, 0, 0, j3, v22Var2.w0())) {
                        v22Var2.I4 = true;
                        v22Var2.dismiss();
                    }
                    v22Var = v22Var2;
                    R0 = false;
                } else {
                    v22Var = v22Var2;
                    R0 = v22Var.R0(true, 0, 0, j3, v22Var2.w0());
                }
                ry1 ry1Var3 = v22Var.p1;
                if (ry1Var3 != null) {
                    ry1Var3.f(!R0);
                    v22Var.p1 = null;
                }
                v22Var.T0(false, false);
                return;
            case 21:
                v22 v22Var3 = (v22) obj3;
                xa7 xa7Var2 = (xa7) obj2;
                v22Var3.T0(!v22Var3.k1, true);
                TLRPC.Message message = xa7Var2.k;
                boolean z5 = v22Var3.k1;
                message.invert_media = z5;
                ((vb7) obj).a(!z5, true);
                v22Var3.p1.d(xa7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (vb7Var = chatAttachAlertPhotoLayout.B1) != null) {
                    vb7Var.a(!v22Var3.k1, true);
                }
                v22Var3.p1.n(!v22Var3.k1);
                return;
            case 22:
                ab2 ab2Var = (ab2) obj3;
                va9[] va9VarArr = (va9[]) obj2;
                i75 i75Var = (i75) obj;
                Integer num = (Integer) view.getTag();
                va9 va9Var = va9VarArr[0];
                if (num.intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                va9Var.a(z);
                va9 va9Var2 = va9VarArr[1];
                if (num.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                va9Var2.a(z2);
                if (num.intValue() == 1) {
                    z3 = true;
                }
                ab2Var.O0 = z3;
                ((dz0) i75Var.b).z0.run();
                ab2Var.C0(true, true);
                return;
            case 23:
                yh2 yh2Var = (yh2) obj3;
                pxb pxbVar = (pxb) obj2;
                sk7 sk7Var = (sk7) obj;
                v61 v61Var2 = yh2Var.W1;
                if (!v61Var2.U) {
                    v61Var2.setLoading(true);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.deleted = true;
                    tLMethod2.bot = gj7.w1(yh2Var.a).s1(pxbVar.bot_id);
                    tLMethod2.recipients = new c2c();
                    ConnectionsManager.getInstance(yh2Var.a).sendRequest(tLMethod2, new wm(yh2Var, sk7Var, (byte) 24));
                    return;
                }
                return;
            case 24:
                xa7 xa7Var3 = (xa7) obj2;
                PhotoViewer photoViewer = ((xi2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                ArrayList arrayList = ((zbf) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            Object obj4 = arrayList.get(i6);
                            i6++;
                            bcf bcfVar = (bcf) obj4;
                            if (bcfVar.b()) {
                                document = bcfVar.g;
                            }
                        } else {
                            long j4 = Long.MAX_VALUE;
                            bcf bcfVar2 = null;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                bcf bcfVar3 = (bcf) arrayList.get(i7);
                                if (bcfVar3.k < j4 && ccf.D0(bcfVar3.m)) {
                                    j4 = bcfVar3.k;
                                    bcfVar2 = bcfVar3;
                                }
                            }
                            if (bcfVar2 != null) {
                                document = bcfVar2.g;
                            } else {
                                document = ((bcf) arrayList.get(0)).g;
                            }
                        }
                    }
                }
                if (document != null) {
                    og4.I(photoViewer.X);
                    File M = og4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        og4.I(photoViewer.X);
                        M = og4.M(document, null, true, true);
                    }
                    if (M != null && M.exists()) {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new ni8(photoViewer, (byte) 1));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        xa7Var3.n3 = document;
                        arrayList2.add(xa7Var3);
                        MediaController.d0(photoViewer.H, j5.a(photoViewer.X), arrayList2, new qg1(photoViewer, (byte) 4));
                    }
                    photoViewer.s0.U(null, null);
                    return;
                }
                return;
            case 25:
                fp2 fp2Var = (fp2) obj3;
                d8f d8fVar = (d8f) obj2;
                tub tubVar2 = (tub) obj;
                boolean z6 = fp2Var.S1;
                if (tubVar2 != null && !pe2.w(27, tubVar2)) {
                    z3 = true;
                }
                fp2Var.U0(d8fVar, z6, z3);
                return;
            case 26:
                bw2 bw2Var = (bw2) obj3;
                qzc qzcVar = (qzc) obj;
                qk.L((Context) obj2, ki6.M0(2131745647, null), ki6.a0(null, null, 2131745648, qzcVar.first_name), ki6.M0(2131745679, null), new rv2(bw2Var, qzcVar, (byte) 1), bw2Var.r).o();
                return;
            case 27:
                nx3 nx3Var = (nx3) obj3;
                wc wcVar = (wc) obj2;
                gh7 gh7Var = (gh7) obj;
                try {
                    charSequence = ((ClipboardManager) nx3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(nx3Var.getContext());
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (charSequence != null) {
                    wcVar.setText(charSequence);
                    wcVar.setSelection(0, wcVar.getText().length());
                }
                gh7Var.run();
                return;
            case 28:
                zx3 zx3Var = (zx3) obj3;
                zua zuaVar = (zua) obj2;
                wie wieVar5 = (wie) obj;
                tx3 tx3Var = zx3Var.a;
                u51 u51Var = zx3Var.b;
                if (u51Var.isEnabled() && u51Var.getAlpha() >= 0.5f) {
                    if (zx3Var.n) {
                        tx3Var.m();
                        g16 g16Var4 = new g16(zuaVar, wieVar5, u51Var, false, false, true);
                        g16Var4.p0 = nm.M(280.0f);
                        tx3Var.o(null, new e97(g16Var4, tx3Var));
                        g16Var4.l0 = true;
                        g16Var4.c0();
                        return;
                    } else if (!zx3Var.e) {
                        zx3Var.B(1);
                        boolean isFocused = tx3Var.isFocused();
                        ux3 ux3Var = zx3Var.d;
                        if (tx3Var.length() <= 0) {
                            z4 = false;
                        }
                        ux3Var.A(z4, false);
                        tx3Var.requestFocus();
                        if (!isFocused) {
                            tx3Var.setSelection(tx3Var.length());
                            return;
                        }
                        return;
                    } else {
                        if (zx3Var.y) {
                            zx3Var.m(true);
                            zx3Var.y = false;
                            zx3Var.r();
                        }
                        zx3Var.z();
                        return;
                    }
                }
                return;
            default:
                uu6 uu6Var = (uu6) obj2;
                yy4 yy4Var = (yy4) obj;
                cz4 cz4Var = ((wy4) obj3).c;
                ArrayList arrayList3 = cz4Var.n0;
                if (arrayList3.contains(uu6Var)) {
                    arrayList3.remove(uu6Var);
                } else if (arrayList3.size() + 1 > cz4Var.V) {
                    int i8 = -cz4Var.R;
                    cz4Var.R = i8;
                    nm.F3(i8, yy4Var, null);
                    oy0.APP_ERROR.a();
                    return;
                } else {
                    arrayList3.add(uu6Var);
                }
                nm.a4(cz4Var.d);
                cz4Var.k();
                return;
        }
    }
}
