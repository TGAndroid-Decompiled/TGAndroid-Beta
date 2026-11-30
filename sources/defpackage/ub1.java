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
public final class ub1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ub1(h23 h23Var, Context context, zob zobVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = zobVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        ub9 U;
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
                wb1 wb1Var = (wb1) obj2;
                z zVar = (z) obj;
                jw5 jw5Var = wb1Var.X0;
                if (jw5Var != null && jw5Var.G()) {
                    wb1Var.X0.v();
                    wb1Var.X0 = null;
                    return;
                }
                wb1Var.d1.f(true);
                jw5 I = jw5.I(zVar, new j63(), wb1Var.V0);
                wb1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, hl.M(200.0f), xd6.M0(2131743780, null));
                wb1Var.X0.k();
                for (int i3 : wb1Var.c1) {
                    if (i3 == 0) {
                        G = xd6.M0(2131743781, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = xd6.M0(2131743779, null);
                    } else {
                        G = xd6.G(i3, "Seconds", new Object[0]);
                    }
                    wb1Var.X0.b(0, G, new zd(wb1Var, i3, (byte) 10), false);
                    if (wb1Var.b1 == i3) {
                        wb1Var.X0.O();
                    }
                }
                wb1Var.X0.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((nx0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                uz uzVar = (uz) obj2;
                Runnable runnable = (Runnable) obj;
                mpa mpaVar = (mpa) uzVar.d;
                if (mpaVar.I) {
                    uzVar.w = runnable;
                    mpaVar.a(true);
                    return;
                }
                return;
            case 3:
                kj1 kj1Var = (kj1) obj2;
                q5b q5bVar = (q5b) obj;
                d51 d51Var = kj1Var.A0;
                if (view.isEnabled() && !d51Var.R) {
                    zi1 zi1Var = kj1Var.G0;
                    if (zi1Var == null || !zi1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = ri1Var;
                        d51Var.setLoading(true);
                        twoStepVerificationActivity.w0(new si1(kj1Var, q5bVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                n01.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((cv1) obj2).J9((String) obj);
                return;
            case 6:
                ((cv1) obj2).K9((jw5) obj);
                return;
            case 7:
                ch2 ch2Var = (ch2) obj2;
                boolean z3 = !ch2Var.b();
                ch2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                cv1 cv1Var = (cv1) obj2;
                qu6 mediaDataController = cv1Var.getMediaDataController();
                TLRPC.Document F0 = ((a77) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > ef7.s1(mediaDataController.currentAccount).l4.a1.f()) {
                            lq7.e().k(296, 4, xd6.a0("TooLargeError", null, 2131743688, new Object[0]), xd6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ef7.s1(wec.t0).l4.a1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < F0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > ef7.s1(mediaDataController.currentAccount).l4.b1.f()) {
                                    lq7.e().k(296, 4, xd6.a0("TooLongError", null, 2131743687, new Object[0]), xd6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ef7.s1(wec.t0).l4.b1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new yw3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    cv1Var.h6();
                    UndoView undoView = cv1Var.N3;
                    if (undoView != null) {
                        long j = cv1Var.l6;
                        int i5 = UndoView.j0;
                        undoView.j(83, j, new hx(cv1Var, (byte) 1));
                    }
                }
                cv1Var.L5(true);
                return;
            case 9:
                ((cv1) obj2).P8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i6 = ChatActivityEnterView.X7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (trb) obj, chatActivityEnterView.getContext());
                String M0 = xd6.M0(2131754021, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131754022, null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new hw1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((x42) obj2).V((trb) obj);
                return;
            case 12:
                h72 h72Var = (h72) ((s20) obj2).e;
                nsb nsbVar = h72Var.s;
                View G3 = nsbVar.G((f72) obj);
                if (G3 == null) {
                    U = null;
                } else {
                    U = nsbVar.U(G3);
                }
                if (U != null && (b = U.b() - h72Var.u0) >= 0 && b < h72Var.L.length) {
                    h72Var.e0(b);
                    return;
                }
                return;
            case 13:
                m82 m82Var = (m82) obj2;
                trb trbVar = (trb) obj;
                cv1 cv1Var2 = m82Var.H;
                if (m82Var.U) {
                    cv1Var2.showDialog(jj.S(m82Var.getContext(), cv1Var2.h, trbVar).a);
                    return;
                }
                i82 i82Var = m82Var.e;
                if (cv1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = cv1Var2.e;
                    if (chat != null && !gd2.y(13, chat)) {
                        if (m82Var.a.f && cv1Var2.getParentActivity() != null && cv1Var2.fragmentView != null && cv1Var2.s8 != null) {
                            if (cv1Var2.D2 == null) {
                                ni5 w4 = cv1Var2.w4(310.0f, 1, -1, false);
                                cv1Var2.D2 = w4;
                                w4.d = 4000L;
                            }
                            int i7 = cv1Var2.s8.ttl_period;
                            if (i7 > 86400) {
                                G2 = xd6.G(i7 / 86400, "Days", new Object[0]);
                            } else if (i7 >= 3600) {
                                G2 = xd6.G(i7 / 3600, "Hours", new Object[0]);
                            } else if (i7 >= 60) {
                                G2 = xd6.G(i7 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = xd6.G(i7, "Seconds", new Object[0]);
                            }
                            cv1Var2.D2.u(xd6.a0("AutoDeleteSetInfo", null, 2131753829, G2));
                            cv1Var2.D2.y(cv1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = cv1Var2.s8;
                    TLRPC.UserFull userFull = cv1Var2.t8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    a70 a70Var = new a70(m82Var.getContext(), null, new j82(m82Var, r4), true, 0, m82Var.e0);
                    a70Var.u(i);
                    k82 k82Var = new k82(m82Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b);
                    m8[] m8VarArr = {k82Var};
                    k82Var.e = true;
                    k82Var.c = (short) 220;
                    k82Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(2131755192);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(i82Var, 0, (int) (m82Var.getX() + i82Var.getX()), (int) i82Var.getY());
                    cv1Var2.x6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                p82 p82Var = ((q82) obj2).w;
                if (p82Var != null) {
                    ao0 ao0Var = ((sn0) p82Var).a;
                    ao0Var.X1.remove(chat2);
                    ao0Var.g1(true, true);
                    return;
                }
                return;
            case 15:
                n92 n92Var = (n92) obj2;
                Context context = (Context) obj;
                pdd pddVar = new pdd(context, (trb) null);
                Object obj3 = pddVar.b;
                ((nx0) obj3).v0 = false;
                LinearLayout i8 = jl9.i(context, 1);
                oh5 oh5Var = new oh5(context, xrb.n5, 23, 15, false, null);
                oh5Var.setHeight(47);
                oh5Var.setText(xd6.M0(2131752190, "ChatHistory"));
                i8.addView(oh5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                i8.addView(linearLayout, rwe.o(-1, -2));
                v59[] v59VarArr = new v59[2];
                int i9 = 0;
                while (i9 < i2) {
                    v59 v59Var = new v59(context, true);
                    v59VarArr[i9] = v59Var;
                    v59Var.setTag(Integer.valueOf(i9));
                    vsb.R(v59VarArr[i9], xrb.L0(false), r10, vsb.M(xrb.i6), r10);
                    if (i9 == 0) {
                        v59VarArr[i9].b(xd6.M0(2131752185, "ChatHistoryVisible"), xd6.M0(2131752184, "ChatHistoryVisibleInfo"), true, !n92Var.K0);
                    } else if (gd2.T(n92Var.x0)) {
                        v59VarArr[i9].b(xd6.M0(2131752189, "ChatHistoryHidden"), xd6.M0(2131752188, "ChatHistoryHiddenInfo"), false, n92Var.K0);
                    } else {
                        v59VarArr[i9].b(xd6.M0(2131752189, "ChatHistoryHidden"), xd6.M0(2131752187, "ChatHistoryHiddenInfo2"), false, n92Var.K0);
                    }
                    linearLayout.addView(v59VarArr[i9], rwe.o(-1, -2));
                    v59VarArr[i9].setOnClickListener(new c0(n92Var, v59VarArr, pddVar, (byte) 22));
                    i9++;
                    i2 = 2;
                    r10 = 0;
                }
                nx0 nx0Var = (nx0) obj3;
                nx0Var.O = i8;
                n92Var.showDialog(nx0Var);
                return;
            case 16:
                ((n92) obj2).g0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                fa2 fa2Var = ((ga2) obj2).d;
                if (fa2Var != null) {
                    fa2Var.b(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                fa2 fa2Var2 = ((c41) obj2).d;
                if (fa2Var2 != null) {
                    fa2Var2.b(document2);
                    return;
                }
                return;
            case 19:
                ((zd2) obj2).g0((pdd) obj, view);
                return;
            case 20:
                ye2 ye2Var = (ye2) obj2;
                cv1 cv1Var3 = (cv1) obj;
                if (ye2Var.p1 != null) {
                    ye2Var.p1 = null;
                    ye2Var.dismiss();
                    kf2.e(ye2Var.a).a(cv1Var3.a(), true, false);
                    return;
                }
                ye2Var.dismiss();
                return;
            case 21:
                ng2 ng2Var = (ng2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                v41 v41Var = ng2Var.U1;
                d51 d51Var2 = ng2Var.Y1;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = ef7.s1(ng2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = v41Var.b();
                    ConnectionsManager.getInstance(ng2Var.a).sendRequest(updateconnectedbot, new fn0(ng2Var, tL_connectedBot, v41Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                cn2 cn2Var = (cn2) obj2;
                Context context2 = (Context) obj;
                qx qxVar = cn2Var.r1;
                switch (qxVar.a) {
                    case 6:
                        z = qxVar.b;
                        break;
                    default:
                        z = qxVar.b;
                        break;
                }
                if (!z) {
                    qx qxVar2 = cn2Var.r1;
                    switch (qxVar2.a) {
                        case 6:
                            view2 = (pf8) qxVar2.d;
                            break;
                        default:
                            view2 = (ueb) qxVar2.d;
                            break;
                    }
                    Bitmap I3 = hl.I3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(I3.getWidth(), I3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    qx qxVar3 = cn2Var.r1;
                    switch (qxVar3.a) {
                        case 6:
                            u06 u06Var = ((pf8) qxVar3.d).M0;
                            Matrix matrix = u06Var.getMatrix();
                            canvas.save();
                            canvas.translate(u06Var.getX(), u06Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) qxVar3.c;
                            canvas.scale(u06Var.getWidth() / bitmap.getWidth(), u06Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(I3, 0.0f, 0.0f, (Paint) null);
                            I3.recycle();
                            sm2 sm2Var = new sm2(cn2Var, context2, createBitmap);
                            qx qxVar4 = cn2Var.r1;
                            switch (qxVar4.a) {
                                case 6:
                                    frameLayout = ((pf8) qxVar4.d).U0;
                                    break;
                                default:
                                    frameLayout = ((ueb) qxVar4.d).L0;
                                    break;
                            }
                            frameLayout.addView(sm2Var, rwe.c(-1.0f, -1));
                            qx qxVar5 = cn2Var.r1;
                            Objects.requireNonNull(qxVar5);
                            sm2Var.setColorListener(new gw(qxVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(v43.f);
                            duration.addUpdateListener(new p18(sm2Var, (byte) 10));
                            duration.start();
                            qx qxVar6 = cn2Var.r1;
                            switch (qxVar6.a) {
                                case 6:
                                    qxVar6.b = true;
                                    break;
                                default:
                                    qxVar6.b = true;
                                    break;
                            }
                            cn2Var.dismiss();
                            return;
                        default:
                            b08 b08Var = ((ueb) qxVar3.d).E0;
                            Matrix matrix2 = b08Var.getMatrix();
                            canvas.save();
                            canvas.translate(b08Var.getX(), b08Var.getY());
                            canvas.concat(matrix2);
                            b08Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((io2) obj2).dismiss();
                return;
            case 24:
                mu2 mu2Var = (mu2) obj2;
                mu2Var.showDialog((nx0) jj.l(mu2Var.getParentActivity(), xd6.a0(null, null, 2131743323, jfc.l((TLRPC.User) obj)), xd6.M0(2131743324, null), null, new df2(mu2Var, (byte) 27), null, false, false, mu2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                cx2 cx2Var = ((yw2) obj2).a;
                if (cx2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        ax2 ax2Var = cx2Var.l;
                        Object obj4 = cx2Var.W;
                        if (obj4 == null) {
                            obj4 = cx2Var.Z;
                        }
                        ax2Var.v(obj4, cx2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        ax2 ax2Var2 = cx2Var.l;
                        Object obj5 = cx2Var.W;
                        if (obj5 == null) {
                            obj5 = cx2Var.Z;
                        }
                        ax2Var2.v(obj5, cx2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        qu6 d0 = qu6.d0(cx2Var.r);
                        TLRPC.Document document3 = cx2Var.W;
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
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new yw3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.c(new sr6(d0, document3, (byte) 0));
                        cx2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        qu6.d0(cx2Var.r).c(cx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        ef7.s1(cx2Var.r).E4("gif", cx2Var.W);
                        cx2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = cx2Var.W;
                        TLRPC.BotInlineResult botInlineResult = cx2Var.Z;
                        Object obj6 = cx2Var.b0;
                        ax2 ax2Var3 = cx2Var.l;
                        jj.J(cx2Var.w, ax2Var3.a(), new ot(ax2Var3, document4, botInlineResult, obj6, (byte) 7), cx2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        ax2 ax2Var4 = cx2Var.l;
                        Object obj7 = cx2Var.W;
                        if (obj7 == null) {
                            obj7 = cx2Var.Z;
                        }
                        ax2Var4.L(obj7, cx2Var.b0);
                    }
                    cx2Var.d();
                    return;
                }
                return;
            case 26:
                i23 i23Var = (i23) obj2;
                i23Var.U1 = ef7.s1(i23Var.a).j1(a77.B1((TLRPC.Peer) obj));
                i23Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                hl.g(((zob) obj).a.getText().toString());
                if (hl.D3()) {
                    Toast.makeText(context3, xd6.M0(2131743839, null), 0).show();
                    return;
                }
                return;
            case 28:
                v53 v53Var = (v53) obj2;
                String str = (String) obj;
                if (v53Var.b == null && (view3 = v53Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        v53Var.b = (EditText) findFocus;
                    }
                }
                if (v53Var.b != null) {
                    try {
                        v53Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = v53Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).v(true, false);
                    }
                    Editable text = v53Var.b.getText();
                    if (v53Var.b.getSelectionEnd() == v53Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + v53Var.b.getSelectionStart();
                    }
                    if (v53Var.b.getSelectionStart() != -1 && v53Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = v53Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), v53Var.b.getSelectionEnd(), str));
                        EditText editText3 = v53Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        v53Var.b.setText(str);
                        EditText editText4 = v53Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = v53Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).v(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ye3 ye3Var = (ye3) obj2;
                xe3 xe3Var = (xe3) obj;
                ye3Var.T0();
                xe3Var.f = !xe3Var.f;
                xe3Var.j.S1.O(true);
                ye3Var.E0();
                return;
        }
    }

    public ub1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
