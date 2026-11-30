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

    public ub1(g23 g23Var, Context context, rnb rnbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = rnbVar;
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
        na9 na9Var = null;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                wb1 wb1Var = (wb1) obj2;
                z zVar = (z) obj;
                gv5 gv5Var = wb1Var.X0;
                if (gv5Var != null && gv5Var.G()) {
                    wb1Var.X0.v();
                    wb1Var.X0 = null;
                    return;
                }
                wb1Var.d1.f(true);
                gv5 I = gv5.I(zVar, new g63(), wb1Var.V0);
                wb1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, gl.M(200.0f), sc6.M0(2131743780, null));
                wb1Var.X0.k();
                for (int i2 : wb1Var.c1) {
                    if (i2 == 0) {
                        G = sc6.M0(2131743781, null);
                    } else if (i2 == Integer.MAX_VALUE) {
                        G = sc6.M0(2131743779, null);
                    } else {
                        G = sc6.G(i2, "Seconds", new Object[0]);
                    }
                    wb1Var.X0.b(0, G, new yd(wb1Var, i2, (byte) 10), false);
                    if (wb1Var.b1 == i2) {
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
                foa foaVar = (foa) uzVar.d;
                if (foaVar.I) {
                    uzVar.w = runnable;
                    foaVar.a(true);
                    return;
                }
                return;
            case 3:
                kj1 kj1Var = (kj1) obj2;
                k4b k4bVar = (k4b) obj;
                d51 d51Var = kj1Var.A0;
                if (view.isEnabled() && !d51Var.R) {
                    zi1 zi1Var = kj1Var.G0;
                    if (zi1Var == null || !zi1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = ri1Var;
                        d51Var.setLoading(true);
                        twoStepVerificationActivity.w0(new si1(kj1Var, k4bVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                n01.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((cv1) obj2).K9((String) obj);
                return;
            case 6:
                ((cv1) obj2).L9((gv5) obj);
                return;
            case 7:
                bh2 bh2Var = (bh2) obj2;
                boolean z3 = !bh2Var.b();
                bh2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                cv1 cv1Var = (cv1) obj2;
                ot6 mediaDataController = cv1Var.getMediaDataController();
                TLRPC.Document F0 = ((y57) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > ce7.s1(mediaDataController.currentAccount).l4.Z0.f()) {
                            ep7.e().k(296, 4, sc6.a0("TooLargeError", null, 2131743688, new Object[0]), sc6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ce7.s1(pdc.t0).l4.Z0.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > ce7.s1(mediaDataController.currentAccount).l4.a1.f()) {
                                    ep7.e().k(296, 4, sc6.a0("TooLongError", null, 2131743687, new Object[0]), sc6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ce7.s1(pdc.t0).l4.a1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new vw3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    cv1Var.h6();
                    UndoView undoView = cv1Var.N3;
                    if (undoView != null) {
                        long j = cv1Var.l6;
                        int i4 = UndoView.j0;
                        undoView.j(83, j, new hx(cv1Var, (byte) 1));
                    }
                }
                cv1Var.L5(true);
                return;
            case 9:
                ((cv1) obj2).Q8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.X7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (kqb) obj, chatActivityEnterView.getContext());
                String M0 = sc6.M0(2131754021, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131754022, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new hw1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((x42) obj2).V((kqb) obj);
                return;
            case 12:
                g72 g72Var = (g72) ((s20) obj2).e;
                frb frbVar = g72Var.s;
                View G3 = frbVar.G((e72) obj);
                if (G3 != null) {
                    na9Var = frbVar.U(G3);
                }
                if (na9Var != null && (b = na9Var.b() - g72Var.u0) >= 0 && b < g72Var.L.length) {
                    g72Var.d0(b);
                    return;
                }
                return;
            case 13:
                l82 l82Var = (l82) obj2;
                kqb kqbVar = (kqb) obj;
                cv1 cv1Var2 = l82Var.H;
                if (l82Var.U) {
                    cv1Var2.showDialog(ij.S(l82Var.getContext(), cv1Var2.h, kqbVar).a);
                    return;
                }
                h82 h82Var = l82Var.e;
                if (cv1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = cv1Var2.e;
                    if (chat != null && !fd2.y(13, chat)) {
                        if (l82Var.a.f && cv1Var2.getParentActivity() != null && cv1Var2.fragmentView != null && cv1Var2.r8 != null) {
                            if (cv1Var2.D2 == null) {
                                jh5 w4 = cv1Var2.w4(310.0f, 1, -1, false);
                                cv1Var2.D2 = w4;
                                w4.d = 4000L;
                            }
                            int i6 = cv1Var2.r8.ttl_period;
                            if (i6 > 86400) {
                                G2 = sc6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = sc6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = sc6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = sc6.G(i6, "Seconds", new Object[0]);
                            }
                            cv1Var2.D2.u(sc6.a0("AutoDeleteSetInfo", null, 2131753829, G2));
                            cv1Var2.D2.y(cv1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = cv1Var2.r8;
                    TLRPC.UserFull userFull = cv1Var2.s8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    a70 a70Var = new a70(l82Var.getContext(), null, new i82(l82Var, r4), true, 0, l82Var.e0);
                    a70Var.u(i);
                    j82 j82Var = new j82(l82Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b);
                    m8[] m8VarArr = {j82Var};
                    j82Var.e = true;
                    j82Var.c = (short) 220;
                    j82Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(2131755192);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(h82Var, 0, (int) (l82Var.getX() + h82Var.getX()), (int) h82Var.getY());
                    cv1Var2.x6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                o82 o82Var = ((p82) obj2).w;
                if (o82Var != null) {
                    ao0 ao0Var = ((sn0) o82Var).a;
                    ao0Var.X1.remove(chat2);
                    ao0Var.g1(true, true);
                    return;
                }
                return;
            case 15:
                m92 m92Var = (m92) obj2;
                Context context = (Context) obj;
                wbd wbdVar = new wbd(context, (kqb) null);
                ((nx0) wbdVar.b).v0 = false;
                LinearLayout j2 = ck9.j(context, 1);
                kg5 kg5Var = new kg5(context, pqb.n5, 23, 15, false, null);
                kg5Var.setHeight(47);
                kg5Var.setText(sc6.M0(2131752190, "ChatHistory"));
                j2.addView(kg5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, que.o(-1, -2));
                p49[] p49VarArr = new p49[2];
                int i7 = 0;
                for (int i8 = 2; i7 < i8; i8 = 2) {
                    p49 p49Var = new p49(context, true);
                    p49VarArr[i7] = p49Var;
                    p49Var.setTag(Integer.valueOf(i7));
                    nrb.R(p49VarArr[i7], pqb.L0(false), null, nrb.M(pqb.i6), null);
                    if (i7 == 0) {
                        p49VarArr[i7].b(sc6.M0(2131752185, "ChatHistoryVisible"), sc6.M0(2131752184, "ChatHistoryVisibleInfo"), true, !m92Var.K0);
                    } else if (fd2.T(m92Var.x0)) {
                        p49VarArr[i7].b(sc6.M0(2131752189, "ChatHistoryHidden"), sc6.M0(2131752188, "ChatHistoryHiddenInfo"), false, m92Var.K0);
                    } else {
                        p49VarArr[i7].b(sc6.M0(2131752189, "ChatHistoryHidden"), sc6.M0(2131752187, "ChatHistoryHiddenInfo2"), false, m92Var.K0);
                    }
                    linearLayout.addView(p49VarArr[i7], que.o(-1, -2));
                    p49VarArr[i7].setOnClickListener(new c0(m92Var, p49VarArr, wbdVar, (byte) 22));
                    i7++;
                }
                nx0 nx0Var = (nx0) wbdVar.b;
                nx0Var.O = j2;
                m92Var.showDialog(nx0Var);
                return;
            case 16:
                ((m92) obj2).f0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                ea2 ea2Var = ((fa2) obj2).d;
                if (ea2Var != null) {
                    ea2Var.b(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                ea2 ea2Var2 = ((c41) obj2).d;
                if (ea2Var2 != null) {
                    ea2Var2.b(document2);
                    return;
                }
                return;
            case 19:
                ((yd2) obj2).f0((wbd) obj, view);
                return;
            case 20:
                xe2 xe2Var = (xe2) obj2;
                cv1 cv1Var3 = (cv1) obj;
                if (xe2Var.p1 != null) {
                    xe2Var.p1 = null;
                    xe2Var.dismiss();
                    jf2.e(xe2Var.a).a(cv1Var3.a(), true, false);
                    return;
                }
                xe2Var.dismiss();
                return;
            case 21:
                mg2 mg2Var = (mg2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                v41 v41Var = mg2Var.U1;
                d51 d51Var2 = mg2Var.Y1;
                if (!d51Var2.R) {
                    d51Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = ce7.s1(mg2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = v41Var.b();
                    ConnectionsManager.getInstance(mg2Var.a).sendRequest(updateconnectedbot, new fn0(mg2Var, tL_connectedBot, v41Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                bn2 bn2Var = (bn2) obj2;
                Context context2 = (Context) obj;
                qx qxVar = bn2Var.r1;
                switch (qxVar.a) {
                    case 6:
                        z = qxVar.b;
                        break;
                    default:
                        z = qxVar.b;
                        break;
                }
                if (!z) {
                    qx qxVar2 = bn2Var.r1;
                    switch (qxVar2.a) {
                        case 6:
                            view2 = (he8) qxVar2.d;
                            break;
                        default:
                            view2 = (ndb) qxVar2.d;
                            break;
                    }
                    Bitmap I3 = gl.I3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(I3.getWidth(), I3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    qx qxVar3 = bn2Var.r1;
                    switch (qxVar3.a) {
                        case 6:
                            rz5 rz5Var = ((he8) qxVar3.d).G0;
                            Matrix matrix = rz5Var.getMatrix();
                            canvas.save();
                            canvas.translate(rz5Var.getX(), rz5Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) qxVar3.c;
                            canvas.scale(rz5Var.getWidth() / bitmap.getWidth(), rz5Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(I3, 0.0f, 0.0f, (Paint) null);
                            I3.recycle();
                            rm2 rm2Var = new rm2(bn2Var, context2, createBitmap);
                            qx qxVar4 = bn2Var.r1;
                            switch (qxVar4.a) {
                                case 6:
                                    frameLayout = ((he8) qxVar4.d).O0;
                                    break;
                                default:
                                    frameLayout = ((ndb) qxVar4.d).F0;
                                    break;
                            }
                            frameLayout.addView(rm2Var, que.c(-1.0f, -1));
                            qx qxVar5 = bn2Var.r1;
                            Objects.requireNonNull(qxVar5);
                            rm2Var.setColorListener(new gw(qxVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(t43.f);
                            duration.addUpdateListener(new i08(rm2Var, (byte) 10));
                            duration.start();
                            qx qxVar6 = bn2Var.r1;
                            switch (qxVar6.a) {
                                case 6:
                                    qxVar6.b = true;
                                    break;
                                default:
                                    qxVar6.b = true;
                                    break;
                            }
                            bn2Var.dismiss();
                            return;
                        default:
                            uy7 uy7Var = ((ndb) qxVar3.d).y0;
                            Matrix matrix2 = uy7Var.getMatrix();
                            canvas.save();
                            canvas.translate(uy7Var.getX(), uy7Var.getY());
                            canvas.concat(matrix2);
                            uy7Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((ho2) obj2).dismiss();
                return;
            case 24:
                lu2 lu2Var = (lu2) obj2;
                lu2Var.showDialog((nx0) ij.l(lu2Var.getParentActivity(), sc6.a0(null, null, 2131743323, cec.l((TLRPC.User) obj)), sc6.M0(2131743324, null), null, new cf2(lu2Var, (byte) 27), null, false, false, lu2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                ax2 ax2Var = ((ww2) obj2).a;
                if (ax2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        yw2 yw2Var = ax2Var.l;
                        Object obj3 = ax2Var.W;
                        if (obj3 == null) {
                            obj3 = ax2Var.Z;
                        }
                        yw2Var.v(obj3, ax2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        yw2 yw2Var2 = ax2Var.l;
                        Object obj4 = ax2Var.W;
                        if (obj4 == null) {
                            obj4 = ax2Var.Z;
                        }
                        yw2Var2.v(obj4, ax2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        ot6 d0 = ot6.d0(ax2Var.r);
                        TLRPC.Document document3 = ax2Var.W;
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
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new vw3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.c(new pq6(d0, document3, (byte) 0));
                        ax2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        ot6.d0(ax2Var.r).c(ax2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        ce7.s1(ax2Var.r).E4("gif", ax2Var.W);
                        ax2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = ax2Var.W;
                        TLRPC.BotInlineResult botInlineResult = ax2Var.Z;
                        Object obj5 = ax2Var.b0;
                        yw2 yw2Var3 = ax2Var.l;
                        ij.J(ax2Var.w, yw2Var3.a(), new ot(yw2Var3, document4, botInlineResult, obj5, (byte) 7), ax2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        yw2 yw2Var4 = ax2Var.l;
                        Object obj6 = ax2Var.W;
                        if (obj6 == null) {
                            obj6 = ax2Var.Z;
                        }
                        yw2Var4.L(obj6, ax2Var.b0);
                    }
                    ax2Var.d();
                    return;
                }
                return;
            case 26:
                h23 h23Var = (h23) obj2;
                h23Var.U1 = ce7.s1(h23Var.a).j1(y57.B1((TLRPC.Peer) obj));
                h23Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                gl.g(((rnb) obj).a.getText().toString());
                if (gl.D3()) {
                    Toast.makeText(context3, sc6.M0(2131743839, null), 0).show();
                    return;
                }
                return;
            case 28:
                t53 t53Var = (t53) obj2;
                String str = (String) obj;
                if (t53Var.b == null && (view3 = t53Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        t53Var.b = (EditText) findFocus;
                    }
                }
                if (t53Var.b != null) {
                    try {
                        t53Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = t53Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).v(true, false);
                    }
                    Editable text = t53Var.b.getText();
                    if (t53Var.b.getSelectionEnd() == t53Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + t53Var.b.getSelectionStart();
                    }
                    if (t53Var.b.getSelectionStart() != -1 && t53Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = t53Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), t53Var.b.getSelectionEnd(), str));
                        EditText editText3 = t53Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        t53Var.b.setText(str);
                        EditText editText4 = t53Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = t53Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).v(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ve3 ve3Var = (ve3) obj2;
                ue3 ue3Var = (ue3) obj;
                ve3Var.T0();
                ue3Var.f = !ue3Var.f;
                ue3Var.j.S1.O(true);
                ve3Var.E0();
                return;
        }
    }

    public ub1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
