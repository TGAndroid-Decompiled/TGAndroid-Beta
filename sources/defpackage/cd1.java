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
public final class cd1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cd1(m43 m43Var, Context context, qxb qxbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = qxbVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        cj9 W;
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
                ed1 ed1Var = (ed1) obj2;
                z zVar = (z) obj;
                g16 g16Var = ed1Var.X0;
                if (g16Var != null && g16Var.G()) {
                    ed1Var.X0.v();
                    ed1Var.X0 = null;
                    return;
                }
                ed1Var.d1.f(true);
                g16 I = g16.I(zVar, new n83(), ed1Var.V0);
                ed1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, bm.M(200.0f), wi6.M0(2131743610, null));
                ed1Var.X0.k();
                for (int i3 : ed1Var.c1) {
                    if (i3 == 0) {
                        G = wi6.M0(2131743611, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = wi6.M0(2131743609, null);
                    } else {
                        G = wi6.G(i3, "Seconds", new Object[0]);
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
                ((ry0) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.d3(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                f10 f10Var = (f10) obj2;
                Runnable runnable = (Runnable) obj;
                mxa mxaVar = (mxa) f10Var.d;
                if (mxaVar.I) {
                    f10Var.w = runnable;
                    mxaVar.a(true);
                    return;
                }
                return;
            case 3:
                sk1 sk1Var = (sk1) obj2;
                pdb pdbVar = (pdb) obj;
                l61 l61Var = sk1Var.A0;
                if (view.isEnabled() && !l61Var.R) {
                    hk1 hk1Var = sk1Var.G0;
                    if (hk1Var == null || !hk1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        yj1 yj1Var = new yj1(sk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.Z = (byte) 1;
                        twoStepVerificationActivity.b0 = yj1Var;
                        l61Var.setLoading(true);
                        twoStepVerificationActivity.y0(new zj1(sk1Var, pdbVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                s11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((zv1) obj2).J9((String) obj);
                return;
            case 6:
                ((zv1) obj2).K9((g16) obj);
                return;
            case 7:
                dj2 dj2Var = (dj2) obj2;
                boolean z3 = !dj2Var.b();
                dj2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                zv1 zv1Var = (zv1) obj2;
                uz6 mediaDataController = zv1Var.getMediaDataController();
                TLRPC.Document I0 = ((fc7) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(I0.id) == null) {
                        if (I0.size > pk7.u1(mediaDataController.currentAccount).n4.g1.f()) {
                            xw7.e().k(301, 4, wi6.a0("TooLargeError", null, 2131743518, new Object[0]), wi6.a0("ErrorRingtoneSizeTooBig", null, 2131751058, Integer.valueOf(pk7.u1(znc.t0).n4.g1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < I0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > pk7.u1(mediaDataController.currentAccount).n4.h1.f()) {
                                    xw7.e().k(301, 4, wi6.a0("TooLongError", null, 2131743517, new Object[0]), wi6.a0("ErrorRingtoneDurationTooLong", null, 2131751060, Integer.valueOf(pk7.u1(znc.t0).n4.h1.f())));
                                }
                            }
                            TLMethod_account_saveRingtone tLMethod_account_saveRingtone = new TLMethod_account_saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveRingtone.id = tL_inputDocument;
                            tL_inputDocument.id = I0.id;
                            tL_inputDocument.file_reference = I0.file_reference;
                            tL_inputDocument.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(tLMethod_account_saveRingtone, new oz3(mediaDataController, I0, (byte) 27));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    zv1Var.h6();
                    UndoView undoView = zv1Var.O3;
                    if (undoView != null) {
                        long j = zv1Var.m6;
                        int i5 = UndoView.j0;
                        undoView.j(83, j, new fy(zv1Var, (byte) 1));
                    }
                }
                zv1Var.L5(true);
                return;
            case 9:
                ((zv1) obj2).P8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i6 = ChatActivityEnterView.V7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (k0c) obj, chatActivityEnterView.getContext());
                String M0 = wi6.M0(2131754021, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131754022, null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new fx1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((c62) obj2).k0((k0c) obj);
                return;
            case 12:
                q82 q82Var = (q82) ((o82) obj2).e;
                f1c f1cVar = q82Var.L;
                View I2 = f1cVar.I((n82) obj);
                if (I2 == null) {
                    W = null;
                } else {
                    W = f1cVar.W(I2);
                }
                if (W != null && (b = W.b() - q82Var.F0) >= 0 && b < q82Var.W.length) {
                    q82Var.t0(b);
                    return;
                }
                return;
            case 13:
                z92 z92Var = (z92) obj2;
                k0c k0cVar = (k0c) obj;
                zv1 zv1Var2 = z92Var.H;
                if (z92Var.U) {
                    zv1Var2.showDialog(dk.S(z92Var.getContext(), zv1Var2.h, k0cVar).a);
                    return;
                }
                v92 v92Var = z92Var.e;
                if (zv1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = zv1Var2.e;
                    if (chat != null && !bf2.y(13, chat)) {
                        if (z92Var.a.f && zv1Var2.getParentActivity() != null && zv1Var2.fragmentView != null && zv1Var2.u8 != null) {
                            if (zv1Var2.E2 == null) {
                                in5 w4 = zv1Var2.w4(310.0f, 1, -1, false);
                                zv1Var2.E2 = w4;
                                w4.d = 4000L;
                            }
                            int i7 = zv1Var2.u8.ttl_period;
                            if (i7 > 86400) {
                                G2 = wi6.G(i7 / 86400, "Days", new Object[0]);
                            } else if (i7 >= 3600) {
                                G2 = wi6.G(i7 / 3600, "Hours", new Object[0]);
                            } else if (i7 >= 60) {
                                G2 = wi6.G(i7 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = wi6.G(i7, "Seconds", new Object[0]);
                            }
                            zv1Var2.E2.u(wi6.a0("AutoDeleteSetInfo", null, 2131753830, G2));
                            zv1Var2.E2.z(zv1Var2.q1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = zv1Var2.u8;
                    TLRPC.UserFull userFull = zv1Var2.v8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    j80 j80Var = new j80(z92Var.getContext(), null, new w92(z92Var, r4), true, 0, z92Var.e0);
                    j80Var.u(i);
                    x92 x92Var = new x92(z92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b);
                    o8[] o8VarArr = {x92Var};
                    x92Var.e = true;
                    x92Var.c = (short) 220;
                    x92Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b).measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(v92Var, 0, (int) (z92Var.getX() + v92Var.getX()), (int) v92Var.getY());
                    zv1Var2.x6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                fa2 fa2Var = ((ga2) obj2).w;
                if (fa2Var != null) {
                    hp0 hp0Var = ((zo0) fa2Var).a;
                    hp0Var.T1.remove(chat2);
                    hp0Var.b1(true, true);
                    return;
                }
                return;
            case 15:
                eb2 eb2Var = (eb2) obj2;
                Context context = (Context) obj;
                mnd mndVar = new mnd(context, (k0c) null);
                Object obj3 = mndVar.b;
                ((ry0) obj3).t0 = false;
                LinearLayout i8 = nu9.i(context, 1);
                jm5 jm5Var = new jm5(context, p0c.h5, 23, 15, false, null);
                jm5Var.setHeight(47);
                jm5Var.setText(wi6.M0(2131752189, "ChatHistory"));
                i8.addView(jm5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                i8.addView(linearLayout, n6f.o(-1, -2));
                id9[] id9VarArr = new id9[2];
                int i9 = 0;
                while (i9 < i2) {
                    id9 id9Var = new id9(context, true);
                    id9VarArr[i9] = id9Var;
                    id9Var.setTag(Integer.valueOf(i9));
                    r1c.R(id9VarArr[i9], p0c.L0(false), r10, r1c.M(p0c.c6), r10);
                    if (i9 == 0) {
                        id9VarArr[i9].b(wi6.M0(2131752184, "ChatHistoryVisible"), wi6.M0(2131752183, "ChatHistoryVisibleInfo"), true, !eb2Var.L0);
                    } else if (bf2.T(eb2Var.y0)) {
                        id9VarArr[i9].b(wi6.M0(2131752188, "ChatHistoryHidden"), wi6.M0(2131752187, "ChatHistoryHiddenInfo"), false, eb2Var.L0);
                    } else {
                        id9VarArr[i9].b(wi6.M0(2131752188, "ChatHistoryHidden"), wi6.M0(2131752186, "ChatHistoryHiddenInfo2"), false, eb2Var.L0);
                    }
                    linearLayout.addView(id9VarArr[i9], n6f.o(-1, -2));
                    id9VarArr[i9].setOnClickListener(new c0(eb2Var, id9VarArr, mndVar, (byte) 22));
                    i9++;
                    i2 = 2;
                    r10 = 0;
                }
                ry0 ry0Var = (ry0) obj3;
                ry0Var.N = i8;
                eb2Var.showDialog(ry0Var);
                return;
            case 16:
                ((eb2) obj2).h0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                xb2 xb2Var = ((yb2) obj2).d;
                if (xb2Var != null) {
                    xb2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                xb2 xb2Var2 = ((h51) obj2).d;
                if (xb2Var2 != null) {
                    xb2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((xf2) obj2).h0((mnd) obj, view);
                return;
            case 20:
                vg2 vg2Var = (vg2) obj2;
                zv1 zv1Var3 = (zv1) obj;
                if (vg2Var.l1 != null) {
                    vg2Var.l1 = null;
                    vg2Var.dismiss();
                    hh2.e(vg2Var.a).a(zv1Var3.a(), true, false);
                    return;
                }
                vg2Var.dismiss();
                return;
            case 21:
                ni2 ni2Var = (ni2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                a61 a61Var = ni2Var.Q1;
                l61 l61Var2 = ni2Var.U1;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.bot = pk7.u1(ni2Var.a).q1(tL_connectedBot.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = a61Var.b();
                    ConnectionsManager.getInstance(ni2Var.a).sendRequest(tLMethod_account_updateConnectedBot, new mo0(ni2Var, tL_connectedBot, a61Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                dp2 dp2Var = (dp2) obj2;
                Context context2 = (Context) obj;
                oy oyVar = dp2Var.n1;
                switch (oyVar.a) {
                    case 6:
                        z = oyVar.b;
                        break;
                    default:
                        z = oyVar.b;
                        break;
                }
                if (!z) {
                    oy oyVar2 = dp2Var.n1;
                    switch (oyVar2.a) {
                        case 6:
                            view2 = (sm8) oyVar2.d;
                            break;
                        default:
                            view2 = (bnb) oyVar2.d;
                            break;
                    }
                    Bitmap L3 = bm.L3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(L3.getWidth(), L3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    oy oyVar3 = dp2Var.n1;
                    switch (oyVar3.a) {
                        case 6:
                            r56 r56Var = ((sm8) oyVar3.d).x0;
                            Matrix matrix = r56Var.getMatrix();
                            canvas.save();
                            canvas.translate(r56Var.getX(), r56Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) oyVar3.c;
                            canvas.scale(r56Var.getWidth() / bitmap.getWidth(), r56Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(L3, 0.0f, 0.0f, (Paint) null);
                            L3.recycle();
                            so2 so2Var = new so2(dp2Var, context2, createBitmap);
                            oy oyVar4 = dp2Var.n1;
                            switch (oyVar4.a) {
                                case 6:
                                    frameLayout = ((sm8) oyVar4.d).F0;
                                    break;
                                default:
                                    frameLayout = ((bnb) oyVar4.d).w0;
                                    break;
                            }
                            frameLayout.addView(so2Var, n6f.c(-1.0f, -1));
                            oy oyVar5 = dp2Var.n1;
                            Objects.requireNonNull(oyVar5);
                            so2Var.setColorListener(new dx(oyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(a73.f);
                            duration.addUpdateListener(new hg6(so2Var, (byte) 21));
                            duration.start();
                            oy oyVar6 = dp2Var.n1;
                            switch (oyVar6.a) {
                                case 6:
                                    oyVar6.b = true;
                                    break;
                                default:
                                    oyVar6.b = true;
                                    break;
                            }
                            dp2Var.dismiss();
                            return;
                        default:
                            g78 g78Var = ((bnb) oyVar3.d).p0;
                            Matrix matrix2 = g78Var.getMatrix();
                            canvas.save();
                            canvas.translate(g78Var.getX(), g78Var.getY());
                            canvas.concat(matrix2);
                            g78Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((hq2) obj2).dismiss();
                return;
            case 24:
                qw2 qw2Var = (qw2) obj2;
                qw2Var.showDialog((ry0) dk.l(qw2Var.getParentActivity(), wi6.a0(null, null, 2131743153, moc.l((TLRPC.User) obj)), wi6.M0(2131743154, null), null, new ah2(qw2Var, (byte) 28), null, false, false, qw2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                fz2 fz2Var = ((bz2) obj2).a;
                if (fz2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        dz2 dz2Var = fz2Var.l;
                        Object obj4 = fz2Var.W;
                        if (obj4 == null) {
                            obj4 = fz2Var.Z;
                        }
                        dz2Var.v(obj4, fz2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        dz2 dz2Var2 = fz2Var.l;
                        Object obj5 = fz2Var.W;
                        if (obj5 == null) {
                            obj5 = fz2Var.Z;
                        }
                        dz2Var2.v(obj5, fz2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        uz6 e0 = uz6.e0(fz2Var.r);
                        TLRPC.Document document3 = fz2Var.W;
                        int size = e0.j0.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                if (((TLRPC.Document) e0.j0.get(i10)).id == document3.id) {
                                    e0.j0.remove(i10);
                                } else {
                                    i10++;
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
                        e0.getConnectionsManager().sendRequest(tLMethod_messages_saveGif, new oz3(e0, tLMethod_messages_saveGif, (byte) 26));
                        e0.getMessagesStorage().a.b(new ww6(e0, document3, (byte) 0));
                        fz2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        uz6.e0(fz2Var.r).c(fz2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        pk7.u1(fz2Var.r).H4("gif", fz2Var.W);
                        fz2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = fz2Var.W;
                        TLRPC.BotInlineResult botInlineResult = fz2Var.Z;
                        Object obj6 = fz2Var.b0;
                        dz2 dz2Var3 = fz2Var.l;
                        dk.I(fz2Var.w, dz2Var3.a(), new mu(dz2Var3, document4, botInlineResult, obj6, (byte) 7), fz2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        dz2 dz2Var4 = fz2Var.l;
                        Object obj7 = fz2Var.W;
                        if (obj7 == null) {
                            obj7 = fz2Var.Z;
                        }
                        dz2Var4.L(obj7, fz2Var.b0);
                    }
                    fz2Var.d();
                    return;
                }
                return;
            case 26:
                n43 n43Var = (n43) obj2;
                n43Var.Q1 = pk7.u1(n43Var.a).l1(fc7.F1((TLRPC.Peer) obj));
                n43Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                bm.g(((qxb) obj).a.getText().toString());
                if (bm.G3()) {
                    Toast.makeText(context3, wi6.M0(2131743671, null), 0).show();
                    return;
                }
                return;
            case 28:
                a83 a83Var = (a83) obj2;
                String str = (String) obj;
                if (a83Var.b == null && (view3 = a83Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        a83Var.b = (EditText) findFocus;
                    }
                }
                if (a83Var.b != null) {
                    try {
                        a83Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = a83Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = a83Var.b.getText();
                    if (a83Var.b.getSelectionEnd() == a83Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + a83Var.b.getSelectionStart();
                    }
                    if (a83Var.b.getSelectionStart() != -1 && a83Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = a83Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), a83Var.b.getSelectionEnd(), str));
                        EditText editText3 = a83Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        a83Var.b.setText(str);
                        EditText editText4 = a83Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = a83Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                eh3 eh3Var = (eh3) obj2;
                dh3 dh3Var = (dh3) obj;
                eh3Var.O0();
                dh3Var.f = !dh3Var.f;
                dh3Var.j.O1.O(true);
                eh3Var.z0();
                return;
        }
    }

    public cd1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
