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
public final class cd1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cd1(f43 f43Var, Context context, qtb qtbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = qtbVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        ig9 U;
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
                ed1 ed1Var = (ed1) obj2;
                z zVar = (z) obj;
                wz5 wz5Var = ed1Var.X0;
                if (wz5Var != null && wz5Var.G()) {
                    ed1Var.X0.v();
                    ed1Var.X0 = null;
                    return;
                }
                ed1Var.d1.f(true);
                wz5 I = wz5.I(zVar, new g83(), ed1Var.V0);
                ed1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, bm.M(200.0f), kh6.M0(2131743721, null));
                ed1Var.X0.k();
                for (int i3 : ed1Var.c1) {
                    if (i3 == 0) {
                        G = kh6.M0(2131743722, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = kh6.M0(2131743720, null);
                    } else {
                        G = kh6.G(i3, "Seconds", new Object[0]);
                    }
                    ed1Var.X0.b(0, G, new be(ed1Var, i3, (byte) 11), false);
                    if (ed1Var.b1 == i3) {
                        ed1Var.X0.O();
                    }
                }
                ed1Var.X0.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((vy0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.a3(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                e10 e10Var = (e10) obj2;
                Runnable runnable = (Runnable) obj;
                gua guaVar = (gua) e10Var.d;
                if (guaVar.I) {
                    e10Var.w = runnable;
                    guaVar.a(true);
                    return;
                }
                return;
            case 3:
                vk1 vk1Var = (vk1) obj2;
                hab habVar = (hab) obj;
                l61 l61Var = vk1Var.A0;
                if (view.isEnabled() && !l61Var.R) {
                    kk1 kk1Var = vk1Var.G0;
                    if (kk1Var == null || !kk1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = bk1Var;
                        l61Var.setLoading(true);
                        twoStepVerificationActivity.x0(new ck1(vk1Var, habVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                v11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((kw1) obj2).K9((String) obj);
                return;
            case 6:
                ((kw1) obj2).L9((wz5) obj);
                return;
            case 7:
                ri2 ri2Var = (ri2) obj2;
                boolean z3 = !ri2Var.b();
                ri2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                kw1 kw1Var = (kw1) obj2;
                dy6 mediaDataController = kw1Var.getMediaDataController();
                TLRPC.Document F0 = ((pa7) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > xi7.s1(mediaDataController.currentAccount).n4.c1.f()) {
                            dv7.e().k(298, 4, kh6.a0("TooLargeError", null, 2131743629, new Object[0]), kh6.a0("ErrorRingtoneSizeTooBig", null, 2131751060, Integer.valueOf(xi7.s1(njc.t0).n4.c1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < F0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > xi7.s1(mediaDataController.currentAccount).n4.d1.f()) {
                                    dv7.e().k(298, 4, kh6.a0("TooLongError", null, 2131743628, new Object[0]), kh6.a0("ErrorRingtoneDurationTooLong", null, 2131751062, Integer.valueOf(xi7.s1(njc.t0).n4.d1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new zy3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    kw1Var.i6();
                    UndoView undoView = kw1Var.N3;
                    if (undoView != null) {
                        long j = kw1Var.l6;
                        int i5 = UndoView.j0;
                        undoView.j(83, j, new fy(kw1Var, (byte) 1));
                    }
                }
                kw1Var.M5(true);
                return;
            case 9:
                ((kw1) obj2).Q8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i6 = ChatActivityEnterView.W7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (iwb) obj, chatActivityEnterView.getContext());
                String M0 = kh6.M0(2131754021, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131754022, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new px1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((l62) obj2).k0((iwb) obj);
                return;
            case 12:
                x82 x82Var = (x82) ((a40) obj2).e;
                dxb dxbVar = x82Var.L;
                View G3 = dxbVar.G((v82) obj);
                if (G3 == null) {
                    U = null;
                } else {
                    U = dxbVar.U(G3);
                }
                if (U != null && (b = U.b() - x82Var.F0) >= 0 && b < x82Var.W.length) {
                    x82Var.s0(b);
                    return;
                }
                return;
            case 13:
                ca2 ca2Var = (ca2) obj2;
                iwb iwbVar = (iwb) obj;
                kw1 kw1Var2 = ca2Var.H;
                if (ca2Var.U) {
                    kw1Var2.showDialog(dk.S(ca2Var.getContext(), kw1Var2.h, iwbVar).a);
                    return;
                }
                y92 y92Var = ca2Var.e;
                if (kw1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = kw1Var2.e;
                    if (chat != null && !we2.y(13, chat)) {
                        if (ca2Var.a.f && kw1Var2.getParentActivity() != null && kw1Var2.fragmentView != null && kw1Var2.s8 != null) {
                            if (kw1Var2.D2 == null) {
                                yl5 x4 = kw1Var2.x4(310.0f, 1, -1, false);
                                kw1Var2.D2 = x4;
                                x4.d = 4000L;
                            }
                            int i7 = kw1Var2.s8.ttl_period;
                            if (i7 > 86400) {
                                G2 = kh6.G(i7 / 86400, "Days", new Object[0]);
                            } else if (i7 >= 3600) {
                                G2 = kh6.G(i7 / 3600, "Hours", new Object[0]);
                            } else if (i7 >= 60) {
                                G2 = kh6.G(i7 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = kh6.G(i7, "Seconds", new Object[0]);
                            }
                            kw1Var2.D2.u(kh6.a0("AutoDeleteSetInfo", null, 2131753829, G2));
                            kw1Var2.D2.y(kw1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = kw1Var2.s8;
                    TLRPC.UserFull userFull = kw1Var2.t8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    i80 i80Var = new i80(ca2Var.getContext(), null, new z92(ca2Var, r4), true, 0, ca2Var.e0);
                    i80Var.u(i);
                    aa2 aa2Var = new aa2(ca2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b);
                    o8[] o8VarArr = {aa2Var};
                    aa2Var.e = true;
                    aa2Var.c = (short) 220;
                    aa2Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b).measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(y92Var, 0, (int) (ca2Var.getX() + y92Var.getX()), (int) y92Var.getY());
                    kw1Var2.y6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                fa2 fa2Var = ((ga2) obj2).w;
                if (fa2Var != null) {
                    ip0 ip0Var = ((ap0) fa2Var).a;
                    ip0Var.T1.remove(chat2);
                    ip0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                eb2 eb2Var = (eb2) obj2;
                Context context = (Context) obj;
                oo6 oo6Var = new oo6(context, null);
                ((vy0) oo6Var.a).t0 = false;
                LinearLayout j2 = op9.j(context, 1);
                zk5 zk5Var = new zk5(context, nwb.n5, 23, 15, false, null);
                zk5Var.setHeight(47);
                zk5Var.setText(kh6.M0(2131752191, "ChatHistory"));
                j2.addView(zk5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, k1f.o(-1, -2));
                oa9[] oa9VarArr = new oa9[2];
                int i8 = 0;
                while (i8 < i2) {
                    oa9 oa9Var = new oa9(context, true);
                    oa9VarArr[i8] = oa9Var;
                    oa9Var.setTag(Integer.valueOf(i8));
                    lxb.R(oa9VarArr[i8], nwb.M0(false), r11, lxb.M(nwb.i6), r11);
                    if (i8 == 0) {
                        oa9VarArr[i8].b(kh6.M0(2131752186, "ChatHistoryVisible"), kh6.M0(2131752185, "ChatHistoryVisibleInfo"), true, !eb2Var.K0);
                    } else if (we2.T(eb2Var.x0)) {
                        oa9VarArr[i8].b(kh6.M0(2131752190, "ChatHistoryHidden"), kh6.M0(2131752189, "ChatHistoryHiddenInfo"), false, eb2Var.K0);
                    } else {
                        oa9VarArr[i8].b(kh6.M0(2131752190, "ChatHistoryHidden"), kh6.M0(2131752188, "ChatHistoryHiddenInfo2"), false, eb2Var.K0);
                    }
                    linearLayout.addView(oa9VarArr[i8], k1f.o(-1, -2));
                    oa9VarArr[i8].setOnClickListener(new c0(eb2Var, oa9VarArr, oo6Var, (byte) 22));
                    i8++;
                    i2 = 2;
                    r11 = 0;
                }
                vy0 vy0Var = (vy0) oo6Var.a;
                vy0Var.N = j2;
                eb2Var.showDialog(vy0Var);
                return;
            case 16:
                ((eb2) obj2).h0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                wb2 wb2Var = ((xb2) obj2).d;
                if (wb2Var != null) {
                    wb2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                wb2 wb2Var2 = ((k51) obj2).d;
                if (wb2Var2 != null) {
                    wb2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((pf2) obj2).h0((oo6) obj, view);
                return;
            case 20:
                ng2 ng2Var = (ng2) obj2;
                kw1 kw1Var3 = (kw1) obj;
                if (ng2Var.l1 != null) {
                    ng2Var.l1 = null;
                    ng2Var.dismiss();
                    zg2.e(ng2Var.a).a(kw1Var3.a(), true, false);
                    return;
                }
                ng2Var.dismiss();
                return;
            case 21:
                ci2 ci2Var = (ci2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                d61 d61Var = ci2Var.Q1;
                l61 l61Var2 = ci2Var.U1;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = xi7.s1(ci2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = d61Var.b();
                    ConnectionsManager.getInstance(ci2Var.a).sendRequest(updateconnectedbot, new no0(ci2Var, tL_connectedBot, d61Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                to2 to2Var = (to2) obj2;
                Context context2 = (Context) obj;
                oy oyVar = to2Var.n1;
                switch (oyVar.a) {
                    case 6:
                        z = oyVar.b;
                        break;
                    default:
                        z = oyVar.b;
                        break;
                }
                if (!z) {
                    oy oyVar2 = to2Var.n1;
                    switch (oyVar2.a) {
                        case 6:
                            view2 = (ek8) oyVar2.d;
                            break;
                        default:
                            view2 = (kjb) oyVar2.d;
                            break;
                    }
                    Bitmap K3 = bm.K3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(K3.getWidth(), K3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    oy oyVar3 = to2Var.n1;
                    switch (oyVar3.a) {
                        case 6:
                            g46 g46Var = ((ek8) oyVar3.d).w0;
                            Matrix matrix = g46Var.getMatrix();
                            canvas.save();
                            canvas.translate(g46Var.getX(), g46Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) oyVar3.c;
                            canvas.scale(g46Var.getWidth() / bitmap.getWidth(), g46Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(K3, 0.0f, 0.0f, (Paint) null);
                            K3.recycle();
                            io2 io2Var = new io2(to2Var, context2, createBitmap);
                            oy oyVar4 = to2Var.n1;
                            switch (oyVar4.a) {
                                case 6:
                                    frameLayout = ((ek8) oyVar4.d).E0;
                                    break;
                                default:
                                    frameLayout = ((kjb) oyVar4.d).v0;
                                    break;
                            }
                            frameLayout.addView(io2Var, k1f.c(-1.0f, -1));
                            oy oyVar5 = to2Var.n1;
                            Objects.requireNonNull(oyVar5);
                            io2Var.setColorListener(new dx(oyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(t63.f);
                            duration.addUpdateListener(new oe6(io2Var, (byte) 22));
                            duration.start();
                            oy oyVar6 = to2Var.n1;
                            switch (oyVar6.a) {
                                case 6:
                                    oyVar6.b = true;
                                    break;
                                default:
                                    oyVar6.b = true;
                                    break;
                            }
                            to2Var.dismiss();
                            return;
                        default:
                            r48 r48Var = ((kjb) oyVar3.d).o0;
                            Matrix matrix2 = r48Var.getMatrix();
                            canvas.save();
                            canvas.translate(r48Var.getX(), r48Var.getY());
                            canvas.concat(matrix2);
                            r48Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((yp2) obj2).dismiss();
                return;
            case 24:
                iw2 iw2Var = (iw2) obj2;
                iw2Var.showDialog((vy0) dk.l(iw2Var.getParentActivity(), kh6.a0(null, null, 2131743264, bkc.l((TLRPC.User) obj)), kh6.M0(2131743265, null), null, new sg2(iw2Var, (byte) 27), null, false, false, iw2Var.r).a);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                yy2 yy2Var = ((uy2) obj2).a;
                if (yy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        wy2 wy2Var = yy2Var.l;
                        Object obj3 = yy2Var.W;
                        if (obj3 == null) {
                            obj3 = yy2Var.Z;
                        }
                        wy2Var.u(obj3, yy2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        wy2 wy2Var2 = yy2Var.l;
                        Object obj4 = yy2Var.W;
                        if (obj4 == null) {
                            obj4 = yy2Var.Z;
                        }
                        wy2Var2.u(obj4, yy2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        dy6 d0 = dy6.d0(yy2Var.r);
                        TLRPC.Document document3 = yy2Var.W;
                        int size = d0.j0.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size) {
                                if (((TLRPC.Document) d0.j0.get(i9)).id == document3.id) {
                                    d0.j0.remove(i9);
                                } else {
                                    i9++;
                                }
                            }
                        }
                        TLRPC.TL_messages_saveGif tL_messages_saveGif = new TLRPC.TL_messages_saveGif();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_messages_saveGif.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tL_messages_saveGif.unsave = true;
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new zy3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.b(new fv6(d0, document3, (byte) 0));
                        yy2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        dy6.d0(yy2Var.r).c(yy2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        xi7.s1(yy2Var.r).F4("gif", yy2Var.W);
                        yy2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = yy2Var.W;
                        TLRPC.BotInlineResult botInlineResult = yy2Var.Z;
                        Object obj5 = yy2Var.b0;
                        wy2 wy2Var3 = yy2Var.l;
                        dk.I(yy2Var.w, wy2Var3.a(), new lu(wy2Var3, document4, botInlineResult, obj5, (byte) 7), yy2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        wy2 wy2Var4 = yy2Var.l;
                        Object obj6 = yy2Var.W;
                        if (obj6 == null) {
                            obj6 = yy2Var.Z;
                        }
                        wy2Var4.K(obj6, yy2Var.b0);
                    }
                    yy2Var.d();
                    return;
                }
                return;
            case 26:
                g43 g43Var = (g43) obj2;
                g43Var.Q1 = xi7.s1(g43Var.a).j1(pa7.C1((TLRPC.Peer) obj));
                g43Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                bm.g(((qtb) obj).a.getText().toString());
                if (bm.F3()) {
                    Toast.makeText(context3, kh6.M0(2131743780, null), 0).show();
                    return;
                }
                return;
            case 28:
                t73 t73Var = (t73) obj2;
                String str = (String) obj;
                if (t73Var.b == null && (view3 = t73Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        t73Var.b = (EditText) findFocus;
                    }
                }
                if (t73Var.b != null) {
                    try {
                        t73Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = t73Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = t73Var.b.getText();
                    if (t73Var.b.getSelectionEnd() == t73Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + t73Var.b.getSelectionStart();
                    }
                    if (t73Var.b.getSelectionStart() != -1 && t73Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = t73Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), t73Var.b.getSelectionEnd(), str));
                        EditText editText3 = t73Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        t73Var.b.setText(str);
                        EditText editText4 = t73Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = t73Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                wg3 wg3Var = (wg3) obj2;
                vg3 vg3Var = (vg3) obj;
                wg3Var.N0();
                vg3Var.f = !vg3Var.f;
                vg3Var.j.O1.O(true);
                wg3Var.y0();
                return;
        }
    }

    public cd1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
