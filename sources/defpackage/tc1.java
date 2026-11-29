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
public final class tc1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public tc1(d33 d33Var, Context context, dob dobVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = dobVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        xa9 U;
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
        ?? r9 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                vc1 vc1Var = (vc1) obj2;
                z zVar = (z) obj;
                bw5 bw5Var = vc1Var.X0;
                if (bw5Var != null && bw5Var.E()) {
                    vc1Var.X0.u();
                    vc1Var.X0 = null;
                    return;
                }
                vc1Var.d1.f(true);
                bw5 G3 = bw5.G(zVar, new f73(), vc1Var.V0);
                vc1Var.X0 = G3;
                G3.s = (short) 0;
                G3.o(13, hm.L(200.0f), nd6.M0(2131743756, null));
                vc1Var.X0.j();
                for (int i3 : vc1Var.c1) {
                    if (i3 == 0) {
                        G = nd6.M0(2131743757, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = nd6.M0(2131743755, null);
                    } else {
                        G = nd6.G(i3, "Seconds", new Object[0]);
                    }
                    vc1Var.X0.b(0, G, new ze(vc1Var, i3, (byte) 10), false);
                    if (vc1Var.b1 == i3) {
                        vc1Var.X0.M();
                    }
                }
                vc1Var.X0.a0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((my0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.S2(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                u00 u00Var = (u00) obj2;
                Runnable runnable = (Runnable) obj;
                ooa ooaVar = (ooa) u00Var.d;
                if (ooaVar.I) {
                    u00Var.w = runnable;
                    ooaVar.a(true);
                    return;
                }
                return;
            case 3:
                jk1 jk1Var = (jk1) obj2;
                q4b q4bVar = (q4b) obj;
                c61 c61Var = jk1Var.A0;
                if (view.isEnabled() && !c61Var.R) {
                    yj1 yj1Var = jk1Var.G0;
                    if (yj1Var == null || !yj1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        pj1 pj1Var = new pj1(jk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.a0 = (byte) 1;
                        twoStepVerificationActivity.c0 = pj1Var;
                        c61Var.setLoading(true);
                        twoStepVerificationActivity.x0(new qj1(jk1Var, q4bVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                m11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((zv1) obj2).L9((String) obj);
                return;
            case 6:
                ((zv1) obj2).M9((bw5) obj);
                return;
            case 7:
                ai2 ai2Var = (ai2) obj2;
                boolean z3 = !ai2Var.b();
                ai2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                zv1 zv1Var = (zv1) obj2;
                iu6 mediaDataController = zv1Var.getMediaDataController();
                TLRPC.Document F0 = ((s67) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > ye7.t1(mediaDataController.currentAccount).m4.Z0.f()) {
                            op7.e().k(296, 4, nd6.a0("TooLargeError", null, 2131743664, new Object[0]), nd6.a0("ErrorRingtoneSizeTooBig", null, 2131751035, Integer.valueOf(ye7.t1(aec.t0).m4.Z0.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < F0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > ye7.t1(mediaDataController.currentAccount).m4.a1.f()) {
                                    op7.e().k(296, 4, nd6.a0("TooLongError", null, 2131743663, new Object[0]), nd6.a0("ErrorRingtoneDurationTooLong", null, 2131751037, Integer.valueOf(ye7.t1(aec.t0).m4.a1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new sx3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    zv1Var.i6();
                    UndoView undoView = zv1Var.N3;
                    if (undoView != null) {
                        long j = zv1Var.l6;
                        int i5 = UndoView.j0;
                        undoView.j(83, j, new iy(zv1Var, (byte) 1));
                    }
                }
                zv1Var.M5(true);
                return;
            case 9:
                ((zv1) obj2).R8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i6 = ChatActivityEnterView.f8;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (wqb) obj, chatActivityEnterView.getContext());
                String M0 = nd6.M0(2131753997, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131753998, null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new hx1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((t52) obj2).V((wqb) obj);
                return;
            case 12:
                d82 d82Var = (d82) ((s30) obj2).e;
                srb srbVar = d82Var.s;
                View G4 = srbVar.G((b82) obj);
                if (G4 == null) {
                    U = null;
                } else {
                    U = srbVar.U(G4);
                }
                if (U != null && (b = U.b() - d82Var.u0) >= 0 && b < d82Var.L.length) {
                    d82Var.e0(b);
                    return;
                }
                return;
            case 13:
                i92 i92Var = (i92) obj2;
                wqb wqbVar = (wqb) obj;
                zv1 zv1Var2 = i92Var.H;
                if (i92Var.U) {
                    zv1Var2.showDialog(jk.S(i92Var.getContext(), zv1Var2.h, wqbVar).a);
                    return;
                }
                e92 e92Var = i92Var.e;
                if (zv1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = zv1Var2.e;
                    if (chat != null && !de2.y(13, chat)) {
                        if (i92Var.a.f && zv1Var2.getParentActivity() != null && zv1Var2.fragmentView != null && zv1Var2.r8 != null) {
                            if (zv1Var2.D2 == null) {
                                ei5 x4 = zv1Var2.x4(310.0f, 1, -1, false);
                                zv1Var2.D2 = x4;
                                x4.d = 4000L;
                            }
                            int i7 = zv1Var2.r8.ttl_period;
                            if (i7 > 86400) {
                                G2 = nd6.G(i7 / 86400, "Days", new Object[0]);
                            } else if (i7 >= 3600) {
                                G2 = nd6.G(i7 / 3600, "Hours", new Object[0]);
                            } else if (i7 >= 60) {
                                G2 = nd6.G(i7 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = nd6.G(i7, "Seconds", new Object[0]);
                            }
                            zv1Var2.D2.u(nd6.a0("AutoDeleteSetInfo", null, 2131753805, G2));
                            zv1Var2.D2.y(zv1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = zv1Var2.r8;
                    TLRPC.UserFull userFull = zv1Var2.s8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    a80 a80Var = new a80(i92Var.getContext(), null, new f92(i92Var, r4), true, 0, i92Var.e0);
                    a80Var.u(i);
                    g92 g92Var = new g92(i92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) a80Var.b);
                    m8[] m8VarArr = {g92Var};
                    g92Var.e = true;
                    g92Var.c = (short) 220;
                    g92Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(2131755192);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) a80Var.b).measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(e92Var, 0, (int) (i92Var.getX() + e92Var.getX()), (int) e92Var.getY());
                    zv1Var2.y6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                l92 l92Var = ((m92) obj2).w;
                if (l92Var != null) {
                    ap0 ap0Var = ((so0) l92Var).a;
                    ap0Var.X1.remove(chat2);
                    ap0Var.g1(true, true);
                    return;
                }
                return;
            case 15:
                ja2 ja2Var = (ja2) obj2;
                Context context = (Context) obj;
                jcd jcdVar = new jcd(context, (wqb) null);
                Object obj3 = jcdVar.b;
                ((my0) obj3).v0 = false;
                LinearLayout j2 = mk9.j(context, 1);
                fh5 fh5Var = new fh5(context, brb.n5, 23, 15, false, null);
                fh5Var.setHeight(47);
                fh5Var.setText(nd6.M0(2131752166, "ChatHistory"));
                j2.addView(fh5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, dve.o(-1, -2));
                w49[] w49VarArr = new w49[2];
                int i8 = 0;
                while (i8 < i2) {
                    w49 w49Var = new w49(context, true);
                    w49VarArr[i8] = w49Var;
                    w49Var.setTag(Integer.valueOf(i8));
                    asb.R(w49VarArr[i8], brb.L0(false), r9, asb.M(brb.i6), r9);
                    if (i8 == 0) {
                        w49VarArr[i8].b(nd6.M0(2131752161, "ChatHistoryVisible"), nd6.M0(2131752160, "ChatHistoryVisibleInfo"), true, !ja2Var.K0);
                    } else if (de2.T(ja2Var.x0)) {
                        w49VarArr[i8].b(nd6.M0(2131752165, "ChatHistoryHidden"), nd6.M0(2131752164, "ChatHistoryHiddenInfo"), false, ja2Var.K0);
                    } else {
                        w49VarArr[i8].b(nd6.M0(2131752165, "ChatHistoryHidden"), nd6.M0(2131752163, "ChatHistoryHiddenInfo2"), false, ja2Var.K0);
                    }
                    linearLayout.addView(w49VarArr[i8], dve.o(-1, -2));
                    w49VarArr[i8].setOnClickListener(new c0(ja2Var, w49VarArr, jcdVar, (byte) 22));
                    i8++;
                    i2 = 2;
                    r9 = 0;
                }
                my0 my0Var = (my0) obj3;
                my0Var.O = j2;
                ja2Var.showDialog(my0Var);
                return;
            case 16:
                ((ja2) obj2).h0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                bb2 bb2Var = ((cb2) obj2).d;
                if (bb2Var != null) {
                    bb2Var.b(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                bb2 bb2Var2 = ((b51) obj2).d;
                if (bb2Var2 != null) {
                    bb2Var2.b(document2);
                    return;
                }
                return;
            case 19:
                ((we2) obj2).h0((jcd) obj, view);
                return;
            case 20:
                uf2 uf2Var = (uf2) obj2;
                zv1 zv1Var3 = (zv1) obj;
                if (uf2Var.p1 != null) {
                    uf2Var.p1 = null;
                    uf2Var.dismiss();
                    gg2.e(uf2Var.a).a(zv1Var3.a(), true, false);
                    return;
                }
                uf2Var.dismiss();
                return;
            case 21:
                jh2 jh2Var = (jh2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                u51 u51Var = jh2Var.U1;
                c61 c61Var2 = jh2Var.Y1;
                if (!c61Var2.R) {
                    c61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = ye7.t1(jh2Var.a).p1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = u51Var.b();
                    ConnectionsManager.getInstance(jh2Var.a).sendRequest(updateconnectedbot, new fo0(jh2Var, tL_connectedBot, u51Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                zn2 zn2Var = (zn2) obj2;
                Context context2 = (Context) obj;
                ry ryVar = zn2Var.r1;
                switch (ryVar.a) {
                    case 6:
                        z = ryVar.b;
                        break;
                    default:
                        z = ryVar.b;
                        break;
                }
                if (!z) {
                    ry ryVar2 = zn2Var.r1;
                    switch (ryVar2.a) {
                        case 6:
                            view2 = (re8) ryVar2.d;
                            break;
                        default:
                            view2 = (wdb) ryVar2.d;
                            break;
                    }
                    Bitmap H3 = hm.H3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(H3.getWidth(), H3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    ry ryVar3 = zn2Var.r1;
                    switch (ryVar3.a) {
                        case 6:
                            m06 m06Var = ((re8) ryVar3.d).M0;
                            Matrix matrix = m06Var.getMatrix();
                            canvas.save();
                            canvas.translate(m06Var.getX(), m06Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) ryVar3.c;
                            canvas.scale(m06Var.getWidth() / bitmap.getWidth(), m06Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(H3, 0.0f, 0.0f, (Paint) null);
                            H3.recycle();
                            pn2 pn2Var = new pn2(zn2Var, context2, createBitmap);
                            ry ryVar4 = zn2Var.r1;
                            switch (ryVar4.a) {
                                case 6:
                                    frameLayout = ((re8) ryVar4.d).U0;
                                    break;
                                default:
                                    frameLayout = ((wdb) ryVar4.d).L0;
                                    break;
                            }
                            frameLayout.addView(pn2Var, dve.c(-1.0f, -1));
                            ry ryVar5 = zn2Var.r1;
                            Objects.requireNonNull(ryVar5);
                            pn2Var.setColorListener(new gx(ryVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(r53.f);
                            duration.addUpdateListener(new fx7(pn2Var, (byte) 12));
                            duration.start();
                            ry ryVar6 = zn2Var.r1;
                            switch (ryVar6.a) {
                                case 6:
                                    ryVar6.b = true;
                                    break;
                                default:
                                    ryVar6.b = true;
                                    break;
                            }
                            zn2Var.dismiss();
                            return;
                        default:
                            gz7 gz7Var = ((wdb) ryVar3.d).E0;
                            Matrix matrix2 = gz7Var.getMatrix();
                            canvas.save();
                            canvas.translate(gz7Var.getX(), gz7Var.getY());
                            canvas.concat(matrix2);
                            gz7Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((ep2) obj2).dismiss();
                return;
            case 24:
                hv2 hv2Var = (hv2) obj2;
                hv2Var.showDialog((my0) jk.l(hv2Var.getParentActivity(), nd6.a0(null, null, 2131743299, nec.l((TLRPC.User) obj)), nd6.M0(2131743300, null), null, new zf2(hv2Var, (byte) 27), null, false, false, hv2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                xx2 xx2Var = ((tx2) obj2).a;
                if (xx2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        vx2 vx2Var = xx2Var.l;
                        Object obj4 = xx2Var.W;
                        if (obj4 == null) {
                            obj4 = xx2Var.Z;
                        }
                        vx2Var.w(obj4, xx2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        vx2 vx2Var2 = xx2Var.l;
                        Object obj5 = xx2Var.W;
                        if (obj5 == null) {
                            obj5 = xx2Var.Z;
                        }
                        vx2Var2.w(obj5, xx2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        iu6 d0 = iu6.d0(xx2Var.r);
                        TLRPC.Document document3 = xx2Var.W;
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
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new sx3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.c(new jr6(d0, document3, (byte) 0));
                        xx2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        iu6.d0(xx2Var.r).c(xx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        ye7.t1(xx2Var.r).F4("gif", xx2Var.W);
                        xx2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = xx2Var.W;
                        TLRPC.BotInlineResult botInlineResult = xx2Var.Z;
                        Object obj6 = xx2Var.b0;
                        vx2 vx2Var3 = xx2Var.l;
                        jk.J(xx2Var.w, vx2Var3.a(), new ou(vx2Var3, document4, botInlineResult, obj6, (byte) 7), xx2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        vx2 vx2Var4 = xx2Var.l;
                        Object obj7 = xx2Var.W;
                        if (obj7 == null) {
                            obj7 = xx2Var.Z;
                        }
                        vx2Var4.L(obj7, xx2Var.b0);
                    }
                    xx2Var.d();
                    return;
                }
                return;
            case 26:
                e33 e33Var = (e33) obj2;
                e33Var.U1 = ye7.t1(e33Var.a).k1(s67.B1((TLRPC.Peer) obj));
                e33Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                hm.g(((dob) obj).a.getText().toString());
                if (hm.C3()) {
                    Toast.makeText(context3, nd6.M0(2131743815, null), 0).show();
                    return;
                }
                return;
            case 28:
                r63 r63Var = (r63) obj2;
                String str = (String) obj;
                if (r63Var.b == null && (view3 = r63Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        r63Var.b = (EditText) findFocus;
                    }
                }
                if (r63Var.b != null) {
                    try {
                        r63Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = r63Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).v(true, false);
                    }
                    Editable text = r63Var.b.getText();
                    if (r63Var.b.getSelectionEnd() == r63Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + r63Var.b.getSelectionStart();
                    }
                    if (r63Var.b.getSelectionStart() != -1 && r63Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = r63Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), r63Var.b.getSelectionEnd(), str));
                        EditText editText3 = r63Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        r63Var.b.setText(str);
                        EditText editText4 = r63Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = r63Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).v(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                vf3 vf3Var = (vf3) obj2;
                uf3 uf3Var = (uf3) obj;
                vf3Var.T0();
                uf3Var.f = !uf3Var.f;
                uf3Var.j.S1.O(true);
                vf3Var.E0();
                return;
        }
    }

    public tc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
