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
public final class rc1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public rc1(u33 u33Var, Context context, arb arbVar) {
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
                tc1 tc1Var = (tc1) obj2;
                z zVar = (z) obj;
                cy5 cy5Var = tc1Var.X0;
                if (cy5Var != null && cy5Var.G()) {
                    tc1Var.X0.v();
                    tc1Var.X0 = null;
                    return;
                }
                tc1Var.d1.f(true);
                cy5 I = cy5.I(zVar, new w73(), tc1Var.V0);
                tc1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, ol.M(200.0f), pf6.M0(2131743774, null));
                tc1Var.X0.k();
                for (int i2 : tc1Var.c1) {
                    if (i2 == 0) {
                        G = pf6.M0(2131743775, null);
                    } else if (i2 == Integer.MAX_VALUE) {
                        G = pf6.M0(2131743773, null);
                    } else {
                        G = pf6.G(i2, "Seconds", new Object[0]);
                    }
                    tc1Var.X0.b(0, G, new ge(tc1Var, i2, (byte) 10), false);
                    if (tc1Var.b1 == i2) {
                        tc1Var.X0.O();
                    }
                }
                tc1Var.X0.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((ky0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                t00 t00Var = (t00) obj2;
                Runnable runnable = (Runnable) obj;
                kra kraVar = (kra) t00Var.d;
                if (kraVar.I) {
                    t00Var.w = runnable;
                    kraVar.a(true);
                    return;
                }
                return;
            case 3:
                jk1 jk1Var = (jk1) obj2;
                p7b p7bVar = (p7b) obj;
                a61 a61Var = jk1Var.A0;
                if (view.isEnabled() && !a61Var.R) {
                    yj1 yj1Var = jk1Var.G0;
                    if (yj1Var == null || !yj1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = qj1Var;
                        a61Var.setLoading(true);
                        twoStepVerificationActivity.x0(new rj1(jk1Var, p7bVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                k11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((bw1) obj2).K9((String) obj);
                return;
            case 6:
                ((bw1) obj2).L9((cy5) obj);
                return;
            case 7:
                ii2 ii2Var = (ii2) obj2;
                boolean z3 = !ii2Var.b();
                ii2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                bw1 bw1Var = (bw1) obj2;
                hw6 mediaDataController = bw1Var.getMediaDataController();
                TLRPC.Document F0 = ((t87) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > zg7.s1(mediaDataController.currentAccount).l4.a1.f()) {
                            es7.e().k(296, 4, pf6.a0("TooLargeError", null, 2131743682, new Object[0]), pf6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(zg7.s1(ygc.t0).l4.a1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > zg7.s1(mediaDataController.currentAccount).l4.b1.f()) {
                                    es7.e().k(296, 4, pf6.a0("TooLongError", null, 2131743681, new Object[0]), pf6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(zg7.s1(ygc.t0).l4.b1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new py3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    bw1Var.i6();
                    UndoView undoView = bw1Var.N3;
                    if (undoView != null) {
                        long j = bw1Var.l6;
                        int i4 = UndoView.j0;
                        undoView.j(83, j, new tx(bw1Var, (byte) 1));
                    }
                }
                bw1Var.M5(true);
                return;
            case 9:
                ((bw1) obj2).Q8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.Y7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (stb) obj, chatActivityEnterView.getContext());
                String M0 = pf6.M0(2131754021, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131754022, null);
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.j(pf6.M0(2131751555, null), new gx1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((c62) obj2).k0((stb) obj);
                return;
            case 12:
                o82 o82Var = (o82) ((p30) obj2).e;
                nub nubVar = o82Var.L;
                View G3 = nubVar.G((m82) obj);
                if (G3 != null) {
                    pd9Var = nubVar.U(G3);
                }
                if (pd9Var != null && (b = pd9Var.b() - o82Var.F0) >= 0 && b < o82Var.W.length) {
                    o82Var.s0(b);
                    return;
                }
                return;
            case 13:
                t92 t92Var = (t92) obj2;
                stb stbVar = (stb) obj;
                bw1 bw1Var2 = t92Var.H;
                if (t92Var.U) {
                    bw1Var2.showDialog(qj.S(t92Var.getContext(), bw1Var2.h, stbVar).a);
                    return;
                }
                p92 p92Var = t92Var.e;
                if (bw1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = bw1Var2.e;
                    if (chat != null && !ne2.y(13, chat)) {
                        if (t92Var.a.f && bw1Var2.getParentActivity() != null && bw1Var2.fragmentView != null && bw1Var2.s8 != null) {
                            if (bw1Var2.D2 == null) {
                                fk5 x4 = bw1Var2.x4(310.0f, 1, -1, false);
                                bw1Var2.D2 = x4;
                                x4.d = 4000L;
                            }
                            int i6 = bw1Var2.s8.ttl_period;
                            if (i6 > 86400) {
                                G2 = pf6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = pf6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = pf6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = pf6.G(i6, "Seconds", new Object[0]);
                            }
                            bw1Var2.D2.u(pf6.a0("AutoDeleteSetInfo", null, 2131753829, G2));
                            bw1Var2.D2.y(bw1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = bw1Var2.s8;
                    TLRPC.UserFull userFull = bw1Var2.t8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    x70 x70Var = new x70(t92Var.getContext(), null, new q92(t92Var, r4), true, 0, t92Var.e0);
                    x70Var.u(i);
                    r92 r92Var = new r92(t92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b);
                    m8[] m8VarArr = {r92Var};
                    r92Var.e = true;
                    r92Var.c = (short) 220;
                    r92Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(2131755192);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) x70Var.b).measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(p92Var, 0, (int) (t92Var.getX() + p92Var.getX()), (int) p92Var.getY());
                    bw1Var2.y6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                w92 w92Var = ((x92) obj2).w;
                if (w92Var != null) {
                    xo0 xo0Var = ((po0) w92Var).a;
                    xo0Var.T1.remove(chat2);
                    xo0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                ua2 ua2Var = (ua2) obj2;
                Context context = (Context) obj;
                sfd sfdVar = new sfd(context, null);
                ((ky0) sfdVar.a).t0 = false;
                LinearLayout j2 = dn9.j(context, 1);
                gj5 gj5Var = new gj5(context, xtb.n5, 23, 15, false, null);
                gj5Var.setHeight(47);
                gj5Var.setText(pf6.M0(2131752190, "ChatHistory"));
                j2.addView(gj5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, tye.o(-1, -2));
                r79[] r79VarArr = new r79[2];
                int i7 = 0;
                for (int i8 = 2; i7 < i8; i8 = 2) {
                    r79 r79Var = new r79(context, true);
                    r79VarArr[i7] = r79Var;
                    r79Var.setTag(Integer.valueOf(i7));
                    vub.R(r79VarArr[i7], xtb.L0(false), null, vub.M(xtb.i6), null);
                    if (i7 == 0) {
                        r79VarArr[i7].b(pf6.M0(2131752185, "ChatHistoryVisible"), pf6.M0(2131752184, "ChatHistoryVisibleInfo"), true, !ua2Var.K0);
                    } else if (ne2.T(ua2Var.x0)) {
                        r79VarArr[i7].b(pf6.M0(2131752189, "ChatHistoryHidden"), pf6.M0(2131752188, "ChatHistoryHiddenInfo"), false, ua2Var.K0);
                    } else {
                        r79VarArr[i7].b(pf6.M0(2131752189, "ChatHistoryHidden"), pf6.M0(2131752187, "ChatHistoryHiddenInfo2"), false, ua2Var.K0);
                    }
                    linearLayout.addView(r79VarArr[i7], tye.o(-1, -2));
                    r79VarArr[i7].setOnClickListener(new c0(ua2Var, r79VarArr, sfdVar, (byte) 22));
                    i7++;
                }
                ky0 ky0Var = (ky0) sfdVar.a;
                ky0Var.N = j2;
                ua2Var.showDialog(ky0Var);
                return;
            case 16:
                ((ua2) obj2).h0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                mb2 mb2Var = ((nb2) obj2).d;
                if (mb2Var != null) {
                    mb2Var.b(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                mb2 mb2Var2 = ((z41) obj2).d;
                if (mb2Var2 != null) {
                    mb2Var2.b(document2);
                    return;
                }
                return;
            case 19:
                ((gf2) obj2).h0((sfd) obj, view);
                return;
            case 20:
                eg2 eg2Var = (eg2) obj2;
                bw1 bw1Var3 = (bw1) obj;
                if (eg2Var.l1 != null) {
                    eg2Var.l1 = null;
                    eg2Var.dismiss();
                    qg2.e(eg2Var.a).a(bw1Var3.a(), true, false);
                    return;
                }
                eg2Var.dismiss();
                return;
            case 21:
                th2 th2Var = (th2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                s51 s51Var = th2Var.Q1;
                a61 a61Var2 = th2Var.U1;
                if (!a61Var2.R) {
                    a61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = zg7.s1(th2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = s51Var.b();
                    ConnectionsManager.getInstance(th2Var.a).sendRequest(updateconnectedbot, new co0(th2Var, tL_connectedBot, s51Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                jo2 jo2Var = (jo2) obj2;
                Context context2 = (Context) obj;
                dy dyVar = jo2Var.n1;
                switch (dyVar.a) {
                    case 6:
                        z = dyVar.b;
                        break;
                    default:
                        z = dyVar.b;
                        break;
                }
                if (!z) {
                    dy dyVar2 = jo2Var.n1;
                    switch (dyVar2.a) {
                        case 6:
                            view2 = (kh8) dyVar2.d;
                            break;
                        default:
                            view2 = (sgb) dyVar2.d;
                            break;
                    }
                    Bitmap I3 = ol.I3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(I3.getWidth(), I3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    dy dyVar3 = jo2Var.n1;
                    switch (dyVar3.a) {
                        case 6:
                            m26 m26Var = ((kh8) dyVar3.d).Q0;
                            Matrix matrix = m26Var.getMatrix();
                            canvas.save();
                            canvas.translate(m26Var.getX(), m26Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) dyVar3.c;
                            canvas.scale(m26Var.getWidth() / bitmap.getWidth(), m26Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(I3, 0.0f, 0.0f, (Paint) null);
                            I3.recycle();
                            zn2 zn2Var = new zn2(jo2Var, context2, createBitmap);
                            dy dyVar4 = jo2Var.n1;
                            switch (dyVar4.a) {
                                case 6:
                                    frameLayout = ((kh8) dyVar4.d).Y0;
                                    break;
                                default:
                                    frameLayout = ((sgb) dyVar4.d).P0;
                                    break;
                            }
                            frameLayout.addView(zn2Var, tye.c(-1.0f, -1));
                            dy dyVar5 = jo2Var.n1;
                            Objects.requireNonNull(dyVar5);
                            zn2Var.setColorListener(new sw(dyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(j63.f);
                            duration.addUpdateListener(new mt7(zn2Var, (byte) 14));
                            duration.start();
                            dy dyVar6 = jo2Var.n1;
                            switch (dyVar6.a) {
                                case 6:
                                    dyVar6.b = true;
                                    break;
                                default:
                                    dyVar6.b = true;
                                    break;
                            }
                            jo2Var.dismiss();
                            return;
                        default:
                            w18 w18Var = ((sgb) dyVar3.d).I0;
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
                ((op2) obj2).dismiss();
                return;
            case 24:
                yv2 yv2Var = (yv2) obj2;
                yv2Var.showDialog((ky0) qj.l(yv2Var.getParentActivity(), pf6.a0(null, null, 2131743317, mhc.l((TLRPC.User) obj)), pf6.M0(2131743318, null), null, new jg2(yv2Var, (byte) 27), null, false, false, yv2Var.r).a);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                oy2 oy2Var = ((ky2) obj2).a;
                if (oy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        my2 my2Var = oy2Var.l;
                        Object obj3 = oy2Var.W;
                        if (obj3 == null) {
                            obj3 = oy2Var.Z;
                        }
                        my2Var.u(obj3, oy2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        my2 my2Var2 = oy2Var.l;
                        Object obj4 = oy2Var.W;
                        if (obj4 == null) {
                            obj4 = oy2Var.Z;
                        }
                        my2Var2.u(obj4, oy2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        hw6 d0 = hw6.d0(oy2Var.r);
                        TLRPC.Document document3 = oy2Var.W;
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
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new py3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.c(new jt6(d0, document3, (byte) 0));
                        oy2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        hw6.d0(oy2Var.r).c(oy2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        zg7.s1(oy2Var.r).D4("gif", oy2Var.W);
                        oy2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = oy2Var.W;
                        TLRPC.BotInlineResult botInlineResult = oy2Var.Z;
                        Object obj5 = oy2Var.b0;
                        my2 my2Var3 = oy2Var.l;
                        qj.I(oy2Var.w, my2Var3.a(), new au(my2Var3, document4, botInlineResult, obj5, (byte) 7), oy2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        my2 my2Var4 = oy2Var.l;
                        Object obj6 = oy2Var.W;
                        if (obj6 == null) {
                            obj6 = oy2Var.Z;
                        }
                        my2Var4.L(obj6, oy2Var.b0);
                    }
                    oy2Var.d();
                    return;
                }
                return;
            case 26:
                v33 v33Var = (v33) obj2;
                v33Var.Q1 = zg7.s1(v33Var.a).j1(t87.B1((TLRPC.Peer) obj));
                v33Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                ol.g(((arb) obj).a.getText().toString());
                if (ol.D3()) {
                    Toast.makeText(context3, pf6.M0(2131743833, null), 0).show();
                    return;
                }
                return;
            case 28:
                j73 j73Var = (j73) obj2;
                String str = (String) obj;
                if (j73Var.b == null && (view3 = j73Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        j73Var.b = (EditText) findFocus;
                    }
                }
                if (j73Var.b != null) {
                    try {
                        j73Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = j73Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = j73Var.b.getText();
                    if (j73Var.b.getSelectionEnd() == j73Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + j73Var.b.getSelectionStart();
                    }
                    if (j73Var.b.getSelectionStart() != -1 && j73Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = j73Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), j73Var.b.getSelectionEnd(), str));
                        EditText editText3 = j73Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        j73Var.b.setText(str);
                        EditText editText4 = j73Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = j73Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                lg3 lg3Var = (lg3) obj2;
                kg3 kg3Var = (kg3) obj;
                lg3Var.N0();
                kg3Var.f = !kg3Var.f;
                kg3Var.j.O1.O(true);
                lg3Var.y0();
                return;
        }
    }

    public rc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
