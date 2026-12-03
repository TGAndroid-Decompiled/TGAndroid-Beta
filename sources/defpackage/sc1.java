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
public final class sc1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public sc1(v33 v33Var, Context context, arb arbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = arbVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        int b;
        int i;
        String G2;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        int length;
        View view3;
        byte b2 = this.a;
        pd9 pd9Var = null;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                uc1 uc1Var = (uc1) obj2;
                z zVar = (z) obj;
                dy5 dy5Var = uc1Var.X0;
                if (dy5Var != null && dy5Var.G()) {
                    uc1Var.X0.v();
                    uc1Var.X0 = null;
                    return;
                }
                uc1Var.d1.f(true);
                dy5 I = dy5.I(zVar, new x73(), uc1Var.V0);
                uc1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, pl.M(200.0f), qf6.M0(2131743772, null));
                uc1Var.X0.k();
                for (int i2 : uc1Var.c1) {
                    if (i2 == 0) {
                        G = qf6.M0(2131743773, null);
                    } else if (i2 == Integer.MAX_VALUE) {
                        G = qf6.M0(2131743771, null);
                    } else {
                        G = qf6.G(i2, "Seconds", new Object[0]);
                    }
                    uc1Var.X0.b(0, G, new he(uc1Var, i2, (byte) 10), false);
                    if (uc1Var.b1 == i2) {
                        uc1Var.X0.O();
                    }
                }
                uc1Var.X0.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((ly0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                u00 u00Var = (u00) obj2;
                Runnable runnable = (Runnable) obj;
                kra kraVar = (kra) u00Var.d;
                if (kraVar.I) {
                    u00Var.w = runnable;
                    kraVar.a(true);
                    return;
                }
                return;
            case 3:
                kk1 kk1Var = (kk1) obj2;
                p7b p7bVar = (p7b) obj;
                b61 b61Var = kk1Var.A0;
                if (view.isEnabled() && !b61Var.R) {
                    zj1 zj1Var = kk1Var.G0;
                    if (zj1Var == null || !zj1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        rj1 rj1Var = new rj1(kk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = rj1Var;
                        b61Var.setLoading(true);
                        twoStepVerificationActivity.x0(new sj1(kk1Var, p7bVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                l11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((cw1) obj2).K9((String) obj);
                return;
            case 6:
                ((cw1) obj2).L9((dy5) obj);
                return;
            case 7:
                ji2 ji2Var = (ji2) obj2;
                boolean z3 = !ji2Var.b();
                ji2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                cw1 cw1Var = (cw1) obj2;
                iw6 mediaDataController = cw1Var.getMediaDataController();
                TLRPC.Document F0 = ((u87) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > ah7.s1(mediaDataController.currentAccount).n4.b1.f()) {
                            es7.e().k(296, 4, qf6.a0("TooLargeError", null, 2131743680, new Object[0]), qf6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ah7.s1(ygc.t0).n4.b1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > ah7.s1(mediaDataController.currentAccount).n4.c1.f()) {
                                    es7.e().k(296, 4, qf6.a0("TooLongError", null, 2131743679, new Object[0]), qf6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ah7.s1(ygc.t0).n4.c1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new qy3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    cw1Var.i6();
                    UndoView undoView = cw1Var.N3;
                    if (undoView != null) {
                        long j = cw1Var.l6;
                        int i4 = UndoView.j0;
                        undoView.j(83, j, new ux(cw1Var, (byte) 1));
                    }
                }
                cw1Var.M5(true);
                return;
            case 9:
                ((cw1) obj2).Q8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.Y7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (stb) obj, chatActivityEnterView.getContext());
                String M0 = qf6.M0(2131754021, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131754022, null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131751555, null), new hx1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((d62) obj2).k0((stb) obj);
                return;
            case 12:
                p82 p82Var = (p82) ((q30) obj2).e;
                mub mubVar = p82Var.L;
                View G3 = mubVar.G((n82) obj);
                if (G3 != null) {
                    pd9Var = mubVar.U(G3);
                }
                if (pd9Var != null && (b = pd9Var.b() - p82Var.F0) >= 0 && b < p82Var.W.length) {
                    p82Var.s0(b);
                    return;
                }
                return;
            case 13:
                u92 u92Var = (u92) obj2;
                stb stbVar = (stb) obj;
                cw1 cw1Var2 = u92Var.H;
                if (u92Var.U) {
                    cw1Var2.showDialog(rj.S(u92Var.getContext(), cw1Var2.h, stbVar).a);
                    return;
                }
                q92 q92Var = u92Var.e;
                if (cw1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = cw1Var2.e;
                    if (chat != null && !oe2.y(13, chat)) {
                        if (u92Var.a.f && cw1Var2.getParentActivity() != null && cw1Var2.fragmentView != null && cw1Var2.s8 != null) {
                            if (cw1Var2.D2 == null) {
                                gk5 x4 = cw1Var2.x4(310.0f, 1, -1, false);
                                cw1Var2.D2 = x4;
                                x4.d = 4000L;
                            }
                            int i6 = cw1Var2.s8.ttl_period;
                            if (i6 > 86400) {
                                G2 = qf6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = qf6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = qf6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = qf6.G(i6, "Seconds", new Object[0]);
                            }
                            cw1Var2.D2.u(qf6.a0("AutoDeleteSetInfo", null, 2131753829, G2));
                            cw1Var2.D2.y(cw1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = cw1Var2.s8;
                    TLRPC.UserFull userFull = cw1Var2.t8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    y70 y70Var = new y70(u92Var.getContext(), null, new r92(u92Var, r4), true, 0, u92Var.e0);
                    y70Var.u(i);
                    s92 s92Var = new s92(u92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b);
                    m8[] m8VarArr = {s92Var};
                    s92Var.e = true;
                    s92Var.c = (short) 220;
                    s92Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(2131755192);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b).measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(q92Var, 0, (int) (u92Var.getX() + q92Var.getX()), (int) q92Var.getY());
                    cw1Var2.y6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                x92 x92Var = ((y92) obj2).w;
                if (x92Var != null) {
                    yo0 yo0Var = ((qo0) x92Var).a;
                    yo0Var.T1.remove(chat2);
                    yo0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                va2 va2Var = (va2) obj2;
                Context context = (Context) obj;
                rfd rfdVar = new rfd(context, null);
                ((ly0) rfdVar.a).t0 = false;
                LinearLayout i7 = ep9.i(context, 1);
                hj5 hj5Var = new hj5(context, wtb.n5, 23, 15, false, null);
                hj5Var.setHeight(47);
                hj5Var.setText(qf6.M0(2131752190, "ChatHistory"));
                i7.addView(hj5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                i7.addView(linearLayout, sye.o(-1, -2));
                r79[] r79VarArr = new r79[2];
                int i8 = 0;
                for (int i9 = 2; i8 < i9; i9 = 2) {
                    r79 r79Var = new r79(context, true);
                    r79VarArr[i8] = r79Var;
                    r79Var.setTag(Integer.valueOf(i8));
                    uub.R(r79VarArr[i8], wtb.L0(false), null, uub.M(wtb.i6), null);
                    if (i8 == 0) {
                        r79VarArr[i8].b(qf6.M0(2131752185, "ChatHistoryVisible"), qf6.M0(2131752184, "ChatHistoryVisibleInfo"), true, !va2Var.K0);
                    } else if (oe2.T(va2Var.x0)) {
                        r79VarArr[i8].b(qf6.M0(2131752189, "ChatHistoryHidden"), qf6.M0(2131752188, "ChatHistoryHiddenInfo"), false, va2Var.K0);
                    } else {
                        r79VarArr[i8].b(qf6.M0(2131752189, "ChatHistoryHidden"), qf6.M0(2131752187, "ChatHistoryHiddenInfo2"), false, va2Var.K0);
                    }
                    linearLayout.addView(r79VarArr[i8], sye.o(-1, -2));
                    r79VarArr[i8].setOnClickListener(new c0(va2Var, r79VarArr, rfdVar, (byte) 22));
                    i8++;
                }
                ly0 ly0Var = (ly0) rfdVar.a;
                ly0Var.N = i7;
                va2Var.showDialog(ly0Var);
                return;
            case 16:
                ((va2) obj2).h0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                nb2 nb2Var = ((ob2) obj2).d;
                if (nb2Var != null) {
                    nb2Var.b(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                nb2 nb2Var2 = ((a51) obj2).d;
                if (nb2Var2 != null) {
                    nb2Var2.b(document2);
                    return;
                }
                return;
            case 19:
                ((hf2) obj2).h0((rfd) obj, view);
                return;
            case 20:
                fg2 fg2Var = (fg2) obj2;
                cw1 cw1Var3 = (cw1) obj;
                if (fg2Var.l1 != null) {
                    fg2Var.l1 = null;
                    fg2Var.dismiss();
                    rg2.e(fg2Var.a).a(cw1Var3.a(), true, false);
                    return;
                }
                fg2Var.dismiss();
                return;
            case 21:
                uh2 uh2Var = (uh2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                t51 t51Var = uh2Var.Q1;
                b61 b61Var2 = uh2Var.U1;
                if (!b61Var2.R) {
                    b61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = ah7.s1(uh2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = t51Var.b();
                    ConnectionsManager.getInstance(uh2Var.a).sendRequest(updateconnectedbot, new do0(uh2Var, tL_connectedBot, t51Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                ko2 ko2Var = (ko2) obj2;
                Context context2 = (Context) obj;
                ey eyVar = ko2Var.n1;
                switch (eyVar.a) {
                    case 6:
                        z = eyVar.b;
                        break;
                    default:
                        z = eyVar.b;
                        break;
                }
                if (!z) {
                    ey eyVar2 = ko2Var.n1;
                    switch (eyVar2.a) {
                        case 6:
                            view2 = (kh8) eyVar2.d;
                            break;
                        default:
                            view2 = (sgb) eyVar2.d;
                            break;
                    }
                    Bitmap J3 = pl.J3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(J3.getWidth(), J3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    ey eyVar3 = ko2Var.n1;
                    switch (eyVar3.a) {
                        case 6:
                            n26 n26Var = ((kh8) eyVar3.d).Q0;
                            Matrix matrix = n26Var.getMatrix();
                            canvas.save();
                            canvas.translate(n26Var.getX(), n26Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) eyVar3.c;
                            canvas.scale(n26Var.getWidth() / bitmap.getWidth(), n26Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(J3, 0.0f, 0.0f, (Paint) null);
                            J3.recycle();
                            ao2 ao2Var = new ao2(ko2Var, context2, createBitmap);
                            ey eyVar4 = ko2Var.n1;
                            switch (eyVar4.a) {
                                case 6:
                                    frameLayout = ((kh8) eyVar4.d).Y0;
                                    break;
                                default:
                                    frameLayout = ((sgb) eyVar4.d).P0;
                                    break;
                            }
                            frameLayout.addView(ao2Var, sye.c(-1.0f, -1));
                            ey eyVar5 = ko2Var.n1;
                            Objects.requireNonNull(eyVar5);
                            ao2Var.setColorListener(new tw(eyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(k63.f);
                            duration.addUpdateListener(new mt7(ao2Var, (byte) 14));
                            duration.start();
                            ey eyVar6 = ko2Var.n1;
                            switch (eyVar6.a) {
                                case 6:
                                    eyVar6.b = true;
                                    break;
                                default:
                                    eyVar6.b = true;
                                    break;
                            }
                            ko2Var.dismiss();
                            return;
                        default:
                            w18 w18Var = ((sgb) eyVar3.d).I0;
                            Matrix matrix2 = w18Var.getMatrix();
                            canvas.save();
                            canvas.translate(w18Var.getX(), w18Var.getY());
                            canvas.concat(matrix2);
                            w18Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((pp2) obj2).dismiss();
                return;
            case 24:
                zv2 zv2Var = (zv2) obj2;
                zv2Var.showDialog((ly0) rj.l(zv2Var.getParentActivity(), qf6.a0(null, null, 2131743315, mhc.l((TLRPC.User) obj)), qf6.M0(2131743316, null), null, new kg2(zv2Var, (byte) 27), null, false, false, zv2Var.r).a);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                py2 py2Var = ((ly2) obj2).a;
                if (py2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        ny2 ny2Var = py2Var.l;
                        Object obj3 = py2Var.W;
                        if (obj3 == null) {
                            obj3 = py2Var.Z;
                        }
                        ny2Var.u(obj3, py2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        ny2 ny2Var2 = py2Var.l;
                        Object obj4 = py2Var.W;
                        if (obj4 == null) {
                            obj4 = py2Var.Z;
                        }
                        ny2Var2.u(obj4, py2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        iw6 d0 = iw6.d0(py2Var.r);
                        TLRPC.Document document3 = py2Var.W;
                        int size = d0.j0.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                if (((TLRPC.Document) d0.j0.get(i10)).id == document3.id) {
                                    d0.j0.remove(i10);
                                } else {
                                    i10++;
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
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new qy3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.b(new kt6(d0, document3, (byte) 0));
                        py2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        iw6.d0(py2Var.r).c(py2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        ah7.s1(py2Var.r).F4("gif", py2Var.W);
                        py2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = py2Var.W;
                        TLRPC.BotInlineResult botInlineResult = py2Var.Z;
                        Object obj5 = py2Var.b0;
                        ny2 ny2Var3 = py2Var.l;
                        rj.I(py2Var.w, ny2Var3.a(), new bu(ny2Var3, document4, botInlineResult, obj5, (byte) 7), py2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        ny2 ny2Var4 = py2Var.l;
                        Object obj6 = py2Var.W;
                        if (obj6 == null) {
                            obj6 = py2Var.Z;
                        }
                        ny2Var4.L(obj6, py2Var.b0);
                    }
                    py2Var.d();
                    return;
                }
                return;
            case 26:
                w33 w33Var = (w33) obj2;
                w33Var.Q1 = ah7.s1(w33Var.a).j1(u87.C1((TLRPC.Peer) obj));
                w33Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                pl.g(((arb) obj).a.getText().toString());
                if (pl.E3()) {
                    Toast.makeText(context3, qf6.M0(2131743831, null), 0).show();
                    return;
                }
                return;
            case 28:
                k73 k73Var = (k73) obj2;
                String str = (String) obj;
                if (k73Var.b == null && (view3 = k73Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        k73Var.b = (EditText) findFocus;
                    }
                }
                if (k73Var.b != null) {
                    try {
                        k73Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = k73Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = k73Var.b.getText();
                    if (k73Var.b.getSelectionEnd() == k73Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + k73Var.b.getSelectionStart();
                    }
                    if (k73Var.b.getSelectionStart() != -1 && k73Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = k73Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), k73Var.b.getSelectionEnd(), str));
                        EditText editText3 = k73Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        k73Var.b.setText(str);
                        EditText editText4 = k73Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = k73Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                mg3 mg3Var = (mg3) obj2;
                lg3 lg3Var = (lg3) obj;
                mg3Var.N0();
                lg3Var.f = !lg3Var.f;
                lg3Var.j.O1.O(true);
                mg3Var.y0();
                return;
        }
    }

    public sc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
