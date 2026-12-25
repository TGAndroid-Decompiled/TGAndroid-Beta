package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_account_saveRingtone;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.tlgen.TLMethod_messages_saveGif;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.z;
public final class te1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public te1(v63 v63Var, Context context, g4c g4cVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = g4cVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        vo9 W;
        int b;
        int i;
        String G2;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        int length;
        View view3;
        byte b2 = this.a;
        int i2 = 2;
        ?? r10 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ve1 ve1Var = (ve1) obj2;
                z zVar = (z) obj;
                d76 d76Var = ve1Var.a1;
                if (d76Var != null && d76Var.G()) {
                    ve1Var.a1.v();
                    ve1Var.a1 = null;
                    return;
                }
                ve1Var.g1.f(true);
                d76 I = d76.I(zVar, new ab3(), ve1Var.Y0);
                ve1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, cn.M(200.0f), uo6.M0(2131743582, null));
                ve1Var.a1.k();
                for (int i3 : ve1Var.f1) {
                    if (i3 == 0) {
                        G = uo6.M0(2131743583, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = uo6.M0(2131743581, null);
                    } else {
                        G = uo6.G(i3, "Seconds", new Object[0]);
                    }
                    ve1Var.a1.b(0, G, new cf(ve1Var, i3, (byte) 11), false);
                    if (ve1Var.e1 == i3) {
                        ve1Var.a1.O();
                    }
                }
                ve1Var.a1.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((h01) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                k20 k20Var = (k20) obj2;
                Runnable runnable = (Runnable) obj;
                e4b e4bVar = (e4b) k20Var.d;
                if (e4bVar.L) {
                    k20Var.w = runnable;
                    e4bVar.a(true);
                    return;
                }
                return;
            case 3:
                nm1 nm1Var = (nm1) obj2;
                mkb mkbVar = (mkb) obj;
                d81 d81Var = nm1Var.D0;
                if (view.isEnabled() && !d81Var.U) {
                    cm1 cm1Var = nm1Var.J0;
                    if (cm1Var == null || !cm1Var.U) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        ul1 ul1Var = new ul1(nm1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = ul1Var;
                        d81Var.setLoading(true);
                        twoStepVerificationActivity.F0(new vl1(nm1Var, mkbVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                k31.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((wx1) obj2).S9((String) obj);
                return;
            case 6:
                ((wx1) obj2).T9((d76) obj);
                return;
            case 7:
                hl2 hl2Var = (hl2) obj2;
                boolean z3 = !hl2Var.b();
                hl2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                wx1 wx1Var = (wx1) obj2;
                i57 mediaDataController = wx1Var.getMediaDataController();
                TLRPC.Document I0 = ((qh7) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > cq7.w1(mediaDataController.currentAccount).r4.g1.f()) {
                            v28.e().k(302, 4, uo6.a0("TooLargeError", null, 2131743490, new Object[0]), uo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(cq7.w1(yuc.w0).r4.g1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < I0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > cq7.w1(mediaDataController.currentAccount).r4.h1.f()) {
                                    v28.e().k(302, 4, uo6.a0("TooLongError", null, 2131743489, new Object[0]), uo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(cq7.w1(yuc.w0).r4.h1.f())));
                                }
                            }
                            TLMethod_account_saveRingtone tLMethod_account_saveRingtone = new TLMethod_account_saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveRingtone.id = tL_inputDocument;
                            tL_inputDocument.id = I0.id;
                            tL_inputDocument.file_reference = I0.file_reference;
                            tL_inputDocument.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(tLMethod_account_saveRingtone, new o34(mediaDataController, I0, (byte) 26));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    wx1Var.o6();
                    UndoView undoView = wx1Var.R3;
                    if (undoView != null) {
                        long j = wx1Var.p6;
                        int i5 = UndoView.m0;
                        undoView.j(83, j, new hz(wx1Var, (byte) 1));
                    }
                }
                wx1Var.S5(true);
                return;
            case 9:
                ((wx1) obj2).Y8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (z6c) obj, chatActivityEnterView.getContext());
                String M0 = uo6.M0(2131753989, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131753990, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new hz1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((f82) obj2).k0((z6c) obj);
                return;
            case 12:
                ta2 ta2Var = (ta2) ((ra2) obj2).e;
                t7c t7cVar = ta2Var.O;
                View I2 = t7cVar.I((qa2) obj);
                if (I2 == null) {
                    W = null;
                } else {
                    W = t7cVar.W(I2);
                }
                if (W != null && (b = W.b() - ta2Var.I0) >= 0 && b < ta2Var.c0.length) {
                    ta2Var.s0(b);
                    return;
                }
                return;
            case 13:
                cc2 cc2Var = (cc2) obj2;
                z6c z6cVar = (z6c) obj;
                wx1 wx1Var2 = cc2Var.K;
                if (cc2Var.a0) {
                    wx1Var2.showDialog(el.S(cc2Var.getContext(), wx1Var2.h, z6cVar).a);
                    return;
                }
                yb2 yb2Var = cc2Var.e;
                if (wx1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = wx1Var2.e;
                    if (chat != null && !fh2.y(13, chat)) {
                        if (cc2Var.a.f && wx1Var2.getParentActivity() != null && wx1Var2.fragmentView != null && wx1Var2.x8 != null) {
                            if (wx1Var2.H2 == null) {
                                ss5 D4 = wx1Var2.D4(310.0f, 1, -1, false);
                                wx1Var2.H2 = D4;
                                D4.d = 4000L;
                            }
                            int i6 = wx1Var2.x8.ttl_period;
                            if (i6 > 86400) {
                                G2 = uo6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = uo6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = uo6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = uo6.G(i6, "Seconds", new Object[0]);
                            }
                            wx1Var2.H2.v(uo6.a0("AutoDeleteSetInfo", null, 2131753798, G2));
                            wx1Var2.H2.A(wx1Var2.t1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = wx1Var2.x8;
                    TLRPC.UserFull userFull = wx1Var2.y8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    u90 u90Var = new u90(cc2Var.getContext(), null, new zb2(cc2Var, r4), true, 0, cc2Var.h0);
                    u90Var.u(i);
                    ac2 ac2Var = new ac2(cc2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) u90Var.b);
                    o8[] o8VarArr = {ac2Var};
                    ac2Var.e = true;
                    ac2Var.c = (short) 220;
                    ac2Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) u90Var.b).measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(yb2Var, 0, (int) (cc2Var.getX() + yb2Var.getX()), (int) yb2Var.getY());
                    wx1Var2.E6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                ic2 ic2Var = ((jc2) obj2).w;
                if (ic2Var != null) {
                    yq0 yq0Var = ((qq0) ic2Var).a;
                    yq0Var.W1.remove(chat2);
                    yq0Var.b1(true, true);
                    return;
                }
                return;
            case 15:
                id2 id2Var = (id2) obj2;
                Context context = (Context) obj;
                wvd wvdVar = new wvd(context, (z6c) null);
                Object obj3 = wvdVar.b;
                ((h01) obj3).w0 = false;
                LinearLayout j2 = hd9.j(context, 1);
                tr5 tr5Var = new tr5(context, d7c.h5, 23, 15, false, null);
                tr5Var.setHeight(47);
                tr5Var.setText(uo6.M0(2131752157, "ChatHistory"));
                j2.addView(tr5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, eff.o(-1, -2));
                bj9[] bj9VarArr = new bj9[2];
                int i7 = 0;
                while (i7 < i2) {
                    bj9 bj9Var = new bj9(context, true);
                    bj9VarArr[i7] = bj9Var;
                    bj9Var.setTag(Integer.valueOf(i7));
                    f8c.R(bj9VarArr[i7], d7c.L0(false), r10, f8c.M(d7c.c6), r10);
                    if (i7 == 0) {
                        bj9VarArr[i7].b(uo6.M0(2131752152, "ChatHistoryVisible"), uo6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !id2Var.O0);
                    } else if (fh2.T(id2Var.B0)) {
                        bj9VarArr[i7].b(uo6.M0(2131752156, "ChatHistoryHidden"), uo6.M0(2131752155, "ChatHistoryHiddenInfo"), false, id2Var.O0);
                    } else {
                        bj9VarArr[i7].b(uo6.M0(2131752156, "ChatHistoryHidden"), uo6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, id2Var.O0);
                    }
                    linearLayout.addView(bj9VarArr[i7], eff.o(-1, -2));
                    bj9VarArr[i7].setOnClickListener(new b0(id2Var, bj9VarArr, wvdVar, (byte) 22));
                    i7++;
                    i2 = 2;
                    r10 = 0;
                }
                h01 h01Var = (h01) obj3;
                h01Var.Q = j2;
                id2Var.showDialog(h01Var);
                return;
            case 16:
                ((id2) obj2).o0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                be2 be2Var = ((ce2) obj2).d;
                if (be2Var != null) {
                    be2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                be2 be2Var2 = ((z61) obj2).d;
                if (be2Var2 != null) {
                    be2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((bi2) obj2).o0((wvd) obj, view);
                return;
            case 20:
                aj2 aj2Var = (aj2) obj2;
                wx1 wx1Var3 = (wx1) obj;
                if (aj2Var.o1 != null) {
                    aj2Var.o1 = null;
                    aj2Var.dismiss();
                    mj2.e(aj2Var.a).a(wx1Var3.a(), true, false);
                    return;
                }
                aj2Var.dismiss();
                return;
            case 21:
                sk2 sk2Var = (sk2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                s71 s71Var = sk2Var.T1;
                d81 d81Var2 = sk2Var.X1;
                if (!d81Var2.U) {
                    d81Var2.setLoading(true);
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.bot = cq7.w1(sk2Var.a).s1(tL_connectedBot.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = s71Var.b();
                    ConnectionsManager.getInstance(sk2Var.a).sendRequest(tLMethod_account_updateConnectedBot, new dq0(sk2Var, tL_connectedBot, s71Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                kr2 kr2Var = (kr2) obj2;
                Context context2 = (Context) obj;
                tz tzVar = kr2Var.q1;
                switch (tzVar.a) {
                    case 6:
                        z = tzVar.b;
                        break;
                    default:
                        z = tzVar.b;
                        break;
                }
                if (!z) {
                    tz tzVar2 = kr2Var.q1;
                    switch (tzVar2.a) {
                        case 6:
                            view2 = (fs8) tzVar2.d;
                            break;
                        default:
                            view2 = (ytb) tzVar2.d;
                            break;
                    }
                    Bitmap L3 = cn.L3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(L3.getWidth(), L3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    tz tzVar3 = kr2Var.q1;
                    switch (tzVar3.a) {
                        case 6:
                            pb6 pb6Var = ((fs8) tzVar3.d).A0;
                            Matrix matrix = pb6Var.getMatrix();
                            canvas.save();
                            canvas.translate(pb6Var.getX(), pb6Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) tzVar3.c;
                            canvas.scale(pb6Var.getWidth() / bitmap.getWidth(), pb6Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(L3, 0.0f, 0.0f, (Paint) null);
                            L3.recycle();
                            zq2 zq2Var = new zq2(kr2Var, context2, createBitmap);
                            tz tzVar4 = kr2Var.q1;
                            switch (tzVar4.a) {
                                case 6:
                                    frameLayout = ((fs8) tzVar4.d).I0;
                                    break;
                                default:
                                    frameLayout = ((ytb) tzVar4.d).z0;
                                    break;
                            }
                            frameLayout.addView(zq2Var, eff.c(-1.0f, -1));
                            tz tzVar5 = kr2Var.q1;
                            Objects.requireNonNull(tzVar5);
                            zq2Var.setColorListener(new gy(tzVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(k93.f);
                            duration.addUpdateListener(new qg6(zq2Var, (byte) 24));
                            duration.start();
                            tz tzVar6 = kr2Var.q1;
                            switch (tzVar6.a) {
                                case 6:
                                    tzVar6.b = true;
                                    break;
                                default:
                                    tzVar6.b = true;
                                    break;
                            }
                            kr2Var.dismiss();
                            return;
                        default:
                            sc8 sc8Var = ((ytb) tzVar3.d).s0;
                            Matrix matrix2 = sc8Var.getMatrix();
                            canvas.save();
                            canvas.translate(sc8Var.getX(), sc8Var.getY());
                            canvas.concat(matrix2);
                            sc8Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((ps2) obj2).dismiss();
                return;
            case 24:
                zy2 zy2Var = (zy2) obj2;
                zy2Var.showDialog((h01) el.l(zy2Var.getParentActivity(), uo6.a0(null, null, 2131743125, lvc.l((TLRPC.User) obj)), uo6.M0(2131743126, null), null, new fj2(zy2Var, (byte) 27), null, false, false, zy2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                n13 n13Var = ((j13) obj2).a;
                if (n13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        l13 l13Var = n13Var.l;
                        Object obj4 = n13Var.W;
                        if (obj4 == null) {
                            obj4 = n13Var.Z;
                        }
                        l13Var.z(obj4, n13Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        l13 l13Var2 = n13Var.l;
                        Object obj5 = n13Var.W;
                        if (obj5 == null) {
                            obj5 = n13Var.Z;
                        }
                        l13Var2.z(obj5, n13Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        i57 e0 = i57.e0(n13Var.r);
                        TLRPC.Document document3 = n13Var.W;
                        int size = e0.m0.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size) {
                                if (((TLRPC.Document) e0.m0.get(i8)).id == document3.id) {
                                    e0.m0.remove(i8);
                                } else {
                                    i8++;
                                }
                            }
                        }
                        TLMethod_messages_saveGif tLMethod_messages_saveGif = new TLMethod_messages_saveGif();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tLMethod_messages_saveGif.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tLMethod_messages_saveGif.unsave = true;
                        e0.getConnectionsManager().sendRequest(tLMethod_messages_saveGif, new o34(e0, tLMethod_messages_saveGif, (byte) 25));
                        e0.getMessagesStorage().a.b(new l27(e0, document3, (byte) 0));
                        n13Var.l.S();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        i57.e0(n13Var.r).c(n13Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        cq7.w1(n13Var.r).K4("gif", n13Var.W);
                        n13Var.l.S();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = n13Var.W;
                        TLRPC.BotInlineResult botInlineResult = n13Var.Z;
                        Object obj6 = n13Var.b0;
                        l13 l13Var3 = n13Var.l;
                        el.I(n13Var.w, l13Var3.a(), new ov(l13Var3, document4, botInlineResult, obj6, (byte) 7), n13Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        l13 l13Var4 = n13Var.l;
                        Object obj7 = n13Var.W;
                        if (obj7 == null) {
                            obj7 = n13Var.Z;
                        }
                        l13Var4.P(obj7, n13Var.b0);
                    }
                    n13Var.d();
                    return;
                }
                return;
            case 26:
                w63 w63Var = (w63) obj2;
                w63Var.T1 = cq7.w1(w63Var.a).n1(qh7.F1((TLRPC.Peer) obj));
                w63Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                cn.g(((g4c) obj).a.getText().toString());
                if (cn.G3()) {
                    Toast.makeText(context3, uo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 28:
                ka3 ka3Var = (ka3) obj2;
                String str = (String) obj;
                if (ka3Var.b == null && (view3 = ka3Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        ka3Var.b = (EditText) findFocus;
                    }
                }
                if (ka3Var.b != null) {
                    try {
                        ka3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = ka3Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = ka3Var.b.getText();
                    if (ka3Var.b.getSelectionEnd() == ka3Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + ka3Var.b.getSelectionStart();
                    }
                    if (ka3Var.b.getSelectionStart() != -1 && ka3Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = ka3Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), ka3Var.b.getSelectionEnd(), str));
                        EditText editText3 = ka3Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        ka3Var.b.setText(str);
                        EditText editText4 = ka3Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = ka3Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                zk3 zk3Var = (zk3) obj2;
                yk3 yk3Var = (yk3) obj;
                zk3Var.O0();
                yk3Var.f = !yk3Var.f;
                yk3Var.j.R1.O(true);
                zk3Var.z0();
                return;
        }
    }

    public te1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
