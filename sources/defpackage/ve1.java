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
public final class ve1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ve1(x63 x63Var, Context context, m5c m5cVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = m5cVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        vp9 W;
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
        ?? r11 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                xe1 xe1Var = (xe1) obj2;
                z zVar = (z) obj;
                g76 g76Var = xe1Var.a1;
                if (g76Var != null && g76Var.G()) {
                    xe1Var.a1.v();
                    xe1Var.a1 = null;
                    return;
                }
                xe1Var.g1.f(true);
                g76 I = g76.I(zVar, new cb3(), xe1Var.Y0);
                xe1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, cn.M(200.0f), xo6.M0(2131743579, null));
                xe1Var.a1.k();
                for (int i3 : xe1Var.f1) {
                    if (i3 == 0) {
                        G = xo6.M0(2131743580, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = xo6.M0(2131743578, null);
                    } else {
                        G = xo6.G(i3, "Seconds", new Object[0]);
                    }
                    xe1Var.a1.b(0, G, new cf(xe1Var, i3, (byte) 11), false);
                    if (xe1Var.e1 == i3) {
                        xe1Var.a1.O();
                    }
                }
                xe1Var.a1.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((i01) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                k20 k20Var = (k20) obj2;
                Runnable runnable = (Runnable) obj;
                e5b e5bVar = (e5b) k20Var.d;
                if (e5bVar.L) {
                    k20Var.w = runnable;
                    e5bVar.a(true);
                    return;
                }
                return;
            case 3:
                pm1 pm1Var = (pm1) obj2;
                llb llbVar = (llb) obj;
                f81 f81Var = pm1Var.D0;
                if (view.isEnabled() && !f81Var.U) {
                    em1 em1Var = pm1Var.J0;
                    if (em1Var == null || !em1Var.U) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        wl1 wl1Var = new wl1(pm1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = wl1Var;
                        f81Var.setLoading(true);
                        twoStepVerificationActivity.F0(new xl1(pm1Var, llbVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                m31.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((yx1) obj2).R9((String) obj);
                return;
            case 6:
                ((yx1) obj2).S9((g76) obj);
                return;
            case 7:
                jl2 jl2Var = (jl2) obj2;
                boolean z3 = !jl2Var.b();
                jl2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                yx1 yx1Var = (yx1) obj2;
                x57 mediaDataController = yx1Var.getMediaDataController();
                TLRPC.Document I0 = ((fi7) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > pq7.v1(mediaDataController.currentAccount).r4.g1.f()) {
                            j38.e().k(302, 4, xo6.a0("TooLargeError", null, 2131743487, new Object[0]), xo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(pq7.v1(hwc.w0).r4.g1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < I0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > pq7.v1(mediaDataController.currentAccount).r4.h1.f()) {
                                    j38.e().k(302, 4, xo6.a0("TooLongError", null, 2131743486, new Object[0]), xo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(pq7.v1(hwc.w0).r4.h1.f())));
                                }
                            }
                            TLMethod_account_saveRingtone tLMethod_account_saveRingtone = new TLMethod_account_saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveRingtone.id = tL_inputDocument;
                            tL_inputDocument.id = I0.id;
                            tL_inputDocument.file_reference = I0.file_reference;
                            tL_inputDocument.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(tLMethod_account_saveRingtone, new q34(mediaDataController, I0, (byte) 27));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    yx1Var.o6();
                    UndoView undoView = yx1Var.R3;
                    if (undoView != null) {
                        long j = yx1Var.p6;
                        int i5 = UndoView.m0;
                        undoView.j(83, j, new hz(yx1Var, (byte) 1));
                    }
                }
                yx1Var.S5(true);
                return;
            case 9:
                ((yx1) obj2).X8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (h8c) obj, chatActivityEnterView.getContext());
                String M0 = xo6.M0(2131753989, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131753990, null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new jz1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((h82) obj2).k0((h8c) obj);
                return;
            case 12:
                va2 va2Var = (va2) ((ta2) obj2).e;
                b9c b9cVar = va2Var.O;
                View I2 = b9cVar.I((sa2) obj);
                if (I2 == null) {
                    W = null;
                } else {
                    W = b9cVar.W(I2);
                }
                if (W != null && (b = W.b() - va2Var.I0) >= 0 && b < va2Var.c0.length) {
                    va2Var.s0(b);
                    return;
                }
                return;
            case 13:
                ec2 ec2Var = (ec2) obj2;
                h8c h8cVar = (h8c) obj;
                yx1 yx1Var2 = ec2Var.K;
                if (ec2Var.a0) {
                    yx1Var2.showDialog(el.S(ec2Var.getContext(), yx1Var2.h, h8cVar).a);
                    return;
                }
                ac2 ac2Var = ec2Var.e;
                if (yx1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = yx1Var2.e;
                    if (chat != null && !hh2.y(13, chat)) {
                        if (ec2Var.a.f && yx1Var2.getParentActivity() != null && yx1Var2.fragmentView != null && yx1Var2.x8 != null) {
                            if (yx1Var2.H2 == null) {
                                ws5 D4 = yx1Var2.D4(310.0f, 1, -1, false);
                                yx1Var2.H2 = D4;
                                D4.d = 4000L;
                            }
                            int i6 = yx1Var2.x8.ttl_period;
                            if (i6 > 86400) {
                                G2 = xo6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = xo6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = xo6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = xo6.G(i6, "Seconds", new Object[0]);
                            }
                            yx1Var2.H2.v(xo6.a0("AutoDeleteSetInfo", null, 2131753798, G2));
                            yx1Var2.H2.A(yx1Var2.t1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = yx1Var2.x8;
                    TLRPC.UserFull userFull = yx1Var2.y8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    u90 u90Var = new u90(ec2Var.getContext(), null, new bc2(ec2Var, r4), true, 0, ec2Var.h0);
                    u90Var.u(i);
                    cc2 cc2Var = new cc2(ec2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) u90Var.b);
                    o8[] o8VarArr = {cc2Var};
                    cc2Var.e = true;
                    cc2Var.c = (short) 220;
                    cc2Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) u90Var.b).measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(ac2Var, 0, (int) (ec2Var.getX() + ac2Var.getX()), (int) ac2Var.getY());
                    yx1Var2.E6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                kc2 kc2Var = ((lc2) obj2).w;
                if (kc2Var != null) {
                    zq0 zq0Var = ((rq0) kc2Var).a;
                    zq0Var.W1.remove(chat2);
                    zq0Var.b1(true, true);
                    return;
                }
                return;
            case 15:
                jd2 jd2Var = (jd2) obj2;
                Context context = (Context) obj;
                fxd fxdVar = new fxd(context, (h8c) null);
                Object obj3 = fxdVar.b;
                ((i01) obj3).w0 = false;
                LinearLayout j2 = dg9.j(context, 1);
                xr5 xr5Var = new xr5(context, l8c.h5, 23, 15, false, null);
                xr5Var.setHeight(47);
                xr5Var.setText(xo6.M0(2131752157, "ChatHistory"));
                j2.addView(xr5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, mgf.o(-1, -2));
                bk9[] bk9VarArr = new bk9[2];
                int i7 = 0;
                while (i7 < i2) {
                    bk9 bk9Var = new bk9(context, true);
                    bk9VarArr[i7] = bk9Var;
                    bk9Var.setTag(Integer.valueOf(i7));
                    n9c.R(bk9VarArr[i7], l8c.L0(false), r11, n9c.M(l8c.c6), r11);
                    if (i7 == 0) {
                        bk9VarArr[i7].b(xo6.M0(2131752152, "ChatHistoryVisible"), xo6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !jd2Var.O0);
                    } else if (hh2.T(jd2Var.B0)) {
                        bk9VarArr[i7].b(xo6.M0(2131752156, "ChatHistoryHidden"), xo6.M0(2131752155, "ChatHistoryHiddenInfo"), false, jd2Var.O0);
                    } else {
                        bk9VarArr[i7].b(xo6.M0(2131752156, "ChatHistoryHidden"), xo6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, jd2Var.O0);
                    }
                    linearLayout.addView(bk9VarArr[i7], mgf.o(-1, -2));
                    bk9VarArr[i7].setOnClickListener(new b0(jd2Var, bk9VarArr, fxdVar, (byte) 22));
                    i7++;
                    i2 = 2;
                    r11 = 0;
                }
                i01 i01Var = (i01) obj3;
                i01Var.Q = j2;
                jd2Var.showDialog(i01Var);
                return;
            case 16:
                ((jd2) obj2).o0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                ce2 ce2Var = ((de2) obj2).d;
                if (ce2Var != null) {
                    ce2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                ce2 ce2Var2 = ((b71) obj2).d;
                if (ce2Var2 != null) {
                    ce2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((di2) obj2).o0((fxd) obj, view);
                return;
            case 20:
                cj2 cj2Var = (cj2) obj2;
                yx1 yx1Var3 = (yx1) obj;
                if (cj2Var.o1 != null) {
                    cj2Var.o1 = null;
                    cj2Var.dismiss();
                    oj2.e(cj2Var.a).a(yx1Var3.a(), true, false);
                    return;
                }
                cj2Var.dismiss();
                return;
            case 21:
                uk2 uk2Var = (uk2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                u71 u71Var = uk2Var.T1;
                f81 f81Var2 = uk2Var.X1;
                if (!f81Var2.U) {
                    f81Var2.setLoading(true);
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.bot = pq7.v1(uk2Var.a).r1(tL_connectedBot.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = u71Var.b();
                    ConnectionsManager.getInstance(uk2Var.a).sendRequest(tLMethod_account_updateConnectedBot, new eq0(uk2Var, tL_connectedBot, u71Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                mr2 mr2Var = (mr2) obj2;
                Context context2 = (Context) obj;
                tz tzVar = mr2Var.q1;
                switch (tzVar.a) {
                    case 6:
                        z = tzVar.b;
                        break;
                    default:
                        z = tzVar.b;
                        break;
                }
                if (!z) {
                    tz tzVar2 = mr2Var.q1;
                    switch (tzVar2.a) {
                        case 6:
                            view2 = (ft8) tzVar2.d;
                            break;
                        default:
                            view2 = (xub) tzVar2.d;
                            break;
                    }
                    Bitmap L3 = cn.L3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(L3.getWidth(), L3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    tz tzVar3 = mr2Var.q1;
                    switch (tzVar3.a) {
                        case 6:
                            sb6 sb6Var = ((ft8) tzVar3.d).A0;
                            Matrix matrix = sb6Var.getMatrix();
                            canvas.save();
                            canvas.translate(sb6Var.getX(), sb6Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) tzVar3.c;
                            canvas.scale(sb6Var.getWidth() / bitmap.getWidth(), sb6Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(L3, 0.0f, 0.0f, (Paint) null);
                            L3.recycle();
                            br2 br2Var = new br2(mr2Var, context2, createBitmap);
                            tz tzVar4 = mr2Var.q1;
                            switch (tzVar4.a) {
                                case 6:
                                    frameLayout = ((ft8) tzVar4.d).I0;
                                    break;
                                default:
                                    frameLayout = ((xub) tzVar4.d).z0;
                                    break;
                            }
                            frameLayout.addView(br2Var, mgf.c(-1.0f, -1));
                            tz tzVar5 = mr2Var.q1;
                            Objects.requireNonNull(tzVar5);
                            br2Var.setColorListener(new gy(tzVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(m93.f);
                            duration.addUpdateListener(new bm6(br2Var, (byte) 23));
                            duration.start();
                            tz tzVar6 = mr2Var.q1;
                            switch (tzVar6.a) {
                                case 6:
                                    tzVar6.b = true;
                                    break;
                                default:
                                    tzVar6.b = true;
                                    break;
                            }
                            mr2Var.dismiss();
                            return;
                        default:
                            sd8 sd8Var = ((xub) tzVar3.d).s0;
                            Matrix matrix2 = sd8Var.getMatrix();
                            canvas.save();
                            canvas.translate(sd8Var.getX(), sd8Var.getY());
                            canvas.concat(matrix2);
                            sd8Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((rs2) obj2).dismiss();
                return;
            case 24:
                bz2 bz2Var = (bz2) obj2;
                bz2Var.showDialog((i01) el.l(bz2Var.getParentActivity(), xo6.a0(null, null, 2131743122, uwc.l((TLRPC.User) obj)), xo6.M0(2131743123, null), null, new hj2(bz2Var, (byte) 27), null, false, false, bz2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                p13 p13Var = ((l13) obj2).a;
                if (p13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        n13 n13Var = p13Var.l;
                        Object obj4 = p13Var.W;
                        if (obj4 == null) {
                            obj4 = p13Var.Z;
                        }
                        n13Var.z(obj4, p13Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        n13 n13Var2 = p13Var.l;
                        Object obj5 = p13Var.W;
                        if (obj5 == null) {
                            obj5 = p13Var.Z;
                        }
                        n13Var2.z(obj5, p13Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        x57 e0 = x57.e0(p13Var.r);
                        TLRPC.Document document3 = p13Var.W;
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
                        e0.getConnectionsManager().sendRequest(tLMethod_messages_saveGif, new q34(e0, tLMethod_messages_saveGif, (byte) 26));
                        e0.getMessagesStorage().a.b(new z27(e0, document3, (byte) 0));
                        p13Var.l.S();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        x57.e0(p13Var.r).c(p13Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        pq7.v1(p13Var.r).J4("gif", p13Var.W);
                        p13Var.l.S();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = p13Var.W;
                        TLRPC.BotInlineResult botInlineResult = p13Var.Z;
                        Object obj6 = p13Var.b0;
                        n13 n13Var3 = p13Var.l;
                        el.I(p13Var.w, n13Var3.a(), new ov(n13Var3, document4, botInlineResult, obj6, (byte) 7), p13Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        n13 n13Var4 = p13Var.l;
                        Object obj7 = p13Var.W;
                        if (obj7 == null) {
                            obj7 = p13Var.Z;
                        }
                        n13Var4.P(obj7, p13Var.b0);
                    }
                    p13Var.d();
                    return;
                }
                return;
            case 26:
                y63 y63Var = (y63) obj2;
                y63Var.T1 = pq7.v1(y63Var.a).m1(fi7.F1((TLRPC.Peer) obj));
                y63Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                cn.g(((m5c) obj).a.getText().toString());
                if (cn.G3()) {
                    Toast.makeText(context3, xo6.M0(2131743640, null), 0).show();
                    return;
                }
                return;
            case 28:
                ma3 ma3Var = (ma3) obj2;
                String str = (String) obj;
                if (ma3Var.b == null && (view3 = ma3Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        ma3Var.b = (EditText) findFocus;
                    }
                }
                if (ma3Var.b != null) {
                    try {
                        ma3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = ma3Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = ma3Var.b.getText();
                    if (ma3Var.b.getSelectionEnd() == ma3Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + ma3Var.b.getSelectionStart();
                    }
                    if (ma3Var.b.getSelectionStart() != -1 && ma3Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = ma3Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), ma3Var.b.getSelectionEnd(), str));
                        EditText editText3 = ma3Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        ma3Var.b.setText(str);
                        EditText editText4 = ma3Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = ma3Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                bl3 bl3Var = (bl3) obj2;
                al3 al3Var = (al3) obj;
                bl3Var.O0();
                al3Var.f = !al3Var.f;
                al3Var.j.R1.O(true);
                bl3Var.z0();
                return;
        }
    }

    public ve1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
